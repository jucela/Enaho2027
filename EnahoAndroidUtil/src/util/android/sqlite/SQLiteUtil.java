package util.android.sqlite;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import util.NumberUtil;
import util.StringUtil;
import util.file.FileUtil;
import util.form.respuesta.Registro;
import util.form.respuesta.ValorObject;
import util.patron.command.Command1;
import util.www.sql.InsertSql;
import util.www.sql.UpdateSql;
import util.www.sql.WhereSql;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Environment;
import android.util.Log;
import android.widget.Toast;

/**
*	NOTAS:
*	db.rawQuery() y db.execSQL() solo pueden ejecutar una sentencia SQL. Si hubieran varias sentencias
*	separadas por punto y coma, entonces solo se ejecuta la primera de ellas
*
*
* @author Ramón De la Cruz Lázaro
*/
public class SQLiteUtil 
{	
	
	public static String findValorByColumna(
			SQLiteOpenHelper openHelper, 
			String columna, 
			String nombreTabla, 
			Registro registro) throws SQLException {
		
		String [] columnasClave = SQLiteUtil.getColumnasClave(openHelper, nombreTabla);		
		WhereSql w = new WhereSql();
		for(String col: columnasClave) {
			ValorObject v = registro.getValor(col);
			if(v.getObjeto()==null)
				throw new SQLException("Columna '"+col+"' de tabla '"+nombreTabla+"' no tiene valor");			
			w.and(col+"=",v);
		}
		String where = w.getSql();
		
		String sql = "select * from "
				+nombreTabla+" "
				+where;		
				
		SQLiteDatabase db = openHelper.getReadableDatabase();
		Cursor c = null;
		try {
			c = db.rawQuery(sql, null);	
			if(c.moveToNext()) {
				return getString(c,columna);
			}
		} finally {	
			if(c!=null) c.close();
			if(db!=null) db.close();
		}
		
		return null;
	}
	
	//http://stackoverflow.com/questions/2382528/how-to-get-a-tables-columns-arraylist-on-android
	public static String[] getColumnasClaveAndroid4(SQLiteDatabase db, String nombreTabla) {
		List<String> columnasClave =  new ArrayList<String>();
		Cursor c = null;
		try {
			c = db.rawQuery("PRAGMA table_info("+nombreTabla+")", null);	
			while(c.moveToNext()) {
				int pk = c.getInt(5);//pk
				if(pk==1)
					columnasClave.add(c.getString(1));//name
			}
		} finally {	
			if(c!=null) c.close();
		}
		if(!columnasClave.isEmpty()) {
			String[] arreglo = new String[columnasClave.size()];
			return columnasClave.toArray(arreglo);
		}
		
		return null;
	}
	
	public static String[] getColumnasClave(SQLiteDatabase db, String nombreTabla) {
		return getColumnasClaveAndroid5(db,nombreTabla);
	}
	
	//http://stackoverflow.com/questions/2382528/how-to-get-a-tables-columns-arraylist-on-android
	public static String[] getColumnasClaveAndroid5(SQLiteDatabase db, String nombreTabla) {
		List<String> columnasClave =  new ArrayList<String>();
		Cursor c = null;
		try {
			c = db.rawQuery("PRAGMA table_info("+nombreTabla+")", null);	
			while(c.moveToNext()) {
				int pk = c.getInt(5);//pk
				if(pk==1 || pk==2 || pk==3 || pk==4 || pk==5 || pk==6 || pk==7 || pk==8 || pk==9 || pk==10)
					columnasClave.add(c.getString(1));//name
			}
		} finally {	
			if(c!=null) c.close();
		}
		if(!columnasClave.isEmpty()) {
			String[] arreglo = new String[columnasClave.size()];
			return columnasClave.toArray(arreglo);
		}
		
		return null;
	}
	
	
	public static String[] getColumnasClave(SQLiteOpenHelper openHelper, String nombreTabla) {
		SQLiteDatabase db = openHelper.getReadableDatabase();
		try {
			return getColumnasClave(db,nombreTabla);
		} finally {	
			if(db!=null) db.close();
		}	
	}
		
