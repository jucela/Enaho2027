package util.android.form.respuesta;

import android.widget.DatePicker;
import android.widget.TimePicker;

public class DateTimePickerInput 
extends AbstractInputAndroid2<DatePickerInput,TimePickerInput,DateTimePickerInput>
{
	private final DatePickerInput fechaInput;
	private final TimePickerInput horaInput;

	public DateTimePickerInput(DatePicker dp, TimePicker tp) {
		this.fechaInput = new DatePickerInput(dp);
		this.horaInput = new TimePickerInput(tp);
	}
	
	@Override
	public DatePickerInput getInput1() {
		return fechaInput;
	}

	@Override
	public TimePickerInput getInput2() {
		return horaInput;
	}
	
	@Override
	protected void soloLimpiar() throws Exception {
		
	}

	
}
