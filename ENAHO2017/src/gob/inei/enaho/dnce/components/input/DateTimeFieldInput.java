package gob.inei.enaho.dnce.components.input;

import java.util.Date;

import gob.inei.dnce.components.DateTimeField;
import util.android.form.respuesta.DateTimeInput;

/**
 * 
 * @author Rdelacruz
 *
 */
public class DateTimeFieldInput 
extends DateTimeInput
{

	public DateTimeFieldInput(DateTimeField textView) {
		super(textView);
		
		if(textView.isReadOnly()) {
			soloLectura(true);
		}
	}
	
	@Override
	protected void setOnTouchListener() {
		getView().setOnTouchListenerAlterno(this);
	}

	@Override
	public DateTimeField getView() {
		return (DateTimeField)super.getView();
	}
	
	@Override
	public DateTimeInput setValor(Date fecha) throws Exception {
		super.setValor(fecha);
		getView().setValue(fecha);
		return this;
	}
		
}
