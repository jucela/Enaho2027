package gob.inei.enaho.dao;

import gob.inei.dnce.dao.SQLiteDAO;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.fragment.enaho01a.dialog.P556Item8Dialog;
import gob.inei.enaho.model.domain.reporte.CoberturaRecuperacionEntity;
import gob.inei.enaho.model.domain.reporte.ConsumoPerCapitaEntity;
import gob.inei.enaho.model.domain.reporte.IngresosHogarEntity;
import gob.inei.enaho.model.domain.reporte.PreciosExtremosHogarEntity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.MensajesEntity;
import gob.inei.enaho.model.entity.OcupacionVerificacionEntity;
import gob.inei.enaho.model.entity.UbicacionUsuario;
import gob.inei.enaho.model.entity.ViviendaMarcoEntity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.json.JSONException;

import util.android.sqlite.CommandSQLite;
import util.android.sqlite.SQLiteUtil;
import util.form.respuesta.RegistroImpl;
import util.patron.command.Command1;
import util.www.sql.WhereSql;
import util.www.sql.WhereSqlDinamico;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class MarcoDAO extends SQLiteDAO {
	
	public static final String T_VIVIENDA_MARCO = "CAMPO_VIVIENDA_MARCO"; 
	public static final String T_CAP_200 = "CAMPOENA01_CAP_200";
	public static final String T_CONGLOMERADO = "CAMPO_CONGLOMERADO";
	public static final String T_MENSAJES = "MENSAJES";
	public static final String T_UBICACION_USUARIO = "UBICACIONUSUARIO";
	

	public MarcoDAO(MyDatabaseHelper dbh) {
		super(dbh);
	}
	
	public List<ViviendaMarcoEntity> getViviendasMarco(String conglomerado) {
		return getBeans(T_VIVIENDA_MARCO, "CONGLOME=?", ViviendaMarcoEntity.class,conglomerado);
	}
	
	public boolean saveOrUpdate(SQLiteDatabase dbtx, ViviendaMarcoEntity bean) throws java.sql.SQLException {
//		return getBeans(T_CONGLOMERADO, "ODEI=?", Conglomerado.class,odei);
		boolean esTX = true;
		if (dbtx == null) {
			esTX = false;
			dbtx = this.dbh.getWritableDatabase();
		}
		
		EnahoUtil.setearCamposGenerados(dbtx, bean, T_VIVIENDA_MARCO, "CONGLOME=? AND VIVIENDA=?", bean.conglome, bean.vivienda);
		
		String[] campos = bean.getFieldsNames();
		boolean flag = super.saveOrUpdate(dbtx, T_VIVIENDA_MARCO, "CONGLOME=? AND VIVIENDA=?", bean, new String[]{"conglome","vivienda"}, -1, -1, campos);
		
		//Actualizando el numero de vivienda de Campo_Vivienda
		if(bean.nrovivienda!=null) {
			Cursor cursor = dbtx.rawQuery("SELECT * FROM " + ViviendaDao.T_VIVIENDA +"\n"+
					"where conglome='"+bean.conglome+"' and vivienda='"+bean.vivienda+"'",null);
			int count = cursor.getCount();
			cursor.close();
			cursor = null;
			if(count > 0) {			
				String sql= "update "+ViviendaDao.T_VIVIENDA+"\n" +
						"set NroVivienda="+bean.nrovivienda+"\n" +
						"where conglome='"+bean.conglome+"' and vivienda='"+bean.vivienda+"'";				
				dbtx.execSQL(sql);
			}
		}
		
		if (!esTX) {
			dbtx = null;
			SQLiteDatabase.releaseMemory();
		}
		return flag;
	}

	public ViviendaMarcoEntity getViviendaMarco(String conglomerado,
			String vivienda) {
		return (ViviendaMarcoEntity) getBean(T_VIVIENDA_MARCO, 
				"CONGLOME=? AND VIVIENDA=?", ViviendaMarcoEntity.class, conglomerado, vivienda);
	}
	
	public ViviendaMarcoEntity getViviendaMarcoByNroVivienda(String conglomerado,
			String vivienda) {
		return (ViviendaMarcoEntity) getBean(T_VIVIENDA_MARCO, 
				"CONGLOME=? AND NROVIVIENDA=?", ViviendaMarcoEntity.class, conglomerado, vivienda);
	}
	
	public void saveViviendaMarco(RegistroImpl reg) throws Exception {
		int viviendaId=findNextViviendaMarcoId();
		reg.agregar("ID", viviendaId+"");
		SQLiteUtil.saveOrUpdate(dbh, T_VIVIENDA_MARCO, reg, null);
	}

	public Integer findNextViviendaMarcoId() throws Exception {
					
		String sql = "SELECT "+ 
			     "MAX(ID) AS N   " +
			     "FROM CAMPO_VIVIENDA_MARCO " ;
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		});
		
		if(n==null)
			return 0;
		
		return n+1;
	}

	public void desactivarMarco(SQLiteDatabase dbTX, String odei, String mes) {
		String sql;
		if(odei==null && mes==null) {
			//Desactiva todo
			sql= "update "+T_VIVIENDA_MARCO+" set activo=0";
		}
		else {
			//Desactiva solo el mes indicado
			sql= "update "+T_VIVIENDA_MARCO+"\n" +
				"set activo=0\n" +
				"where conglome in (select conglome from Campo_Conglomerado C where C.Odei='"+odei+"' and C.Mes='"+mes+"')";
		}		
		dbTX.execSQL(sql);
	}
	
	public void eliminarMarco(SQLiteDatabase dbtx) {
		String sql;
		
		sql= "delete from "+T_VIVIENDA_MARCO;
		dbtx.execSQL(sql);
		
		sql = "delete from "+HogarDao.T_VIVIENDA_REEMPLAZO;
		dbtx.execSQL(sql);
		
		sql= "delete from "+SegmentacionDAO.T_CONGLOMERADO;
		dbtx.execSQL(sql);
	}
	
	public void eliminarViviendaMarco(RegistroImpl r) throws Exception {
		
		String c = r.getValorString("CONGLOME");
		String v = r.getValorString("VIVIENDA");
		
		String sql = "delete from "+T_VIVIENDA_MARCO+" where conglome = '"+c+"' and vivienda = '"+v+"'";
		SQLiteUtil.executeUpdate(dbh, sql);
		
	}
	
	public List<Integer> ingresos02_10(Context context, String c, String v, String h) throws SQLException, JSONException{		
		final List<Integer> lista = new ArrayList<Integer>();		
		String sql = "	SELECT (SELECT IFNULL(SUM(    \n"+
				"	CASE P523                     \n"+
				"		WHEN '1' THEN P524A1*25     \n"+
				"		WHEN '2' THEN P524A1*4.33   \n"+
				"		WHEN '3' THEN P524A1*2      \n"+
				"		ELSE P524A1                 \n"+
				"	END	                        \n"+
				"	),0)  FROM CampoEna01A_Cap_500a                                      \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and CODPERSO in (     \n"+
				"	SELECT p201 FROM CampoEna01_Cap_200                                  \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and p204='1')           \n"+
	    /*0*/	"	and P524A1 < 999999 ) as ING02,     \n"+                           
				"	( SELECT IFNULL(SUM(                \n"+
				"	CASE WHEN (P5291B is not null AND P5291B < 99999) THEN	\n"+
				"	CASE P5291A                         \n"+
				"		WHEN '1' THEN P5291B*25          \n"+
				"		WHEN '2' THEN P5291B*4.33         \n"+
				"		WHEN '3' THEN P5291B*2            \n"+
				"		WHEN '4' THEN P5291B            \n"+
				"		WHEN '5' THEN P5291B*0.5          \n"+
				"		WHEN '6' THEN P5291B/3            \n"+
				"		WHEN '7' THEN P5291B/6            \n"+
				"		WHEN '8' THEN P5291B/12           \n"+
				"		ELSE 0                     \n"+
				"	END	                              \n"+
				"	ELSE 0 END \n"+
				"	),0) +                              \n"+
				"	IFNULL(SUM(                         \n"+
				"	CASE WHEN (P5292B is not null AND P5292B < 99999) THEN	\n"+
				"	CASE P5292A                         \n"+
				"		WHEN '1' THEN P5292B*25             \n"+
				"		WHEN '2' THEN P5292B*4.33         \n"+
				"		WHEN '3' THEN P5292B*2            \n"+
				"		WHEN '4' THEN P5292B            \n"+
				"		WHEN '5' THEN P5292B*0.5          \n"+
				"		WHEN '6' THEN P5292B/3            \n"+
				"		WHEN '7' THEN P5292B/6            \n"+
				"		WHEN '8' THEN P5292B/12           \n"+
				"		ELSE 0                       \n"+
				"	END	      \n"+
				"	ELSE 0 END	\n"+
				"	),0) +                              \n"+
				"	IFNULL(SUM(                         \n"+
				"	CASE WHEN (P5293B is not null AND P5293B < 99999) THEN	\n"+
				"	CASE P5293A                         \n"+
				"		WHEN '1' THEN P5293B*25             \n"+
				"		WHEN '2' THEN P5293B*4.33         \n"+
				"		WHEN '3' THEN P5293B*2            \n"+
				"		WHEN '4' THEN P5293B            \n"+
				"		WHEN '5' THEN P5293B*0.5          \n"+
				"		WHEN '6' THEN P5293B/3            \n"+
				"		WHEN '7' THEN P5293B/6            \n"+
				"		WHEN '8' THEN P5293B/12           \n"+
				"		ELSE 0                       \n"+
				"	END	                              \n"+
				"	ELSE 0 END	\n"+
				"	),0) +                              \n"+
				"	IFNULL(SUM(                         \n"+
				"	CASE WHEN (P5294B is not null AND P5294B < 99999) THEN	\n"+
				"	CASE P5294A                         \n"+
				"		WHEN '1' THEN P5294B*25             \n"+
				"		WHEN '2' THEN P5294B*4.33         \n"+
				"		WHEN '3' THEN P5294B*2            \n"+
				"		WHEN '4' THEN P5294B            \n"+
				"		WHEN '5' THEN P5294B*0.5          \n"+
				"		WHEN '6' THEN P5294B/3            \n"+
				"		WHEN '7' THEN P5294B/6            \n"+
				"		WHEN '8' THEN P5294B/12           \n"+
				"		ELSE 0                       \n"+
				"	END	                              \n"+
				"	ELSE 0 END	\n"+
				"	),0) +                              \n"+
				"	IFNULL(SUM(                         \n"+
				"	CASE WHEN (P5295B is not null AND P5295B < 99999) THEN	\n"+
				"	CASE P5295A                         \n"+
				"		WHEN '1' THEN P5295B*25             \n"+
				"		WHEN '2' THEN P5295B*4.33         \n"+
				"		WHEN '3' THEN P5295B*2            \n"+
				"		WHEN '4' THEN P5295B            \n"+
				"		WHEN '5' THEN P5295B*0.5          \n"+
				"		WHEN '6' THEN P5295B/3            \n"+
				"		WHEN '7' THEN P5295B/6            \n"+
				"		WHEN '8' THEN P5295B/12           \n"+
				"		ELSE 0                       \n"+
				"	END	                              \n"+
				"	ELSE 0 END	\n"+
				"	),0) +                              \n"+
				"	IFNULL(SUM(                         \n"+
				"	CASE WHEN (P5296B is not null AND P5296B < 99999) THEN	\n"+
				"	CASE P5296A                         \n"+
				"		WHEN '1' THEN P5296B*25             \n"+
				"		WHEN '2' THEN P5296B*4.33         \n"+
				"		WHEN '3' THEN P5296B*2            \n"+
				"		WHEN '4' THEN P5296B            \n"+
				"		WHEN '5' THEN P5296B*0.5          \n"+
				"		WHEN '6' THEN P5296B/3            \n"+
				"		WHEN '7' THEN P5296B/6            \n"+
				"		WHEN '8' THEN P5296B/12           \n"+
				"		ELSE 0                       \n"+
				"	END	                              \n"+
				"	ELSE 0 END	\n"+
				"	),0)                                \n"+
				"	   FROM CampoEna01A_Cap_500a        \n"+                                                             
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and CODPERSO in (                                     \n"+
				"	SELECT p201 FROM CampoEna01_Cap_200                                                                  \n"+
		/*1*/	"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and p204='1') ) as ING03,\n"+
				"	( SELECT IFNULL(SUM(P530A),0) FROM CampoEna01A_Cap_500A                                              \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and CODPERSO in (                                     \n"+
				"	SELECT p201 FROM CampoEna01_Cap_200                                                                  \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and p204='1') and P530A < 999999                        \n"+
		/*2*/		"	)as ING04,\n"+
				"	( SELECT IFNULL(SUM(P536),0) FROM CampoEna01A_Cap_500a                                               \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and CODPERSO in (                                     \n"+
				"	SELECT p201 FROM CampoEna01_Cap_200                                                                  \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and p204='1') and P536 < 999999                         \n"+
		/*3*/	"	) as ING05,\n"+ 
				"	(SELECT IFNULL(SUM(P538A1),0) FROM CampoEna01A_Cap_500a                                              \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and CODPERSO in (                                     \n"+
				"	SELECT p201 FROM CampoEna01_Cap_200                                                                  \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and p204='1') and P538A1 < 999999                       \n"+
		/*4*/	"	 ) as ING06,\n"+
				"	(SELECT ( IFNULL(SUM(                       \n"+
				"	CASE WHEN (P5401B is not null AND P5401B < 99999) THEN	\n"+
				"	CASE P5401A                                 \n"+
				"		WHEN '1' THEN P5401B*25                   \n"+
				"		WHEN '2' THEN P5401B*4.33                 \n"+
				"		WHEN '3' THEN P5401B*2                    \n"+
				"		WHEN '4' THEN P5401B                    \n"+
				"		WHEN '5' THEN P5401B*0.5                  \n"+
				"		WHEN '6' THEN P5401B/3                    \n"+
				"		WHEN '7' THEN P5401B/6                    \n"+
				"		WHEN '8' THEN P5401B/12                   \n"+
				"		ELSE 0                               \n"+
				"	END	                                      \n"+
				"	ELSE 0 END	\n"+
				"	),0) +                                      \n"+
				"	IFNULL(SUM(                                 \n"+
				"	CASE WHEN (P5402B is not null AND P5402B < 99999) THEN	\n"+
				"	CASE P5402A                                 \n"+
				"		WHEN '1' THEN P5402B*25                     \n"+
				"		WHEN '2' THEN P5402B*4.33                 \n"+
				"		WHEN '3' THEN P5402B*2                    \n"+
				"		WHEN '4' THEN P5402B                    \n"+
				"		WHEN '5' THEN P5402B*0.5                  \n"+
				"		WHEN '6' THEN P5402B/3                    \n"+
				"		WHEN '7' THEN P5402B/6                    \n"+
				"		WHEN '8' THEN P5402B/12                   \n"+
				"		ELSE 0                               \n"+
				"	END	                                      \n"+
				"	ELSE 0 END	\n"+
				"	),0) +                                      \n"+
				"	IFNULL(SUM(                                 \n"+
				"	CASE WHEN (P5403B is not null AND P5403B < 99999) THEN	\n"+
				"	CASE P5403A                                 \n"+
				"		WHEN '1' THEN P5403B*25                     \n"+
				"		WHEN '2' THEN P5403B*4.33                 \n"+
				"		WHEN '3' THEN P5403B*2                    \n"+
				"		WHEN '4' THEN P5403B                    \n"+
				"		WHEN '5' THEN P5403B*0.5                  \n"+
				"		WHEN '6' THEN P5403B/3                    \n"+
				"		WHEN '7' THEN P5403B/6                    \n"+
				"		WHEN '8' THEN P5403B/12                   \n"+
				"		ELSE 0                             \n"+
				"	END	                                      \n"+
				"	ELSE 0 END	\n"+
				"	),0) +                                      \n"+
				"	IFNULL(SUM(                                 \n"+
				"	CASE WHEN (P5404B is not null AND P5404B < 99999) THEN	\n"+
				"	CASE P5404A                                 \n"+
				"		WHEN '1' THEN P5404B*25                     \n"+
				"		WHEN '2' THEN P5404B*4.33                 \n"+
				"		WHEN '3' THEN P5404B*2                    \n"+
				"		WHEN '4' THEN P5404B                    \n"+
				"		WHEN '5' THEN P5404B*0.5                  \n"+
				"		WHEN '6' THEN P5404B/3                    \n"+
				"		WHEN '7' THEN P5404B/6                    \n"+
				"		WHEN '8' THEN P5404B/12                   \n"+
				"		ELSE 0                               \n"+
				"	END	                                      \n"+
				"	ELSE 0 END	\n"+
				"	),0) +                                      \n"+
				"	IFNULL(SUM(                                 \n"+
				"	CASE WHEN (P5405B is not null AND P5405B < 99999) THEN	\n"+
				"	CASE P5405A                                 \n"+
				"		WHEN '1' THEN P5405B*25                     \n"+
				"		WHEN '2' THEN P5405B*4.33                 \n"+
				"		WHEN '3' THEN P5405B*2                    \n"+
				"		WHEN '4' THEN P5405B                    \n"+
				"		WHEN '5' THEN P5405B*0.5                  \n"+
				"		WHEN '6' THEN P5405B/3                    \n"+
				"		WHEN '7' THEN P5405B/6                    \n"+
				"		WHEN '8' THEN P5405B/12                   \n"+
				"		ELSE 0                          \n"+
				"	END	                                      \n"+
				"	ELSE 0 END	\n"+
				"	),0) +                                      \n"+
				"	IFNULL(SUM(                                 \n"+
				"	CASE WHEN (P5406B is not null AND P5406B < 99999) THEN	\n"+
				"	CASE P5406A                                 \n"+
				"		WHEN '1' THEN P5406B*25                     \n"+
				"		WHEN '2' THEN P5406B*4.33                 \n"+
				"		WHEN '3' THEN P5406B*2                    \n"+
				"		WHEN '4' THEN P5406B                    \n"+
				"		WHEN '5' THEN P5406B*0.5                  \n"+
				"		WHEN '6' THEN P5406B/3                    \n"+
				"		WHEN '7' THEN P5406B/6                    \n"+
				"		WHEN '8' THEN P5406B/12                   \n"+
				"		ELSE 0                            \n"+
				"	END	                                      \n"+
				"	ELSE 0 END	\n"+
				"	),0)                                        \n"+
				"	  )  FROM CampoEna01A_Cap_500a              \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and CODPERSO in (                                       \n"+
				"	SELECT p201 FROM CampoEna01_Cap_200                                                                    \n"+
		/*5*/	"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and p204='1')) as ING07,  \n"+
				"	( SELECT IFNULL(SUM(P541A),0) FROM CampoEna01A_Cap_500a                                                \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and CODPERSO in (                                       \n"+
				"	SELECT p201 FROM CampoEna01_Cap_200                                                                    \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and p204='1') and P541A < 999999                          \n"+
		/*6*/	"	) as ING08,                                                                                            \n"+
				"	( SELECT IFNULL(SUM(P543),0)  FROM CampoEna01A_Cap_500a                                                \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and CODPERSO in (                                       \n"+
				"	SELECT p201 FROM CampoEna01_Cap_200                                                                    \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and p204='1') and P543 < 999999                           \n"+
		/*7*/	"	) as ING09,                                                                                            \n"+
				"	( SELECT SUM(CASE WHEN (P5441B is null or P5441B>=999999) THEN 0 ELSE P5441B END )/12+    \n"+
				"	SUM(CASE WHEN (P5442B is null or P5442B>=999999) THEN 0 ELSE P5442B END )/12+   \n"+
				"	SUM(CASE WHEN (P5443B is null or P5443B>=999999) THEN 0 ELSE P5443B END )/12+   \n"+
				"	SUM(CASE WHEN (P5444B is null or P5444B>=999999) THEN 0 ELSE P5444B END )/12+   \n"+
				"	SUM(CASE WHEN (P5445B is null or P5445B>=999999) THEN 0 ELSE P5445B END )/12+   \n"+
				"	SUM(CASE WHEN (P5446B is null or P5446B>=999999) THEN 0 ELSE P5446B END )/12+   \n"+
				"	SUM(CASE WHEN (P5447B is null or P5447B>=999999) THEN 0 ELSE P5447B END )/12+   \n"+
				"	SUM(CASE WHEN (P5448B is null or P5448B>=999999) THEN 0 ELSE P5448B END )/12   \n"+
				"	FROM CampoEna01A_Cap_500a                                            \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and CODPERSO in (                                       \n"+
				"	SELECT p201 FROM CampoEna01_Cap_200                   	                                                 \n"+
				"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and p204='1')                          \n"+
		/*8*/	"	) as ING10, \n"+
				"	(SELECT IFNULL(SUM(p106),0) FROM CampoEna01_Cap_100 \n"+
		/*9*/	"	WHERE Conglome = ? and vivienda = ? and HOGAR = ? and p106 < 99999) as ING01 ";
				
			SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {
			@Override
			public void execute(Cursor obj) throws Exception {
				lista.add( Math.round(obj.getFloat(0)) );//Dependiente
				lista.add( Math.round(obj.getFloat(1)) );//Dependiente
				lista.add( Math.round(obj.getFloat(2)) );//	Independiente
				lista.add( Math.round(obj.getFloat(3)) );//	Independiente
				lista.add( Math.round(obj.getFloat(4)) );//Dependiente
				lista.add( Math.round(obj.getFloat(5)) );//Dependiente
				lista.add( Math.round(obj.getFloat(6)) );//	Independiente
				lista.add( Math.round(obj.getFloat(7)) );//	Independiente
				lista.add( Math.round(obj.getFloat(8)) );
				lista.add( Math.round(obj.getFloat(9)) );
			}
		},c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h);
			
		if(EnahoUtil.aplicarCuestionarioCovidReducido(context,c,v)) {
			sql = "select \r\n" + 
					"SUM(CASE WHEN (Pregunta in ('P538A_1','P538A_2') and ocurrencia='0') THEN cast(descripcion as int) ELSE 0 END ) as p538A\r\n" + 
					",SUM(CASE WHEN (Pregunta in ('P557') and ocurrencia='0') THEN cast(descripcion as int) ELSE 0 END ) as p557\r\n" + 
					",SUM(CASE WHEN (Pregunta in ('P558') and ocurrencia='0') THEN cast(descripcion as int) ELSE 0 END ) as p558\r\n" + 
					"from CAMPOENA01A_OTROS_PERSONA C\r\n" + 
					"inner join CampoEna01_Cap_200 C200 \r\n" + 
					"on C.Conglome=C200.Conglome and C.Vivienda=C200.Vivienda and C.Hogar=C200.Hogar and C.CODPERSO=C200.p201\r\n" + 
					"where  p204='1' and cast(descripcion as int) < 999999\r\n" + 
					" and C.Conglome = ? and C.vivienda = ? and C.HOGAR = ?";
			SQLiteUtil.executeQuery(dbh, sql,new Command1<Cursor>() {
				
				@Override
				public void execute(Cursor obj) throws Exception {
					lista.add( Math.round(obj.getFloat(0)) );//10: p538A
					lista.add( Math.round(obj.getFloat(1)) );//11: p557
					lista.add( Math.round(obj.getFloat(2)) );//12: p558
				}
			},c,v,h);
		}
			
		return lista;
	}
	
	public Integer ingresos04(String c, String v, String h) throws SQLException{
		String sql = " SELECT ( \n" +
				" (SELECT IFNULL(SUM(cast(E14GGT as int)),0) + IFNULL(SUM(cast(E15GG as int)),0) - IFNULL(SUM(cast(E16GGT as int)),0) \n" +
				" + IFNULL(SUM(cast(E17GGT as int)),0) + IFNULL(SUM(cast(E18GG as int)),0) - IFNULL(SUM(cast(E19GGT as int)),0)  \n" +
				" + IFNULL(SUM(cast(E20GGT as int)),0) + IFNULL(SUM(cast(E21GG as int)),0) - IFNULL(SUM(cast(E22GGT as int)),0) \n" +
				" FROM CampoEna04_Cap_1 A INNER JOIN CampoEna01_Cap_200 B ON A.CONGLOME = B.Conglome AND A.VIVIENDA = b.Vivienda AND A.HOGAR = B.Hogar AND A.CODPERSO = B.p201 " +
				" WHERE A.Conglome = ? and A.vivienda = ? and A.HOGAR = ? AND B.p204 = '1' ) - \n" +
				" ( SELECT IFNULL(SUM(cast(E23GG as int)),0) FROM CampoEna04_Cap_3 \n" +
				" A INNER JOIN CampoEna01_Cap_200 B ON A.CONGLOME = B.Conglome AND A.VIVIENDA = b.Vivienda AND A.HOGAR = B.Hogar AND A.CODPERSO = B.p201  \n" +
				" WHERE A.Conglome = ? and A.vivienda = ? and A.HOGAR= ? AND E23N1 <> '00' AND B.p204 = '1' ) - \n" +
				" ( SELECT IFNULL(SUM(cast(E24G as int)),0) FROM CampoEna04_Cap_4 \n" + 
				" A INNER JOIN CampoEna01_Cap_200 B ON A.CONGLOME = B.Conglome AND A.VIVIENDA = b.Vivienda AND A.HOGAR = B.Hogar AND A.CODPERSO = B.p201  \n" +
				" WHERE A.Conglome = ? and A.vivienda = ? and A.HOGAR= ? AND B.p204 = '1' )  \n" +
				" ) as ING_E04  \n";
		
			Float resultado = (Float) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return cr.getFloat(0);
			}
		},c,v,h,c,v,h,c,v,h);		
			return Math.round(resultado);
	}
	
	public Integer ingresos02(String c, String v, String h) throws SQLException{
		String sql = " SELECT ( ( SELECT (IFNULL(SUM(cast(P21002B as int)),0) + IFNULL(SUM(cast(P21002D as int)),0) + IFNULL(SUM(cast(P21002F as int)),0) + IFNULL(SUM(cast(P21002H as int)),0) +  \n" +
				" IFNULL(SUM(cast(P21002J as int)),0) + IFNULL(SUM(cast(P21002L as int)),0))   FROM CampoEna02_Cap_2100 \n" +
				" A INNER JOIN CampoEna01_Cap_200 B ON A.CONGLOME = B.Conglome AND A.VIVIENDA = b.Vivienda AND A.HOGAR = B.Hogar AND A.CODPERSO = B.p201  \n"+
				" WHERE A.Conglome = ? and A.vivienda =? and A.HOGAR=? AND B.p204 = '1') + \n" +
				" ( SELECT (IFNULL(SUM(cast(P22002B as int)),0) + IFNULL(SUM(cast(P22002D as int)),0) + IFNULL(SUM(cast(P22002F as int)),0)) FROM CampoEna02_Cap_2200 \n" +
				" A INNER JOIN CampoEna01_Cap_200 B ON A.CONGLOME = B.Conglome AND A.VIVIENDA = b.Vivienda AND A.HOGAR = B.Hogar AND A.CODPERSO = B.p201  \n"+
				" WHERE A.Conglome = ? and A.vivienda =? and A.HOGAR=? AND B.p204 = '1') + \n" +
				" ( SELECT (IFNULL(SUM(cast(P23002A as int)),0) + IFNULL(SUM(cast(P23002B as int)),0)) FROM CampoEna02_Cap_2300 \n" +
				" A INNER JOIN CampoEna01_Cap_200 B ON A.CONGLOME = B.Conglome AND A.VIVIENDA = b.Vivienda AND A.HOGAR = B.Hogar AND A.CODPERSO = B.p201  \n"+
				" WHERE A.Conglome = ? and A.vivienda =? and A.HOGAR=? AND B.p204 = '1') - \n" +
				" ( SELECT (IFNULL(SUM(cast(P2400A as int)),0) + IFNULL(SUM(cast(P2400B as int)),0) + IFNULL(SUM(cast(P2400C as int)),0) + IFNULL(SUM(cast(P2400D as int)),0) +  \n" +
				" IFNULL(SUM(cast(P2400E as int)),0) + IFNULL(SUM(cast(P2400F as int)),0)+ IFNULL(SUM(cast(P2400G as int)),0) + IFNULL(SUM(cast(P2400H as int)),0) +  \n" +
				" IFNULL(SUM(cast(P2400I as int)),0) + IFNULL(SUM(cast(P2400J as int)),0) + IFNULL(SUM(cast(P2400K as int)),0) + IFNULL(SUM(cast(P2400L as int)),0) + IFNULL(SUM(cast(P2400N as int)),0)) FROM CampoEna02_Cap_2400 \n" +
				" A INNER JOIN CampoEna01_Cap_200 B ON A.CONGLOME = B.Conglome AND A.VIVIENDA = b.Vivienda AND A.HOGAR = B.Hogar AND A.CODPERSO = B.p201  \n"+
				" WHERE A.Conglome = ? and A.vivienda =? and A.HOGAR=? AND B.p204 = '1') + \n" +
				" ( SELECT (IFNULL(SUM(cast(P25002O3 as int)),0)) FROM CampoEna02_Cap_2500 \n" +
				" A INNER JOIN CampoEna01_Cap_200 B ON A.CONGLOME = B.Conglome AND A.VIVIENDA = b.Vivienda AND A.HOGAR = B.Hogar AND A.CODPERSO = B.p201  \n"+
				" WHERE A.Conglome = ? and A.vivienda =? and A.HOGAR=? AND B.p204 = '1') + \n" +
				" ( SELECT (IFNULL(SUM(cast(P26002B as int)),0) + IFNULL(SUM(cast(P26002D as int)),0) + IFNULL(SUM(cast(P26002F as int)),0)) FROM CampoEna02_Cap_2600 \n" +
				" A INNER JOIN CampoEna01_Cap_200 B ON A.CONGLOME = B.Conglome AND A.VIVIENDA = b.Vivienda AND A.HOGAR = B.Hogar AND A.CODPERSO = B.p201  \n"+
				" WHERE A.Conglome = ? and A.vivienda =? and A.HOGAR=? AND B.p204 = '1') - \n" +
				" ( SELECT (IFNULL(SUM(cast(P2700A as int)),0) + IFNULL(SUM(cast(P2700B as int)),0) + IFNULL(SUM(cast(P2700C as int)),0) + IFNULL(SUM(cast(P2700D as int)),0) +  \n" +
				" IFNULL(SUM(cast(P2700E as int)),0) + IFNULL(SUM(cast(P2700F as int)),0)) FROM CampoEna02_Cap_2700 \n" +
				" A INNER JOIN CampoEna01_Cap_200 B ON A.CONGLOME = B.Conglome AND A.VIVIENDA = b.Vivienda AND A.HOGAR = B.Hogar AND A.CODPERSO = B.p201  \n"+
				" WHERE A.Conglome = ? and A.vivienda =? and A.HOGAR=? AND B.p204 = '1' ) )/12 as ING_E02 \n";
		
			Float resultado = (Float) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return cr.getFloat(0);
			}
		},c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h);		
		return Math.round(resultado);
	}
	
	public Integer ingresos11(String c, String v, String h) throws SQLException{
		String sql = " SELECT ( (SELECT IFNULL(SUM(             \n"+
				" CASE P5561B                              \n"+
				" 	WHEN '1' THEN P5561C*25                \n"+
				" 	WHEN '2' THEN P5561C*4.33              \n"+
				" 	WHEN '3' THEN P5561C*2                 \n"+
				" 	WHEN '4' THEN P5561C                 \n"+
				" 	WHEN '5' THEN P5561C*0.5               \n"+
				" 	WHEN '6' THEN P5561C/3                 \n"+
				" 	WHEN '7' THEN P5561C/6                 \n"+
				" 	WHEN '8' THEN P5561C/12                \n"+
				" 	ELSE 0                            \n"+
				" END	),0) FROM CampoEna01A_Cap_500b     \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in ( \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
				" and P5561C < 999999)                      \n"+
				"  +                                        \n"+
				" (SELECT IFNULL(SUM(                       \n"+
				" CASE P5562B                               \n"+
				" 	WHEN '1' THEN P5562C*25                 \n"+
				" 	WHEN '2' THEN P5562C*4.33               \n"+
				" 	WHEN '3' THEN P5562C*2                  \n"+
				" 	WHEN '4' THEN P5562C                  \n"+
				" 	WHEN '5' THEN P5562C*0.5                \n"+
				" 	WHEN '6' THEN P5562C/3                  \n"+
				" 	WHEN '7' THEN P5562C/6                  \n"+
				" 	WHEN '8' THEN P5562C/12                 \n"+
				" 	ELSE 0                             \n"+
				" END	                                    \n"+
				" ),0) FROM CampoEna01A_Cap_500b            \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
				" and P5562C < 999999)                     \n"+
				" +                                        \n"+
				" (SELECT IFNULL(SUM(                      \n"+
				" CASE P5563B                              \n"+
				" 	WHEN '1' THEN P5563C*25                \n"+
				" 	WHEN '2' THEN P5563C*4.33              \n"+
				" 	WHEN '3' THEN P5563C*2                 \n"+
				" 	WHEN '4' THEN P5563C                  \n"+
				" 	WHEN '5' THEN P5563C*0.5               \n"+
				" 	WHEN '6' THEN P5563C/3                 \n"+
				" 	WHEN '7' THEN P5563C/6                 \n"+
				" 	WHEN '8' THEN P5563C/12                \n"+
				" 	ELSE 0                            \n"+
				" END	                                   \n"+
				" ),0) FROM CampoEna01A_Cap_500b           \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
				" and P5563C < 999999)                       \n"+
				" +                                          \n"+
				" (SELECT IFNULL(SUM(                        \n"+
				" CASE P5564B                                \n"+
				" 	WHEN '1' THEN P5564C*25                  \n"+
				" 	WHEN '2' THEN P5564C*4.33                \n"+
				" 	WHEN '3' THEN P5564C*2                   \n"+
				" 	WHEN '4' THEN P5564C                  \n"+
				" 	WHEN '5' THEN P5564C*0.5                 \n"+
				" 	WHEN '6' THEN P5564C/3                   \n"+
				" 	WHEN '7' THEN P5564C/6                   \n"+
				" 	WHEN '8' THEN P5564C/12                  \n"+
				" 	ELSE 0                              \n"+
				" END	                                     \n"+
				" ),0) FROM CampoEna01A_Cap_500b             \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
				" and P5564C < 999999)                        \n"+
				" +                                           \n"+
				" (SELECT IFNULL(SUM(                         \n"+
				" CASE P5565B                                 \n"+
				" 	WHEN '1' THEN P5565C*25                   \n"+
				" 	WHEN '2' THEN P5565C*4.33                 \n"+
				" 	WHEN '3' THEN P5565C*2                    \n"+
				" 	WHEN '4' THEN P5565C                  \n"+
				" 	WHEN '5' THEN P5565C*0.5                  \n"+
				" 	WHEN '6' THEN P5565C/3                    \n"+
				" 	WHEN '7' THEN P5565C/6                    \n"+
				" 	WHEN '8' THEN P5565C/12                   \n"+
				" 	ELSE 0                            \n"+
				" END	                                      \n"+
				" ),0) FROM CampoEna01A_Cap_500b              \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
				" and P5565C < 999999)                         \n"+
				" +                                            \n"+
				" (SELECT IFNULL(SUM(                          \n"+
				" CASE P5566B                                  \n"+
				" 	WHEN '1' THEN P5566C*25                    \n"+
				" 	WHEN '2' THEN P5566C*4.33                  \n"+
				" 	WHEN '3' THEN P5566C*2                     \n"+
				" 	WHEN '4' THEN P5566C                     \n"+
				" 	WHEN '5' THEN P5566C*0.5                   \n"+
				" 	WHEN '6' THEN P5566C/3                     \n"+
				" 	WHEN '7' THEN P5566C/6                     \n"+
				" 	WHEN '8' THEN P5566C/12                    \n"+
				" 	ELSE 0                                \n"+
				" END	                                       \n"+
				" ),0) FROM CampoEna01A_Cap_500b               \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
				" and P5566C < 999999)                          \n"+
				" +                                             \n"+
				" (SELECT IFNULL(SUM(                           \n"+
				" CASE P5567B                                   \n"+
				" 	WHEN '1' THEN P5567C*25                     \n"+
				" 	WHEN '2' THEN P5567C*4.33                   \n"+
				" 	WHEN '3' THEN P5567C*2                      \n"+
				" 	WHEN '4' THEN P5567C                      \n"+
				" 	WHEN '5' THEN P5567C*0.5                    \n"+
				" 	WHEN '6' THEN P5567C/3                      \n"+
				" 	WHEN '7' THEN P5567C/6                      \n"+
				" 	WHEN '8' THEN P5567C/12                     \n"+
				" 	ELSE 0                                 \n"+
				" END	                                        \n"+
				" ),0) FROM CampoEna01A_Cap_500b                \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
				" and P5567C < 999999)                            \n"+
//				" +                                               \n"+
//				" (SELECT IFNULL(SUM(                             \n"+
//				" CASE P5568B                                     \n"+
//				" 	WHEN '1' THEN P5568C*25                       \n"+
//				" 	WHEN '2' THEN P5568C*4.33                     \n"+
//				" 	WHEN '3' THEN P5568C*2                        \n"+
//				" 	WHEN '4' THEN P5568C                        \n"+
//				" 	WHEN '5' THEN P5568C*0.5                      \n"+
//				" 	WHEN '6' THEN P5568C/3                        \n"+
//				" 	WHEN '7' THEN P5568C/6                        \n"+
//				" 	WHEN '8' THEN P5568C/12                       \n"+
//				" 	ELSE 0                                \n"+
//				" END	                                          \n"+
//				" ),0) FROM CampoEna01A_Cap_500b                  \n"+
//				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
//				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
//				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
//				" and P5568C < 999999)                            \n"+
" +                                               \n"+
" (SELECT IFNULL(SUM(                             \n"+
" CASE P55610B                                     \n"+
" 	WHEN '1' THEN P55610C*25                       \n"+
" 	WHEN '2' THEN P55610C*4.33                     \n"+
" 	WHEN '3' THEN P55610C*2                        \n"+
" 	WHEN '4' THEN P55610C                        \n"+
" 	WHEN '5' THEN P55610C*0.5                      \n"+
" 	WHEN '6' THEN P55610C/3                        \n"+
" 	WHEN '7' THEN P55610C/6                        \n"+
" 	WHEN '8' THEN P55610C/12                       \n"+
" 	ELSE 0                                \n"+
" END	                                          \n"+
" ),0) FROM CampoEna01A_Cap_500b                  \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
" SELECT p201 FROM CampoEna01_Cap_200  \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
" and P55610C < 999999)                            \n"+
" +                                               \n"+
" (SELECT IFNULL(SUM(                             \n"+
" CASE P55611B                                     \n"+
" 	WHEN '1' THEN P55611C*25                       \n"+
" 	WHEN '2' THEN P55611C*4.33                     \n"+
" 	WHEN '3' THEN P55611C*2                        \n"+
" 	WHEN '4' THEN P55611C                        \n"+
" 	WHEN '5' THEN P55611C*0.5                      \n"+
" 	WHEN '6' THEN P55611C/3                        \n"+
" 	WHEN '7' THEN P55611C/6                        \n"+
" 	WHEN '8' THEN P55611C/12                       \n"+
" 	ELSE 0                                \n"+
" END	                                          \n"+
" ),0) FROM CampoEna01A_Cap_500b                  \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
" SELECT p201 FROM CampoEna01_Cap_200  \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
" and P55611C < 999999)                            \n"+
" +                                               \n"+
" (SELECT IFNULL(SUM(                             \n"+
" CASE P55612B                                     \n"+
" 	WHEN '1' THEN P55612C*25                       \n"+
" 	WHEN '2' THEN P55612C*4.33                     \n"+
" 	WHEN '3' THEN P55612C*2                        \n"+
" 	WHEN '4' THEN P55612C                        \n"+
" 	WHEN '5' THEN P55612C*0.5                      \n"+
" 	WHEN '6' THEN P55612C/3                        \n"+
" 	WHEN '7' THEN P55612C/6                        \n"+
" 	WHEN '8' THEN P55612C/12                       \n"+
" 	ELSE 0                                \n"+
" END	                                          \n"+
" ),0) FROM CampoEna01A_Cap_500b                  \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
" SELECT p201 FROM CampoEna01_Cap_200  \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
" and P55612C < 999999)                            \n"+
" +                                               \n"+
" (SELECT IFNULL(SUM(                             \n"+
" CASE P55613B                                     \n"+
" 	WHEN '1' THEN P55613C*25                       \n"+
" 	WHEN '2' THEN P55613C*4.33                     \n"+
" 	WHEN '3' THEN P55613C*2                        \n"+
" 	WHEN '4' THEN P55613C                        \n"+
" 	WHEN '5' THEN P55613C*0.5                      \n"+
" 	WHEN '6' THEN P55613C/3                        \n"+
" 	WHEN '7' THEN P55613C/6                        \n"+
" 	WHEN '8' THEN P55613C/12                       \n"+
" 	ELSE 0                                \n"+
" END	                                          \n"+
" ),0) FROM CampoEna01A_Cap_500b                  \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
" SELECT p201 FROM CampoEna01_Cap_200  \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
" and P55613C < 999999)                            \n"+
" +                                               \n"+
" (SELECT IFNULL(SUM(                             \n"+
" CASE P55614B                                     \n"+
" 	WHEN '1' THEN P55614C*25                       \n"+
" 	WHEN '2' THEN P55614C*4.33                     \n"+
" 	WHEN '3' THEN P55614C*2                        \n"+
" 	WHEN '4' THEN P55614C                        \n"+
" 	WHEN '5' THEN P55614C*0.5                      \n"+
" 	WHEN '6' THEN P55614C/3                        \n"+
" 	WHEN '7' THEN P55614C/6                        \n"+
" 	WHEN '8' THEN P55614C/12                       \n"+
" 	ELSE 0                                \n"+
" END	                                          \n"+
" ),0) FROM CampoEna01A_Cap_500b                  \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
" SELECT p201 FROM CampoEna01_Cap_200  \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
" and P55614C < 999999)                            \n"+
" +                                               \n"+
" (SELECT IFNULL(SUM(                             \n"+
" CASE P55615B                                     \n"+
" 	WHEN '1' THEN P55615C*25                       \n"+
" 	WHEN '2' THEN P55615C*4.33                     \n"+
" 	WHEN '3' THEN P55615C*2                        \n"+
" 	WHEN '4' THEN P55615C                        \n"+
" 	WHEN '5' THEN P55615C*0.5                      \n"+
" 	WHEN '6' THEN P55615C/3                        \n"+
" 	WHEN '7' THEN P55615C/6                        \n"+
" 	WHEN '8' THEN P55615C/12                       \n"+
" 	ELSE 0                                \n"+
" END	                                          \n"+
" ),0) FROM CampoEna01A_Cap_500b                  \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
" SELECT p201 FROM CampoEna01_Cap_200  \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
" and P55615C < 999999)                            \n"+

				" +                                               \n"+
				" (SELECT IFNULL(SUM(                             \n"+
				" CASE P5569B                                     \n"+
				" 	WHEN '1' THEN P5569C*25                       \n"+
				" 	WHEN '2' THEN P5569C*4.33                     \n"+
				" 	WHEN '3' THEN P5569C*2                        \n"+
				" 	WHEN '4' THEN P5569C                        \n"+
				" 	WHEN '5' THEN P5569C*0.5                      \n"+
				" 	WHEN '6' THEN P5569C/3                        \n"+
				" 	WHEN '7' THEN P5569C/6                        \n"+
				" 	WHEN '8' THEN P5569C/12                       \n"+
				" 	ELSE 0                                 \n"+
				" END	                                          \n"+
				" ),0) FROM CampoEna01A_Cap_500b                  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
				" and P5569C < 999999)                             \n"+
				" +                                                \n"+
				" (SELECT IFNULL(SUM(                              \n"+
				" CASE P5561D	                                   \n"+
				" 	WHEN '1' THEN P5561E*25                        \n"+
				" 	WHEN '2' THEN P5561E*4.33                      \n"+
				" 	WHEN '3' THEN P5561E*2                         \n"+
				" 	WHEN '4' THEN P5561E                         \n"+
				" 	WHEN '5' THEN P5561E*0.5                       \n"+
				" 	WHEN '6' THEN P5561E/3                         \n"+
				" 	WHEN '7' THEN P5561E/6                         \n"+
				" 	WHEN '8' THEN P5561E/12                        \n"+
				" 	ELSE 0                                  \n"+
				" END	                                           \n"+
				" ),0) FROM CampoEna01A_Cap_500b                   \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
				" and P5561E < 999999)                              \n"+
				" +                                                 \n"+
				" (SELECT IFNULL(SUM(                               \n"+
				" CASE P5562D                                       \n"+
				" 	WHEN '1' THEN P5562E*25                         \n"+
				" 	WHEN '2' THEN P5562E*4.33                       \n"+
				" 	WHEN '3' THEN P5562E*2                          \n"+
				" 	WHEN '4' THEN P5562E                          \n"+
				" 	WHEN '5' THEN P5562E*0.5                        \n"+
				" 	WHEN '6' THEN P5562E/3                          \n"+
				" 	WHEN '7' THEN P5562E/6                          \n"+
				" 	WHEN '8' THEN P5562E/12                         \n"+
				" 	ELSE 0                                    \n"+
				" END	                                            \n"+
				" ),0) FROM CampoEna01A_Cap_500b                    \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
				" and P5562E < 999999)                               \n"+
				" +                                                  \n"+
				" (SELECT IFNULL(SUM(                                \n"+
				" CASE P5563D                                        \n"+
				" 	WHEN '1' THEN P5563E*25                          \n"+
				" 	WHEN '2' THEN P5563E*4.33                        \n"+
				" 	WHEN '3' THEN P5563E*2                           \n"+
				" 	WHEN '4' THEN P5563E                           \n"+
				" 	WHEN '5' THEN P5563E*0.5                         \n"+
				" 	WHEN '6' THEN P5563E/3                           \n"+
				" 	WHEN '7' THEN P5563E/6                           \n"+
				" 	WHEN '8' THEN P5563E/12                          \n"+
				" 	ELSE 0                                      \n"+
				" END	                                             \n"+
				" ),0) FROM CampoEna01A_Cap_500b                     \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')  \n"+
				" and P5563E < 999999)                                 \n"+
				" +                                                    \n"+
				" (SELECT IFNULL(SUM(                                  \n"+
				" CASE P5564D                                          \n"+
				" 	WHEN '1' THEN P5564E*25                            \n"+
				" 	WHEN '2' THEN P5564E*4.33                          \n"+
				" 	WHEN '3' THEN P5564E*2                             \n"+
				" 	WHEN '4' THEN P5564E                             \n"+
				" 	WHEN '5' THEN P5564E*0.5                           \n"+
				" 	WHEN '6' THEN P5564E/3                             \n"+
				" 	WHEN '7' THEN P5564E/6                             \n"+
				" 	WHEN '8' THEN P5564E/12                            \n"+
				" 	ELSE 0                                        \n"+
				" END	                                               \n"+
				" ),0) FROM CampoEna01A_Cap_500b                       \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (         \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                   \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')             \n"+
				" and P5564E < 999999)                                                                  \n"+
				" +                                                                                     \n"+
				" (SELECT IFNULL(SUM(                                                                   \n"+
				" CASE P5565D                                                                           \n"+
				" 	WHEN '1' THEN P5565E*25                                                             \n"+
				" 	WHEN '2' THEN P5565E*4.33                                                           \n"+
				" 	WHEN '3' THEN P5565E*2                                                              \n"+
				" 	WHEN '4' THEN P5565E                                                              \n"+
				" 	WHEN '5' THEN P5565E*0.5                                                            \n"+
				" 	WHEN '6' THEN P5565E/3                                                              \n"+
				" 	WHEN '7' THEN P5565E/6                                                              \n"+
				" 	WHEN '8' THEN P5565E/12                                                             \n"+
				" 	ELSE 0                                                                   \n"+
				" END	                                                                                \n"+
				" ),0) FROM CampoEna01A_Cap_500b                                                        \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (         \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                   \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')             \n"+
				" and P5565E < 999999)                                                                  \n"+
				" +                                                                                     \n"+
				" (SELECT IFNULL(SUM(                                                                   \n"+
				" CASE P5566D                                                                           \n"+
				" 	WHEN '1' THEN P5566E*25                                                             \n"+
				" 	WHEN '2' THEN P5566E*4.33                                                           \n"+
				" 	WHEN '3' THEN P5566E*2                                                              \n"+
				" 	WHEN '4' THEN P5566E                                                              \n"+
				" 	WHEN '5' THEN P5566E*0.5                                                            \n"+
				" 	WHEN '6' THEN P5566E/3                                                              \n"+
				" 	WHEN '7' THEN P5566E/6                                                              \n"+
				" 	WHEN '8' THEN P5566E/12                                                             \n"+
				" 	ELSE 0                                                                    \n"+
				" END	                                                                                \n"+
				" ),0) FROM CampoEna01A_Cap_500b                                                        \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (         \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                   \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')             \n"+
				" and P5566E < 999999)                                                                  \n"+
				" +                                                                                     \n"+
				" (SELECT IFNULL(SUM(                                                                   \n"+
				" CASE P5567D                                                                           \n"+
				" 	WHEN '1' THEN P5567E*25                                                             \n"+
				" 	WHEN '2' THEN P5567E*4.33                                                           \n"+
				" 	WHEN '3' THEN P5567E*2                                                              \n"+
				" 	WHEN '4' THEN P5567E                                                              \n"+
				" 	WHEN '5' THEN P5567E*0.5                                                            \n"+
				" 	WHEN '6' THEN P5567E/3                                                              \n"+
				" 	WHEN '7' THEN P5567E/6                                                              \n"+
				" 	WHEN '8' THEN P5567E/12                                                             \n"+
				" 	ELSE 0                                                                  \n"+
				" END	                                                                                \n"+
				" ),0) FROM CampoEna01A_Cap_500b                                                        \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (         \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                   \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')             \n"+
				" and P5567E < 999999)                                                                  \n"+
//				" +                                                                                     \n"+
//				" (SELECT IFNULL(SUM(                                                                   \n"+
//				" CASE P5568D                                                                           \n"+
//				" 	WHEN '1' THEN P5568E*25                                                             \n"+
//				" 	WHEN '2' THEN P5568E*4.33                                                           \n"+
//				" 	WHEN '3' THEN P5568E*2                                                              \n"+
//				" 	WHEN '4' THEN P5568E                                                              \n"+
//				" 	WHEN '5' THEN P5568E*0.5                                                            \n"+
//				" 	WHEN '6' THEN P5568E/3                                                              \n"+
//				" 	WHEN '7' THEN P5568E/6                                                              \n"+
//				" 	WHEN '8' THEN P5568E/12                                                             \n"+
//				" 	ELSE 0                                                                         \n"+
//				" END	                                                                                \n"+
//				" ),0) FROM CampoEna01A_Cap_500b                                                        \n"+
//				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (         \n"+
//				" SELECT p201 FROM CampoEna01_Cap_200                                                   \n"+
//				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')             \n"+
//				" and P5568E < 999999)                                                                  \n"+
" +                                                                                     \n"+
" (SELECT IFNULL(SUM(                                                                   \n"+
" CASE P55610D                                                                           \n"+
" 	WHEN '1' THEN P55610E*25                                                             \n"+
" 	WHEN '2' THEN P55610E*4.33                                                           \n"+
" 	WHEN '3' THEN P55610E*2                                                              \n"+
" 	WHEN '4' THEN P55610E                                                              \n"+
" 	WHEN '5' THEN P55610E*0.5                                                            \n"+
" 	WHEN '6' THEN P55610E/3                                                              \n"+
" 	WHEN '7' THEN P55610E/6                                                              \n"+
" 	WHEN '8' THEN P55610E/12                                                             \n"+
" 	ELSE 0                                                                  \n"+
" END	                                                                                \n"+
" ),0) FROM CampoEna01A_Cap_500b                                                        \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (         \n"+
" SELECT p201 FROM CampoEna01_Cap_200                                                   \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')             \n"+
" and P55610E < 999999)                                                                  \n"+
" +                                                                                     \n"+
" (SELECT IFNULL(SUM(                                                                   \n"+
" CASE P55611D                                                                           \n"+
" 	WHEN '1' THEN P55611E*25                                                             \n"+
" 	WHEN '2' THEN P55611E*4.33                                                           \n"+
" 	WHEN '3' THEN P55611E*2                                                              \n"+
" 	WHEN '4' THEN P55611E                                                              \n"+
" 	WHEN '5' THEN P55611E*0.5                                                            \n"+
" 	WHEN '6' THEN P55611E/3                                                              \n"+
" 	WHEN '7' THEN P55611E/6                                                              \n"+
" 	WHEN '8' THEN P55611E/12                                                             \n"+
" 	ELSE 0                                                                  \n"+
" END	                                                                                \n"+
" ),0) FROM CampoEna01A_Cap_500b                                                        \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (         \n"+
" SELECT p201 FROM CampoEna01_Cap_200                                                   \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')             \n"+
" and P55611E < 999999)                                                                  \n"+
" +                                                                                     \n"+
" (SELECT IFNULL(SUM(                                                                   \n"+
" CASE P55612D                                                                           \n"+
" 	WHEN '1' THEN P55612E*25                                                             \n"+
" 	WHEN '2' THEN P55612E*4.33                                                           \n"+
" 	WHEN '3' THEN P55612E*2                                                              \n"+
" 	WHEN '4' THEN P55612E                                                              \n"+
" 	WHEN '5' THEN P55612E*0.5                                                            \n"+
" 	WHEN '6' THEN P55612E/3                                                              \n"+
" 	WHEN '7' THEN P55612E/6                                                              \n"+
" 	WHEN '8' THEN P55612E/12                                                             \n"+
" 	ELSE 0                                                                  \n"+
" END	                                                                                \n"+
" ),0) FROM CampoEna01A_Cap_500b                                                        \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (         \n"+
" SELECT p201 FROM CampoEna01_Cap_200                                                   \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')             \n"+
" and P55612E < 999999)                                                                  \n"+
" +                                                                                     \n"+
" (SELECT IFNULL(SUM(                                                                   \n"+
" CASE P55613D                                                                           \n"+
" 	WHEN '1' THEN P55613E*25                                                             \n"+
" 	WHEN '2' THEN P55613E*4.33                                                           \n"+
" 	WHEN '3' THEN P55613E*2                                                              \n"+
" 	WHEN '4' THEN P55613E                                                              \n"+
" 	WHEN '5' THEN P55613E*0.5                                                            \n"+
" 	WHEN '6' THEN P55613E/3                                                              \n"+
" 	WHEN '7' THEN P55613E/6                                                              \n"+
" 	WHEN '8' THEN P55613E/12                                                             \n"+
" 	ELSE 0                                                                  \n"+
" END	                                                                                \n"+
" ),0) FROM CampoEna01A_Cap_500b                                                        \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (         \n"+
" SELECT p201 FROM CampoEna01_Cap_200                                                   \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')             \n"+
" and P55613E < 999999)                                                                  \n"+
" +                                                                                     \n"+
" (SELECT IFNULL(SUM(                                                                   \n"+
" CASE P55614D                                                                           \n"+
" 	WHEN '1' THEN P55614E*25                                                             \n"+
" 	WHEN '2' THEN P55614E*4.33                                                           \n"+
" 	WHEN '3' THEN P55614E*2                                                              \n"+
" 	WHEN '4' THEN P55614E                                                              \n"+
" 	WHEN '5' THEN P55614E*0.5                                                            \n"+
" 	WHEN '6' THEN P55614E/3                                                              \n"+
" 	WHEN '7' THEN P55614E/6                                                              \n"+
" 	WHEN '8' THEN P55614E/12                                                             \n"+
" 	ELSE 0                                                                  \n"+
" END	                                                                                \n"+
" ),0) FROM CampoEna01A_Cap_500b                                                        \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (         \n"+
" SELECT p201 FROM CampoEna01_Cap_200                                                   \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')             \n"+
" and P55614E < 999999)                                                                  \n"+
" +                                                                                     \n"+
" (SELECT IFNULL(SUM(                                                                   \n"+
" CASE P55615D                                                                           \n"+
" 	WHEN '1' THEN P55615E*25                                                             \n"+
" 	WHEN '2' THEN P55615E*4.33                                                           \n"+
" 	WHEN '3' THEN P55615E*2                                                              \n"+
" 	WHEN '4' THEN P55615E                                                              \n"+
" 	WHEN '5' THEN P55615E*0.5                                                            \n"+
" 	WHEN '6' THEN P55615E/3                                                              \n"+
" 	WHEN '7' THEN P55615E/6                                                              \n"+
" 	WHEN '8' THEN P55615E/12                                                             \n"+
" 	ELSE 0                                                                  \n"+
" END	                                                                                \n"+
" ),0) FROM CampoEna01A_Cap_500b                                                        \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (         \n"+
" SELECT p201 FROM CampoEna01_Cap_200                                                   \n"+
" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')             \n"+
" and P55615E < 999999)                                                                  \n"+
				" +                                                                                     \n"+
				" (SELECT IFNULL(SUM(                                                                   \n"+
				" CASE P5569D                                                                           \n"+
				" 	WHEN '1' THEN P5569E*25                                                             \n"+
				" 	WHEN '2' THEN P5569E*4.33                                                           \n"+
				" 	WHEN '3' THEN P5569E*2                                                              \n"+
				" 	WHEN '4' THEN P5569E                                                              \n"+
				" 	WHEN '5' THEN P5569E*0.5                                                            \n"+
				" 	WHEN '6' THEN P5569E/3                                                              \n"+
				" 	WHEN '7' THEN P5569E/6                                                              \n"+
				" 	WHEN '8' THEN P5569E/12                                                             \n"+
				" 	ELSE 0                                                                        \n"+
				" END	                                                                                \n"+
				" ),0) FROM CampoEna01A_Cap_500b                                                        \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (         \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                   \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')             \n"+
				" and P5569E < 999999)                                                                  \n"+
				" ) as ING11                                                                            \n";		
			Float resultado = (Float) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return cr.getFloat(0);
			}
		},c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h		
			,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h
			,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h);
			
		//55616 hasta 55625
		for(int i=16;i<=P556Item8Dialog.getUltimoItem556_8(c); i++) {
			sql = "SELECT IFNULL(SUM(                             \r\n" + 
					"CASE B\r\n" + 
					" 	WHEN '1' THEN C*25                       \r\n" + 
					" 	WHEN '2' THEN C*4.33                     \r\n" + 
					" 	WHEN '3' THEN C*2                        \r\n" + 
					" 	WHEN '4' THEN C                        \r\n" + 
					" 	WHEN '5' THEN C*0.5                      \r\n" + 
					" 	WHEN '6' THEN C/3                        \r\n" + 
					" 	WHEN '7' THEN C/6                        \r\n" + 
					" 	WHEN '8' THEN C/12                       \r\n" + 
					" 	ELSE 0                           \r\n" + 
					" END\r\n" + 
					" ),0) from (\r\n" + 
					"select C1.Conglome,C1.Vivienda,C1.hogar,C1.CodPerso\r\n" + 
					",C1.Descripcion B \r\n" + 
					",C2.Descripcion C \r\n" + 
					"from CAMPOENA01A_OTROS_PERSONA C1\r\n" + 
					"left join CAMPOENA01A_OTROS_PERSONA C2 \r\n" + 
					"on C1.Conglome=C2.Conglome and C1.Vivienda=C2.Vivienda \r\n" + 
					"and C1.Hogar=C2.Hogar and C1.CodPerso=C2.CodPerso \r\n" + 
					"and C2.Pregunta='P556"+i+"C' and C2.Ocurrencia='0'\r\n" + 
					"where C1.Pregunta='P556"+i+"B' and C1.Ocurrencia='0'\r\n" + 
					") T\r\n" + 
					"WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in ( \r\n" + 
					"SELECT p201 FROM CampoEna01_Cap_200\r\n" + 
					"WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1') \r\n" + 
					"and C < 999999";
			Float resultado1 = (Float) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
				@Override
				public Object execute(Cursor cr) throws SQLException {
					return cr.getFloat(0);
				}
			},c,v,h,c,v,h);
			resultado += resultado1;
			
			sql = "SELECT IFNULL(SUM(                             \r\n" + 
					"CASE D\r\n" + 
					" 	WHEN '1' THEN E*25                       \r\n" + 
					" 	WHEN '2' THEN E*4.33                     \r\n" + 
					" 	WHEN '3' THEN E*2                        \r\n" + 
					" 	WHEN '4' THEN E                        \r\n" + 
					" 	WHEN '5' THEN E*0.5                      \r\n" + 
					" 	WHEN '6' THEN E/3                        \r\n" + 
					" 	WHEN '7' THEN E/6                        \r\n" + 
					" 	WHEN '8' THEN E/12                       \r\n" + 
					" 	ELSE 0                           \r\n" + 
					" END\r\n" + 
					" ),0) from (\r\n" + 
					"select C1.Conglome,C1.Vivienda,C1.hogar,C1.CodPerso\r\n" + 
					",C1.Descripcion D \r\n" + 
					",C2.Descripcion E \r\n" + 
					"from CAMPOENA01A_OTROS_PERSONA C1\r\n" + 
					"left join CAMPOENA01A_OTROS_PERSONA C2 \r\n" + 
					"on C1.Conglome=C2.Conglome and C1.Vivienda=C2.Vivienda \r\n" + 
					"and C1.Hogar=C2.Hogar and C1.CodPerso=C2.CodPerso \r\n" + 
					"and C2.Pregunta='P556"+i+"D' and C2.Ocurrencia='0'\r\n" + 
					"where C1.Pregunta='P556"+i+"E' and C1.Ocurrencia='0'\r\n" + 
					") T\r\n" + 
					"WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in ( \r\n" + 
					"SELECT p201 FROM CampoEna01_Cap_200\r\n" + 
					"WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1') \r\n" + 
					"and E < 999999";
			resultado1 = (Float) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
				@Override
				public Object execute(Cursor cr) throws SQLException {
					return cr.getFloat(0);
				}
			},c,v,h,c,v,h);
			resultado += resultado1;
		}
		
			
			
		return Math.round(resultado);
	}
	
	public Integer ingresos12(String c, String v, String h) throws SQLException{
		String sql =
				" SELECT ( (SELECT IFNULL(SUM(                                                       \n"+
						" CASE P5571B                                                                        \n"+
						" 	WHEN '1' THEN P5571C*25                                                          \n"+
						" 	WHEN '2' THEN P5571C*4.33                                                        \n"+
						" 	WHEN '3' THEN P5571C*2                                                           \n"+
						" 	WHEN '4' THEN P5571C                                                           \n"+
						" 	WHEN '5' THEN P5571C*0.5                                                         \n"+
						" 	WHEN '6' THEN P5571C/3                                                           \n"+
						" 	WHEN '7' THEN P5571C/6                                                           \n"+
						" 	WHEN '8' THEN P5571C/12                                                          \n"+
						" 	ELSE 0                                                                      \n"+
						" END	                                                                             \n"+
						" ),0) FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda = ? and HOGAR= ?    \n"+
						" and CODPERSO in ( SELECT p201 FROM CampoEna01_Cap_200                              \n"+
						" WHERE Conglome = ? and vivienda = ? and HOGAR= ? and p204='1')                     \n"+
						" and P5571C < 999999)                                                               \n"+
						" +                                                                                  \n"+
						" (SELECT IFNULL(SUM(                                                                \n"+
						" CASE P5572B                                                                        \n"+
						" 	WHEN '1' THEN P5572C*25                                                          \n"+
						" 	WHEN '2' THEN P5572C*4.33                                                        \n"+
						" 	WHEN '3' THEN P5572C*2                                                           \n"+
						" 	WHEN '4' THEN P5572C                                                           \n"+
						" 	WHEN '5' THEN P5572C*0.5                                                         \n"+
						" 	WHEN '6' THEN P5572C/3                                                           \n"+
						" 	WHEN '7' THEN P5572C/6                                                           \n"+
						" 	WHEN '8' THEN P5572C/12                                                          \n"+
						" 	ELSE 0                                                                      \n"+
						" END	                                                                             \n"+
						" ),0) FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda = ? and HOGAR= ?    \n"+
						" and CODPERSO in ( SELECT p201 FROM CampoEna01_Cap_200                              \n"+
						" WHERE Conglome = ? and vivienda = ? and HOGAR= ? and p204='1')                     \n"+
						" and P5572C < 999999)                                                               \n"+
						" +                                                                                  \n"+
						" (SELECT IFNULL(SUM(                                                                \n"+
						" CASE P5573B                                                                        \n"+
						" 	WHEN '1' THEN P5573C*25                                                          \n"+
						" 	WHEN '2' THEN P5573C*4.33                                                        \n"+
						" 	WHEN '3' THEN P5573C*2                                                           \n"+
						" 	WHEN '4' THEN P5573C                                                           \n"+
						" 	WHEN '5' THEN P5573C*0.5                                                         \n"+
						" 	WHEN '6' THEN P5573C/3                                                           \n"+
						" 	WHEN '7' THEN P5573C/6                                                           \n"+
						" 	WHEN '8' THEN P5573C/12                                                          \n"+
						" 	ELSE 0                                                             \n"+
						" END	                                                                             \n"+
						" ),0) FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda = ? and HOGAR= ?    \n"+
						" and CODPERSO in ( SELECT p201 FROM CampoEna01_Cap_200                              \n"+
						" WHERE Conglome = ? and vivienda = ? and HOGAR= ? and p204='1')                     \n"+
						" and P5573C < 999999)                                                               \n"+
						" +                                                                                  \n"+
						" (SELECT IFNULL(SUM(                                                                \n"+
						" CASE P5574B                                                                        \n"+
						" 	WHEN '1' THEN P5574C*25                                                          \n"+
						" 	WHEN '2' THEN P5574C*4.33                                                        \n"+
						" 	WHEN '3' THEN P5574C*2                                                           \n"+
						" 	WHEN '4' THEN P5574C                                                           \n"+
						" 	WHEN '5' THEN P5574C*0.5                                                         \n"+
						" 	WHEN '6' THEN P5574C/3                                                           \n"+
						" 	WHEN '7' THEN P5574C/6                                                           \n"+
						" 	WHEN '8' THEN P5574C/12                                                          \n"+
						" 	ELSE 0                                                              \n"+
						" END	                                                                             \n"+
						" ),0) FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda = ? and HOGAR= ?    \n"+
						" and CODPERSO in ( SELECT p201 FROM CampoEna01_Cap_200                              \n"+
						" WHERE Conglome = ? and vivienda = ? and HOGAR= ? and p204='1')                     \n"+
						" and P5574C < 999999)                                                               \n"+
						"  +                                                                                 \n"+
						" (SELECT IFNULL(SUM(                                                                \n"+
						" CASE P5575B                                                                        \n"+
						" 	WHEN '1' THEN P5575C*25                                                          \n"+
						" 	WHEN '2' THEN P5575C*4.33                                                        \n"+
						" 	WHEN '3' THEN P5575C*2                                                           \n"+
						" 	WHEN '4' THEN P5575C                                                           \n"+
						" 	WHEN '5' THEN P5575C*0.5                                                         \n"+
						" 	WHEN '6' THEN P5575C/3                                                           \n"+
						" 	WHEN '7' THEN P5575C/6                                                           \n"+
						" 	WHEN '8' THEN P5575C/12                                                          \n"+
						" 	ELSE 0                                                             \n"+
						" END	                                                                             \n"+
						" ),0) FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda = ? and HOGAR= ?    \n"+
						" and CODPERSO in ( SELECT p201 FROM CampoEna01_Cap_200                              \n"+
						" WHERE Conglome = ? and vivienda = ? and HOGAR= ? and p204='1')                     \n"+
						" and P5575C < 999999)                                                               \n"+
						" +                                                                                  \n"+
						" (SELECT IFNULL(SUM(                                                                \n"+
						" CASE P5576B                                                                        \n"+
						" 	WHEN '1' THEN P5576C*25                                                          \n"+
						" 	WHEN '2' THEN P5576C*4.33                                                        \n"+
						" 	WHEN '3' THEN P5576C*2                                                           \n"+
						" 	WHEN '4' THEN P5576C                                                          \n"+
						" 	WHEN '5' THEN P5576C*0.5                                                         \n"+
						" 	WHEN '6' THEN P5576C/3                                                           \n"+
						" 	WHEN '7' THEN P5576C/6                                                           \n"+
						" 	WHEN '8' THEN P5576C/12                                                          \n"+
						" 	ELSE 0                                                                    \n"+
						" END	                                                                             \n"+
						" ),0) FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda = ? and HOGAR= ?    \n"+
						" and CODPERSO in ( SELECT p201 FROM CampoEna01_Cap_200                              \n"+
						" WHERE Conglome = ? and vivienda = ? and HOGAR= ? and p204='1')                     \n"+
						" and P5576C < 999999)                                                               \n"+
						" +                                                                                  \n"+
						" (SELECT IFNULL(SUM(                                                                \n"+
						" CASE P5577B                                                                        \n"+
						" 	WHEN '1' THEN P5577C*25                                                          \n"+
						" 	WHEN '2' THEN P5577C*4.33                                                        \n"+
						" 	WHEN '3' THEN P5577C*2                                                           \n"+
						" 	WHEN '4' THEN P5577C                                                           \n"+
						" 	WHEN '5' THEN P5577C*0.5                                                         \n"+
						" 	WHEN '6' THEN P5577C/3                                                           \n"+
						" 	WHEN '7' THEN P5577C/6                                                           \n"+
						" 	WHEN '8' THEN P5577C/12                                                          \n"+
						" 	ELSE 0                                                                      \n"+
						" END	                                                                             \n"+
						" ),0) FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda = ? and HOGAR= ?    \n"+
						" and CODPERSO in ( SELECT p201 FROM CampoEna01_Cap_200                              \n"+
						" WHERE Conglome = ? and vivienda = ? and HOGAR= ? and p204='1')                     \n"+
						" and P5577C < 999999)                                                               \n"+
						" +                                                                                  \n"+
						" (SELECT IFNULL(SUM(                                                                \n"+
						" CASE P5578B                                                                        \n"+
						" 	WHEN '1' THEN P5578C*25                                                          \n"+
						" 	WHEN '2' THEN P5578C*4.33                                                        \n"+
						" 	WHEN '3' THEN P5578C*2                                                           \n"+
						" 	WHEN '4' THEN P5578C                                                           \n"+
						" 	WHEN '5' THEN P5578C*0.5                                                         \n"+
						" 	WHEN '6' THEN P5578C/3                                                           \n"+
						" 	WHEN '7' THEN P5578C/6                                                           \n"+
						" 	WHEN '8' THEN P5578C/12                                                          \n"+
						" 	ELSE 0                                                                     \n"+
						" END	                                                                             \n"+
						" ),0) FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda = ? and HOGAR= ?    \n"+
						" and CODPERSO in ( SELECT p201 FROM CampoEna01_Cap_200                              \n"+
						" WHERE Conglome = ? and vivienda = ? and HOGAR= ? and p204='1')                     \n"+
						" and P5578C < 999999)                                                               \n"+
						"   ) as ING12                                                                       \n";
			Float resultado = (Float) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return cr.getFloat(0);
			}
		},c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h
			,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h);
		return Math.round(resultado);
	}
	
	public Integer ingresos13(String c, String v, String h) throws SQLException{
		String sql = " SELECT (                                                                                      \n"+
				" (SELECT IFNULL(SUM(P5581B)/12,0)                                                              \n"+
				" FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (    \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                           \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')                                  \n"+
				" and P5581B< 999999)+                                                                          \n"+
				" (SELECT IFNULL(SUM(P5582B)/12,0)                                                              \n"+
				" FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (    \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                           \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')                                  \n"+
				" and P5582B< 999999)+                                                                          \n"+
				" (SELECT IFNULL(SUM(P5583B)/12,0)                                                              \n"+
				" FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (    \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                           \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')                                  \n"+
				" and P5583B< 999999)+                                                                          \n"+
				" (SELECT IFNULL(SUM(P5584B)/12,0)                                                              \n"+
				" FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (    \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                           \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')                                  \n"+
				" and P5584B< 999999)+                                                                          \n"+
				" (SELECT IFNULL(SUM(P5585B)/12,0)                                                              \n"+
				" FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (    \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                           \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')                                  \n"+
				" and P5585B< 999999)+                                                                          \n"+
				" (SELECT IFNULL(SUM(P5586B)/12,0)                                                              \n"+
				" FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (    \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                           \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')                                  \n"+
				" and P5586B< 999999)+                                                                          \n"+
				" (SELECT IFNULL(SUM(P5587B)/12,0)                                                              \n"+
				" FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (    \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                           \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')                                  \n"+
				" and P5587B< 999999)+                                                                          \n"+
				" (SELECT IFNULL(SUM(P5588B)/12,0)                                                              \n"+
				" FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (    \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                           \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')                                  \n"+
				" and P5588B< 999999)+                                                                          \n"+
				" (SELECT IFNULL(SUM(P5589B)/12,0)                                                              \n"+
				" FROM CampoEna01A_Cap_500b WHERE Conglome = ? and vivienda =? and HOGAR=? and CODPERSO in (    \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                           \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR=? and p204='1')                                  \n"+
				" and P5589B< 999999)                                                                           \n"+
				" ) as ING13  \n";		
			Float resultado = (Float) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return cr.getFloat(0);
			}
		},c,v,h,c,v,h//1
		 ,c,v,h,c,v,h//2
		 ,c,v,h,c,v,h//3
		 ,c,v,h,c,v,h//4
		 ,c,v,h,c,v,h//5
		 ,c,v,h,c,v,h//6
		 ,c,v,h,c,v,h//7
		 ,c,v,h,c,v,h//8
		 ,c,v,h,c,v,h//9
		 );		
		return Math.round(resultado);
	}
	
	public List<Integer> gastos01_25(String c, String v, String h) throws SQLException{		
		final List<Integer> lista = new ArrayList<Integer>();		
		String sql = " SELECT (SELECT IFNULL(SUM(p105B),0) FROM CampoEna01_Cap_100  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and p105B <> 99999 ) as GAS01,  \n"+
				" ( SELECT IFNULL(SUM(P117_2),0) FROM CampoEna01_Cap_100A  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and p117 = 1) as GAS03,  \n"+
				" ( SELECT IFNULL(SUM(P117_2),0) FROM CampoEna01_Cap_100A  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and (p117 in (2,3,4,5,6,7,8,9,10,15))) as GAS04,  \n"+
				
				" ( SELECT IFNULL(SUM(P117_2),0) FROM CampoEna01_Cap_100A  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and (p117 in (11,12,13,14))) as GAS05,  \n"+
				" (SELECT IFNULL(SUM(P311B)/12,0) FROM CampoEna01A_Cap_300A  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and p204='1') and P311B <999999 and P311N1<>'00' ) as GAS06,  \n"+
				
				" ((SELECT IFNULL(SUM(P3121B),0) FROM CampoEna01A_Cap_300 \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR = ? and CODPERSO in ( \n"+
				" SELECT p201 FROM CampoEna01_Cap_200 \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR = ? and p204='1') and P3121B <999999) + \n"+
				" (SELECT IFNULL(SUM(P315A),0) FROM CampoEna01A_Cap_300 \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR = ? and CODPERSO in ( \n"+
				" SELECT p201 FROM CampoEna01_Cap_200 \n"+
				" WHERE Conglome = ? and vivienda = ? and HOGAR = ? and p204='1') and P315A <999999)) as GAS07, \n"+
				
				" (SELECT IFNULL(SUM(P416),0) FROM CampoEna01A_Cap_400a  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and p204='1')  \n"+
				" and P414N in ('01','02','03','04','05') and P414N1 not in ('00') and P416 <999999 ) as GAS09,  \n"+
				" ( SELECT IFNULL(SUM(P416)/3,0) FROM CampoEna01A_Cap_400a  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and p204='1')  \n"+
				" and P414N in ('06','07','08','09','10','11','12') and P414N1 not in ('00') and P416 <999999 )  as GAS10,  \n"+
				" ( SELECT IFNULL(SUM(P416)/12,0) FROM CampoEna01A_Cap_400a  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and CODPERSO in (  \n"+
				" SELECT p201 FROM CampoEna01_Cap_200  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and p204='1')  \n"+
				" and P414N in ('13A','13B','14','15') and P414N1 not in ('00') and P416 <999999) as GAS11,  \n"+
				" (SELECT IFNULL(SUM(  \n"+
				" CASE P559A  \n"+
				" 	WHEN 99 THEN P559D*4.33 \n"+
				" 	ELSE P559A*P559D*4.33  \n"+
				" END),0)  \n"+
				" FROM CampoEna01A_Cap_500c WHERE Conglome = ? and vivienda =? and HOGAR= ? and CODPERSO in (        \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                                \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and p204='1') and P559D < 9999999) as GAS12,       \n"+
				" (SELECT IFNULL(SUM(                                                                                \n"+
				" CASE P560A1                                                                                        \n"+
				" 	WHEN '1' THEN ( CASE P560A WHEN '99' THEN P560D*30 ELSE P560D*P560A*30 END)                      \n"+
				" 	WHEN '2' THEN ( CASE P560A WHEN '99' THEN P560D*15 ELSE P560D*P560A*15 END)                      \n"+
				" 	WHEN '3' THEN ( CASE P560A WHEN '99' THEN P560D*4.33 ELSE P560D*P560A*4.33 END)                  \n"+
				" 	WHEN '4' THEN ( CASE P560A WHEN '99' THEN P560D*2 ELSE P560D*P560A*2 END) 	                     \n"+
				" 	WHEN '5' THEN ( CASE P560A WHEN '99' THEN P560D*2 ELSE P560D*P560A END) 	                     \n"+
				" 	WHEN '6' THEN ( CASE P560A WHEN '99' THEN P560D*0.5 ELSE P560D*P560A*0.5 END)                    \n"+
				" 	WHEN '7' THEN ( CASE P560A WHEN '99' THEN P560D*0.333 ELSE P560D*P560A*0.333 END)                \n"+
				" 	WHEN '8' THEN ( CASE P560A WHEN '99' THEN P560D*0.166667 ELSE P560D*P560A*0.166667 END)          \n"+
				" 	WHEN '9' THEN ( CASE P560A WHEN '99' THEN P560D*8.66 ELSE P560D*P560A*8.66 END)                  \n"+
				" 	WHEN '10' THEN ( CASE P560A WHEN '99' THEN P560D*12.99 ELSE P560D*P560A*12.99 END)               \n"+
				" 	WHEN '11' THEN ( CASE P560A WHEN '99' THEN P560D*17.32 ELSE P560D*P560A*17.32 END)               \n"+
				" 	WHEN '12' THEN ( CASE P560A WHEN '99' THEN P560D*0.0833 ELSE P560D*P560A*0.0833 END)             \n"+
				" 	ELSE 0                                     \n"+
				" END),0)                                                                                            \n"+
				" FROM CampoEna01A_Cap_500e WHERE Conglome = ? and vivienda =? and HOGAR= ? and CODPERSO in (        \n"+
				" SELECT p201 FROM CampoEna01_Cap_200                                                                \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and p204='1') and P560D < 9999999) as GAS13,       \n"+
				" ( SELECT IFNULL(SUM(                     \n"+
				" CASE P601B1                              \n"+
				" 	WHEN '1' THEN P601C*30                 \n"+
				" 	WHEN '2' THEN P601C*15                 \n"+
				" 	WHEN '3' THEN P601C*4.33               \n"+
				" 	WHEN '4' THEN P601C*2                  \n"+
				" 	WHEN '5' THEN P601C                  \n"+
				" 	WHEN '6' THEN P601C*0.5                \n"+
				" 	WHEN '7' THEN P601C*0.333              \n"+
				" 	WHEN '8' THEN P601C*0.166667           \n"+
				" 	WHEN '9' THEN P601C*8.66               \n"+
				" 	WHEN '10' THEN P601C*12.99             \n"+
				" 	WHEN '11' THEN P601C*17.32             \n"+
				" 	WHEN '12' THEN P601C*0.0833            \n"+
				" 	ELSE 0                            \n"+
				" END),0)                                  \n"+
				" FROM CampoEna01_Cap_601                  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and P601C < 9999999) as GAS14,  \n"+
				" ( SELECT IFNULL(SUM(  \n"+
				" CASE P602A  \n"+
				" 	WHEN '0' THEN P602E1*4.33  \n"+
				" 	ELSE CAST (P602A as int)*P602E1*4.33  \n"+
				" END),0)  \n"+
				" FROM CampoEna01_Cap_602 WHERE Conglome = ? and vivienda =? and HOGAR= ? and P602E1 < 9999999) as GAS15,          \n"+
				" ( SELECT IFNULL(SUM(P603B),0)                                                                                    \n"+
				" FROM CampoEna01_Cap_603 WHERE Conglome = ? and vivienda =? and HOGAR= ? and P603B < 9999999 and P603n1 <> '00' ) as GAS16,           \n"+
				" ( SELECT IFNULL(SUM(P604B),0)                                                                                    \n"+
				" FROM CampoEna01_Cap_604 WHERE Conglome = ? and vivienda =? and HOGAR= ? and P604B < 9999999 and P604n1 <> '00') as GAS17,           \n"+
				" ( SELECT IFNULL(SUM(P605B),0)                                                                                    \n"+
				" FROM CampoEna01_Cap_605 WHERE Conglome = ? and vivienda =? and HOGAR= ? and P605B < 9999999 and P605n1 <> '00') as GAS18,           \n"+
				" ( SELECT IFNULL(SUM(P606B),0)                                                                                    \n"+
				" FROM CampoEna01_Cap_606 WHERE Conglome = ? and vivienda =? and HOGAR= ? and P606B < 9999999 and P606n1 <> '00') as GAS19,           \n"+
				" ( SELECT IFNULL(SUM(P606F),0)                                                                                    \n"+
				" FROM CampoEna01_Cap_606D WHERE Conglome = ? and vivienda =? and HOGAR= ? and P606F < 9999999 and P606dn1 <> '00') as GAS19A,         \n"+
				" ( SELECT IFNULL(SUM(P607B)/3,0)                                                                                  \n"+
				" FROM CampoEna01_Cap_607 WHERE Conglome = ? and vivienda =? and HOGAR= ? and P607B < 9999999  and P607n1 <> '00') as GAS20,           \n"+
				" ( SELECT IFNULL(SUM(P609A)/3,0)                                                                                  \n"+
				" FROM CampoEna01_Cap_609 WHERE Conglome = ? and vivienda =? and HOGAR= ? and P609A < 9999999  and P609n1 <> '00') as GAS22,           \n"+
				" ( SELECT IFNULL(SUM(P610B)/12,0)                                                                                 \n"+
				" FROM CampoEna01_Cap_610 WHERE Conglome = ? and vivienda =? and HOGAR= ? and P610B < 9999999  and P610n1 <> '00') as GAS23,           \n"+
				" ( SELECT IFNULL(SUM(P611B)/12,0) FROM CampoEna01_Cap_611                                                            \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and (P611N in ('01','02','03','04','05','06','07','08','09'))    \n"+
				" and P611B < 9999999  and P611n1 <> '00' ) as GAS24,  \n"+
				" ( SELECT IFNULL(SUM(P611B),0) FROM CampoEna01_Cap_611  \n"+
				" WHERE Conglome = ? and vivienda =? and HOGAR= ? and (P611N in ('10','11'))  \n"+
				" and P611B < 9999999  and P611n1 <> '00' ) as GAS25  \n";
			SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {
			@Override
			public void execute(Cursor obj) throws Exception {
				lista.add(Math.round( obj.getFloat(0)));
				lista.add(Math.round( obj.getFloat(1)));
				lista.add(Math.round( obj.getFloat(2)));
				lista.add(Math.round( obj.getFloat(3)));
				lista.add(Math.round( obj.getFloat(4)));
				lista.add(Math.round( obj.getFloat(5)));
				lista.add(Math.round( obj.getFloat(6)));
				lista.add(Math.round( obj.getFloat(7)));
				lista.add(Math.round( obj.getFloat(8)));
				lista.add(Math.round( obj.getFloat(9)));
				lista.add(Math.round( obj.getFloat(10)));
				lista.add(Math.round( obj.getFloat(11)));
				lista.add(Math.round( obj.getFloat(12)));
				lista.add(Math.round( obj.getFloat(13)));
				lista.add(Math.round( obj.getFloat(14)));
				lista.add(Math.round( obj.getFloat(15)));
				lista.add(Math.round( obj.getFloat(16)));
				lista.add(Math.round( obj.getFloat(17)));
				lista.add(Math.round( obj.getFloat(18)));
				lista.add(Math.round( obj.getFloat(19)));
				lista.add(Math.round( obj.getFloat(20)));
				lista.add(Math.round( obj.getFloat(21)));
				lista.add(Math.round( obj.getFloat(22)));
				lista.add(Math.round( obj.getFloat(22)));
			}
		},c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,
		   c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,
			c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,c,v,h,  c,v,h,c,v,h);
		return lista;
	}	
	
	public List<Cap200Entity> getMiembrosHogar(String conglomerado, String vivienda, String hogar) throws java.sql.SQLException {
		WhereSql w = new WhereSqlDinamico();		
		w.and("CONGLOME=",conglomerado)
		.and("VIVIENDA=",vivienda)
		.and("HOGAR=",hogar)
		.and("P204=",1);
		String sql = w.getSql(true); 
		return getBeans(T_CAP_200, sql, Cap200Entity.class);
	}
	
	public List<ConglomeradoEntity> getDepConglomerado(String conglomerado) throws java.sql.SQLException {
		WhereSql w = new WhereSqlDinamico();		
		w.and("CONGLOME=",conglomerado);
		String sql = w.getSql(true); 
		return getBeans(T_CONGLOMERADO, sql, ConglomeradoEntity.class);
	}
	
	public List<ConsumoPerCapitaEntity> findConsumoPercapita(String conglomerado, String vivienda, String hogar) throws SQLException{
		
		final List<ConsumoPerCapitaEntity> lista = new ArrayList<ConsumoPerCapitaEntity>();		
		String sql = " SELECT C.conglome as conglome, C.vivienda as vivienda, C.hogar as hogar, C.P601a as P601a, \n" +
				" C.P601a1 as P601a1, C.P601a2 as P601a2, C.P601a3 as P601a3, C.P601a4 as P601a4,  \n" +
				" C.P601a5 as P601a5, C.P601a6 as P601a6, C.P601a7 as P601a7, C.P601b1 as P601b1, C.P601b2 as P601b2, \n" +
				" C.P601d1 as P601d1, C.P601d2 as P601d2, P.descripcion as descripcion,  \n" +
				" u.equivalencia_gramo_mililitro as equiB, u2.equivalencia_gramo_mililitro as equiD,  \n" +
				" substr(C.P601a,1,2) as producto  FROM CampoEna01_Cap_601 C INNER JOIN  \n" +
				" (SELECT P601A as id, Nombre_otro as descripcion FROM CampoEna01_Otros_Producto  \n" +
				" WHERE conglome= ? AND Vivienda = ? AND Hogar = ?  \n" +
				" UNION ALL  \n" +
				" SELECT (categoria || codigo) as id, descripcion FROM Producto) P ON C.P601a = P.id  \n" +
				" LEFT JOIN Unidad_medida U ON u.producto=substr(C.P601a,1,2) AND u.unidad_codigo = C.p601b3  \n" +
				" LEFT JOIN Unidad_medida U2 ON u2.producto=substr(C.P601a,1,2) AND u2.unidad_codigo = C.p601d3  \n" +
				//" WHERE conglome = ? AND Vivienda = ? AND Hogar = ? AND P601B = 1 AND c.P601b2 < 999999  \n" +
				" WHERE conglome = ? AND Vivienda = ? AND Hogar = ? AND P601B = 1 AND (c.P601b2 < 999999  OR c.P601d2 < 999999)  \n" +
				" ORDER BY C.P601a ";
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				ConsumoPerCapitaEntity r = new ConsumoPerCapitaEntity();
				r.conglome = SQLiteUtil.getString(obj, "conglome");
				r.vivienda = SQLiteUtil.getString(obj, "vivienda");
				r.hogar = SQLiteUtil.getString(obj, "hogar");				
				r.p601a = SQLiteUtil.getString(obj, "P601a");
				r.p601a1 = SQLiteUtil.getString(obj, "P601a1");
				r.p601a2 = SQLiteUtil.getString(obj, "P601a2");
				r.p601a3 = SQLiteUtil.getString(obj, "P601a3");
				r.p601a4 = SQLiteUtil.getString(obj, "P601a4");
				r.p601a5 = SQLiteUtil.getString(obj, "P601a5");
				r.p601a6 = SQLiteUtil.getString(obj, "P601a6");
				r.p601a7 = SQLiteUtil.getString(obj, "P601a7");
				r.p601b1 = SQLiteUtil.getInteger(obj, "P601b1");
				r.p601b2 = SQLiteUtil.getBigDecimal(obj, "P601b2");
				r.p601d1 = SQLiteUtil.getInteger(obj, "P601d1");
				r.p601d2 = SQLiteUtil.getBigDecimal(obj, "P601d2");
				r.descripcion = SQLiteUtil.getString(obj, "descripcion");				
				r.equiB = SQLiteUtil.getInteger(obj, "equiB");
				r.equiD = SQLiteUtil.getInteger(obj, "equiD");
				r.producto = SQLiteUtil.getInteger(obj, "producto");								
				lista.add(r);
			}
		},conglomerado, vivienda, hogar, conglomerado, vivienda, hogar);		
		return lista;
	}
	
	public List<Integer> getPersonas(String c, String v, String h) throws SQLException{		
		final List<Integer> lista = new ArrayList<Integer>();		
		String sql = " SELECT COUNT(*) as personas,  \n" +
				" SUM(CASE WHEN p204=1 then 1 else 0 end ) as miembros, \n" +
				" SUM(CASE WHEN p204=2 then 1 else 0 end ) as nomiembros \n" +
				" FROM campoena01_cap_200 \n" +
				" WHERE conglome = ? AND Vivienda = ? AND Hogar = ? and p203 <> 0 \n";
			SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {
			@Override
			public void execute(Cursor obj) throws Exception {
				lista.add(obj.getInt(0));
				lista.add(obj.getInt(1));
				lista.add(obj.getInt(2));				
			}
		},c,v,h);
		return lista;
	}
	
	public List<PreciosExtremosHogarEntity> findPreciosExtremosbyHogar(String conglomerado, String vivienda, String hogar, String odei) throws SQLException{
		final List<PreciosExtremosHogarEntity> lista = new ArrayList<PreciosExtremosHogarEntity>();		
/*		String sql = " SELECT C.P601a as codigo,  P.descripcion as descripcion, u.equivalencia_gramo_mililitro as equivalencia, ifnull(pe.precio_minimo,0) as minimo,  \n" +
				" ifnull(pe.precio_maximo,0) as maximo, (u.unidad_codigo || '  ' || u.descripcion) as unidad, CASE c.p601b1 WHEN \n" +
				" '1' THEN '1 Diario'	WHEN '2' THEN '2 Interdiario' WHEN '3' THEN '3 Semanal' WHEN '4' THEN '4 Quincenal'  \n" +
				" WHEN '5' THEN '5 Mensual' WHEN '6' THEN '6 Bimestral' WHEN '7' THEN '7 Trimestral' WHEN '8' THEN '8 Semestral' WHEN '9' THEN '9 2V. Semana'  \n" +
				" WHEN '10' THEN '10 3V. Semana' WHEN '11' THEN '11 4V. Semana' WHEN '12' THEN '12 Anual'  ELSE '' END as frecuencia  \n" +
				" ,u.producto as producto,  c.conglome as conglomerado, c.vivienda as vivienda, c.hogar as hogar, c.P601b2 as cantidad, c.P601b4 as donde,  \n" +
				" c.P601c as monto, Round((c.P601c*1000*1.0)/(u.equivalencia_gramo_mililitro*c.P601b2),1) as precio    \n" +
				" FROM CampoEna01_Cap_601 C INNER JOIN  \n" +
				" (SELECT P601A as id, Nombre_otro as descripcion FROM CampoEna01_Otros_Producto  \n" +
				" WHERE conglome = ? AND Vivienda = ? AND Hogar = ?	\n" +
				" UNION ALL  \n" +
				" SELECT (categoria || codigo) as id, descripcion FROM Producto) P ON C.P601a = P.id  \n" +
				" LEFT JOIN Unidad_medida U ON u.producto=substr(C.P601a,1,2) AND u.unidad_codigo = C.p601b3  \n" +
				" LEFT JOIN PRECIO_EXTREMO PE ON PE.producto=C.Produc61 AND  PE.odei = ?  \n" +
				" WHERE conglome = ? AND Vivienda = ? AND Hogar = ?	AND P601B = 1 AND pe.precio_minimo is not null AND c.P601b2 < 999999 AND C.P601a <>'0101' \n"+
				" AND (Round((c.P601c*1000*1.0)/(u.equivalencia_gramo_mililitro*c.P601b2),1) > maximo OR Round((c.P601c*1000*1.0)/(u.equivalencia_gramo_mililitro*c.P601b2),1) < minimo) \n"+ 
				" ORDER BY C.P601a  \n";*/
		
				String sql = " SELECT"
									+ " C.P601a						   as codigo,"
									+ " P.descripcion                  as descripcion,"
									+ " u.equivalencia_gramo_mililitro as equivalencia,"
									+ " ifnull(pe.precio_minimo,0)	   as minimo,"
									+ " ifnull(pe.precio_maximo,0)     as maximo,"
									+ " (u.unidad_codigo || '  ' || u.descripcion) as unidad,"
									+ " CASE c.p601b1"
										+ " WHEN '1'  THEN '1 Diario'"
										+ "	WHEN '2'  THEN '2 Interdiario'"
										+ " WHEN '3'  THEN '3 Semanal' "
										+ " WHEN '4'  THEN '4 Quincenal'"
										+ " WHEN '5'  THEN '5 Mensual' "
										+ " WHEN '6'  THEN '6 Bimestral' "
										+ " WHEN '7'  THEN '7 Trimestral'"
										+ " WHEN '8'  THEN '8 Semestral' "
										+ " WHEN '9'  THEN '9 2V. Semana' "
										+ " WHEN '10' THEN '10 3V. Semana'"
										+ " WHEN '11' THEN '11 4V. Semana'"
										+ " WHEN '12' THEN '12 Anual'  ELSE '' END as frecuencia,"
									+ " u.producto as producto,"
									+ " c.conglome as conglomerado,"
									+ " c.vivienda as vivienda,"
									+ " c.hogar    as hogar,"
									+ " c.P601b2   as cantidad,"
									+ " c.P601b4   as donde,"
									+ " c.P601c    as monto,"
									+ " Round((c.P601c*1000*1.0)/(u.equivalencia_gramo_mililitro*c.P601b2),1) as precio"
								+ " FROM CampoEna01_Cap_601 C"
								+ " INNER JOIN  " 
								+ " (SELECT "
								+ "   P601A as id,"
								+ "   Nombre_otro as descripcion"
								+ "  FROM CampoEna01_Otros_Producto"
								+ "  WHERE conglome = ? AND Vivienda = ? AND Hogar = ?" 
								+ "  UNION ALL " 
								+ "  SELECT"
								+ "   (categoria || codigo) as id,"
								+ "    descripcion"
								+ "  FROM Producto) P ON C.P601a = P.id  " 
								+ " LEFT JOIN Unidad_medida   U ON u.producto=substr(C.P601a,1,2) AND u.unidad_codigo = C.p601b3 " 
								+ " LEFT JOIN PRECIO_EXTREMO PE ON PE.producto=C.Produc61 AND  PE.odei = ? " 
								+ " WHERE conglome = ? AND Vivienda = ? AND Hogar = ? AND P601B = 1 AND pe.precio_minimo is not null AND c.P601b2 < 999999 AND C.P601a <>'0101' "
								+ " AND ("
								+ " ifnull(Round((c.P601c*1000*1.0)/(u.equivalencia_gramo_mililitro*c.P601b2),1),0) > maximo OR "
								+ " ifnull(Round((c.P601c*1000*1.0)/(u.equivalencia_gramo_mililitro*c.P601b2),1),0) < minimo"
								+ " ) "
								+ " ORDER BY C.P601a ";		

		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				PreciosExtremosHogarEntity r = new PreciosExtremosHogarEntity();
				r.codigo = SQLiteUtil.getString(obj, "codigo");
				r.descripcion = SQLiteUtil.getString(obj, "descripcion");
				r.equivalencia = SQLiteUtil.getString(obj, "equivalencia");				
				r.minimo = SQLiteUtil.getString(obj, "minimo");
				r.maximo = SQLiteUtil.getString(obj, "maximo");
				r.unidad = SQLiteUtil.getString(obj, "unidad");
				r.frecuencia = SQLiteUtil.getString(obj, "frecuencia");
				r.producto = SQLiteUtil.getString(obj, "producto");
				r.conglomerado = SQLiteUtil.getString(obj, "conglomerado");	
				r.vivienda = SQLiteUtil.getString(obj, "vivienda");
				r.hogar = SQLiteUtil.getString(obj, "hogar");
				r.cantidad = SQLiteUtil.getString(obj, "cantidad");
				r.donde = SQLiteUtil.getString(obj, "donde");
				r.monto = String.format(Locale.ROOT,"%.1f",SQLiteUtil.getBigDecimal(obj, "monto"));				
				r.precio = String.format(Locale.ROOT,"%.1f",SQLiteUtil.getBigDecimal(obj, "precio"));
				//r.precio = SQLiteUtil.getString(obj, "precio"); yamile 10/01/2017
				lista.add(r);
			}
		},conglomerado, vivienda, hogar, odei, conglomerado, vivienda, hogar);		
		return lista;
	}
	
	
	
	public List<PreciosExtremosHogarEntity> findPreciosExtremosbyConglome(String conglomerado, String odei) throws SQLException{		
		final List<PreciosExtremosHogarEntity> lista = new ArrayList<PreciosExtremosHogarEntity>();
		String sql = " SELECT C.P601a as codigo, \n" +
		" (CASE WHEN p.descripcion is null THEN p1.descripcion ELSE p.descripcion END) as descripcion, \n" + 
		" u.equivalencia_gramo_mililitro as equivalencia, ifnull(pe.precio_minimo,0) as minimo,   \n" +
		" ifnull(pe.precio_maximo,0) as maximo, (u.unidad_codigo || '  ' || u.descripcion) as unidad, CASE c.p601b1 WHEN \n" + 
		" '1' THEN '1 Diario'	WHEN '2' THEN '2 Interdiario' WHEN '3' THEN '3 Semanal' WHEN '4' THEN '4 Quincenal'   \n" +
		" WHEN '5' THEN '5 Mensual' WHEN '6' THEN '6 Bimestral' WHEN '7' THEN '7 Trimestral' WHEN '8' THEN '8 Semestral' WHEN '9' THEN '9 2V. Semana' \n" +  
		" WHEN '10' THEN '10 3V. Semana' WHEN '11' THEN '11 4V. Semana' WHEN '12' THEN '12 Anual'  ELSE '' END as frecuencia   \n" +
		" ,u.producto as producto,  c.conglome as conglomerado, c.vivienda as vivienda, c.hogar as hogar, c.P601b2 as cantidad, c.P601b4 as donde, \n" +  
		" c.P601c as monto, Round((c.P601c*1000*1.0)/(u.equivalencia_gramo_mililitro*c.P601b2),1) as precio     \n" +
		" FROM CampoEna01_Cap_601 C \n" +
		" LEFT JOIN  \n" +
		" (SELECT (categoria || codigo) as id, descripcion FROM Producto) P ON C.P601a = P.id \n" +
		" LEFT JOIN  \n" +
		" (SELECT conglome as cong, vivienda as viv, hogar as hog, P601A as id, Nombre_otro as descripcion FROM CampoEna01_Otros_Producto  \n" +
		" ) P1 ON C.conglome = P1.cong AND C.vivienda = P1.viv AND C.hogar = P1.hog AND C.P601a = P1.id \n" +
		" LEFT JOIN Unidad_medida U ON u.producto=substr(C.P601a,1,2) AND u.unidad_codigo = C.p601b3  \n" +
		" LEFT JOIN PRECIO_EXTREMO2 PE ON PE.producto=C.Produc61 AND  PE.odei = ?  \n" +
		" WHERE conglome = ? AND P601B = 1 AND pe.precio_minimo is not null AND c.P601b2 < 999999 AND C.P601a <>'0101'  \n" +
		" AND (Round((c.P601c*1000*1.0)/(u.equivalencia_gramo_mililitro*c.P601b2),2) > maximo OR Round((c.P601c*1000*1.0)/(u.equivalencia_gramo_mililitro*c.P601b2),2) < minimo) \n" +
		" ORDER BY C.conglome, C.vivienda \n" ;
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				PreciosExtremosHogarEntity r = new PreciosExtremosHogarEntity();
				r.codigo = SQLiteUtil.getString(obj, "codigo");
				r.descripcion = SQLiteUtil.getString(obj, "descripcion");
				r.equivalencia = SQLiteUtil.getString(obj, "equivalencia");				
				r.minimo = SQLiteUtil.getString(obj, "minimo");
				r.maximo = SQLiteUtil.getString(obj, "maximo");
				r.unidad = SQLiteUtil.getString(obj, "unidad");
				r.frecuencia = SQLiteUtil.getString(obj, "frecuencia");
				r.producto = SQLiteUtil.getString(obj, "producto");
				r.conglomerado = SQLiteUtil.getString(obj, "conglomerado");	
				r.vivienda = SQLiteUtil.getString(obj, "vivienda");
				r.hogar = SQLiteUtil.getString(obj, "hogar");
				r.cantidad = SQLiteUtil.getString(obj, "cantidad");
				r.donde = SQLiteUtil.getString(obj, "donde");
				r.monto = String.format(Locale.ROOT,"%.1f",SQLiteUtil.getBigDecimal(obj, "monto"));				
				r.precio = String.format(Locale.ROOT,"%.1f",SQLiteUtil.getBigDecimal(obj, "precio"));
				//r.precio = SQLiteUtil.getString(obj, "precio"); yamile 10/01/2017
				lista.add(r);
			}
		}, odei, conglomerado);
				
		return lista;
	}

	
	public List<IngresosHogarEntity> findIngresosbyHogar(String c, String v, String h) throws SQLException{
		final List<IngresosHogarEntity> lista = new ArrayList<IngresosHogarEntity>();		
		String sql = " SELECT I.codigo as codigo, I.actividad as actividad, IFNULL(I.e13a,0) as e13a, IFNULL(I.e13b,0) as e13b, IFNULL(I.e13c,0) as e13c, IFNULL(I.wtot14,0) as wtot14,  \n" +
				" IFNULL(I.wtot15,0) as wtot15, IFNULL(I.wtot16,0) as wtot16, IFNULL(I.wtot17,0) as wtot17, IFNULL(I.wtot18,0) as wtot18, IFNULL(I.wtot19,0) as wtot19, IFNULL(I.wtot20,0) as wtot20, IFNULL(I.wtot21,0) as wtot21,  \n" +
				" IFNULL(I.wtot22,0) as wtot22, IFNULL(I.wtot23,0) as wtot23, IFNULL(I.wtot09,0) as wtot09, \n" +
				" T.p505 as p505, T.p505b as p505b, T.p506 as p506,T.p510a as p510a,T.p510b as p510b, T.p516 as p516, T.p517b as p517b, T.p517c as p517c  FROM ( \n" +
				" SELECT P.p201_orden codigo, activid actividad, SUM(e13a) e13a , SUM(e13b) e13b, SUM(e13c) e13c, SUM(e14ggt) wtot14 , SUM(e15gg) wtot15, SUM(e16ggt) wtot16,  \n" +
				" SUM(e17ggt) wtot17, SUM(e18gg) wtot18, SUM(e19ggt) wtot19, SUM(e20ggt) wtot20, SUM(e21gg) wtot21, SUM(e22ggT) wtot22, SUM(e23gg) wtot23, SUM(e24g) wtot09  \n" +
				" FROM ( \n" +
				" SELECT codperso, activid, e13a, e13b, e13c, e14ggt, e15gg, e16ggt, e17ggt, e18gg, e19ggt, e20ggt, e21gg, e22ggt, 0 e23gg, 0 e24g FROM CAMPOENA04_CAP_1 \n" +
				" WHERE CONGLOME=? and VIVIENDA = ? and HOGAR = ? \n" +		
				" UNION ALL \n" +
				" SELECT codperso, activid, 0 e13a, 0 e13b, 0 e13c, 0 e14ggt, 0 e15gg, 0 e16ggt, 0 e17ggt, 0 e18gg, 0 e19ggt, 0 e20ggt, 0 e21gg, 0 e22ggt , e23gg, 0  e24g  \n" +
				" FROM CAMPOENA04_CAP_3 \n" +
				" WHERE CONGLOME=? and VIVIENDA = ? and HOGAR = ? \n" +
				" UNION ALL \n" +
				" SELECT codperso, activid, 0 e13a, 0 e13b, 0 e13c,0 e14ggt, 0 e15gg, 0 e16ggt, 0 e17ggt, 0 e18gg, 0 e19ggt, 0 e20ggt, 0 e21gg, 0 e22ggt , 0 e23gg, e24g  \n" +
				" FROM CAMPOENA04_CAP_4 \n" +
				" WHERE CONGLOME=? and VIVIENDA = ? and HOGAR = ?) as V INNER JOIN  \n" +
				" (SELECT * FROM CAMPOENA01_cap_200 WHERE CONGLOME=? and VIVIENDA = ? and HOGAR = ?) as P ON V.codperso = P.p201 \n" +
				" group by P.p201_orden, activid) as I INNER JOIN  \n" +
				" (SELECT P.p201_orden, T.* FROM CAMPOENA01A_cap_500 T  \n" +
				" INNER JOIN CAMPOENA01_cap_200 P ON T.codPerso = p.p201 AND T.conglome = P.conglome AND T.vivienda = P.vivienda  AND T.hogar = P.hogar \n" +
				" WHERE T.CONGLOME=? and T.VIVIENDA = ? and T.HOGAR = ? \n" +
				" ) as T ON T.p201_orden = I.codigo \n"; 

		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				IngresosHogarEntity r = new IngresosHogarEntity();
				r.codigo = SQLiteUtil.getString(obj, "codigo");
				r.actividad = SQLiteUtil.getString(obj, "actividad");
				r.e13a = SQLiteUtil.getInteger(obj, "e13a");				
				r.e13b = SQLiteUtil.getInteger(obj, "e13b");
				r.e13c = SQLiteUtil.getInteger(obj, "e13c");
				r.wtot14 = SQLiteUtil.getInteger(obj, "wtot14");
				r.wtot15 = SQLiteUtil.getInteger(obj, "wtot15");
				r.wtot16 = SQLiteUtil.getInteger(obj, "wtot16");
				r.wtot17 = SQLiteUtil.getInteger(obj, "wtot17");
				r.wtot18 = SQLiteUtil.getInteger(obj, "wtot18");
				r.wtot19 = SQLiteUtil.getInteger(obj, "wtot19");
				r.wtot20 = SQLiteUtil.getInteger(obj, "wtot20");
				r.wtot21 = SQLiteUtil.getInteger(obj, "wtot21");
				r.wtot22 = SQLiteUtil.getInteger(obj, "wtot22");
				r.wtot23 = SQLiteUtil.getInteger(obj, "wtot23");
				r.wtot09 = SQLiteUtil.getInteger(obj, "wtot09");
				r.p505 = SQLiteUtil.getString(obj, "p505");
				r.p505b = SQLiteUtil.getString(obj, "p505b");
				r.p506 = SQLiteUtil.getString(obj, "p506");
				r.p510a = SQLiteUtil.getString(obj, "p510a");
				r.p510b = SQLiteUtil.getString(obj, "p510b");
				r.p516 = SQLiteUtil.getString(obj, "p516");
				r.p517b = SQLiteUtil.getString(obj, "p517b");
				r.p517c = SQLiteUtil.getString(obj, "p517c");				
				lista.add(r);
			}
		},c, v, h,c, v, h,c, v, h,c, v, h,c, v, h);		
		return lista;
	}
	
	public List<CoberturaRecuperacionEntity> findCoberturaRecuperacion(String c, String v) throws SQLException{		
		final List<CoberturaRecuperacionEntity> lista = new ArrayList<CoberturaRecuperacionEntity>();
		final List<String> hogares = new ArrayList<String>();
		String sqlHogar = " SELECT HOGAR_ORDEN FROM campo_hogar WHERE CONGLOME = ? AND VIVIENDA = ? ORDER BY HOGAR_ORDEN ";
		SQLiteUtil.executeQuery(dbh, sqlHogar, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {				
				String hogar;
				hogar = (String) SQLiteUtil.getString(obj, "HOGAR_ORDEN");								
				hogares.add(hogar);
			}
		},c, v);
		for (final String h: hogares){
		
		String sql = " SELECT \n" +
				" (SELECT resultado FROM campo_visita_encuestador \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?  \n" +
				" ORDER BY visita_orden LIMIT 1) as resini \n" +
				" , (SELECT resultado FROM campo_visita_encuestador \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?  \n" +
				" ORDER BY visita_orden DESC LIMIT 1) as resfin \n" +
				" ,(SELECT COUNT(*) FROM CAMPOENA01_CAP_200 \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ? AND (P204='1' OR P206='1')) as cap200d \n" +
				" ,(SELECT Count(*) FROM CAMPOENA01_CAP_200 P LEFT JOIN  \n" +
				" CAMPOENA01A_CAP_300 T ON P.conglome = T.conglome AND P.vivienda = T.vivienda AND P.hogar = T.hogar AND P.p201 = T.codperso \n" +
				" WHERE P.CONGLOME=? AND P.VIVIENDA=? AND P.HOGAR= ?  \n" +
				" AND (P.P204='1' OR P.P206='1') \n" +
				" AND T.codperso is null) as omisos300 \n" +
				" ,(SELECT Count(*)  FROM CAMPOENA01_CAP_200 P LEFT JOIN  \n" +
				" CAMPOENA01A_CAP_400 T ON P.conglome = T.conglome AND P.vivienda = T.vivienda AND P.hogar = T.hogar AND P.p201 = T.codperso \n" +
				" WHERE P.CONGLOME=? AND P.VIVIENDA=? AND P.HOGAR= ?  \n" +
				" AND (P.P204='1' OR P.P206='1') \n" +
				" AND T.codperso is null) as omisos400 \n" +
				" ,(SELECT Count(*) FROM CAMPOENA01_CAP_200 P LEFT JOIN  \n" +
				" CAMPOENA01A_CAP_500 T ON P.conglome = T.conglome AND P.vivienda = T.vivienda AND P.hogar = T.hogar AND P.p201 = T.codperso \n" +
				" WHERE P.CONGLOME=? AND P.VIVIENDA=? AND P.HOGAR= ?  \n" +
				" AND (P.P204='1' OR P.P206='1') \n" +
				" AND T.codperso is null) as omisos500 \n" +
				" , (SELECT COUNT(*)  FROM CAMPOENA01_CAP_601 \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ? \n" +
				" AND P601B = '2') as no601,  \n" +
				" ( \n" +
				" SELECT (203 - COUNT(*))  FROM CAMPOENA01_CAP_601 \n" +
				" WHERE P601A IN ('0101','0102','0103','0104','0105','0106', '0107','0201','0202','0203', \n" +
				" '0204','0205','0301','0302','0303','0304','0401','0402','0403','0404','0405' \n" +
				" ,'0406','0501','0502','0503','0504','0505','0601','0602','0701','0702','0703','0801', \n" +
				" '0802','0803','0804','0805','0806','0807','0808','0809','0901','0902' \n" +
				" ,'0903','0904','0905','0906','1001','1101','1102','1103','1104','1105','1106','1201', \n" +
				" '1301','1401','1402','1403','1501','1502','1503','1504','1505' \n" +
				" ,'1601','1602','1603','1604','1605','1606','1607','1608','1701','1702','1801','1802', \n" +
				" '1803','1901','1902','1903','1904','2001','2002','2003','2004','2005' \n" +
				" ,'2006','2007','2008','2009','2010','2101','2102','2103','2104','2201','2202','2203', \n" +
				" '2204','2301','2302','2303','2304','2401','2402','2403','2404' \n" +
				" ,'2501','2502','2601','2602','2701','2702','2801','2802','2803','2901','2902','2903', \n" +
				" '3001','3002','3003','3004','3005','3006','3007','3008','3009' \n" +
				" ,'3101','3102','3103','3104','3105','3201','3202','3203','3301','3302','3303','3401', \n" +
				" '3402','3403','3501','3502','3601','3602','3603','3604','3605' \n" +
				" ,'3701','3702','3703','3704','3705','3706','3707','3708','3709','3801','3901','3902', \n" +
				" '3903','4001','4002','4101','4102','4103','4104','4105','4106' \n" +
				" ,'4201','4202','4203','4204','4301','4302','4303','4304','4401','4402','4403','4404', \n" +
				" '4405','4501','4601','4602','4701','4702','4703','4704','4705' \n" +
				" ,'4801','4802','4803','4804','4805','4901','4902','4903','5001','5002','5003','5004') \n" +
				" AND CONGLOME=? AND VIVIENDA=? AND HOGAR= ? \n" +
				" ) as omision601, \n" +
				" (SELECT (7-COUNT(*))  FROM CAMPOENA01_CAP_602 \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ? \n" +
				" ) as omision602 \n" +
				" , (SELECT COUNT(*)  FROM CAMPOENA01_CAP_602 \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ? \n" +
				" AND P602 = '2') as no602 \n" +
				" , (SELECT (5-COUNT(*)) FROM CAMPOENA01_CAP_602A                    \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ? AND p602an in ('1','2','3','4','5') ) as omision602a \n" +
				" ,(SELECT COUNT(*)  FROM CAMPOENA01_CAP_602A                        \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ? AND p602an in ('1','2','3','4','5') \n" +
				" AND P602A1 = '2') as no602a                                        \n" +
				" ,(SELECT (15-COUNT(DISTINCT P603N)) FROM CAMPOENA01_CAP_603        \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ? ) as omision603       \n" +
				" ,( SELECT COUNT(*)  FROM CAMPOENA01_CAP_603                        \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?                       \n" +
				" AND P603 = '2' ) as no603                                         \n" +
				" ,(SELECT (13-COUNT(DISTINCT P604N)) FROM CAMPOENA01_CAP_604        \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?) as omision604        \n" +
				" ,(SELECT COUNT(*)  FROM CAMPOENA01_CAP_604                         \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?                       \n" +
				" AND P604 = '2' ) as no604                                          \n" +
				" ,(SELECT (8-COUNT(DISTINCT P605N)) FROM CAMPOENA01_CAP_605         \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?) as omision605        \n" +
				" ,(SELECT COUNT(*) FROM CAMPOENA01_CAP_605                          \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?                       \n" +
				" AND P605 = '2' ) as no605                                          \n" +
				" ,(SELECT (8-COUNT(DISTINCT P606N)) FROM CAMPOENA01_CAP_606         \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?)  as omision606       \n" +
				" ,(SELECT COUNT(*) FROM CAMPOENA01_CAP_606                          \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?                       \n" +
				" AND P606 = '2' )  as no606	                                     \n" +
				" ,(SELECT (11-COUNT(DISTINCT P606DN)) FROM CAMPOENA01_CAP_606D      \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?) as omision606d       \n" +
				" ,(SELECT COUNT(*) FROM CAMPOENA01_CAP_606D                         \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?                       \n" +
				" AND P606D = '2' ) as no606d                                        \n" +
				" ,(SELECT (7-COUNT(DISTINCT P607N))  FROM CAMPOENA01_CAP_607        \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?) as omision607        \n" +
				" ,( SELECT COUNT(*) FROM CAMPOENA01_CAP_607                         \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?                       \n" +
				" AND P607 = '2' ) as no607                                          \n" +
				" ,(SELECT (9-COUNT(DISTINCT P609N)) FROM CAMPOENA01_CAP_609         \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?) as omision609        \n" +
				" ,(SELECT COUNT(*) FROM CAMPOENA01_CAP_609                          \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?                       \n" +
				" AND P609 = '2' ) as no609                                          \n" +
				" ,(SELECT (6-COUNT(DISTINCT P610N))  FROM CAMPOENA01_CAP_610        \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?) as omision610        \n" +
				" ,( SELECT COUNT(*) FROM CAMPOENA01_CAP_610                         \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?                       \n" +
				" AND P610 = '2' ) as no610                                         \n" +
				" ,(SELECT (11-COUNT(DISTINCT P611N))  FROM CAMPOENA01_CAP_611       \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?) as omision611        \n" +
				" ,(SELECT COUNT(*)  FROM CAMPOENA01_CAP_611                         \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?                       \n" +
				" AND P611 = '2' ) as no611                                          \n" +
				" ,(SELECT (26-COUNT(DISTINCT P612N))  FROM CAMPOENA01_CAP_612       \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?) as omision612        \n" +
				" ,( SELECT COUNT(*)  FROM CAMPOENA01_CAP_612                        \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?                       \n" +
				" AND P612 = '2' ) as no612                                          \n" +
				" ,(SELECT CASE WHEN                                                 \n" +
				" (SELECT COUNT(*) FROM CAMPOENA01A_CAP_500C                         \n" +
				" WHERE CONGLOME=? AND VIVIENDA=? AND HOGAR= ?                       \n" +
				" AND P559 = 1) > 0 THEN 'Si' ELSE 'No' END) as c559                 \n";
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				CoberturaRecuperacionEntity r = new CoberturaRecuperacionEntity();
				r.hogar = h;
				r.resini = SQLiteUtil.getString(obj, "resini");
				r.resfin = SQLiteUtil.getString(obj, "resfin");
				r.cap200 = SQLiteUtil.getString(obj, "cap200d");				
				r.cap300 = SQLiteUtil.getString(obj, "omisos300");
				r.cap400 = SQLiteUtil.getString(obj, "omisos400");
				r.cap500 = SQLiteUtil.getString(obj, "omisos500");
				r.no601 = SQLiteUtil.getString(obj, "no601");
				r.omisos601 = SQLiteUtil.getString(obj, "omision601");
				r.no602 = SQLiteUtil.getString(obj, "no602");
				r.omisos602 = SQLiteUtil.getString(obj, "omision602");
				r.no602a = SQLiteUtil.getString(obj, "no602a");
				r.omisos602a = SQLiteUtil.getString(obj, "omision602a");
				r.no603 = SQLiteUtil.getString(obj, "no603");
				r.omisos603 = SQLiteUtil.getString(obj, "omision603");
				r.no604 = SQLiteUtil.getString(obj, "no604");
				r.omisos604 = SQLiteUtil.getString(obj, "omision604");
				r.no605 = SQLiteUtil.getString(obj, "no605");
				r.omisos605 = SQLiteUtil.getString(obj, "omision605");
				r.no606 = SQLiteUtil.getString(obj, "no606");
				r.omisos606 = SQLiteUtil.getString(obj, "omision606");
				r.no606d = SQLiteUtil.getString(obj, "no606d");
				r.omisos606d = SQLiteUtil.getString(obj, "omision606d");
				r.no607 = SQLiteUtil.getString(obj, "no607");
				r.omisos607 = SQLiteUtil.getString(obj, "omision607");
				r.no609 = SQLiteUtil.getString(obj, "no609");
				r.omisos609 = SQLiteUtil.getString(obj, "omision609");				
				r.no610 = SQLiteUtil.getString(obj, "no610");
				r.omisos610 = SQLiteUtil.getString(obj, "omision610");
				r.no611 = SQLiteUtil.getString(obj, "no611");
				r.omisos611 = SQLiteUtil.getString(obj, "omision611");
				r.no612 = SQLiteUtil.getString(obj, "no612");
				r.omisos612 = SQLiteUtil.getString(obj, "omision612");
				r.c559 = SQLiteUtil.getString(obj, "c559");
				lista.add(r);
			}
		},c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h
		,c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h
		,c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h, c, v, h
		,c, v, h, c, v, h, c, v, h);
		}
		return lista;
	}
	
	public String findEncuestadorRecuperacion(String c, String v) throws SQLException{		
		final List<String> enc = new ArrayList<String>();
		String sqlHogar = " SELECT (p.nombre || ', ' || p.apepaterno || ' ' || p.apematerno) as encuestador FROM CAMPO_HOGAR H \n" + 
				" INNER JOIN PERSONAL P ON H.codenc = P.dni \n" +
				" WHERE H.CONGLOME = ? AND H.VIVIENDA = ? ";
		SQLiteUtil.executeQuery(dbh, sqlHogar, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				enc.add((String) SQLiteUtil.getString(obj, "encuestador"));
			}
		},c, v);
		if (enc.isEmpty()) return "";
		else return enc.get(0);
	}
	
	public List<PreciosExtremosHogarEntity> findProductosCompradosbyConglome(String conglomerado) throws SQLException{
		final List<PreciosExtremosHogarEntity> lista = new ArrayList<PreciosExtremosHogarEntity>();		
		String sql = " SELECT C.P601a as codigo, P.tabla as tabla, P.descripcion as descripcion, P.grupo as grupo, u.equivalencia_gramo_mililitro as equivalencia,  \n" +
				" (u.unidad_codigo || '  ' || u.descripcion) as unidad, CASE c.p601b1 WHEN  \n" +
				" '1' THEN '1 Diario'	WHEN '2' THEN '2 Interdiario' WHEN '3' THEN '3 Semanal' WHEN '4' THEN '4 Quincenal'  \n" + 
				" WHEN '5' THEN '5 Mensual' WHEN '6' THEN '6 Bimestral' WHEN '7' THEN '7 Trimestral' WHEN '8' THEN '8 Semestral' WHEN '9' THEN '9 2V. Semana'  \n" + 
				" WHEN '10' THEN '10 3V. Semana' WHEN '11' THEN '11 4V. Semana' WHEN '12' THEN '12 Anual'  ELSE '' END as frecuencia   \n" +
				" ,u.producto as producto,  c.conglome as conglomerado, c.vivienda as vivienda, c.hogar as hogar, c.P601b2 as cantidad, c.P601b4 as donde,   \n" +
				" c.P601c as monto, Round(c.P601c*1000.0/(u.equivalencia_gramo_mililitro*c.P601b2),1) as precio     \n" +
				" FROM CampoEna01_Cap_601 C INNER JOIN   \n" +
				" ( SELECT conglome, vivienda, hogar, 'Otros' as tabla, P601A as id, Nombre_otro as descripcion, G.grupo " +
				" FROM CampoEna01_Otros_Producto P LEFT JOIN  GRUPO_601 G ON P.nombre_otro = G.descripcion  \n" +
				" WHERE conglome = ? ) P ON C.P601a = P.id AND C.conglome = P.conglome AND C.vivienda = P.vivienda AND C.hogar = P.hogar  \n" +
				" LEFT JOIN Unidad_medida U ON u.producto=substr(C.P601a,1,2) AND u.unidad_codigo = C.p601b3   \n" +
				" WHERE P.conglome = ? AND P601B = 1  AND c.P601b2 < 999999 AND p601a1='1' \n" +
				" ORDER BY C.conglome, C.vivienda, C.hogar, C.P601a \n";
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				PreciosExtremosHogarEntity r = new PreciosExtremosHogarEntity();
				r.codigo = SQLiteUtil.getString(obj, "codigo");
				r.descripcion = SQLiteUtil.getString(obj, "descripcion");
				r.equivalencia = SQLiteUtil.getString(obj, "equivalencia");
				r.unidad = SQLiteUtil.getString(obj, "unidad");
				r.frecuencia = SQLiteUtil.getString(obj, "frecuencia");
				r.producto = SQLiteUtil.getString(obj, "producto");
				r.conglomerado = SQLiteUtil.getString(obj, "conglomerado");	
				r.vivienda = SQLiteUtil.getString(obj, "vivienda");
				r.hogar = SQLiteUtil.getString(obj, "hogar");
				r.cantidad = SQLiteUtil.getString(obj, "cantidad");
				r.donde = SQLiteUtil.getString(obj, "donde");
				r.monto = String.format(Locale.ROOT,"%.1f",SQLiteUtil.getBigDecimal(obj, "monto"));				
				r.precio = String.format(Locale.ROOT,"%.1f",SQLiteUtil.getBigDecimal(obj, "precio"));
				r.tabla = SQLiteUtil.getString(obj, "tabla");
				r.grupo = SQLiteUtil.getString(obj, "grupo");
				lista.add(r);
			}
		},conglomerado, conglomerado);		
		return lista;
	}
	
	public List<PreciosExtremosHogarEntity> findProductosNoCompradosbyConglome(String conglomerado) throws SQLException{
		final List<PreciosExtremosHogarEntity> lista = new ArrayList<PreciosExtremosHogarEntity>();		
		String sql = " SELECT C.P601a as codigo, P.tabla as tabla, P.descripcion as descripcion, P.grupo as grupo, u.equivalencia_gramo_mililitro as equivalencia,   \n" +
				" (u.unidad_codigo || '  ' || u.descripcion) as unidad, CASE c.p601d1 WHEN   \n" +
				" '1' THEN '1 Diario'	WHEN '2' THEN '2 Interdiario' WHEN '3' THEN '3 Semanal' WHEN '4' THEN '4 Quincenal'   \n" +
				" WHEN '5' THEN '5 Mensual' WHEN '6' THEN '6 Bimestral' WHEN '7' THEN '7 Trimestral' WHEN '8' THEN '8 Semestral' WHEN '9' THEN '9 2V. Semana'   \n" +
				" WHEN '10' THEN '10 3V. Semana' WHEN '11' THEN '11 4V. Semana' WHEN '12' THEN '12 Anual'  ELSE '' END as frecuencia   \n" +
				" ,u.producto as producto,  c.conglome as conglomerado, c.vivienda as vivienda, c.hogar as hogar, c.P601d2 as cantidad, (p601a2 ||' '|| p601a3||' '||p601a4 ||' '||p601a5||' '||p601a6||' '||p601a7   ) as como \n" +
				" FROM CampoEna01_Cap_601 C INNER JOIN   \n" +
				" ( SELECT conglome, vivienda, hogar, 'Otros' as tabla, P601A as id, Nombre_otro as descripcion, G.grupo " +
				" FROM CampoEna01_Otros_Producto P LEFT JOIN  GRUPO_601 G ON P.nombre_otro = G.descripcion  \n" +
				" WHERE conglome = ? ) P ON C.P601a = P.id AND C.conglome = P.conglome AND C.vivienda = P.vivienda AND C.hogar = P.hogar  \n" +
				" LEFT JOIN Unidad_medida U ON u.producto=substr(C.P601a,1,2) AND u.unidad_codigo = C.p601d3    \n" +
				" WHERE P.conglome = ? AND P601B = 1  AND c.P601d2 < 999999 AND (p601a2='2' OR p601a3='3' OR p601a4='4' OR p601a5='5'  \n" +
				" OR p601a6='6' OR p601a7='7') \n" +
				" ORDER BY C.conglome, C.vivienda, C.hogar, C.P601a \n";				
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				PreciosExtremosHogarEntity r = new PreciosExtremosHogarEntity();
				r.codigo = SQLiteUtil.getString(obj, "codigo");
				r.tabla = SQLiteUtil.getString(obj, "tabla");
				r.descripcion = SQLiteUtil.getString(obj, "descripcion");
				r.equivalencia = SQLiteUtil.getString(obj, "equivalencia");
				r.unidad = SQLiteUtil.getString(obj, "unidad");
				r.frecuencia = SQLiteUtil.getString(obj, "frecuencia");
				r.producto = SQLiteUtil.getString(obj, "producto");
				r.conglomerado = SQLiteUtil.getString(obj, "conglomerado");	
				r.vivienda = SQLiteUtil.getString(obj, "vivienda");
				r.hogar = SQLiteUtil.getString(obj, "hogar");
				r.cantidad = SQLiteUtil.getString(obj, "cantidad");
				r.como = SQLiteUtil.getString(obj, "como");
				r.grupo = SQLiteUtil.getString(obj, "grupo");
				lista.add(r);
			}
		},conglomerado, conglomerado);		
		return lista;
	}
	
	public List<OcupacionVerificacionEntity> findOcupacionbyConglome(String conglomerado) throws SQLException{
		final List<OcupacionVerificacionEntity> lista = new ArrayList<OcupacionVerificacionEntity>();		
		String sql = " SELECT conglome as conglome, vivienda as vivienda, hogar as hogar, codperso as codperso, p208a as p208a, p301a as p301a, pregunta as pregunta, descripcion as descripcion FROM (  \n" +
				" SELECT T.conglome, T.vivienda, T.hogar, T.codperso, P.P208A, E.P301A, 'P505' as Pregunta, T.P505 as descripcion                                         \n" +
				" FROM CAMPOENA01A_CAP_300 E                                                                                                                              \n" +
				" INNER JOIN CAMPOENA01_CAP_200 P ON E.conglome = P.conglome AND E.vivienda = P.vivienda AND E.hogar = P.hogar AND P.P201 = E.CODPERSO              \n" +
				" INNER JOIN CAMPOENA01A_CAP_500 T ON T.conglome = P.conglome AND T.vivienda = P.vivienda AND T.hogar = P.hogar AND P.P201 = T.CODPERSO             \n" +
				" INNER JOIN CAMPOENA01A_CAP_500B T1 ON T1.conglome = P.conglome AND T1.vivienda = P.vivienda AND T1.hogar = P.hogar AND P.P201 = T1.CODPERSO       \n" +
				" WHERE T.conglome = ?                                                                                                                                    \n" +
				" UNION                                                                                                                                                   \n" +
				" SELECT T.conglome, T.vivienda, T.hogar, T.codperso, P.P208A, E.P301A, 'P505B' as Pregunta, T.P505B as descripcion                                       \n" +
				" FROM CAMPOENA01A_CAP_300 E                                                                                                                              \n" +
				" INNER JOIN CAMPOENA01_CAP_200 P ON E.conglome = P.conglome AND E.vivienda = P.vivienda AND E.hogar = P.hogar AND P.P201 = E.CODPERSO              \n" +
				" INNER JOIN CAMPOENA01A_CAP_500 T ON T.conglome = P.conglome AND T.vivienda = P.vivienda AND T.hogar = P.hogar AND P.P201 = T.CODPERSO             \n" +
				" INNER JOIN CAMPOENA01A_CAP_500B T1 ON T1.conglome = P.conglome AND T1.vivienda = P.vivienda AND T1.hogar = P.hogar AND P.P201 = T1.CODPERSO       \n" +
				" WHERE T.conglome = ?                                                                                                                                    \n" +
				" UNION                                                                                                                                                   \n" +
				" SELECT T.conglome, T.vivienda, T.hogar, T.codperso, P.P208A, E.P301A, 'P506' as Pregunta, T.P506 as descripcion                                         \n" +
				" FROM CAMPOENA01A_CAP_300 E                                                                                                                              \n" +
				" INNER JOIN CAMPOENA01_CAP_200 P ON E.conglome = P.conglome AND E.vivienda = P.vivienda AND E.hogar = P.hogar AND P.P201 = E.CODPERSO              \n" +
				" INNER JOIN CAMPOENA01A_CAP_500 T ON T.conglome = P.conglome AND T.vivienda = P.vivienda AND T.hogar = P.hogar AND P.P201 = T.CODPERSO             \n" +
				" INNER JOIN CAMPOENA01A_CAP_500B T1 ON T1.conglome = P.conglome AND T1.vivienda = P.vivienda AND T1.hogar = P.hogar AND P.P201 = T1.CODPERSO       \n" +
				" WHERE T.conglome = ?                                                                                                                                    \n" +
				" UNION                                                                                                                                                   \n" +
				" SELECT T.conglome, T.vivienda, T.hogar, T.codperso, P.P208A, E.P301A, 'P516' as Pregunta, T.P516 as descripcion                                         \n" +
				" FROM CAMPOENA01A_CAP_300 E                                                                                                                              \n" +
				" INNER JOIN CAMPOENA01_CAP_200 P ON E.conglome = P.conglome AND E.vivienda = P.vivienda AND E.hogar = P.hogar AND P.P201 = E.CODPERSO              \n" +
				" INNER JOIN CAMPOENA01A_CAP_500 T ON T.conglome = P.conglome AND T.vivienda = P.vivienda AND T.hogar = P.hogar AND P.P201 = T.CODPERSO             \n" +
				" INNER JOIN CAMPOENA01A_CAP_500B T1 ON T1.conglome = P.conglome AND T1.vivienda = P.vivienda AND T1.hogar = P.hogar AND P.P201 = T1.CODPERSO       \n" +
				" WHERE T.conglome = ?                                                                                                                                    \n" +
				" UNION                                                                                                                                                   \n" +
				" SELECT T.conglome, T.vivienda, T.hogar, T.codperso, P.P208A, E.P301A, 'P554' as Pregunta, T1.P554 as descripcion                                        \n" +
				" FROM CAMPOENA01A_CAP_300 E                                                                                                                              \n" +
				" INNER JOIN CAMPOENA01_CAP_200 P ON E.conglome = P.conglome AND E.vivienda = P.vivienda AND E.hogar = P.hogar AND P.P201 = E.CODPERSO              \n" +
				" INNER JOIN CAMPOENA01A_CAP_500 T ON T.conglome = P.conglome AND T.vivienda = P.vivienda AND T.hogar = P.hogar AND P.P201 = T.CODPERSO             \n" +
				" INNER JOIN CAMPOENA01A_CAP_500B T1 ON T1.conglome = P.conglome AND T1.vivienda = P.vivienda AND T1.hogar = P.hogar AND P.P201 = T1.CODPERSO       \n" +
				" WHERE T.conglome = ? )                                                                                                                                  \n" +
				" WHERE descripcion is not null \n";				
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				OcupacionVerificacionEntity r = new OcupacionVerificacionEntity();				
				r.conglome = SQLiteUtil.getString(obj, "conglome");	
				r.vivienda = SQLiteUtil.getString(obj, "vivienda");
				r.hogar = SQLiteUtil.getString(obj, "hogar");
				r.codperso = SQLiteUtil.getString(obj, "codperso");
				r.p208a = SQLiteUtil.getString(obj, "p208a");
				r.p301a = SQLiteUtil.getString(obj, "p301a");
				r.pregunta = SQLiteUtil.getString(obj, "pregunta");
				r.descripcion= SQLiteUtil.getString(obj, "descripcion");				
				lista.add(r);
			}
		},conglomerado, conglomerado, conglomerado, conglomerado, conglomerado);		
		return lista;
	}
	
	public Integer totalMensajes() throws Exception {
		
		String sql = " SELECT "+ 
			     " COUNT(*) AS N " +
			     " FROM MENSAJES " ;
		Integer n = (Integer) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {
			@Override
			public Object execute(Cursor cr) throws SQLException {
				return SQLiteUtil.getInteger(cr, "N");
			}
		});
		
		if(n==null)
			return 0;
		
		return n;
	}
	
