package gob.inei.enaho.http;

import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class HttpParams {
//	private Map<String,String> values = new HashMap<String,String>();
//
//    public void put(String key, Object value){
//
//        values.put(key,value == null ? "" : String.valueOf(value));
//    }
//
//    public Map<String,String> toMap(){
//        return values;
//    }
	private Map<String, Object> params = new LinkedHashMap<String, Object>();
	
	public void put(String key, Object value) {
		params.put(key, value);
	}
	
	public Map<String, Object> toObjectMap() {
	    return params;
	}
	
	public Map<String, String> toMap() {
	    Map<String, String> map = new LinkedHashMap<String, String>();

	    for (Map.Entry<String, Object> e : params.entrySet()) {
	        Object value = e.getValue();
	        if (value == null) {
	            map.put(e.getKey(), "");
	        } else if (value instanceof String) {
	            map.put(e.getKey(), (String) value);
	        } else {
	            map.put(e.getKey(), String.valueOf(value));
	        }
	    }
	    return map;
	}
	
	public boolean hasFiles() {
	    for (Object value : params.values()) {
	        if (value instanceof File)
	            return true;

	        if (value instanceof File[])
	            return true;
	    }
	    return false;
	}
}
