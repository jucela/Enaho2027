package gob.inei.dnce.components;

import gob.inei.dnce.annotations.FieldEntity;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.util.Log;

/**
 * char,varchar,datetime --> String
 * numeric --> BigDecimal
 * @author Rdelacruz
 *
 */
public class EntityWithoutID 
extends Entity
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@FieldEntity(ignoreField=true)
	private static String TAG = "EntityWithoutID";
	
	public boolean excluirField(String name) {		
		if("ID".equalsIgnoreCase(name))
			return true;
		return false;
	}
	
	public Field getDeclaredField(String campo_minuscula) {
		Field[] fields = getAllFields();
		for(Field f : fields) {
			if(f.getName().equals(campo_minuscula))
				return f;
		}
		return null;
	}
	
	protected Field[] getAllFields(){
		Field[] campos = this.getClass().getDeclaredFields();
		Field[] camposPadre1 = getFatherFields(this.getClass());
		Field[] camposPadre2 = getFatherFields(this.getClass().getSuperclass());
		Field[] camposPadre3 = getFatherFields(this.getClass().getSuperclass().getSuperclass());
		
		List<Field> lista = new ArrayList<Field>();
		
		for (int i = 0; i < camposPadre3.length; i++) {
			agregar(lista,camposPadre3[i]);
		}		
		for (int i = 0; i < camposPadre2.length; i++) {
			agregar(lista,camposPadre2[i]);
		}
		for (int i = 0; i < camposPadre1.length; i++) {
			agregar(lista,camposPadre1[i]);
		}
		for (int i = 0; i < campos.length; i++) {
			agregar(lista,campos[i]);
		}
				
		//http://stackoverflow.com/questions/9572795/convert-list-to-array-in-java
		Field[] fieldsRetorno = new Field[lista.size()];
		return lista.toArray(fieldsRetorno);
	}
	
	private void agregar(List<Field> lista, Field field) {
		if(excluirField(field.getName()))
			return ;
		lista.add(field);
	}
	
	/*
	@Override
	protected Field[] getAllFields(){
		List<Field> lista = new ArrayList<Field>();
		
		Field[] fields = super.getAllFields();
		for(Field f: fields) {
			if("ID".equals(f.getName()))
				continue;
			
			lista.add(f);
		}	
		
		//http://stackoverflow.com/questions/9572795/convert-list-to-array-in-java
		Field[] fieldsRetorno = new Field[lista.size()];
		return lista.toArray(fieldsRetorno);
	}
	*/
	
	private Field[] getFatherFields(Class<?> clase) {
		Field[] fields = clase.getSuperclass().getDeclaredFields();
		return fields;
	}
	
	public String getValorString(String nombreCampo) throws Exception {
		Object valor = this.getValor(nombreCampo);
		return valor!=null ? valor.toString() : null;
	}

	@SuppressLint("DefaultLocale")
	public Object getValor(String nombreCampo) throws Exception {
		if(nombreCampo==null)
			return null;
		Field campo = this.getDeclaredField(nombreCampo.toLowerCase());						
		//Field campo = entity.getClass().getDeclaredField(nombreCampo.toLowerCase());	
		if(campo==null)
			throw new Exception("No se encontró el campo '"+nombreCampo+"'");
		return campo.get(this);
	}
	
	//RAMON
	@Override
	public Entity fillEntity(Cursor cursor, String[] campos) {
		Entity entity = super.fillEntity(cursor, campos);
		
		//Sobreescribiendo INTEGER.class
		if(cursor == null) return null;
		if(cursor.isBeforeFirst()) cursor.moveToNext();
		
		for(int i = 0; i < campos.length; i++){
			String campo = campos[i];
			try {
				//Log.d(TAG, "campo = " + campo);
				if (cursor.getColumnIndex(campo.toUpperCase())==-1) continue;
				
				Field field = entity.getAllFields(campo.toLowerCase());
				int col = cursor.getColumnIndex(campo.toUpperCase());
				if(field.getType() == Integer.class){
					String v = cursor.getString(col);
					entity.getAllFields(campo.toLowerCase()).set(entity, (v==null || v.trim().isEmpty()) ? null: cursor.getInt(col));
				}
			} catch (IllegalArgumentException e) {
				Log.d(TAG, e.getMessage());
			} catch (IllegalAccessException e) {
				Log.d(TAG, e.getMessage());
			} catch (NullPointerException e) {
				Log.d(TAG, campo + " es nulo");
			}			
		}		
		return entity;	
	}
}