//	public List<MensajesEntity> getListaMensajes() {
//		return getBeans(T_MENSAJES,				
//				"ID <> '0'",
//				"ID ASC",
//				MensajesEntity.class);
//	}
	
	public void saveorupdateMensajes(RegistroImpl registro) throws SQLException {		
		String sql = "Insert Into "+T_MENSAJES+" (ID, MENSAJE, FECHA, USUARIO, ODEI01, RESULT) Values ('"+registro.getValorString("IDMENSAJE")+"','"+
		registro.getValorString("MENSAJE")+"','"+registro.getValorString("FECHA")+"','"+registro.getValorString("USUARIO")+"','"+
		registro.getValorString("ODEI01")+"','"+registro.getValorString("RESULTADO")+"')";
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public List<MensajesEntity> getListaMensajes() throws SQLException{
		final List<MensajesEntity> lista = new ArrayList<MensajesEntity>();		
		String sql = " SELECT id as ID, mensaje as MENSAJE, fecha as FECHA, usuario as USUARIO, odei01 as ODEI01, result as RESULT FROM mensajes   \n" +				
				" ORDER BY id DESC \n";		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				MensajesEntity r = new MensajesEntity();
				r.idMensaje = SQLiteUtil.getString(obj, "ID");
				r.mensaje = SQLiteUtil.getString(obj, "MENSAJE");
				r.fecha = SQLiteUtil.getString(obj, "FECHA");
				r.usuario = SQLiteUtil.getString(obj, "USUARIO");
				r.odei01 = SQLiteUtil.getString(obj, "ODEI01");
				r.resultado = SQLiteUtil.getInteger(obj, "RESULT");								
				lista.add(r);
			}
		});		
		return lista;
	}
	
