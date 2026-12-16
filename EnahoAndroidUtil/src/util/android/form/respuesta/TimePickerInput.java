package util.android.form.respuesta;

import android.widget.TimePicker;

public class TimePickerInput 
extends AbstractInputAndroid1<TimePicker,TimePickerInput>
{

	public TimePickerInput(TimePicker view) {
		super(view);
	}

	@Override
	public String getValor() {		
		TimePicker tp = getView();
		return tp.getCurrentHour()+":"+tp.getCurrentMinute();
	}

	@Override
	public void soloSetValor(String valor) {
	}

	@Override
	protected void soloLectura(boolean soloLectura) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void soloLimpiar() throws Exception {
		
	}

	
}