	public static void ejecutarScripts(
			final Context context,
			SQLiteDatabase db, 
			final int oldVersion,
			final int newVersion,
			final Map<Integer,int[]> scriptsPorVersion,
			final String nombreNodo
			) throws SQLException  {
		SQLiteUtil.executeTransaccion(db, new Command1<SQLiteDatabase>() {				
			@Override
			public void execute(SQLiteDatabase db) throws Exception {			
				for(int v=oldVersion+1; v<=newVersion; v++) {
					int scripts[] = scriptsPorVersion.get(v);
					if(scripts!=null) {
						for(int s : scripts) {
							SQLiteUtil.ejecutarRaw(context, db, s, nombreNodo);
						}
					}
				}
			}
		});		
	}
	
	public static WhereSql getObjetoWhere(SQLiteDatabase db, String nombreTabla, Registro reg) 
			throws SQLException {
		String[] columnasClave = getColumnasClave(db, nombreTabla);
		WhereSql w = new WhereSql();
		for(String col: columnasClave) {
			ValorObject v = reg.getValor(col);
			if(v==null)
				throw new SQLException("La columna '"+col+"' no debe estar vacía");
			w.and(col+"=",v);
		}
		
		return w;
	}
	
	public static String getWhere(SQLiteDatabase db, String nombreTabla, Registro reg) 
			throws SQLException {
		return getObjetoWhere(db,nombreTabla,reg).getSql();
	}
	
	public static boolean existeRegistroByPrimaryKey(
			SQLiteDatabase db, 
			String nombreTabla,
			Registro reg) throws SQLException {
		Cursor cursor = null;
		try {			
			String where = getWhere(db,nombreTabla,reg);
			String sqlSelect = "select * from "
					+nombreTabla+" "
					+where;
			
			cursor = db.rawQuery(sqlSelect, null);
			return cursor.moveToNext(); 
					
		} finally {	
			if(cursor!=null) cursor.close();
			//SQLiteDatabase.releaseMemory();
		}
	}
	
	public static boolean existeRegistroByPrimaryKey(
			SQLiteOpenHelper openHelper, 
			String nombreTabla,
			Registro reg) throws SQLException {
		SQLiteDatabase db = openHelper.getReadableDatabase();
		try {
			return existeRegistroByPrimaryKey(db,nombreTabla,reg); 					
		} finally {	
			if(db!=null) db.close();
			//SQLiteDatabase.releaseMemory();
		}	
	}
	
	public static void update(SQLiteOpenHelper openHelper,		
			String nombreTabla,
			Registro regValores,
			Registro regWhere) throws SQLException {
		SQLiteDatabase db = openHelper.getWritableDatabase();
		try {
			update(db,nombreTabla,regValores,regWhere);
		} finally {
			if(db!=null) db.close();
		}
	}
	
	public static void update(SQLiteDatabase db,		
			String nombreTabla,
			Registro regValores,
			Registro regWhere) throws SQLException {
		Cursor cursor = null;
		try {
			String where = getWhere(db,nombreTabla,regWhere);
			String sqlSelect = "select * from "
					+nombreTabla+" "
					+where;
			cursor = db.rawQuery(sqlSelect, null);
			
			String sql = null;
			if(cursor.moveToNext()) { 
				UpdateSql u = new UpdateSql(nombreTabla,null);
				u.agregar(regValores);
				u.setWhere(where);
				sql = u.getSql();
			}
			
			if(sql!=null && !sql.isEmpty())
				db.execSQL(sql);
		} finally {
			if(cursor!=null) cursor.close();
		}
	}
	
	public static boolean existe(SQLiteOpenHelper openHelper, String nombreTabla, String where, String ... args) {
		SQLiteDatabase db = openHelper.getReadableDatabase();
		try {
			return existe(db,nombreTabla,where,args);
		} finally {	
			if(db!=null) db.close();
			//SQLiteDatabase.releaseMemory();
		}	
	}	
	
