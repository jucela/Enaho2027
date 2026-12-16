package util.android.form.respuesta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.androidutil.R;

import util.StringUtil;
import util.android.adapters.ItemSpinnerAdapter;
import util.android.beans.ItemImpl;
import util.form.respuesta.Input1;
import util.patron.command.Command1;
import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

public class CheckGroupInput 
extends AbstractInputAndroid1<LinearLayout, CheckGroupInput>
implements OnCheckedChangeListener
{
	
	private final Map<String,CheckBoxInput> mapButtons;
	private final List<CheckBoxInput> buttons;
	
	//private boolean modoExclusivo = false;
	protected SpinnerInput spnInput;
	
	private final List<CheckBoxInput> buttonsExclusivosSeleccionados;
	
	private String ultimoValorFromCheckBoxes;
	
	private Integer longitud;
	private String valorRelleno;
	
	public CheckGroupInput(LinearLayout viewGroup) {
		super(viewGroup);
		buttons = new ArrayList<CheckBoxInput>();
		mapButtons = new HashMap<String, CheckBoxInput>();
		buttonsExclusivosSeleccionados = new ArrayList<CheckBoxInput>();
		ultimoValorFromCheckBoxes = null;
		
		longitud = null;
		valorRelleno = null;
		
		this.setValorPorDefecto("");//cuando no se selecciona ningun combo
	}
	
	private void setListeners(CheckBox b) {
		setOnCheckedChangeListener(b);
		//setOnClickListener(b);
	}
	
	protected void setOnCheckedChangeListener(CheckBox b) {
		b.setOnCheckedChangeListener(this);
	}
		
	@Override
	public void requestFocus() {
		if(buttons.size()>0) {
			CheckBoxInput cb = buttons.get(0);
			cb.requestFocus();			
		}
	}
	
	@Override
	protected void soloLimpiar() throws Exception {
		for(CheckBoxInput b : buttons) {
			b.getView().setChecked(false);
		}
	}
	
	@Override
	protected void setRequeridoSubInputs(boolean requerido) {
		if(spnInput!=null)
			spnInput.setRequerido(requerido);
	}
	
	@Override
	public CheckGroupInput setEtiquetaCorta(String etiqueta) {
		for(CheckBoxInput in : buttons) {
			in.setEtiquetaCorta(etiqueta);
		}
		return super.setEtiquetaCorta(etiqueta);
	}
	
	public CheckGroupInput agregar(String nombreCheck, CheckBoxInput in) throws Exception {
		setListeners(in.getView());

		buttons.add(in);
		mapButtons.put(nombreCheck, in);
		
		//this.getSubInputs().agregar(nombreCheck, in);
		super.agregar(nombreCheck, in);
		
		return this;
	}
	
	public CheckBoxInput getCheckBoxInput(String nombreCheck) {
		return mapButtons.get(nombreCheck);
	}
	
	@SuppressLint("ClickableViewAccessibility")
	protected final void agregarSpinnerSelectOne(final SpinnerInput spinnerInput) {
		agregar(spinnerInput);
		spinnerInput.getView().setOnTouchListener(new View.OnTouchListener() {
			
			@Override
			public boolean onTouch(View arg0, MotionEvent arg1) {
				try {
					String v = spinnerInput.getValor();
					actualizarSpinner();//se borra el valor
					spinnerInput.setValor(v);//recuperando el valor
				} catch (Exception e) {
					getContext().manejarExcepcion(e);
				}
				return false;
			}
		});
		
		
	}
	
	@Override
	public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
		try {
			Input1 input = (Input1)buttonView.getTag(R.id.input);
			input.onCambioValor();
		} catch (Exception e) {
			this.getContext().manejarExcepcion(e);
		}
	}
	
	protected void onCambioValor(CheckBoxInput cbiSeleccionado) throws Exception {
		if(cbiSeleccionado.isExclusivo()) {
			if(cbiSeleccionado.isChecked()) {				
				if(!buttonsExclusivosSeleccionados.contains(cbiSeleccionado))
					buttonsExclusivosSeleccionados.add(cbiSeleccionado);			
				
				for(CheckBoxInput in : buttons) {
					if(in!=cbiSeleccionado) {
						in.getView().setChecked(false);
					}
				}
			}
			else {
				if(buttonsExclusivosSeleccionados.contains(cbiSeleccionado))
					buttonsExclusivosSeleccionados.remove(cbiSeleccionado);				
			}			
		}
		else {
			if(!buttonsExclusivosSeleccionados.isEmpty()) {
				cbiSeleccionado.getView().setChecked(false);
				
				//GINO. Corrige la pregunta 558H. Si está seleccionado un exclusivo y luego se marca sobre un otro, entonces se activaba el especifique
				//NOTA: esto se hace porque aparentemente no se está llamando onCheckedChanged de CheckBoxInput
				if(cbiSeleccionado.getOtro()!=null)
					cbiSeleccionado.getOtro().setRelevancia(false);
			}
		}
		
		actualizarSpinner();
				
		onCambioValor();
	}
	
	
	protected final void actualizarSpinner() throws Exception {
		//SPINNER
		if(spnInput!=null) {
			List<ItemImpl> lista = new ArrayList<ItemImpl>();
			ItemImpl it0 = new ItemImpl();					 
			it0.setKey("");
			it0.setLabel("");
			lista.add(it0);
			
			for(CheckBoxInput in : buttons) {
				if(in.isChecked()) {					
					ItemImpl it = new ItemImpl();
					it.setKey(in.getValorTag());
					
					StringBuilder sb = new StringBuilder();
					sb.append(in.getView().getText().toString());
					
					EditTextInput inOtro = in.getOtro();
					if(inOtro!=null) {
						sb.append(" ");
						sb.append(inOtro.getValor());
					}
					it.setLabel(sb.toString());
					
					//it.setLabel(etiquetas.get(key));
					lista.add(it);
				}
			}
			
			spnInput.getView().setAdapter(new ItemSpinnerAdapter<ItemImpl>(getView().getContext(), lista) {
				
				@Override
				public String getKey(ItemImpl obj) {
					return obj.getKey();
				}
				
				@Override
				public String getLabel(ItemImpl obj) {
					return obj.getLabel();
					//return obj.getKey()+" "+obj.getLabel();
				}
			});
			
			//Seleccion por defecto
			int n = 2;
			if(lista.size()==n) {
				spnInput.setValor(lista.get(n-1).getKey());
			}
		}
	}
	
	public final SpinnerInput getSelectOne() {
		return spnInput;
	}
	

	@Override
	protected void onCambioValor(String valor) throws Exception {
		//se procede solo si hay un cambio de valor efectivo
		if(ultimoValorFromCheckBoxes==null || !ultimoValorFromCheckBoxes.equals(valor)) {
			ultimoValorFromCheckBoxes = valor;
			
			if(valor!=null)
				super.onCambioValor(valor);			
		}
	}

	@Override
	public String getValor() {
		StringBuilder sb = new StringBuilder();
		for(CheckBoxInput in : buttons) {
			if(in.isChecked()) {
								
				String v = in.getValorTag();
				
				//rellenando a la izquierda
				if(longitud!=null && valorRelleno!=null) {
					int n = longitud-v.length();
					if(n>0) {
						sb.append(StringUtil.repetir(valorRelleno, n));
					}
				}
				
				sb.append(v);
			}
		}
		
		/*
		//AndroidUtil.mostrarToast(this.getView().getContext(), "VALOR="+sb.toString());		
		if(sb.length()>0)
			return sb.toString();
		
		return null;
		*/
		return sb.toString();
	}


	@Override
	protected final void soloSetValor(String valor) throws Exception {
		
	}

	protected void onPreCambioValor(String valor) {
		//esto lo hago para que al cargarDatos() se llama setValor(null)
		//entonces de todas maneras se llamará CheckGroupInput.onCambioValor() con el primer CheckBox.setValor()
		ultimoValorFromCheckBoxes = null;
	}

	/*
	 * Permite seleccionar un item entre los items seleccionados
	 */
	public CheckGroupInput agregarSelectOne(String etiqueta, String nombreInput) throws Exception {
		LinearLayout ly = new LinearLayout(view.getContext());
		ly.setOrientation(LinearLayout.VERTICAL);			
						
		ly.addView(new TextView(view.getContext()));//linea en blanco
		
		TextView tv = (TextView) View.inflate(view.getContext(), R.layout.text_view, null);
		tv.setText(etiqueta);	
		ly.addView(tv);
		
		Spinner spn = new Spinner(view.getContext());
		ly.addView(spn);
		
		view.addView(ly);
		
		spnInput = new SpinnerInput(spn);
		
		spnInput.setNombre(nombreInput);
		spnInput.setEtiquetaCorta(etiqueta);
		
		//this.getSubInputs().agregar(spnInput);
		super.agregar(spnInput);
		
		return this;
	}

	public CheckBoxInput getUltimoCheckBoxInput() {
		if(buttons.isEmpty())
			return null;
		return buttons.get(buttons.size()-1);
	}

	public CheckBoxInput getPrimerExclusivo() {
		for(CheckBoxInput in : buttons) {
			if(in.isExclusivo())
				return in;
		}
		return null;
	}

	public void iterarButtons(Command1<CheckBoxInput> comando) throws Exception {
		for(CheckBoxInput b : buttons) {
			comando.execute(b);
		}
	}


	public CheckGroupInput setLongitudOpcion(int longitud, String valorRelleno) {
		this.longitud = longitud;
		this.valorRelleno = valorRelleno;
		return this;
	}
	
}
