
package gob.inei.enaho.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.widget.Toast;
import gob.inei.dnce.dao.DatabaseHelper;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho2027.R;

public class MyDatabaseHelper extends DatabaseHelper {
	
//	public static final String DATABASE_NAME = "enaho"+Configuracion.nANHO+"_desarrollo.db";
	public static final String DATABASE_NAME = "enaho"+Configuracion.nANHO+"_produccion.db";

	//2022: desde DATABASE_VERSION = 16
	public static final int DATABASE_VERSION = 53;//Version del upgrade
	
	/**********************************************/
	//private static String TAG = "MyDatabaseHelper";
	// protected static final Logger logger = LoggerFactory.getLogger();
	protected static Context context;
	
	public static final int[] upgrades;
	
	static {
		upgrades = new int[]{
		 R.raw.upgrade02//linea 32-0
		,R.raw.upgrade03//1
		,R.raw.upgrade04//2
		,R.raw.upgrade05//3
		,R.raw.upgrade06//4
		,R.raw.upgrade07//5
		,R.raw.upgrade08//6
		,R.raw.upgrade09//7
		,R.raw.upgrade10//8
		,R.raw.upgrade11
		,R.raw.upgrade12
		,R.raw.upgrade13
		,R.raw.upgrade14
		,R.raw.upgrade15
		,R.raw.upgrade16
		,R.raw.upgrade17
		,R.raw.upgrade18
		,R.raw.upgrade19
		,R.raw.upgrade20
		,R.raw.upgrade21
		,R.raw.upgrade22
		,R.raw.upgrade23
		,R.raw.upgrade24
		,R.raw.upgrade25
		,R.raw.upgrade26
		,R.raw.upgrade27
		,R.raw.upgrade28
		,R.raw.upgrade29
		,R.raw.upgrade30
		,R.raw.upgrade31
		,R.raw.upgrade32
		,R.raw.upgrade33
		,R.raw.upgrade34
		,R.raw.upgrade35
		,R.raw.upgrade36
		,R.raw.upgrade37
		,R.raw.upgrade38
		,R.raw.upgrade39
		,R.raw.upgrade40
		,R.raw.upgrade41
		,R.raw.upgrade42
		,R.raw.upgrade43//41
//		,R.raw.upgrade44//42
//		,R.raw.upgrade45
//		,R.raw.upgrade46
//		,R.raw.upgrade47
//		,R.raw.upgrade48
//		,R.raw.upgrade49
//		,R.raw.upgrade50
//		,R.raw.upgrade51
//		,R.raw.upgrade52
//		,R.raw.upgrade53
//		,R.raw.upgrade54
//		,R.raw.upgrade55
//		,R.raw.upgrade56
//		,R.raw.upgrade57
//		,R.raw.upgrade58
//		,R.raw.upgrade59
//		,R.raw.upgrade60
//		,R.raw.upgrade61
//		,R.raw.upgrade62
//		,R.raw.upgrade63
//		,R.raw.upgrade64
//		,R.raw.upgrade65
//		,R.raw.upgrade66
//		,R.raw.upgrade67
//		,R.raw.upgrade68
//		,R.raw.upgrade69
//		,R.raw.upgrade70
//		,R.raw.upgrade71
//		,R.raw.upgrade72
//		,R.raw.upgrade73
//		,R.raw.upgrade74
//		,R.raw.upgrade75
//		,R.raw.upgrade76
//		,R.raw.upgrade77
//		,R.raw.upgrade78
//		,R.raw.upgrade79
//		,R.raw.upgrade80
		,R.raw.upgrade44//44->
		,R.raw.upgrade45//45->
		,R.raw.upgrade46//46->
		,R.raw.upgrade47//47->
		,R.raw.upgrade48//48->
		,R.raw.upgrade49//49-
		,R.raw.upgrade50//50->
		,R.raw.upgrade51//51->
		,R.raw.upgrade52//52->
		,R.raw.upgrade53//53->1.0 (primera version 2027)
		};
	}
	
	public MyDatabaseHelper(Context ctx) {
		this(ctx,DATABASE_NAME);
	}

	protected MyDatabaseHelper(Context ctx, String nombreBD) {
		super(ctx, nombreBD, DATABASE_VERSION);		
	}

