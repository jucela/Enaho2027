package util.android.widgets;

import util.form.respuesta.Input1;
import util.form.respuesta.View1;

import android.content.Context;
import android.util.AttributeSet;

public abstract class AbstractView1<I extends Input1, V extends AbstractView1<I,V>> 
extends AbstractView<I,V>
implements View1
{
	public AbstractView1(Context context, AttributeSet attrs) {
		super(context, attrs);
	}
	
}
