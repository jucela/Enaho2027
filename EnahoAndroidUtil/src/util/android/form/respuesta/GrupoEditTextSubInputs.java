package util.android.form.respuesta;

import java.util.HashMap;
import java.util.Map;

import util.form.respuesta.Input1;

public class GrupoEditTextSubInputs 
{

	private EditTextSubInputs ultimoSubInputs = null;
	private final Map<String,EditTextSubInputs> mapSubInputs;
	private final Input1 input;

	public GrupoEditTextSubInputs(Input1 input) {
		this.input = input;
		mapSubInputs = new HashMap<String, EditTextSubInputs>();
	}
	
	public void onCambioValor(String key) {
		EditTextSubInputs in = mapSubInputs.get(key);
		if(in!=null) {
			in.setRelevancia(input.isRelevante());//la misma relevancia que su padre
			ultimoSubInputs = in;
		}
		else {
			if(ultimoSubInputs!=null)
				ultimoSubInputs.setRelevancia(false);
			
			ultimoSubInputs = null;
		}
	}
	
	public EditTextSubInputs getSubInputs(String key) {
		EditTextSubInputs in = mapSubInputs.get(key);
		if(in==null) {
			in = new EditTextSubInputs(key,input,null);			
			mapSubInputs.put(key, in);
		}
		return in;
	}	
	
	public EditTextInput getOtroByKey(String key) {
		return mapSubInputs.get(key).getInOTRO();
	}
	
	
}
