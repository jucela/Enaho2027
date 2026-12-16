package util.android.widgets;

import util.form.respuesta.Input2;
import util.form.respuesta.View2;

import android.content.Context;
import android.util.AttributeSet;

public abstract class AbstractView2<I extends Input2, V extends AbstractView2<I,V>> 
extends AbstractView<I,V>
implements View2
{

	public AbstractView2(Context context, AttributeSet attrs) {
		super(context, attrs);
	}
	
}
