package util.android.widgets.deprecated;

import util.android.form.respuesta.deprecated.CheckGroupInput;
import util.android.widgets.AbstractView1;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/**
*
* @author Ramón De la Cruz Lázaro
*/

@Deprecated
public class SelectMultipleCheckView
extends AbstractView1<CheckGroupInput,SelectMultipleCheckView>
{
	
	public SelectMultipleCheckView(Context context, AttributeSet attrs) {
		super(context, attrs);
	}
	
	@Override
	protected CheckGroupInput crearInput_agregarVistas() {
		LinearLayout ly = new LinearLayout(this.getContext()); 
		ly.setOrientation(LinearLayout.VERTICAL);		
		
		CheckGroupInput in = new CheckGroupInput(ly);
		
		this.getLayoutRespuesta().addView(in.getView());
		return in;
	}
	

}