	@Override
	public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {	
		System.out.println("oldVersion:"+oldVersion+"/");
		System.out.println("newVersion:"+newVersion+"/");
		//Toast.makeText(context, "UPGRADE:"+oldVersion+"/"+newVersion, Toast.LENGTH_LONG);
		try {
			System.out.println("GAELITO_OLDVERSIONx  :"+oldVersion);
			for(int v=oldVersion+1; v<=newVersion; v++) {
				System.out.println("GAELITO_OLDVERSION:"+oldVersion);
				System.out.println("GAELITO_NEWVERSION:"+newVersion);
				System.out.println("GAELITO_V:"+v);
				//Toast.makeText(context, "UPGRADE "+v, Toast.LENGTH_LONG);
				//System.out.println("UPGRADE "+v);
				cargarXMLConExcepcion(db, upgrades[v-2], "SQLSTATEMENT");//V1.0 (SE HICIERON CAMBIOS DIRECTOS EN LAS TABLAS)/DBVERSION = 43
				//cargarXMLConExcepcion(db, R.raw.upgrade81, "SQLSTATEMENT");//V1.1(SE ACTUALIZO BD CON XML 81)->V1.2 (NO SE ACTUALIZO BD)/DBVERSION = 44
				//cargarXMLConExcepcion(db, R.raw.upgrade82, "SQLSTATEMENT");//V1.2->V1.3->(SE ACTUALIZO BD CON XML 82)->V1.4(NO SE ACTUALIZO)/DBVERSION = 45
				
				
//				if(v==13 && Configuracion.nANHO==2019) {
//					ViviendaDao viviendaDao = AppContext.getServices().getViviendaService().getDao();
//					viviendaDao.cerrarVisitasNoCerradas(db);
//				}
				
//				if(v==15 && Configuracion.nANHO==2020) {
//					ViviendaDao viviendaDao = AppContext.getServices().getViviendaService().getDao();
//					viviendaDao.corregirIncentivos(db);
//				}
//				
//				if(v==24 && Configuracion.nANHO==2020) {
//					ViviendaDao viviendaDao = AppContext.getServices().getViviendaService().getDao();
//					viviendaDao.cerrarVisitasNoCerradas(db);
//				}			
			}
		}
		catch(Exception e) {
			//EnahoUtil.manejarExcepcion(context,e);//no se puede mostrar
			e.printStackTrace();
		}
	}
	
	@Override
	public void leerRAW(SQLiteDatabase db) throws Exception {

		cargarXMLConExcepcion(db, R.raw.sistema, "SQLSTATEMENT");
	
		cargarXMLConExcepcion(db, R.raw.enaho_diccionario, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.ubigeo_dpto, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.ubigeo_prov, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.ubigeo_dist, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.ubigeo, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_marco, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_campo, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_campo_ena01, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_campo_ena01a, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_campo_ena01b, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_campo_ena02, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_campo_ena02_producto, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_campo_ena04, "SQLSTATEMENT");
						
		cargarXMLConExcepcion(db, R.raw.enaho_precios, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_personal, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_panel, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.pais, "SQLSTATEMENT");				
		cargarXMLConExcepcion(db, R.raw.producto, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.producto_601, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.unidad_medida, "SQLSTATEMENT");		
		cargarXMLConExcepcion(db, R.raw.enaho_carrera_superior, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_nivel_superior, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_carrera_medio_basico, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_nivel_medio_basico, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_actividades1, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_actividades2, "SQLSTATEMENT");
		cargarXMLConExcepcion(db, R.raw.enaho_log, "SQLSTATEMENT");		
		cargarXMLConExcepcion(db, R.raw.enaho_supervision, "SQLSTATEMENT");
		
		onUpgrade(db,1,DATABASE_VERSION);
	}

	//@Override
	public void crearVistasCobertura(SQLiteDatabase db) {
		//cargarXMLConExcepcion(db, R.raw.sql_vistas, "view");
	}

	//http://stackoverflow.com/questions/13641250/sqlite-delete-cascade-not-working
	@Override
	public void onOpen(SQLiteDatabase db) {
		//db.execSQL("PRAGMA foreign_keys=ON;");
		//db.setForeignKeyConstraintsEnabled(true);//Necesita API16
		
		//cargarXMLConExcepcion(db, R.raw.alter1, "SQLSTATEMENT");
		//cargarXMLConExcepcion(db, R.raw.sql_carrera_superior, "SQLSTATEMENT");
		//cargarXMLConExcepcion(db, R.raw.sql_nivel_superior, "SQLSTATEMENT");
		//cargarXMLConExcepcion(db, R.raw.sql_carrera_medio_basico, "SQLSTATEMENT");
		//cargarXMLConExcepcion(db, R.raw.sql_nivel_medio_basico, "SQLSTATEMENT");
		super.onOpen(db);
	}
	
}
