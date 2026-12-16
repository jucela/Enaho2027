package gob.inei.enaho.dnce.components.input;

import gob.inei.dnce.components.TextBoxField;
import gob.inei.dnce.components.TextField;

/**
 * 
 * @author Rdelacruz
 *
 */
public class TextFieldInput
extends TextBoxFieldInput<TextField>
{

	public TextFieldInput(TextField tf) {		
		super(tf);
	}
	
	@Override
	protected void cambiarColorActual(TextField view) {
		TextFieldInput.cambiarColor(view);
	}
	
	public static void cambiarColor(TextBoxField tf) {
		tf.setTextAutomatico(tf.isReadOnly());
		/*
		if(tf.isReadOnly()) {
			int c = R.color.celesteclarito;
			getView().setBackgroundColor(c);
		}
		*/
	}
	
	@Override
	public final TextFieldInput setSoloTexto() {
		getView().soloTexto();
		return this;
	}
	
}