	public static boolean existe(SQLiteDatabase db, String nombreTabla, String where, String ... args) {
		Cursor cursor = null;
		try {
			String sqlSelect = "select * from "
					+nombreTabla+" "
					+where;
			
			cursor = db.rawQuery(sqlSelect, args);
			return cursor.moveToNext();
		}
		finally {
			if(cursor!=null) cursor.close();
		}
	}
	
	private static void saveOrUpdate(
			SQLiteOpenHelper openHelper, 
			String nombreTabla,			
			String[] columnasClave,
			Registro reg,
			boolean realizarUpdate,
			boolean lanzarExcepcionAlNoActualizar,
			OnSaveOrUpdateListener onSaveOrUpdateListener
			) throws SQLException {
		SQLiteDatabase db = openHelper.getWritableDatabase();
		try {
			saveOrUpdate(db,nombreTabla,columnasClave,reg,realizarUpdate,lanzarExcepcionAlNoActualizar,onSaveOrUpdateListener);		
		} finally {	
			if(db!=null) db.close();
			//SQLiteDatabase.releaseMemory();
		}	
	}
	
	public static void save(
			SQLiteDatabase db, 
			String nombreTabla,		
			Registro reg,		
			OnSaveOrUpdateListener onSaveOrUpdateListener
			) throws SQLException {
		
			
		InsertSql i = new InsertSql(nombreTabla);
		
		if(onSaveOrUpdateListener!=null)
			onSaveOrUpdateListener.onAntesInsert(db, reg);
		
		i.agregar(reg);
		String sql = i.getSql();	
		
		//System.out.println(sql);
		Log.d("SQL","SQL:"+sql);
		if(sql!=null && !sql.isEmpty())
			db.execSQL(sql);	
	}
	
	private static void saveOrUpdate(
			SQLiteDatabase db, 
			String nombreTabla,			
			String[] columnasClave,
			Registro reg,
			boolean realizarUpdate,
			boolean lanzarExcepcionAlNoActualizar,
			OnSaveOrUpdateListener onSaveOrUpdateListener
			) throws SQLException {
		Cursor cursor = null;
		try {
			String where = getWhere(db,nombreTabla,reg);
			String sqlSelect = "select * from "
					+nombreTabla+" "
					+where;
			
			cursor = db.rawQuery(sqlSelect, null);
			
			String sql = null;
			if(cursor.moveToNext()) {
				if(realizarUpdate) {					
					UpdateSql u = new UpdateSql(nombreTabla,columnasClave);
					
					if(onSaveOrUpdateListener!=null)
						onSaveOrUpdateListener.onAntesUpdate(db, reg);
					
					u.agregar(reg);
					u.setWhere(where);
					sql = u.getSql();
				}
				else {
					if(lanzarExcepcionAlNoActualizar) 
						throw new SQLException("Registro '"+nombreTabla+"' ya existe: "+where);
				}
			}
			else {
				InsertSql i = new InsertSql(nombreTabla);
				
				if(onSaveOrUpdateListener!=null)
					onSaveOrUpdateListener.onAntesInsert(db, reg);
				
				i.agregar(reg);
				sql = i.getSql();
			}			

			if(sql!=null && !sql.isEmpty())
				db.execSQL(sql);			
		} finally {	
			if(cursor!=null) cursor.close();
		}	
	}
	
		
	public static void saveOrUpdate(SQLiteOpenHelper openHelper,		
			String nombreTabla,
			Registro reg,
			OnSaveOrUpdateListener onSaveOrUpdateListener
			) throws SQLException {
		String [] columnasClave = SQLiteUtil.getColumnasClave(openHelper, nombreTabla);
		saveOrUpdate(openHelper,nombreTabla,columnasClave,reg,onSaveOrUpdateListener);
	}
	
