package util.android.form.respuesta;

import util.android.ViewBuilder;
import util.android.adapters.ItemSpinnerAdapter;
import util.android.beans.ItemImpl;
import util.form.respuesta.listener.Input1Listener;
import android.view.Gravity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;

public class SpinnerInput 
extends AbstractInputAndroid1<Spinner,SpinnerInput>
implements AdapterView.OnItemSelectedListener
{

	private final GrupoEditTextSubInputs otros;
	private EditText txtOTRO;	
	//private final Spinner spinner;
	private final LinearLayout componente;
	//private final boolean usarLinearLayout;
	
	private boolean valorPerdidoVirtual;
	
	private boolean activarOnItemSelected;
	
	public SpinnerInput(Spinner spinner) {
		this(spinner,false);
//		soloSetValorLlamado = false;
		activarOnItemSelected = false;
	}
	
	public SpinnerInput(Spinner spinner, boolean crearComponente) {
		super(spinner);		
		
		setOnItemSelectedListener();
		
		otros = new GrupoEditTextSubInputs(this);
		
		valorPerdidoVirtual = false;

		//ViewGroup parent = (ViewGroup) spinner.getParent();		
		//if(parent!=null && parent.findViewById(spinner.getId())!=null)
		//	usarLinearLayout = false;
		
		if(crearComponente) {
			componente = new LinearLayout(spinner.getContext());
			componente.setOrientation(LinearLayout.VERTICAL);
			componente.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,LinearLayout.LayoutParams.WRAP_CONTENT));
			componente.setGravity(Gravity.CENTER_VERTICAL);
			componente.addView(spinner);
		}
		else {
			componente = null;
		}
		
	}
	
	protected void setOnItemSelectedListener() {
		getView().setOnItemSelectedListener(this);
	}
	
	@Override
	public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
			try {
				this.onCambioValor();
			} catch (Exception e) {
				if(getContext()!=null) {
					getContext().manejarExcepcion(e);
					
					//Esto se hace para que no aparezca errores en pantalla,
					//debido a que onItemSelected() se llama al agregar items al Spinner, es decir en buildFields()
					//AndroidUtil.mostrarExcepcionEnLogCat(e);
				}
			}
	}
	
	//@Override
	//protected final void setRelevanciaSubInputs(boolean relevancia) throws Exception {
	//	super.setRelevanciaSubInputs(relevancia);//NUEVO		
	//	otros.onCambioValor(getValor());
	//}
	
	@Override
	protected void onCambioValor(String valor) throws Exception {
//		if(soloSetValorLlamado) {
			otros.onCambioValor(valor);//1. actualiza la relevancia de txtOTRO
			super.onCambioValor(valor);//2. setea txtOTRO si es relevante
//		}
	}
	
	public final SpinnerInput agregarOtro(String key, int etiquetaID, Input1Listener listener) throws Exception {
		return agregarOtro(key, getView().getContext().getResources().getString(etiquetaID), listener);
	}
	
	public SpinnerInput agregarOtro(String key, String etiqueta, Input1Listener listener) throws Exception {
		if(txtOTRO==null) {
			txtOTRO = crearTextOtro();
						
			if(componente!=null) {
				//Agregando separación
				ViewBuilder b = new ViewBuilder(getView().getContext());
				componente.addView(b.crearLinearLayout(txtOTRO.getLayoutParams().width, 30));
				
				//Agregando el TextView
				componente.addView(txtOTRO);
			}
		}	
		otros.getSubInputs(key).agregarOtro(null, crearTextOtroInput(txtOTRO), listener);
		return agregar(key,etiqueta);
	}
	
	public final SpinnerInput agregar(String key, int etiquetaID) {
		return agregar(key, getView().getContext().getResources().getString(etiquetaID));
	}
	
	public SpinnerInput agregar(String key, String etiqueta) {
		return this;
	}	

	protected EditText crearTextOtro() {
		return new EditText(getView().getContext());
	}
	
	protected EditTextInput crearTextOtroInput(EditText txtOTRO) {
		return new EditTextInput(txtOTRO);
	}
	
	@Override
	public final void soloLimpiar() {
		getView().setSelection(0);
		//getView().setSelected(false);
	}
	
	public void limpiarItems() {
		SpinnerAdapter adp = getView().getAdapter();
		if(adp!=null && adp instanceof ArrayAdapter<?>)
			((ArrayAdapter<?>) adp).clear();		
	}

	@Override
	public final String getValor() throws Exception {
		String v = getValorSpinner();		
		if(isVacio(v) && valorPerdidoVirtual)
			return getMissing();					
		return v;
	}
	
	protected String getValorSpinner() throws Exception {
		Object obj = getView().getSelectedItem();
		if(obj==null)
			return null;
		if(obj instanceof ItemImpl)
			return ((ItemImpl)obj).getKey();
		return obj.toString();
	}
	
	public ItemImpl getItem(String key) {
		SpinnerAdapter adp = getView().getAdapter();
		if(adp!=null && (adp instanceof ArrayAdapter<?>)) {
			@SuppressWarnings("unchecked")
			ArrayAdapter<ItemImpl> ad = (ArrayAdapter<ItemImpl>) adp;
			ItemImpl it = new ItemImpl();
			it.setKey(key);
			int p = ad.getPosition(it);
			if(p>=0)
				return (ItemImpl)adp.getItem(p);			
			//for(int i=0; i<adp.getCount(); i++) {			
			//}
		}
		return null;
	}
	
	public ItemImpl getItemSeleccionado() {
		Object obj = getView().getSelectedItem();
		if(obj!=null && obj instanceof ItemImpl)
			return (ItemImpl)obj;		
		return null;
	}
	
	@Override
	protected final void soloSetValor(String valor) throws Exception {	
//		soloSetValorLlamado = true;
		
		boolean setear = true;				
		if(isMissing(valor)) {
			ItemImpl it = getItem(valor);
			if(it==null) {//no existe item MISSING
				setear = false;
				valorPerdidoVirtual = true;
			}
		}
		
		if(setear) {			
			soloSetValorSpinner(valor);
			valorPerdidoVirtual = false;
		}		
	}
	
	protected void soloSetValorSpinner(String valor) throws Exception {
		SpinnerAdapter adapter = getView().getAdapter();		
		if(adapter!=null) {		
			if(adapter instanceof ItemSpinnerAdapter<?>) {
				ItemImpl it = new ItemImpl();
				it.setKey(valor);
				setValor(it);					
			}
		}
	}

	private void setValor(ItemImpl it) {
		Spinner spn = getView();
		ItemSpinnerAdapter<?> ad = (ItemSpinnerAdapter<?>) spn.getAdapter();
		int p = ad.getPosition(it);
		spn.setSelection(p);
	}



	@Override
	public void onNothingSelected(AdapterView<?> parent) {
		
	}

	//public Spinner getSpinner() {
	//	return spinner;
	//}

	public EditText getTxtOTRO() {
		return txtOTRO;
	}

	public LinearLayout getComponente() {
		return componente;
	}
	
	public int getTamanho() {
		SpinnerAdapter adp = getView().getAdapter();
		if(adp!=null && adp instanceof ArrayAdapter<?>)
			return ((ArrayAdapter<?>) adp).getCount();
		return 0;
	}
	
}
