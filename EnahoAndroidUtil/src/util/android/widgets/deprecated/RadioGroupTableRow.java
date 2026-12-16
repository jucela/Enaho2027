package util.android.widgets.deprecated;

import util.android.AndroidUtil;
import util.android.form.respuesta.deprecated.RadioGroupInput;
import util.form.respuesta.View1;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TableRow;

/**
*
* @author Ramón De la Cruz Lázaro
*/

@Deprecated
public class RadioGroupTableRow
extends TableRow
implements View1
{
	
	private final RadioGroupInput input;
	
	public RadioGroupTableRow(Context context, AttributeSet attrs) {
		super(context, attrs);
		input = new RadioGroupInput(this);
	}

	@Override
	public void setLayoutParams(android.view.ViewGroup.LayoutParams params) {
		super.setLayoutParams(params);		
		try {
			input.agregarButtonsFromViewGroup();
		} catch (Exception e) {
			AndroidUtil.mostrarExcepcionEnToast(getContext(), e);
		}		
	}

	public RadioGroupInput getInput() {
		return input;
	}		
	
}