	public static void saveOrUpdate(SQLiteDatabase db,		
			String nombreTabla,
			Registro reg,
			OnSaveOrUpdateListener onSaveOrUpdateListener
			) throws SQLException {
		String [] columnasClave = SQLiteUtil.getColumnasClave(db, nombreTabla);
		saveOrUpdate(db,nombreTabla,columnasClave,reg,onSaveOrUpdateListener);
	}
	
	public static void saveOrUpdate(SQLiteOpenHelper openHelper,		
			String nombreTabla,
			String[] columnasClave,
			Registro reg,
			OnSaveOrUpdateListener onSaveOrUpdateListener
			) throws SQLException {
		saveOrUpdate(openHelper,nombreTabla,columnasClave,reg,true,false,onSaveOrUpdateListener);
	}
	
	public static void saveOrUpdate(SQLiteDatabase db,		
			String nombreTabla,
			String[] columnasClave,
			Registro reg,
			OnSaveOrUpdateListener onSaveOrUpdateListener
			) throws SQLException {
		saveOrUpdate(db,nombreTabla,columnasClave,reg,true,false,onSaveOrUpdateListener);
	}
	
	public static void save(SQLiteOpenHelper openHelper, 
			String nombreTabla,			
			Registro reg) throws SQLException {
		String[] columnasClave = SQLiteUtil.getColumnasClave(openHelper, nombreTabla);
		save(openHelper,nombreTabla,columnasClave,reg);
	}
	
	public static void save(SQLiteOpenHelper openHelper, 
			String nombreTabla,
			String[] columnasClave,
			Registro reg) throws SQLException {
		saveOrUpdate(openHelper,nombreTabla,columnasClave,reg,false,false,null);
	}
	
	public static void saveOrThrow(SQLiteOpenHelper openHelper, 
			String nombreTabla,			
			Registro reg) throws SQLException {
		String[] columnasClave = SQLiteUtil.getColumnasClave(openHelper, nombreTabla);
		saveOrThrow(openHelper,nombreTabla,columnasClave,reg);
	}
	
	public static void saveOrThrow(SQLiteOpenHelper openHelper, 
			String nombreTabla,
			String[] columnasClave,
			Registro reg) throws SQLException {
		saveOrUpdate(openHelper,nombreTabla,columnasClave,reg,false,true,null);
	}
	
	/*
	public static void insert_update(SQLiteOpenHelper openHelper,
			RegistroXml reg,
			String[] columnasClave) throws SQLException {
	}*/
	
	public static void delete(SQLiteOpenHelper openHelper, String nombreTabla, Registro r) 
			throws Exception {
		delete(openHelper,nombreTabla,r,null);
		/*
		SQLiteDatabase db = openHelper.getWritableDatabase();
		try {
			String sql = "delete from "+nombreTabla+" "+getWhere(db, nombreTabla, r);
			
			//http://stackoverflow.com/questions/13641250/sqlite-delete-cascade-not-working
			executeUpdate(openHelper,sql,true);	
		}	
		finally {	
			if(db!=null) db.close();
		}
		*/
	}
	
	public static void delete(SQLiteOpenHelper openHelper, final String nombreTabla, final Registro r, final Command1<SQLiteDatabase> comando) 
			throws Exception {
		executeTransaccion(openHelper,new Command1<SQLiteDatabase>() {				
			@Override
			public void execute(SQLiteDatabase db) throws Exception {
				//http://stackoverflow.com/questions/13641250/sqlite-delete-cascade-not-working
				db.execSQL("PRAGMA foreign_keys = ON");//activa para borrar en cascada	
				
				String sql = "delete from "+nombreTabla+" "+getWhere(db, nombreTabla, r);						
				db.execSQL(sql);
				
				if(comando!=null)
					comando.execute(db);					
			}
		});
	}
	
	//public static void executeDelete(SQLiteOpenHelper openHelper, String sql) {
	//	executeUpdate(openHelper,sql,true);
	//}
	
