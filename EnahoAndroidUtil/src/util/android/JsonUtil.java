package util.android;

import org.json.JSONException;
import org.json.JSONObject;

import util.form.respuesta.Formulario;
import util.form.respuesta.Registro;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorListener;

public class JsonUtil {

	//public static String toJSON(List<ValorObject> valores) throws JSONException {
	public static String toJSON(Formulario f) throws Exception {
		RegistroImpl r = f.getRegistro();		
		return toJSON(r);
	}
	
	public static String toJSON(Registro r) throws Exception {
		final JSONObject json = new JSONObject();
		r.iterar(new ValorListener() {			
			@Override
			public void onIterarValor(String columna, String valor) throws JSONException {
				json.put(columna,valor);
			}
		});
		
		/*
		r.iterar(new Command1<ValorObject>() {			
			@Override
			public void execute(ValorObject v) throws Exception {
				String s = v.toString();
				//s = (s==null?"NULO":s); 
				json.put(v.getColumna(),s);
			}
		});
		*/
		return json.toString();
	}
}
