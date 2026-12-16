package util.android.form.respuesta.deprecated;

import com.androidutil.R;


import util.android.ViewUtil;
import util.android.adapters.ItemSpinnerAdapter;
import util.android.beans.ItemImpl;
import util.android.form.respuesta.AbstractInputAndroid1;
import util.android.form.respuesta.EditTextInputCommand;
import util.android.form.respuesta.deprecated.EditTextInputGroup.Params;
import util.android.form.respuesta.deprecated.EditTextInputGroup.TipoOtro;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;

/**
*
* @author Ramón De la Cruz Lázaro
*/

@Deprecated
public class SpinnerInput 
extends AbstractInputAndroid1<Spinner,SpinnerInput>
{

	//private Map<String,EditTextInput> inputsOtro = new HashMap<String, EditTextInput>();
	private final EditTextInputGroup editTextInputGroup;
	
	//private OnItemSeleccionado onItemSeleccionado;
	//private OnItemSeleccionado onItemSeleccionadoAlternativo;
	//private SpinnerInput spinnerDependiente;
	
	private boolean autocompletar;
	private AutoCompleteTextView atv;
	//private final ViewGroup viewGroup;
	
	public SpinnerInput(final Spinner spn) {
		super(spn);
		editTextInputGroup = new EditTextInputGroup(this);
		
		//this.viewGroup = (ViewGroup) spn.getParent();
		
		try {
			AdapterView.OnItemSelectedListener listener = new AdapterView.OnItemSelectedListener() {
				
				@Override				
			    public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
					try {
						onCambioValor(SpinnerInput.this.getValor());
					} catch (Exception e) {
						manejarExcepcion(e);
					}
			    }
			
			    @Override				
			    public void onNothingSelected(AdapterView<?> parent) {				
			    				
			    }
			};
			
			//Si ya tiene un listener, entonces se genera un error al agregar otro listener
			if(spn.getOnItemSelectedListener()==null)
				spn.setOnItemSelectedListener(listener);
			
		}
		catch(Exception e) {
			manejarExcepcion(e);
		}
		
	}
	
	@Override
	public String getValor() {
		Object obj = getView().getSelectedItem();
		if(obj==null)
			return null;		
		if(obj instanceof ItemImpl)
			return ((ItemImpl)obj).getKey();
		return obj.toString();
	}
	
	@Override
	protected final void soloSetValor(String valor) {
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
	
	public SpinnerInput setAutocompletar(boolean autocompletar) {
		final SpinnerInput in = this;
		final Spinner spn = in.getView();
		
		this.autocompletar = autocompletar;
		
		if(autocompletar) {
			//spn.setVisibility(View.GONE);
			
			if(atv==null) {
				atv = (AutoCompleteTextView) View.inflate(spn.getContext(),R.layout.autocomplete_text_view,null);
				atv.setText("");
				
				final Button btn = new Button(spn.getContext());
				btn.setText("Buscar");
				btn.setVisibility(View.GONE);
				btn.setOnClickListener(new OnClickListener() {					
					@Override
					public void onClick(View v) {						
						atv.setVisibility(View.VISIBLE);
						btn.setVisibility(View.GONE);
					}
				});
				
				ArrayAdapter<ItemImpl> adapter = new ArrayAdapter<ItemImpl>(
						spn.getContext(),
		                android.R.layout.simple_dropdown_item_1line);
				atv.setAdapter(adapter);
				
				//http://stackoverflow.com/questions/9616812/how-to-add-listener-to-autocompletetextview-android
				atv.setOnItemClickListener(new AdapterView.OnItemClickListener () {
			        @Override
			        public void onItemClick(AdapterView<?> parent, View arg1, int pos,
			                long id) {
			            //Toast.makeText(spn.getContext()," selected", Toast.LENGTH_LONG).show();
			        	
			        	//http://stackoverflow.com/questions/13621762/how-to-find-the-position-of-item-in-a-autocompletetextview-filled-with-array
			        	ItemImpl it = (ItemImpl) parent.getItemAtPosition(pos);
			        	in.setValor(it);
			        	
			        	btn.setVisibility(View.VISIBLE);
			        	
			        	ViewUtil.ocultarTeclado(atv);
			        	atv.setText("");
			        	atv.setVisibility(View.GONE);
			        	
			        	//spn.setFocusable(true); 
			        	spn.setFocusableInTouchMode(true);//necesario para que funcione requestFocus()
			        	spn.requestFocus();
			        }
			    });
								
				/*
				atv.setOnLongClickListener(new OnLongClickListener() {					
					@Override
					public boolean onLongClick(View v) {
						Toast.makeText(spn.getContext(),"onLongClick", Toast.LENGTH_LONG).show();
						//atv.setEnabled(true);
						atv.setActivated(true);
						return false;
					}
				});
				*/
				
				//ViewGroup viewGroup = this.getLayoutRespuesta();
				ViewGroup viewGroup = (ViewGroup) spn.getParent();
				
				ViewUtil.addViewMatch_Wrap(viewGroup, atv);
				ViewUtil.addViewWrap_Wrap(viewGroup, btn);
			}
			else {
				atv.setVisibility(View.VISIBLE);
			}
		}
		else {
			spn.setVisibility(View.VISIBLE);
			
			if(atv!=null) {
				atv.setVisibility(View.GONE);
			}
		}
		return this;
	}
	

	public void soloLectura(boolean soloLectura) {
		getView().setEnabled(false);	
	}
	
	public ItemImpl getItemSeleccionado() {
		Object obj = getView().getSelectedItem();
		if(obj==null)
			return null;		
		if(obj instanceof ItemImpl)
			return ((ItemImpl)obj);
		return null;
	}
	
	@Override
	protected void onCambioValor(String valor) throws Exception {
		//Toast.makeText(view.getContext(), "onItemSelected", Toast.LENGTH_LONG).show();
		ocultarSubInputsOtroExceptoSeleccionado();
		
		super.onCambioValor(valor);
	}	
	
	public SpinnerInput agregarOtro(String key, String etiqueta, String nombreInput) throws Exception {
		agregar(key,etiqueta);
		Params p = new Params();
		p.tipoOtro = TipoOtro.EDIT_TEXT;
		p.nombre = nombreInput;
		editTextInputGroup.agregar((ViewGroup)view.getParent(), key,p,null);
		return this;
	}
	
	public SpinnerInput agregarOtro(String key, String etiqueta, EditTextInputCommand comando) throws Exception {
		agregar(key,etiqueta);
		editTextInputGroup.agregarOtro((ViewGroup)view.getParent(), key, comando);
		return this;
	}
			
	@SuppressWarnings("unchecked")
	public SpinnerInput agregar(String key, String etiqueta) throws Exception {
		SpinnerInput input = this;
		Spinner spn = input.getView();
		SpinnerAdapter adp = spn.getAdapter();
		if(adp==null) {
			adp = new ItemSpinnerAdapter<ItemImpl>(spn.getContext()) {
				@Override
				public String getKey(ItemImpl obj) {
					return obj.getKey();
				}
				@Override
				public String getLabel(ItemImpl obj) {
					return obj.getLabel();
				}	
			};		
			spn.setAdapter(adp);
		}
		
		ItemImpl it = new ItemImpl();
		it.setKey(key);
		it.setLabel(key+" "+etiqueta);
		((ItemSpinnerAdapter<ItemImpl>) adp).add(it);
				
		if(atv!=null) {
			ArrayAdapter<ItemImpl> ad = (ArrayAdapter<ItemImpl>) atv.getAdapter();
			ad.add(it);
		}
		
		return this;		
	}
	
	public SpinnerInput setAdapter(ItemSpinnerAdapter<?> adapter) {
		Spinner spn = this.getView();
		spn.setAdapter(adapter);		
		if(autocompletar) {
			@SuppressWarnings("unchecked")
			ArrayAdapter<ItemImpl> ad = (ArrayAdapter<ItemImpl>) atv.getAdapter();
			
			int n = adapter.getCount();
			for (int i = 0; i < n; i++) {
				ad.add(adapter.getItem(i));
			}
		}
		return this;	
	}
	
	@Override
	protected void soloLimpiar() {
		view.setSelected(false);
	}
	
	public void limpiarItems() {
		SpinnerAdapter adp = view.getAdapter();
		if(adp!=null && adp instanceof ArrayAdapter<?>)
			((ArrayAdapter<?>) adp).clear();		
	}
	
	public boolean noTieneElementos() {
		SpinnerAdapter adp = view.getAdapter();		
		return adp==null || adp.isEmpty(); 
	}
	
	public void ocultarSubInputsOtroExceptoSeleccionado() {				
		//Oculta todos los inputs otro		
		editTextInputGroup.setRelevanciaInputOtro(false);
		
		//muestra solo el inputOtro Seleccionado
		editTextInputGroup.setRelevanciaInputOtro(getValor(), true);
	}

}