	public static void executeUpdate(SQLiteOpenHelper openHelper, String sql, String ... args) {
		executeUpdate(openHelper,sql,false, args);
	}
	
	private static void executeUpdate(SQLiteOpenHelper openHelper, String sql, boolean pragma_fk, String ... args) {
		if(sql==null || sql.trim().isEmpty())
			return ;
		
		SQLiteDatabase db = openHelper.getWritableDatabase();
		if(pragma_fk)
			db.execSQL("PRAGMA foreign_keys=ON");
		
		try {
			db.execSQL(sql,args);
		} finally {			
			if(db!=null) db.close();
		}
	}
	
	
	public static void executeTransaccion(SQLiteDatabase db, Command1<SQLiteDatabase> comando) throws SQLException {		
		db.beginTransaction();//en MODO EXCLUSIVO
		try {
			comando.execute(db);
			db.setTransactionSuccessful();			
		}
		catch(Exception ex) {
			throw new SQLException(ex);
		}
		finally {		
			db.endTransaction();//commit si es seteado Successful, sino hace rollback			
		}
	}
	
	public static void executeTransaccion(SQLiteOpenHelper openHelper, Command1<SQLiteDatabase> comando) throws SQLException {
		SQLiteDatabase db = openHelper.getWritableDatabase();
		try {
			executeTransaccion(db,comando);
		}
		finally {
			if(db!=null) db.close();
			SQLiteDatabase.releaseMemory();
		}
	}
	
	public static void executeUpdateTransaccional(SQLiteOpenHelper openHelper, final String[] sqls) throws SQLException {
		executeTransaccion(openHelper,new Command1<SQLiteDatabase>() {			
			@Override
			public void execute(SQLiteDatabase db) {
				for(String sql : sqls) {
					db.execSQL(sql);
				}
			}
		});
	}
	
	public static void executeQuery(SQLiteOpenHelper openHelper, String sql, Command1<Cursor> operador, String ... args) throws SQLException {
		SQLiteDatabase db = openHelper.getReadableDatabase();
		try {
			executeQuery(db,sql,operador,args);
		}
		catch(Exception ex) {
			throw new SQLException(ex);
		}
		finally {
			if(db!=null) db.close();
		}
	}
	
	public static void executeQuery(SQLiteDatabase db, String sql, Command1<Cursor> operador, String ... args) throws SQLException {
		Cursor cursor = null;
		try {
			//if(args.length==0)
				//cursor = db.rawQuery(sql, null);
			cursor = db.rawQuery(sql, args);
			while(cursor.moveToNext()) {
				operador.execute(cursor);
			}
		}
		catch(Exception ex) {
			throw new SQLException(ex);
		}
		finally {			
			if(cursor!=null) cursor.close();
		}
	}
	
	public static boolean queryTieneResultados(SQLiteOpenHelper openHelper, String sql, String ... args) throws SQLException {
		SQLiteDatabase db = openHelper.getReadableDatabase();
		Cursor cursor = null;
		try {
			cursor = db.rawQuery(sql, args);
			return cursor.moveToNext();
		}
		catch(Exception ex) {
			throw new SQLException(ex);
		}
		finally {			
			if(cursor!=null) cursor.close();
			if(db!=null) db.close();
		}
	}
	
	public static Object executeQueryUnaVez(SQLiteDatabase db, String sql, CommandSQLite comando, String ... args) throws SQLException {
		Cursor cursor = null;
		try {
			cursor = db.rawQuery(sql, args);
			if(cursor.moveToNext()) {
				return comando.execute(cursor);
			}
		}
		catch(Exception ex) {
			throw new SQLException(ex);
		}
		finally {			
			if(cursor!=null) cursor.close();
		}
		
		return null;
	}
	
	public static Object executeQueryUnaVez(SQLiteOpenHelper openHelper, String sql, CommandSQLite comando, String ... args) throws SQLException {
		SQLiteDatabase db = openHelper.getReadableDatabase();		
		try {			
			return executeQueryUnaVez(db,sql,comando,args);
		}
		finally {			
			if(db!=null) db.close();
		}
	}
	
