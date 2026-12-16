package gob.inei.enaho.dnce.dao;

import java.sql.SQLException;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import gob.inei.dnce.components.Entity;
import gob.inei.dnce.dao.DatabaseHelper;
import gob.inei.dnce.dao.SQLiteDAO;
import gob.inei.enaho.context.AppContext;
import util.android.sqlite.ContentValueRegistro;
import util.android.sqlite.OnSaveOrUpdateListener;
import util.android.sqlite.SQLiteUtil;
import util.form.respuesta.Registro;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.patron.command.Command1;

public class SQLiteWithoutIdDao
extends SQLiteDAO
{

	//public static String USER = null;
	
	public SQLiteWithoutIdDao(DatabaseHelper dbh) {
		super(dbh);
	}
	
		
	public void update(String nombreTabla, RegistroImpl regValores, RegistroImpl regWhere) throws SQLException {
		regValores.agregar("USUREG", AppContext.getNombreUsuarioLogueado());
		regValores.agregar("FECREG", getFechaActualToString());
		SQLiteUtil.update(dbh, nombreTabla, regValores, regWhere);
	}
	
	public void update(SQLiteDatabase db, String nombreTabla, RegistroImpl regValores, RegistroImpl regWhere) throws SQLException {
		regValores.agregar("USUREG", AppContext.getNombreUsuarioLogueado());
		regValores.agregar("FECREG", getFechaActualToString());
		SQLiteUtil.update(db, nombreTabla, regValores, regWhere);
	}
	
	public boolean save(final String nombreTabla, final Entity bean) throws SQLException {
		final ValorObject v = new ValorObject();
		v.setObjeto(false);		
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) throws Exception {
				ContentValues content = new ContentValues();
				
				content = bean.getContentValues(content, -1, -1, bean.getFieldsSaveNames());
				//content.remove("ID");
				
				content.put("USUCRE", AppContext.getNombreUsuarioLogueado());
				content.put("FECCRE", getFechaActualToString());
				
				content.put("USUREG", "");				
				content.put("FECREG", "");
				
				if(!SQLiteUtil.existeRegistroByPrimaryKey(db, nombreTabla, new ContentValueRegistro(content))) {				
					boolean result = db.insertOrThrow(nombreTabla, null, content)!=-1;
					//boolean result = db.insert(nombreTabla, null, content)!=-1;
					v.setObjeto(result);
				}
			}
		});
		
		return (Boolean) v.getObjeto();
	}
	
	public final boolean saveOrUpdate(
			SQLiteDatabase dbtx, 
			String nombreTabla, 
			Entity bean,
			boolean importar,
			OnSaveOrUpdateListener onSaveOrUpdateListener
			) throws SQLException {
		return saveOrUpdate(dbtx, nombreTabla, bean, bean.getFieldsNames(),importar,onSaveOrUpdateListener);
	}
	
	public boolean saveOrUpdate(
			final String nombreTabla, 
			final Entity bean, 
			final String[] columnasUpdate,
			final boolean importar,
			final OnSaveOrUpdateListener onSaveOrUpdateListener
			) throws SQLException {
		final String columnasClave[] = SQLiteUtil.getColumnasClave(dbh, nombreTabla);		
		final ValorObject v = new ValorObject();
		v.setObjeto(false);		
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) throws Exception {				
				v.setObjeto(saveOrUpdate(db,nombreTabla,bean,columnasUpdate,columnasClave,importar,onSaveOrUpdateListener));
			}
		});		
		return (Boolean) v.getObjeto();
	}
		
	public void saveOrUpdate(
			String nombreTabla, 
			RegistroImpl reg,
			final OnSaveOrUpdateListener onSaveOrUpdateListener
			) throws SQLException {
		
		/*
		if(SQLiteUtil.existeRegistroByPrimaryKey(dbh, nombreTabla, reg)) {
			//UPDATE
			reg.agregar("USUREG", AppContext.geNombreUsuarioLogueado());
			reg.agregar("FECREG", getFechaActualToString());
		}
		else {
			//SAVE
			reg.agregar("USUCRE", AppContext.geNombreUsuarioLogueado());
			reg.agregar("FECCRE", getFechaActualToString());
			
			reg.agregar("USUREG", AppContext.geNombreUsuarioLogueado());			
			reg.agregar("FECREG", getFechaActualToString());
		}
		*/
		
		SQLiteUtil.saveOrUpdate(dbh, nombreTabla, reg, new OnSaveOrUpdateListener() {
			
			@Override
			public void onAntesUpdate(SQLiteDatabase db, Registro reg) throws SQLException {
				reg.agregar("USUREG", AppContext.getNombreUsuarioLogueado());
				reg.agregar("FECREG", getFechaActualToString());
				
				if(onSaveOrUpdateListener!=null)
					onSaveOrUpdateListener.onAntesUpdate(db, reg);
			}
			
			@Override
			public void onAntesInsert(SQLiteDatabase db, Registro reg) throws SQLException {
				reg.agregar("USUCRE", AppContext.getNombreUsuarioLogueado());
				reg.agregar("FECCRE", getFechaActualToString());
				
				reg.agregar("USUREG", AppContext.getNombreUsuarioLogueado());			
				reg.agregar("FECREG", getFechaActualToString());
				
				if(onSaveOrUpdateListener!=null)
					onSaveOrUpdateListener.onAntesInsert(db, reg);
			}
		});
	}
	
	@SuppressLint("DefaultLocale")
	public boolean saveOrUpdate(
			SQLiteDatabase db, 
			String nombreTabla, 
			Entity bean, 
			String columnasUpdate[],
			boolean importar,
			OnSaveOrUpdateListener onSaveOrUpdateListener
					) throws SQLException {
		String columnasClave[] = SQLiteUtil.getColumnasClave(db, nombreTabla);
		return saveOrUpdate(db,nombreTabla,bean,columnasUpdate,columnasClave,importar,onSaveOrUpdateListener);
	}
	
	@SuppressLint("DefaultLocale")
	private boolean saveOrUpdate(
			SQLiteDatabase db, 
			String nombreTabla, 
			Entity bean, 
			String columnasUpdate[], 
			String columnasClave[],
			boolean importar,
			OnSaveOrUpdateListener onSaveOrUpdateListener		
			) throws SQLException {
		ContentValues contentUpdate = new ContentValues();
		
		int n = columnasClave.length;
		for(int i=0; i<n; i++) {
			columnasClave[i] = columnasClave[i].toLowerCase(); 
		}
		contentUpdate = bean.getContentValues(contentUpdate, -1, -1, columnasClave);								
		Registro r = new ContentValueRegistro(contentUpdate);
		String where = SQLiteUtil.getObjetoWhere(db, nombreTabla, r).getSql(true);
		
		boolean result;
		if(SQLiteUtil.existe(db, nombreTabla, "where "+where)) {
			//UPDATE					
			contentUpdate = bean.getContentValues(contentUpdate, -1, -1, columnasUpdate);
			
			if(!importar) {
				contentUpdate.put("USUREG", AppContext.getNombreUsuarioLogueado());
				contentUpdate.put("FECREG", getFechaActualToString());
			}
			
			if(onSaveOrUpdateListener!=null) {
				onSaveOrUpdateListener.onAntesUpdate(db, new ContentValueRegistro(contentUpdate));
			}
			
			result = db.update(nombreTabla, contentUpdate, where, null)>0;					
		} else {
			//SAVE
			ContentValues contentSave = new ContentValues();
			contentSave = bean.getContentValues(contentSave, -1, -1, bean.getFieldsSaveNames());
			//content.remove("ID");
			
			if(!importar) {
				contentSave.put("USUCRE", AppContext.getNombreUsuarioLogueado());
				contentSave.put("FECCRE", getFechaActualToString());
				
				contentSave.put("USUREG", AppContext.getNombreUsuarioLogueado());			
				contentSave.put("FECREG", getFechaActualToString());
			}
			
			if(onSaveOrUpdateListener!=null) {
				onSaveOrUpdateListener.onAntesInsert(db, new ContentValueRegistro(contentSave));
			}
			
			result = db.insertOrThrow(nombreTabla, null, contentSave)!=-1;
		}
		
		return result;
	}
	
}
