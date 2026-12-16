package gob.inei.enaho.dao.composicion;

import gob.inei.enaho.dao.MyDatabaseHelper;
import gob.inei.enaho.model.domain.persona.Hogar;

import java.sql.SQLException;

import util.NumberUtil;
import util.android.sqlite.SQLiteUtil;
import util.form.respuesta.RegistroImpl;
import util.patron.command.Command1;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class Cap700800PersonaDao {//<T extends Entity & Item> {

	private final EnahoDao enahoDao;
	private final MyDatabaseHelper dbh;
	//private final Class<T> claseEntity;
	private final String nombreTabla;
	private final String columnaNumero;
	private final String columnaPersona;
	private final String columnaPrograma;
	
	public Cap700800PersonaDao(
			EnahoDao enahoDao,
			MyDatabaseHelper dbh, 
			//Class<T> claseEntity,
			String nombreTabla,
			String columnaNumero,			 
			String columnaPersona, 
			String columnaPrograma) {
		this.enahoDao = enahoDao;
		this.dbh = dbh;
		//this.claseEntity = claseEntity;
		this.nombreTabla = nombreTabla;
		this.columnaNumero = columnaNumero;
		this.columnaPersona = columnaPersona;
		this.columnaPrograma = columnaPrograma;
	}	
		
	public void actualizarN(final String conglome, final String vivienda, final String hogar) throws SQLException {
		
		SQLiteUtil.executeTransaccion(dbh, new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) throws Exception {
				String sql = 
						"select "+columnaPersona+", "+columnaPrograma+" from "+nombreTabla+" A \n"
						+" inner join CAMPOENA01_CAP_200 B on (A.Conglome=B.Conglome) And (A.Vivienda=B.Vivienda) And (A.Hogar=B.Hogar) And (A."+columnaPersona+"=B.P201)"			
						+" where A.CONGLOME=? AND A.VIVIENDA=? AND A.HOGAR=?"
						+" order by B.P201_ORDEN ASC, "+columnaPrograma
					;
				
				Cursor cursor = db.rawQuery(sql, new String[]{conglome,vivienda,hogar});
				int n=1;
				while(cursor.moveToNext()) {
					String vn = NumberUtil.intToString(n++, 2);
					String v1 = SQLiteUtil.getString(cursor, columnaPersona);
					String v2 = SQLiteUtil.getString(cursor, columnaPrograma);					
					String update = "update "+nombreTabla+" set "+columnaNumero+"='"+vn+"'" +
							" where CONGLOME=? AND VIVIENDA=? AND HOGAR=? AND "+columnaPersona+"=? and "+columnaPrograma+"=?";					
					db.execSQL(update, new String[]{conglome,vivienda,hogar,v1,v2});
				}
			}
		});
	}
	
	public void eliminarCap700(Hogar hogar, String numero, String codPersona, String codPrograma) throws Exception {
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
			
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", c);
		r.agregar("VIVIENDA", v);
		r.agregar("HOGAR", h);
		r.agregar(columnaNumero, numero);
		r.agregar(columnaPersona, codPersona);
		r.agregar(columnaPrograma, codPrograma);
	    
		SQLiteUtil.delete(dbh, nombreTabla, r);		
	
		actualizarN(c,v,h);
		
		/*
		//REENUMERANDO columna N
		int n = Integer.parseInt(codigo);
		List<Item> lista =  dao.getBeans(nombreTabla, 
				"CONGLOME=? AND VIVIENDA=? AND HOGAR=?", 
				columnaCodigo+" ASC",
				claseEntity, 
				c,v,h);
		
		int n_anterior = 0;
		for(Item e : lista) {
			int ne = Integer.parseInt(e.getCodigo());
			if(ne>n) {
				r.agregar(columnaCodigo, e.getCodigo());
				
				RegistroImpl reg = new RegistroImpl();
				n_anterior++;
				reg.agregar(columnaCodigo, NumberUtil.intToString(n_anterior, 2));
				dao.update(nombreTabla,reg,r);
			}
			else {
				n_anterior = ne;
			}
			
		}*/
	}

	public void guardar(RegistroImpl reg) throws SQLException {
		enahoDao.saveOrUpdateConVisita(nombreTabla, reg,true);
		actualizarN(reg.getValorString("CONGLOME"),reg.getValorString("VIVIENDA"),reg.getValorString("HOGAR"));
	}
	
}