	public static void ejecutarRaw(Context context, SQLiteDatabase db, int rawID, String nodo) throws ParserConfigurationException, SAXException, IOException {
		String sql;		
		DocumentBuilder dbuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		InputStream in = context.getResources().openRawResource(rawID);			
		Document doc = null;
		doc = dbuilder.parse(in, null);		
		NodeList statements = doc.getElementsByTagName(nodo);
		//NodeList statements = doc.getChildNodes();
		for (int i=0; i<statements.getLength(); i++) {
			sql = statements.item(i).getChildNodes().item(0).getNodeValue();
			db.execSQL(sql);		
		}
	}
	
	/*
	public static void ejecutarRaw_codificar(Context context, SQLiteDatabase db, int rawID, String nodo) throws ParserConfigurationException, SAXException, IOException {
		String sql;		
		DocumentBuilder dbuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		InputStream in = context.getResources().openRawResource(rawID);			
		Document doc = null;
		doc = dbuilder.parse(in, null);		
		NodeList statements = doc.getElementsByTagName(nodo);
		//NodeList statements = doc.getChildNodes();
		for (int i=0; i<statements.getLength(); i++) {
			sql = statements.item(i).getChildNodes().item(0).getNodeValue();
			db.execSQL(SqlUtil.codificarString(sql));		
		}
	}*/

	public static BigDecimal getBigDecimal(Cursor cursor, String columna) {
		//BD: 999999.9 numeric(7,1)
		//cursor.getString() --> 1e+06
		//cursor.getDouble() --> 999999.9 
		return new BigDecimal(cursor.getDouble(cursor.getColumnIndex(columna)));
	}

	/*
	 * NOTA: cursor.getColumnIndex() necesita el nombre exacto que coincida en mayusculas y minusculas
	 */
	public static String getString(Cursor cursor, String columna) {
		return cursor.getString(cursor.getColumnIndex(columna));
	}

	public static int getInt(Cursor cursor, String columna) {
		return cursor.getInt(cursor.getColumnIndex(columna));
	}
	
	public static Integer getInteger(Cursor cr, String columna) {
		String v = getString(cr,columna);
		return v!=null ? Integer.parseInt(v) :null;
	}
	
	public static Boolean getBoolean(Cursor cursor, String columna) {		
		int indiceColumna = cursor.getColumnIndex(columna);
		String s = cursor.getString(indiceColumna); 
		if(s==null)
			return null;
		
//		if(s.equalsIgnoreCase("true"))
//			return Boolean.TRUE;		
//		if(s.equalsIgnoreCase("false"))
//			return Boolean.FALSE;
		
		int v = StringUtil.StringtoInt(s);	
		//v = cursor.getInt(indiceColumna);
		return v>0;
	}

