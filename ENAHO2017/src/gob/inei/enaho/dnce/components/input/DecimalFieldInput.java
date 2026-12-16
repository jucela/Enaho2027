package gob.inei.enaho.dnce.components.input;

import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho2027.R;
import util.android.form.respuesta.DecimalTextInput;

/**
 * 
 * @author Rdelacruz
 *
 */
public class DecimalFieldInput
extends DecimalTextInput
//extends AbstractInputAndroid1<DecimalField,DecimalFieldInput>
{

	public DecimalFieldInput(DecimalField df) {
		super(df);
		setDecimales(df.getDecimales());
	}
	
	@Override
	protected void setOnFocusChangeListener() {
		getView().setTag(R.id.onFocusChangeListenerInicio, this);
	}
	
	@Override
	public final int getDecimales() {		
		return getView().getDecimales();
	}
	
	@Override
	public final DecimalFieldInput setDecimales(int decimales) {
		getView().setDecimales(decimales);
		return (DecimalFieldInput) super.setDecimales(decimales);
	}

	@Override
	protected void soloLectura(boolean soloLectura) {
		getView().setReadOnly(soloLectura); 
	}
		
	public void onSetRelevancia(boolean relevancia) {
		Util.lockView(getView().getContext(), !relevancia, getView());
		
		if(getView().isReadOnly())
			getView().readOnly();
	}
	
	@Override
	public DecimalField getView() {
		return (DecimalField) super.getView();
	}
	
}
