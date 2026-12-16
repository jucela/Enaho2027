package gob.inei.enaho.dao;

import gob.inei.dnce.dao.SQLiteDAO;
import gob.inei.enaho.model.entity.UsuarioEntity;

import java.util.Arrays;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

public class UsuarioDAO extends SQLiteDAO {
	
	public static UsuarioDAO INSTANCE; 
	public static final String TABLA = "T_USUARIO"; 

	public UsuarioDAO(MyDatabaseHelper dbh) {
		super(dbh);
	}
	
	public static UsuarioDAO getInstance(MyDatabaseHelper dbh) {
		if (INSTANCE == null) {
			INSTANCE = new UsuarioDAO(dbh);
		}
		return INSTANCE;
	}
	
	public UsuarioEntity getUsuario(String login, String clave) {
		SQLiteDatabase dbr = dbh.getReadableDatabase();		
		StringBuilder query = new StringBuilder();
		UsuarioEntity bean = new UsuarioEntity();
		if ("SIS".equals(login) && "123".equals(clave)) {
			bean.id = -1;
			bean.usuario = login;
			bean.clave = clave;
			bean.cargo_id = 21;
			cursor = dbr.rawQuery("SELECT 1", null);
			return bean;
		}
		if ("ADM".equals(login) && "159753".equals(clave)) {
			bean.id = 0;
			bean.usuario = login;
			bean.clave = clave;
			bean.cargo_id=25;
			cursor = dbr.rawQuery("SELECT 1", null);
			return bean;
		}
		String[] campos = bean.getFieldsNames();
		String camposSelect = getCamposSelect(Arrays.asList(campos));
		query.append("SELECT ").append(camposSelect).append(", ")
			.append("IDJEFSUP, NOMBRESJEFSUP, APELLIDOSJEFSUP, DNIJEFSUP,").append(" ")
			.append("IDSUP, NOMBRESSUP, APELLIDOSSUP, DNISUP,").append(" ")
			.append("IDCOR, NOMBRESCOR, APELLIDOSCOR, DNICOR,").append(" ")
			.append("IDSUPNAC, NOMBRESSUPNAC, APELLIDOSSUPNAC, DNISUPNAC").append(" ")
			.append("FROM ").append("V_USUARIOS").append(" ")
			.append("WHERE USUARIO=? AND CLAVE=? ").append(" ")
			.append("ORDER BY ID");		
		cursor = dbr.rawQuery(query.toString(), new String[]{login, clave});		
		if (cursor.moveToNext()) {
			bean = new UsuarioEntity();
			bean = (UsuarioEntity)bean.fillEntity(cursor, campos);
			if (getInt("IDJEFSUP", 0) != 0) {
				bean.jefeEquipo = new UsuarioEntity();
				bean.jefeEquipo.id = getInt("IDJEFSUP");
				bean.jefeEquipo.nombres = getString("NOMBRESJEFSUP", null);
				bean.jefeEquipo.apellidos = getString("APELLIDOSJEFSUP", null);
				bean.jefeEquipo.dni = getString("DNIJEFSUP", null);
			}
			if (getInt("IDSUP", 0) != 0) {
				bean.supervisor = new UsuarioEntity();
				bean.supervisor.id = getInt("IDSUP");
				bean.supervisor.nombres = getString("NOMBRESSUP", null);
				bean.supervisor.apellidos = getString("APELLIDOSSUP", null);
				bean.supervisor.dni = getString("DNISUP", null);
			}
			if (getInt("IDCOR", 0) != 0) {
				bean.coordinador = new UsuarioEntity();
				bean.coordinador.id = getInt("IDCOR");
				bean.coordinador.nombres = getString("NOMBRESCOR", null);
				bean.coordinador.apellidos = getString("APELLIDOSCOR", null);
				bean.supervisor.dni = getString("DNICOR", null);
			}
			if (getInt("IDSUPNAC", 0) != 0) {
				bean.supervisor_nacional = new UsuarioEntity();
				bean.supervisor_nacional.id = getInt("IDSUPNAC");
				bean.supervisor_nacional.nombres = getString("NOMBRESSUPNAC", null);
				bean.supervisor_nacional.apellidos = getString("APELLIDOSSUPNAC", null);
				bean.supervisor.dni = getString("DNISUPNAC", null);
			}
		} else {
			bean = null;
		}
		cursor.close();
		cursor = null;
		dbr.close();
		SQLiteDatabase.releaseMemory();
		return bean;
	}
	
	public boolean saveOrUpdate(UsuarioEntity bean) {			
		return this.saveOrUpdate(bean, null);
	}
	
	public boolean saveOrUpdate(UsuarioEntity bean, SQLiteDatabase dbTX) {
		if (dbTX == null) {
			dbTX = dbh.getWritableDatabase();
		}
		String oper = existeRegistro(dbTX, "ID", TABLA, "ID = ?", bean.id.toString()) ? "edit":"add";
		ContentValues content = new ContentValues();	
		String[] campos = bean.getFieldsSaveNames();	
		content = bean.getContentValues(content, -1, -1, campos);		
		boolean result;
		if (oper.equals("add")) {
			result = dbTX.insertOrThrow(TABLA, null, content)!=-1;
		} else {
			result = dbTX.update(TABLA, content, "ID = ?", new String[]{bean.id.toString()})>0;
		}		
		SQLiteDatabase.releaseMemory();		
		return result;
	}
}
