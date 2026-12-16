package gob.inei.enaho.dnce.components.input;


import gob.inei.dnce.components.IntegerField;

/**
 * 
 * @author Rdelacruz
 *
 */
public class IntegerFieldInput 
//extends EditTextInput
extends TextBoxFieldInput<IntegerField>
{

	public IntegerFieldInput(IntegerField tf) {
		super(tf);	
		
		setSoloLongitudMaxima(tf.getMaxLength());
	}
	
	@Override
	protected void cambiarColorActual(IntegerField view) {
		TextFieldInput.cambiarColor(view);
	}


	/*
	@Override
	public String getValor() {		
		return (String)getView().getText().toString();
	}
	
	@Override
	protected void soloSetValor(String valor) throws Exception {
		getView().setText(valor);//no usar porque no inicializa ComponentValue
		//getView().setValue(valor);
	}
	*/

	@Override
	public String validar(String valor) throws Exception {
		
		IntegerField tf = getView();
		tf.setValue(valor);//actualizando el valor
		
		if(tf.getMinValue()!=null && tf.getMaxValue()!=null)
			tf.verificarRangos();		
		
		if(!tf.isRangoOk())
			return tf.getMensajeRango();
		
		return super.validar(valor);
	}
	
//	@Override
//	public IntegerField getView() {
//		return (IntegerField) super.getView();
//	}
	
//	public void onSetRelevancia(boolean relevancia) {
//		Util.lockView(getView().getContext(), !relevancia, getView());
//		if(getView().isReadOnly())
//			getView().readOnly();
//	}
}
