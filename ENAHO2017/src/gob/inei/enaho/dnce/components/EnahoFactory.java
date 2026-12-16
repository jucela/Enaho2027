package gob.inei.enaho.dnce.components;

import gob.inei.dnce.components.TextField;
import android.content.Context;

public class EnahoFactory {
	
	
	
	//PATRON SINGLETON
	public static final EnahoFactory instancia = new EnahoFactory();
	
	private EnahoFactory() {
		
	}
	
	public static EnahoFactory getInstance() {
		return instancia;
	}
	//////////////////////
	
	public TextField crearTxtOtroRadioGroup(Context context, int altoComponente, Integer anchoComponente) {
		return new TextField(context).maxLength(TextField.LONGITUD_MAXIMA_OTRO).size(altoComponente+60, anchoComponente==null? 500 : anchoComponente);		
	}
	
	public TextField crearTxtOtroCheckGroup(Context context, int altoComponente) {
		return new TextField(context).maxLength(TextField.LONGITUD_MAXIMA_OTRO).size(altoComponente+10, 500);		
	}		
}
