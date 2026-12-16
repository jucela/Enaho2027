package util.android.form.respuesta;

import java.util.ArrayList;
import java.util.List;

import util.form.respuesta.Input1;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnSetRelevanciaListener;

public class EditTextSubInputs
implements OnSetRelevanciaListener
{
	private final String key;
	private final Input1 input;
	private final OnSetRelevanciaListener listenerRelevancia;
	
	private EditTextInput inOTRO;
	private final List<EditTextInput> subInputs;	

	public EditTextSubInputs(String key, Input1 input, OnSetRelevanciaListener listenerRelevancia) {
		this.key = key;
		this.input = input;
		this.listenerRelevancia = listenerRelevancia;
		subInputs = new ArrayList<EditTextInput>();		
	}
	
	
	public void setRelevancia(boolean relevancia) {
		for(EditTextInput in : subInputs) {
			in.setRelevancia(relevancia);
		}
	}
	
	@Override
	public boolean onPadreRelevanteSetHijoRelevante() throws Exception {	
		if(listenerRelevancia!=null)
			return listenerRelevancia.onPadreRelevanteSetHijoRelevante();
		return key.equals(input.getValor());
	}
	
	public void agregarEditText(String nombreInput, final EditTextInput in, final Input1Listener listener) throws Exception {
		//in.getView().setFocusable(true);
		//in.getView().setFocusableInTouchMode(true);
		
		in.setRequerido(true);
		in.setRelevancia(false);
		in.setOnSetRelevanciaListener(this);
		in.setSubInputListener(listener);
		
//		if(listener!=null) {
//			in.setOnGuardarListener(new ValorCommand1() {			
//				@Override
//				public void execute(String valor) throws Exception {
//					listener.onGuardar(valor);
//				}
//			});
//			in.setOnPadreCambioValorListener(new OnSetValorListener() {			
//				@Override
//				public void onSetValor() throws Exception {
//					in.setValor(listener.onSetValor());
//				}
//			});
//		}		
		
		in.setSubInputListener(listener);
		
		//input.getSubInputs().agregar(nombreInput,in);
		input.agregar(nombreInput,in);
		
		
		subInputs.add(in);
	}
	
	public void agregarOtro(String nombreInputOtro, EditTextInput inOtro, final Input1Listener listenerOtro) throws Exception {		
		inOtro.getView().setHint("(ESPECIFIQUE)");	
		inOtro.setSoloTexto();//para que acepte solo literales
		agregarEditText(nombreInputOtro, inOtro, listenerOtro);
		inOTRO = inOtro;
		
		inOtro.setMensajeRequerido("Especifique la pregunta '$' - Otros");
		//inOtro.setMissing(null);
	}

	public EditTextInput getInOTRO() {
		return inOTRO;
	}
	
}
