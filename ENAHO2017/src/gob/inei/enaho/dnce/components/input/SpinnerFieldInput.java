package gob.inei.enaho.dnce.components.input;

import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.listeners.OnItemSelectedListenerAlterno;
import gob.inei.dnce.util.Util;

import java.util.ArrayList;
import java.util.List;

import util.android.beans.ItemImpl;
import util.android.form.respuesta.SpinnerInput;
import util.form.respuesta.listener.Input1Listener;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.SpinnerAdapter;

import com.androidutil.R;

/**
 * 
 * @author Rdelacruz
 *
 */
public class SpinnerFieldInput 
extends SpinnerInput
{
	private final List<Object> keys;
	private final int altoComponente;
	private final int anchoComponente;
	private final ItemImpl itVacio;
	
	
	private boolean mostrarValor;
	private boolean mostrarEtiqueta;
	
	public SpinnerFieldInput(SpinnerField view) {
		this(view,false);
		mostrarValor = true;
		mostrarEtiqueta = true;
	}
	
	public SpinnerFieldInput(SpinnerField view, boolean crearComponente) {
		super(view,crearComponente);
		keys = new ArrayList<Object>();		
		view.setKeys(keys);
		this.altoComponente = view.getLayoutParams().height;		
		this.anchoComponente = view.getLayoutParams().width;	
		
		itVacio = new ItemImpl();
		itVacio.setKey("");
		itVacio.setLabel("");
	}
	
	@Override
	protected void setOnItemSelectedListener() {
		//Cuando SpinnerField tiene OrderIndex
		getView().setOnItemSelectedListenerAlterno(new OnItemSelectedListenerAlterno() {			
			@Override
			public boolean onItemSelectedAlterno(AdapterView<?> parent, View view, int position, long id) {
				onItemSelected(parent,view,position,id);
				try {
					String valor = getValor();
					return !valor.equals(itVacio.getKey());
				} catch (Exception e) {
					manejarExcepcion(e);
				}
				
				return true;
			}
		});
		
		//Cuando no tiene OrderIndex
		super.setOnItemSelectedListener();
	}
	
	@Override
	protected void soloLectura(boolean soloLectura) {
		getView().setReadOnly(soloLectura); 
	}
			
	@Override
	protected String getValorSpinner() throws Exception {
		SpinnerField spn = getView();
		if(spn.getSize()>0)
			return (String)spn.getSelectedItemKey();
		else
			return super.getValorSpinner();
	}
	
	@Override
	protected void soloSetValorSpinner(String valor) throws Exception {
		SpinnerField spn = getView();
		if(spn.getSize()>0)
			spn.setSelectionKey(valor);
		else
			super.soloSetValorSpinner(valor);
	}

	
	@Override
	public final SpinnerFieldInput agregar(String key, String etiqueta) {
		SpinnerField spn = getView();
		SpinnerAdapter adp = spn.getAdapter();
		if(adp==null) {
			ArrayAdapter<ItemImpl> arrayAdp = new ArrayAdapter<ItemImpl>(spn.getContext(), R.layout.mi_simple_spinner_item);
			//arrayAdp.setDropDownViewResource(R.layout.mi_simple_spinner_dropdown_item);
			adp = arrayAdp;		
			spn.setAdapter(adp);		
			
//			spn.setDropDownWidth(1000);
//			spn.setDropDownHorizontalOffset(600);
//			spn.setDropDownVerticalOffset(500);			
		}
		
		if(adp.isEmpty()) {
			agregar(adp,itVacio);
		}
		
		if(itVacio.getKey().equals(key)) {
			itVacio.setLabel(etiqueta);			
		}
		else {
			ItemImpl it = new ItemImpl();
			it.setKey(key);
			if(!mostrarValor && mostrarEtiqueta)
				it.setLabel(etiqueta);
			else if(mostrarValor && !mostrarEtiqueta)
				it.setLabel(key);
			else
				it.setLabel(key+". "+etiqueta);
			agregar(adp,it);
		}		
		return this;
	}
	
	@SuppressWarnings("unchecked")
	private void agregar(SpinnerAdapter adp, ItemImpl it) {	
		((ArrayAdapter<ItemImpl>) adp).add(it);	
//		View v = adp.getDropDownView(0, null, null);
//		if(v!=null)
//			v.getLayoutParams().width = 600;
		keys.add(it.getKey());		
	}

	/*
	 * NOTA: Si se agrega @FieldAnnotation(index=...) al Spinner, entonces usar el callback para llamar a
	 * Spinner.onCambioValor()
	 */
	public SpinnerFieldInput agregarOtro(String key, String etiqueta, Input1Listener listener) throws Exception {
		return (SpinnerFieldInput) super.agregarOtro(key, etiqueta, listener);
	}

	@Override
	protected TextField crearTextOtro() {
		LinearLayout componente = getComponente();
		if(componente!=null && componente.getLayoutParams()!=null)
			componente.getLayoutParams().height = 2*altoComponente;//2*altoComponente + 20;
		
		int altoTextField = LinearLayout.LayoutParams.MATCH_PARENT;
//		int altoTextField = altoComponente;
		return new TextField(getView().getContext()).maxLength(50).size(altoTextField, anchoComponente);
	}
	
	@Override
	protected TextFieldInput crearTextOtroInput(EditText txtOTRO) {
		return new TextFieldInput((TextField)txtOTRO);
	}
	
	@Override
	public void onSetRelevancia(boolean relevancia) throws Exception {
		Util.lockView(getView().getContext(), !relevancia, getView());
		
		if(relevancia) {
			//eliminando el doble toque al recuperar la relevancia
			eliminarDobleToque();
		}
		
		//onCambioValor();
	}

	public TextField getTxtOTRO() {
		return (TextField) super.getTxtOTRO();
	}

	@Override
	public SpinnerField getView() {
		return (SpinnerField) super.getView();
	}	
	
	@Override
	public void limpiarItems() {
		keys.clear();
		super.limpiarItems();
		
		//SpinnerAdapter adp = getView().getAdapter();
		//if(adp!=null)
		//	agregar(adp, "", "");
	}

	
	
	
	@Override
	public void onCambioValor(String valor) throws Exception {
		super.onCambioValor(valor);
	}
	
	public SpinnerFieldInput setMostrarValorEtiqueta() {
		mostrarValor = true;
		mostrarEtiqueta = true;
		return this;		
	}
	
	public SpinnerFieldInput setMostrarSoloValor() {
		mostrarValor = true;
		mostrarEtiqueta = false;
		return this;
	}
	
	public SpinnerFieldInput setMostrarSoloEtiqueta() {
		mostrarValor = false;
		mostrarEtiqueta = true;
		return this;
	}
	
//	public SpinnerFieldInput setMostrarValor(boolean mostrarValor) {
//		this.mostrarValor = mostrarValor;
//		return this;
//	}

//	public SpinnerFieldInput setMostrarEtiqueta(boolean mostrarEtiqueta) {
//		this.mostrarEtiqueta = mostrarEtiqueta;
//		return this;
//	}

	@Override
	public SpinnerFieldInput setEtiquetaCorta(String etiqueta) {
		return (SpinnerFieldInput)super.setEtiquetaCorta(etiqueta);
	}

	public boolean tieneItems() {
		return !keys.isEmpty();
	}


	
}