	public static boolean SDCardEncontrado() {
    	return Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED);
    }
	
    @SuppressLint("NewApi")
	public static void copyDatabaseToSdCardAPI14(
    		SQLiteOpenHelper helper, 
    		Context context, 
    		File databaseSdCardAbsoluteFile,
    		boolean crearDirectorioDestinoSiNoexiste) throws Exception {	
    	copyDatabaseToSdCard(helper,context,databaseSdCardAbsoluteFile,helper.getDatabaseName(),crearDirectorioDestinoSiNoexiste);
    }
	
	/*
	 * Se necesita en el Manifest:
	 * <uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
	 */	
	public static void copyDatabaseToSdCard(
			SQLiteOpenHelper helper, 
			Context context, 
			File databaseSdCardAbsoluteFile, 
			String databasename, boolean crearDirectorioDestinoSiNoexiste) throws Exception {
		//Log.e("Databasehealper", "********************************");	   
		
		if(!SDCardEncontrado()) {
            Toast.makeText(context ,"Sd card externo no encontrado", Toast.LENGTH_LONG).show();
        }
		
		if(crearDirectorioDestinoSiNoexiste) {
			if(databaseSdCardAbsoluteFile.isDirectory() && !databaseSdCardAbsoluteFile.exists())
				databaseSdCardAbsoluteFile.mkdirs();
		}
		
		File databaseActual = context.getDatabasePath(databasename);
    	File databaseBackup = new File(databaseSdCardAbsoluteFile,databasename+".db");
		
		//Aplicacion.logd("Database Actual: "+databaseActual);		
	    try {	    	
	    	//ejemplo:  /data/data/com.kpbird.sqldemo/databases/mydatabase.db
	        File f1 = databaseActual;	        
	        if (f1.exists()) {		 
	        	//Aplicacion.logd("Creando Backup: "+databaseBackup);
	        	File f2 = databaseBackup;		
	            f2.createNewFile();		
	            InputStream in = new FileInputStream(f1);		
	            OutputStream out = new FileOutputStream(f2);		
	            byte[] buf = new byte[1024];		
	            int len;		
	            while ((len = in.read(buf)) > 0) {		
	                out.write(buf, 0, len);		
	            }		
	            in.close();		
	            out.close();		
	        }		
	       
	        Toast.makeText(context ,"Se creó "+databaseBackup, Toast.LENGTH_LONG).show();
	    } catch (FileNotFoundException ex) {		
	    	throw new Exception("Directorio especificado no encontrado",ex);
	        //System.out.println(ex.getMessage() + " in the specified directory.");		
	        //System.exit(0);		
	    } catch (IOException e) {	
	    	StringBuffer sb = new StringBuffer();
	    	sb.append("No se pudo copiar la base de datos");
	    	sb.append("Origen=" + databaseActual);
	    	sb.append("Destino=" + databaseBackup);
	    	throw new Exception(sb.toString(),e);
	        //e.printStackTrace();		
	        //System.out.println(e.getMessage());		
	    }	    
	
	   
	    //Log.e("Databasehealper", "********************************");	
	}
	
	/*
	public static void copyDatabaseToSdCard(
			SQLiteOpenHelper helper, 
			Context context, 
			String databaseSdCardAbsolutePath, 
			String databasename, boolean crearDirectorioDestinoSiNoexiste) throws Exception {		
	    	
    }*/
	
	/**
	 * Reemplaza la BD de la aplicacion por un archivo de BD ubicado en @rutaBDOrigen
	 * @param rutaBDOrigen Ej "/ENAHO/bd/enaho2015_desarrollo.db"
	 * @param nombreBDAplicacion Ej "enaho2015_desarrollo.db"
	 * @throws IOException 
	 */
	public static void recuperarBD(Context context, String rutaBDOrigen, String nombreBDAplicacion) throws IOException  {
		File f = new File(rutaBDOrigen);
		String rutaBD = context.getDatabasePath(nombreBDAplicacion).getAbsolutePath();
        File dst = new File(rutaBD);
		recuperarBD(context,f,dst);
	}
	
	public static void recuperarBD(Context context, File fOrigen, File fDestino) throws IOException  {
        if (fOrigen.exists()) {    
            try {
                if (fDestino.exists()) {
                	fDestino.delete();
                }
                fDestino.createNewFile();
            } catch (IOException e) {
                Log.e("IOException", "exception en el metodo createNewFile()");
            }
            Log.e("Backup", fOrigen.getAbsolutePath());
            FileUtil.copy(fOrigen, fDestino);
        }
        else {
        	Toast.makeText(context, "Error al ubicar la BD de backup", Toast.LENGTH_LONG).show();
            //Toast.msgBox(this, ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_LONG);
        }
	}
	
	public static String cursorToString(Cursor cr) {
		int n = cr.getColumnCount();
		StringBuilder sb = new StringBuilder();
		for(int i=0; i<n; i++) {
			sb.append(cr.getColumnName(i)+"="+cr.getString(i)+" ");
		}
		return sb.toString();
		//String s = sb.toString();
	}
	
	
}
