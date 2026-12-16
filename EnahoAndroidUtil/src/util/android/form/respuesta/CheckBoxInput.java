package util.android.form.respuesta;

import com.androidutil.R;

import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnSetRelevanciaListener;

public class CheckBoxInput 
extends AbstractInputAndroid1<CheckBox, CheckBoxInput>
implements OnCheckedChangeListener, OnSetRelevanciaListener
{
	
	private boolean exclusivo;
	private final EditTextSubInputs editTextSubInputs;
	private boolean onCheckedHabilitado;
		
	public CheckBoxInput(CheckBox cb) {
		super(cb);		
		cb.setTag(R.id.input, this);
		
		setOnCheckedChangeListener();
		
		setRequeridoInicial(false);		
		editTextSubInputs = new EditTextSubInputs(null,this,this);
		exclusivo = false;
		onCheckedHabilitado = true;
	}
	
	protected void setOnCheckedChangeListener() {
		getView().setOnCheckedChangeListener(this);
	}
	
	@Override
	public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
		if(onCheckedHabilitado) {
			try {
				Input1 input = (Input1)buttonView.getTag(R.id.input);
				input.onCambioValor();
				
				if(!isChecked) {
					if(getOtro()!=null)
						getOtro().setRelevancia(false);
				}
			} catch (Exception e) {
				this.getContext().manejarExcepcion(e);
			}
		}
	}
	
	@Override
	protected void soloLimpiar() throws Exception {
		getView().setChecked(false);
	}
	
	//@Override
	//protected final void setRelevanciaSubInputs(boolean relevancia) throws Exception {
	//	super.setRelevanciaSubInputs(relevancia);//NUEVO		
	//	editTextSubInputs.setRelevancia(getView().isChecked());
	//}
		
	public void setValoresChecked(String valorChecked, String valorNoChecked) {
		view.setTag(valorChecked);
		setValorPorDefecto(valorNoChecked);
	}

	@Override
	public final String getValor() {
		return view.isChecked() ? getValorTag() : getValorPorDefecto();
	}
	
	public String getValorTag() {
		return view.getTag().toString();
	}

	public String getSoloEtiqueta() {
		String k = getValor();
		String texto = getView().getText().toString();
		texto = texto.substring(k.length()+1, texto.length());
		
		EditTextInput inOtro = editTextSubInputs.getInOTRO();
		if(inOtro!=null && inOtro.getValor()!=null)
			return texto+" "+inOtro.getValor();
		
		return texto;
	}
	
	@Override
	protected final void soloSetValor(String valor) {
		onCheckedHabilitado = false;
		
//		if(valor!=null && valor.equals(getValorTag()))
		if(valor.equals(getValorTag()))
			view.setChecked(true);
		else
			view.setChecked(false);	
		
		onCheckedHabilitado = true;
	}
	

	@Override
	protected void onCambioValor(String valor) throws Exception {		
		//La relevancia de los subinputs debe actualizarse, antes de notificarles el cambio de valor
		editTextSubInputs.setRelevancia(getView().isChecked());
		
		//Notificando cambio de valor. Tambien a los subinputs
		super.onCambioValor(valor);
		
		//Notificando cambio de valor al CheckGroup
		Input in = getInputPadre();		
		if(in instanceof CheckGroupInput) {
			CheckGroupInput inCG = (CheckGroupInput) in;
			//inCG.actualizarSpinner();			
			inCG.onCambioValor(this);
		}
		
		//editTextSubInputs.setRelevancia(getView().isChecked());
	}
	
	@Override
	public void onSetRelevancia(boolean relevancia) throws Exception {	
		super.onSetRelevancia(relevancia);
		
		if(relevancia) {
			//eliminando el doble toque al recuperar la relevancia
			eliminarDobleToque();
		}		
	}
	
	@Override
	public boolean onPadreRelevanteSetHijoRelevante() throws Exception {
		return getView().isChecked();
	}

	@Override
	protected void soloLectura(boolean soloLectura) {
		view.setEnabled(false);
	}

	public boolean isExclusivo() {
		return exclusivo;
	}

	public void setExclusivo(boolean exclusivo) {
		this.exclusivo = exclusivo;
	}

	public boolean isChecked() {
		return view.isChecked();
	}

//	public EditTextSubInputs getEditTextSubInputs() {
//		return editTextSubInputs;
//	}

	protected final void agregarOtro(String valor, String nombreCheck, EditTextInput inOtro, final Input1Listener listener) throws Exception {
		editTextSubInputs.agregarOtro(nombreCheck,inOtro,listener);
		inOtro.setEtiquetaCorta(valor+" ESPECIFIQUE");		
	}
	
	public final void agregarEditText(String nombreInput, EditTextInput in, Input1Listener listener) throws Exception {
		editTextSubInputs.agregarEditText(nombreInput,in,listener);
	}
	
	public EditTextInput getOtro() {
		return editTextSubInputs.getInOTRO();
	}

	/*
	public CheckBox getButton() {
		return view;
	}
	*/	
	
}
