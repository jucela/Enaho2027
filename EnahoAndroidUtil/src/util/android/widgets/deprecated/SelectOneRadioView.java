package util.android.widgets.deprecated;

import util.android.form.respuesta.deprecated.RadioGroupInput;
import util.android.widgets.AbstractView1;

import com.androidutil.R;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RadioGroup;

/**
*
* @author Ramón De la Cruz Lázaro
*/

@Deprecated
public class SelectOneRadioView
extends AbstractView1<RadioGroupInput,SelectOneRadioView>
{
	
	public SelectOneRadioView(Context context, AttributeSet attrs) {
		super(context, attrs);
	}
	
	@Override
	protected RadioGroupInput crearInput_agregarVistas() {
		RadioGroup rg = (RadioGroup) View.inflate(getContext(), R.layout.radio_group, null);
				
		RadioGroupInput inRadioGroup = new RadioGroupInput(rg);
		//rg.setOnCheckedChangeListener(this);
		
		this.getLayoutRespuesta().addView(inRadioGroup.getView());
		return inRadioGroup;
	}
	
}
