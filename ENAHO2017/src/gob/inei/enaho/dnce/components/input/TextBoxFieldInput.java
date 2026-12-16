package gob.inei.enaho.dnce.components.input;

import gob.inei.dnce.components.TextBoxField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho2027.R;
import util.android.form.respuesta.EditTextInput;


/**
 * 
 * @author Rdelacruz
 *
 */
public abstract class TextBoxFieldInput<T extends TextBoxField>
extends EditTextInput
//extends AbstractInputAndroid1<TextField,TextFieldInput>
{

	public TextBoxFieldInput(T tf) {		
		super(tf);
		cambiarColorActual(getView());
	}
	
	@Override
	protected final void setOnFocusChangeListener() {
		getView().setTag(R.id.onFocusChangeListenerInicio, this);
	}
	
	protected void cambiarColorActual(T view) {
		
	}

	@Override
	protected void soloLectura(boolean soloLectura) {
		getView().setReadOnly(soloLectura);
		cambiarColorActual(getView());
	}

	@Override
	protected void onSetRelevancia(boolean relevancia) {
		T view = getView();
		Util.lockView(view.getContext(), !relevancia, view);
		
		if(view.isReadOnly()) {
			soloLectura(true);
		}
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public final T getView() {
		return (T) super.getView();
	}
	

	
}
