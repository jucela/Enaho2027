package util.android.form.respuesta;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import util.android.form.RadioButtonData;
import util.form.pregunta.ItemsOtro;
import util.form.pregunta.PreguntaImpl;

public class RadioGroupInput 
extends AbstractInputAndroid1<LinearLayout, RadioGroupInput>
implements View.OnClickListener, OnCheckedChangeListener
{
	private final Map<String,RadioButtonData> mapButtons;
	private RadioButtonData rbSeleccionado = null;
	private RadioButtonData rbSeleccionadoANTERIOR = null;
	protected final GrupoEditTextSubInputs otros;
	
	private boolean missing;
	private boolean etiquetarSinValor = false;

	//LinearLayout en lugar de RadioGroup
	public RadioGroupInput(LinearLayout viewGroup) {
		super(viewGroup);
		otros = new GrupoEditTextSubInputs(this);
		//listButtons = new ArrayList<RadioButtonData>();
		mapButtons = new HashMap<String,RadioButtonData>();
		missing = false;
		
		setValorPorDefecto("");
	}
	
	public RadioGroupInput agregarFromRadioButtonsExistentes(String ... keysExcluidos) {
		//if(viewGroup instanceof RadioGroup)
		//	rg = (RadioGroup)viewGroup;
		
		List<String> listaKeysExluidos = Arrays.asList(keysExcluidos);		
		
		//Agregando RadiosButton ya existentes en el viewGroup
		try {			
			int n = view.getChildCount();
			for (int i = 0; i < n; i++) {
				View v = view.getChildAt(i);
				if(v instanceof RadioButton) {
					RadioButton rb = (RadioButton)v;
					String key = getKeyAntesAgregar(listaKeysExluidos,rb);
					if(key!=null) {
						this.agregar(key,rb.getText().toString(),rb,null,null);
					}
				}
			}
		}
		catch(Exception e) {
			this.manejarExcepcion(e);
		}
		return this;
	}
		
	protected String getKeyAntesAgregar(List<String> listaKeysExluidos, RadioButton rb) {
		return rb.getTag().toString();
	}
	
	protected String getKey(RadioButton rb) {
		return rb.getTag().toString();
	}

	@Override
	public final String getValor() throws Exception {		
		/*
		if(rg!=null) {
			//Solo sirve si se agregan RadioButtons directamente al RadioGroup
			RadioButton rb = ViewUtil.getRadioButtonSeleccionado(rg);
			if(rb!=null)
				return getValorTag(rb);
		}
		return null;
		*/
		
		//CAUSA en P558-7
		//1. ERROR RECURSIVO al seleccionar NO
		//2. DESAPARECE el check del SI al seleccionarlo luego del NO
		//parcheActualizandoRbSeleccionado();
		
		if(rbSeleccionado==null) {
			if(missing) {
				return getPregunta().getMissing();
			}			
			return "";
			//return getValorPorDefecto();
		}
		
		return getKey(rbSeleccionado.button);
	}	
	
	
		
	public final int getTamanho() {
		return mapButtons.size();
	}

	@Override
	protected void soloSetValor(String valor) throws Exception {
		missing = false;
		
		RadioButtonData rbd = mapButtons.get(valor);
		if(rbd!=null) {
			RadioButton rb = rbd.button;
			if(rb!=null) {
				rb.setChecked(true);
				//onClick(rb);//por que es soloSetValor
			}	
		}
		else {
			PreguntaImpl p = getPregunta(); 
			if(p.isOmitible()) {
				if(p.getMissing().equals(valor)) {
					missing = true;
				}				
			}
		}
	}
	
	public RadioButtonData agregar(String key, String etiqueta, RadioButton rb, EditTextInput inOtro, ItemsOtro itemsOtro) throws Exception {
		RadioButtonData rbd = null;
		
		if(rb!=null) {
			rbd = new RadioButtonData();
			rbd.etiqueta = etiqueta;
			rbd.indice = mapButtons.size();
			rbd.button = rb;
			setListeners(rb);				
			//listButtons.add(rbd);
			mapButtons.put(key, rbd);			
		}
		else {
			rbd = getByKey(key);
			
			if(rbd==null)
				throw new Exception(this.getPregunta().getPrefijo()+"Opcion '"+key+"' no existe");
		}
		
		rbd.inOtro = inOtro;
		rbd.itemsOtro = itemsOtro;
		
		return rbd;
	}
	
	private void setListeners(RadioButton rb) {
		setOnClickListener(rb);
		setOnLongClickListener(rb);
		setOnCheckedChangeListener(rb);
	}
	
	protected void setOnClickListener(RadioButton rb) {
		rb.setOnClickListener(this);
	}
	
	protected void setOnLongClickListener(RadioButton rb) {
		rb.setOnLongClickListener(this);
	}
	
	protected void setOnCheckedChangeListener(RadioButton rb) {
		rb.setOnCheckedChangeListener(this);
	}
	
	@Override
	public void onClick(View v) {	
//		Toast.makeText(v.getContext(), "onClick ", Toast.LENGTH_LONG).show();
		//onCheckedChanged((RadioButton) v,true);	
	}
	
	@Override
	public void onCheckedChanged(CompoundButton buttonView,	boolean isChecked) {		
		try {
			if(isChecked) {
				actualizarRbSeleccionado(buttonView);
				onCambioValor();
			}
		} catch (Exception e) {
			getContext().manejarExcepcion(e);
		}
	}
	
	@Override
	protected void onCambioValor(String valor) throws Exception {
		super.onCambioValor(valor);		
		otros.onCambioValor(valor);
	}
	
	
	private void actualizarRbSeleccionado(CompoundButton buttonSeleccionado) throws Exception {
		String key = getKey((RadioButton)buttonSeleccionado); 
		RadioButtonData rbd = mapButtons.get(key);
		if(rbSeleccionado!=rbd) {
			actualizarRbSeleccionado(rbd);
		}
		
		/*
		for(RadioButtonData rbd: mapButtons.values()) {
			if(rbd.button.equals(buttonSeleccionado)) {
				if(rbSeleccionado!=rbd) {
					actualizarRbSeleccionado(rbd);
				}
			}
		}
		*/
	}
	
	private void actualizarRbSeleccionado(RadioButtonData rbdSeleccionado) throws Exception {
		rbSeleccionadoANTERIOR = rbSeleccionado;
		rbSeleccionado = rbdSeleccionado;		
		
		if(rbSeleccionado!=null) {
			if(rbSeleccionado.inOtro!=null)
				rbSeleccionado.inOtro.setRelevancia(true);
		}
		
		if(rbSeleccionadoANTERIOR!=null) {			

			//si no se ha seleccionado el mismo botón anterior
			if(rbSeleccionadoANTERIOR!=rbSeleccionado) {
				
				if(rbSeleccionadoANTERIOR.inOtro!=null) {
					rbSeleccionadoANTERIOR.inOtro.setRelevancia(false);
				}
				
				//parcheDesactivarRadioButtonsEnLinearLayoutPersonalizado();
			}
		}	
	}
	
	
	public final String getEtiqueta(String key) {
		RadioButtonData rbd = getByKey(key);
		return rbd==null? null : rbd.etiqueta;
	}

	public final RadioButtonData getByKey(String key) {
		return mapButtons.get(key);
	}
	
	@SuppressWarnings("unused")
	private void parcheDesactivarRadioButtonsEnLinearLayoutPersonalizado() {
		//para los casos en que los button se coloquen dentro de un lineaLayout
		//y no directamente en el RadioGroup
		rbSeleccionadoANTERIOR.button.setChecked(false);
	}
	
	public final RadioGroupInput setRelevancia(String valor, boolean relevancia) {
		mapButtons.get(valor).button.setEnabled(relevancia);
		return this;
	}
	
	public final boolean isRelevante(String valor) {		
		return mapButtons.get(valor).button.isEnabled();
	}
	
	@Override
	protected void soloLimpiar() {
		for(RadioButtonData rbd : mapButtons.values()) {
			if(rbd.button.isChecked()) {
				rbSeleccionadoANTERIOR = rbd;
			}			
			rbd.button.setChecked(false);
		}
		rbSeleccionado = null;
	}

	public RadioGroupInput setEtiquetarSinValor(boolean etiquetarSinValor) {
		this.etiquetarSinValor = etiquetarSinValor;
		return this;
	}

	public boolean isEtiquetarSinValor() {
		return etiquetarSinValor;
	}
	
}
