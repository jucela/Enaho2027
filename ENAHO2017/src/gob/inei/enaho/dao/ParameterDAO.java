package gob.inei.enaho.dao;

import gob.inei.dnce.dao.SQLiteDAO;
import gob.inei.enaho.model.entity.ParameterEntity;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class ParameterDAO extends SQLiteDAO {
	
	public static final String TABLA = "T_SISTEMA"; 

	public ParameterDAO(MyDatabaseHelper dbh) {
		super(dbh);
	}
	
	
	@SuppressLint("UseSparseArrays")
	public Map<Integer,ParameterEntity> getParameters() {
		Map<Integer,ParameterEntity> parameter = new HashMap<Integer,ParameterEntity>();
		ParameterEntity bean = new ParameterEntity();
		String[] campos = bean.getFieldsNames();
		SQLiteDatabase dbr = dbh.getReadableDatabase();		
		StringBuilder query = new StringBuilder();
		String camposSelect = getCamposSelect(Arrays.asList(campos));
		query.append("SELECT ").append(camposSelect).append(" ")
			.append("FROM ").append(TABLA).append(" ")
			.append("ORDER BY ID");		
		Cursor result = dbr.rawQuery(query.toString(), null);		
		while(result.moveToNext()){
			bean = new ParameterEntity();
			bean = (ParameterEntity)bean.fillEntity(result, campos);
			parameter.put(bean.id, bean);
		}		
		result.close();
		result = null;
		dbr.close();
		SQLiteDatabase.releaseMemory();
		return parameter;
	}
	
	public boolean saveOrUpdate(ParameterEntity bean) {
		return this.saveOrUpdate(bean, null);
	}
	
	public boolean saveOrUpdate(ParameterEntity bean, SQLiteDatabase dbTX) {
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
		
	public boolean executeQuery(String query, SQLiteDatabase dbTX) {
		if (dbTX == null) {
			dbTX = dbh.getWritableDatabase();
		}				
		if (query == null) {
			return true;
		}
		if (query.trim().length() == 0) {
			return true;
		}
		boolean result = true;
		try {
			dbTX.execSQL(query);
		} catch (Exception e) {
			result = false;
		}		
		SQLiteDatabase.releaseMemory();		
		return result;
	}
	
	public boolean executeQuery(String query) {			
		return this.executeQuery(query, null);
	}
}
