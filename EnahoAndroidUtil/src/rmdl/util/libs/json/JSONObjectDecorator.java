package rmdl.util.libs.json;

import java.util.AbstractMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import rmdl.util.base.patron.estructural.decorator.DecoratorObjectBase;

public class JSONObjectDecorator 
extends DecoratorObjectBase<JSONObject>
//implements Iterable<JSONObjectDecorator>
{

	private List<Map.Entry<String,Object>> hijos;
	
	public JSONObjectDecorator(Object json) {
		super((JSONObject)json);
	}
	
	public JSONObjectDecorator(JSONObject json) {
		super(json);
	}
	/*
	
	public final Iterable<Map.Entry<String,Object>> getIterableObject() {
		//return getComponente().toMap().entrySet();		
		return new Iterable<Map.Entry<String,Object>>() {			
			@Override
			public Iterator<Map.Entry<String, Object>> iterator() {
				
				final Iterator<String> it = getComponente().keys();
				
				return new Iterator<Map.Entry<String, Object>>() {
					
					@Override
					public Map.Entry<String, Object> next() {
						String key = it.next();
						Object obj = getComponente().get(key);
						return new AbstractMap.SimpleEntry<String, Object>(key,obj);
					}
					
					@Override
					public boolean hasNext() {
						return it.hasNext();
					}
				};
			}
		};
	}
	
	public final Iterable<Map.Entry<String,String>> getIterableString() {
		return new IterableAToBAdapter<Map.Entry<String,Object>,Map.Entry<String,String>>(getIterableObject()){
			@Override
			protected Map.Entry<String,String> toB(Map.Entry<String,Object> a) {				
				Object obj = a.getValue();
				String valor = obj==null?null:obj.toString();
				return new AbstractMap.SimpleEntry<String, String>(a.getKey(),valor);
			}};			
	}
	
	
	public void iterarObjectsNoNulos(OnIterarJsonListener listener) throws Exception {
		for(Map.Entry<String,Object> e : getIterableObject()) {
			Object obj = e.getValue();
			if(obj!=null)
				listener.onIterar(e.getKey(),obj);
		}
	}
	
	public void iterarObjects(OnIterarJsonListener listener) throws Exception {
		for(Map.Entry<String,Object> e : getIterableObject()) {
			Object obj = e.getValue();
			listener.onIterar(e.getKey(),obj);
		}
	}
	
	public void iterarStrings(OnIterarJsonStringListener listener) throws Exception {
		for(Map.Entry<String,String> e : getIterableString()) {
			listener.onIterar(e.getKey(),e.getValue());
		}
	}
	
	public void iterarStringsNoNulos(OnIterarJsonStringListener listener) throws Exception {
		for(Map.Entry<String,String> e : getIterableString()) {
			String v = e.getValue();
			if(v!=null)
				listener.onIterar(e.getKey(),v);
		}
	}
	*/
	public String getString(String key, String valorPorDefecto) throws JSONException {
		if(getComponente().opt(key)==null)
			return valorPorDefecto;		
		return getComponente().getString(key);
	}
	
	public boolean getBoolean(String key, boolean valorPorDefecto) throws JSONException {
		if(getComponente().opt(key)==null)
			return valorPorDefecto;		
		return getComponente().getBoolean(key);
	}
	
	public Integer getInteger(String key, Integer valorPorDefecto) throws JSONException {
		if(getComponente().opt(key)==null)
			return valorPorDefecto;		
		return getComponente().getInt(key);
	}


	public JSONArray getJSONArray(String key) throws JSONException {
		if(getComponente().opt(key)==null)
			return new JSONArray();
		return getComponente().getJSONArray(key);
	}
	
	public Map.Entry<String,String> getEntryString(String nombre) {
		Map.Entry<String,Object> e = getEntry(nombre);
		if(e!=null) {
			Object obj = e.getValue();
			return new AbstractMap.SimpleEntry<String, String>(nombre, obj!=null ? obj.toString() : null);
		}
		return null;
	}
	
	public Object get(String nombre) {
		return getComponente().opt(nombre);//opt es un get sin excepcion
	}
	
	public Map.Entry<String,Object> getEntry(String nombre) {
		Object obj = get(nombre);
		if(obj==null) {
			obj = get(nombre.toUpperCase());
		}
		if(obj==null) {
			obj = get(nombre.toLowerCase());
		}
		if(obj==null)
			return null;
		return new AbstractMap.SimpleEntry<String, Object>(nombre,obj);
	}
	
//	public Map.Entry<String,Object> getEntry(int i) {
//		if(hijos==null) {
//			hijos = new ArrayList<Map.Entry<String,Object>>();
//			for(Map.Entry<String,Object> e : getIterableObject()) {
//				hijos.add(e);
//			}
//		}
//		return hijos.get(i);
//	}
	
	public JSONObject getJSONObject(String nombre) {
		Map.Entry<String,Object> e = getEntry(nombre);
		if(e!=null) {
			return (JSONObject) e.getValue();
		}
		return null;
	}
	/*
	public JSONObject getJSONObject(int iConjuntoDatos) {
		Map.Entry<String,Object> e = getEntry(iConjuntoDatos);
		if(e!=null) {
			return (JSONObject) e.getValue();
		}
		return null;
	}	

	
	public void escribir(OutputStream os) {
		new StringDecorator(getComponente().toString()).escribir(os);
	}

	@Override
	public Iterator<JSONObjectDecorator> iterator() {
		return new IterableAToBAdapter<Map.Entry<String, Object>,JSONObjectDecorator>(getComponente().toMap().entrySet()){
			@Override
			protected JSONObjectDecorator toB(Map.Entry<String, Object> a) {				
				return new JSONObjectDecorator(a.getValue());
			}}.iterator();
	}
	*/
}