//	public void saveOrUpdateUbicacion(RegistroImpl reg) throws SQLException {
//		SQLiteUtil.saveOrUpdate(dbh, T_UBICACION_USUARIO, reg, null);
//		//saveOrUpdate(T_UBICACION_USUARIO,reg,null);
//	}
	
	public void saveOrUpdateUbicacion(RegistroImpl reg) throws SQLException {
		String sql = "Insert Into "+T_UBICACION_USUARIO+" ("
				+ "USUARIO,"
				+ "SERIALTABLET,"
				+ "LATITUDGPS,"
				+ "LONGITUDGPS,"
				+ "FECHA,"
				+ "CONGLOMERADO,"
				+ "VIVIENDA,"
				+ "HOGAR,"
				+ "RESULTADO,"
				+ "MODO,"
				+ "ANHO,"
				+ "BATERIA,"
				+ "SIMULADO,"
				+ "VERSION,"
				+ "TEMPBATTERY,"
				+ "CONEXION,"
				+ "ESTADO,"
				+ "ENVIADO"
				+ ") Values ("
				+ "'"+reg.getValorString("USUARIO")+"',"
				+ "'"+reg.getValorString("SERIALTABLET")+"',"
				+ "'"+reg.getValorString("LATITUDGPS")+"',"
				+ "'"+reg.getValorString("LONGITUDGPS")+"',"
				+ "'"+reg.getValorString("FECHA")+"',"
				+ "'"+reg.getValorString("CONGLOMERADO")+"',"
				+ "'"+reg.getValorString("VIVIENDA")+"',"
				+ "'"+reg.getValorString("HOGAR")+"',"												
				+ "'"+reg.getValorString("RESULTADO")+"',"
				+ "'"+reg.getValorString("MODO")+"',"
				+ "'"+reg.getValorString("ANHO")+"',"
				+ "'"+reg.getValorString("BATERIA")+"',"
				+ "'"+reg.getValorString("SIMULADO")+"',"
				+ "'"+reg.getValorString("VERSION")+"',"
				+ "'"+reg.getValorString("TEMPBATTERY")+"',"	
				+ "'"+reg.getValorString("CONEXION")+"',"
				+ "'"+reg.getValorString("ESTADO")+"',"
				+ "'"+reg.getValorString("ENVIADO")+"');";
		
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	public void updateUbicacion(String usuario,String fecha) throws SQLException {
		String sql = "UPDATE UBICACIONUSUARIO SET ENVIADO='SI' WHERE USUARIO='"+usuario+"' AND FECHA='"+fecha+"' ";	
		SQLiteUtil.executeUpdate(dbh, sql);
	}
	
	
	public List<UbicacionUsuario> getListaPointsNoEnviados(String usuario) throws SQLException{
		final List<UbicacionUsuario> lista = new ArrayList<UbicacionUsuario>();		
		String sql = "SELECT "
				+ "USUARIO,"
				+ "SERIALTABLET,"
				+ "LATITUDGPS,"
				+ "LONGITUDGPS,"
				+ "FECHA,"
				+ "CONGLOMERADO,"
				+ "VIVIENDA,"
				+ "HOGAR,"
				+ "RESULTADO,"
				+ "MODO,"
				+ "ANHO,"
				+ "BATERIA,"
				+ "SIMULADO,"
				+ "VERSION,"
				+ "TEMPBATTERY,"
				+ "CONEXION,"
				+ "ESTADO,"
				+ "ENVIADO "
				+ "FROM "+T_UBICACION_USUARIO+" WHERE ENVIADO='NO' AND USUARIO='"+usuario+"';";

		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor obj) throws Exception {
				UbicacionUsuario r = new UbicacionUsuario();
				r.usuario      = SQLiteUtil.getString(obj, "USUARIO");		
				r.serialtablet = SQLiteUtil.getString(obj, "SERIALTABLET");	
				r.latitudgps   = SQLiteUtil.getString(obj, "LATITUDGPS");
				r.longitudgps  = SQLiteUtil.getString(obj, "LONGITUDGPS");
				r.fecha        = SQLiteUtil.getString(obj, "FECHA");
				r.conglomerado = SQLiteUtil.getString(obj, "CONGLOMERADO");
				r.vivienda     = SQLiteUtil.getString(obj, "VIVIENDA");
				r.hogar        = SQLiteUtil.getString(obj, "HOGAR");
				r.resultado    = SQLiteUtil.getString(obj, "RESULTADO");
				r.modo         = SQLiteUtil.getString(obj, "MODO");
				r.anho         = SQLiteUtil.getString(obj, "ANHO");
				r.bateria      = SQLiteUtil.getString(obj, "BATERIA");
				r.simulado     = SQLiteUtil.getString(obj, "SIMULADO");
				r.version      = SQLiteUtil.getString(obj, "VERSION");
				r.tempbattery  = SQLiteUtil.getString(obj, "TEMPBATTERY");
				r.conexion     = SQLiteUtil.getString(obj, "CONEXION");
				r.estado       = SQLiteUtil.getString(obj, "ESTADO");
				r.enviado      = SQLiteUtil.getString(obj, "ENVIADO");				
				lista.add(r);
			}
		});		
		return lista;
	}
	
}
