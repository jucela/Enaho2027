package util.android.form.respuesta;

import util.android.ViewUtil;
import util.android.widgets.OnBuscarListener;
import util.form.Contenedor;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.listener.OnCambioValor1Listener;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnKeyListener;
import android.widget.TextView;

public class EditTextInput 
//extends AbstractInputAndroid1<EditTextInput>
extends TextViewInput
implements Contenedor, OnKeyListener, View.OnFocusChangeListener
//View.OnLongClickListener
{
	
	private TextView tvResultado;
	private OnBuscarListener onBuscarListener;
	
	private boolean cambioValorLlamado = false;	
	//private OnCambioValor1Listener onCambioTextoListener;
	private boolean listenerOnCambioTexto;

	public EditTextInput(TextView textView) {
		super(textView);		
		setOnLongClickListener();
		setOnFocusChangeListener();
		addTextChangedListener(textView);
//		onCambioTexto = true;
		listenerOnCambioTexto = false;
	
	}
	
	@Override
	public void onFocusChange(View v, boolean hasFocus) {		
		try {
			if(!hasFocus) {
				onCambioValor();
			}
		} catch (Exception e) {
			getContext().manejarExcepcion(e);
		}
	}
	
	protected void setOnLongClickListener() {
		getView().setOnLongClickListener(this);
	}
	
	protected void setOnFocusChangeListener() {
		getView().setOnFocusChangeListener(this);
	}
		
	private void addTextChangedListener(TextView textView) {
		//ALTERNATIVA1: Al escribir
		//Listener por DEFECTO: onCambioValor al escribir
		textView.addTextChangedListener(new TextWatcher() {
			
			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {
				
			}
			
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count,	int after) {
				
			}
			
			@Override
			public void afterTextChanged(Editable s) {
				try {
					if(!isLimpiando()) {				
						//onCambioValorSinExcepcion();
						cambioValorLlamado = false;
						
						String texto = getValor();
						//if(onCambioTextoListener!=null)
						//	onCambioTextoListener.onCambioValor(texto);
						
						
						//Cuando el texto llega a la longitud maxima
						Integer t = getLongitudMaxima();							
						boolean textoTieneLongitudMaxima = t!=null && t.equals(texto.length());
						
						if(listenerOnCambioTexto) {
							//Al cambiar el texto
							onCambioValor();
						}
						else {							
							if(textoTieneLongitudMaxima)
								onCambioValor();//IntegerField lo activa al perder el foco usando setText()								
						}
						
						if(textoTieneLongitudMaxima)
							saltarSiguiente();
					}
				} catch (Exception e) {
					getContext().manejarExcepcion(e);
				}
			}
		});
		
		
		/*
		ALTERNATIVA2: Al cambiar el foco
		textView.setOnFocusChangeListener(new View.OnFocusChangeListener() {			
			@Override
			public void onFocusChange(View v, boolean hasFocus) {
				if(!hasFocus) {
					//AndroidUtil.mostrarToast(getView().getContext(), "SIN FOCO");
					onCambioValorSinExcepcion();
				}
			}
		});
		*/
		
		/*
		//ALTERNATIVA3: Al presionar SIGUIENTE del editor
		//verificar en cap200B que al presionar enter en la edad salga el mensaje "SIGUIENTE"
		textView.setOnEditorActionListener(new TextView.OnEditorActionListener() {			
			@Override
			public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
				//android EditText - finished typing event
				//http://stackoverflow.com/questions/8063439/android-edittext-finished-typing-event
				
				if(event!=null) {
					if (actionId == EditorInfo.IME_ACTION_SEARCH ||
				            actionId == EditorInfo.IME_ACTION_DONE ||
				            event.getAction() == KeyEvent.ACTION_DOWN &&
				            event.getKeyCode() == KeyEvent.KEYCODE_ENTER) {
				        if (!event.isShiftPressed()) {
				           // the user is done typing.				        	
				        	onCambioValorSinExcepcion();
				           return true; // consume.
				        }                
					}
				}
			    return false; // pass on to other listeners.
			}
		});
		*/
	}
	
	@Override
	public void onPreValidar() throws Exception {
		if(!cambioValorLlamado)
			onCambioValor();		
		super.onPreValidar();
	}
	
	@SuppressWarnings("unused")
	private void onCambioValorSinExcepcion() {
		try {
    		onCambioValor();
    	} catch (Exception e) {
			getContext().manejarExcepcion(e);
		}
	}
	
	@Override
	protected void onCambioValor(String valor) throws Exception {
		super.onCambioValor(valor);
		buscar();
		cambioValorLlamado = true;
	}
	
	public EditTextInput setOnBuscarListener(
			TextView tvResultado,
			OnBuscarListener onBuscarListener) {
		this.tvResultado = tvResultado; 
		this.onBuscarListener = onBuscarListener;
		getView().setOnKeyListener(this);
		return this;
	}
		
	@Override
	public boolean onKey(View v, int keyCode, KeyEvent event) {
		//AndroidUtil.mostrarToast(v.getContext(), "onKey");
		
		tvResultado.setText("");
		
		EditTextInput in = this;				
		//busqueda automática
		if(in.isTieneLongitud()) {
			String valor = in.getValor();
			if(valor!=null && valor.length()==in.getLongitud())
				buscar();
		}				
		return false;
	}
	
	public void buscar() {
		try {
			String v = getValor();
			//if(onBuscarListener!=null && v!=null && !v.trim().isEmpty()) {
			if(onBuscarListener!=null && v!=null) {
				onBuscarListener.onBuscar(v, tvResultado);
			}
		} catch (Exception e) {
			manejarExcepcion(e);
		}
	}
	
	@Override
	public void requestFocus() {
		TextView v = getView();
		ViewUtil.requestFocus(v);
		
		/*
		boolean b1 = v.isFocusable();		
		v.setFocusable(true);
		
		boolean b2 = v.isFocusableInTouchMode();
		v.setFocusableInTouchMode(true);
		
		v.requestFocus();
		
		v.setFocusable(b1);
		v.setFocusableInTouchMode(b2);
		*/
	}


	@Override
	public void ocultar() {
		this.getView().setVisibility(View.GONE);
	}

	@Override
	public void mostrar() {
		this.getView().setVisibility(View.VISIBLE);
	}
	
	
	public EditTextInput excluir(final EditTextInput in2) {
		return excluirOnTextWatcher(in2);
	}
	
	private EditTextInput excluirOnTextWatcher(final EditTextInput in2) {
		excluir(in2,false);
		return this;
	}
	
	@SuppressWarnings("unused")
	private EditTextInput excluirOnKey(final EditTextInput in2) {
		excluir(in2,true);		
		return this;
	}
	
	private void excluir(final EditTextInput in2, boolean onkey) {
		final EditTextInput in1 = this;
		
		if(onkey) {
			in1.getView().setOnKeyListener(new View.OnKeyListener() {			
				@Override
				public boolean onKey(View v, int keyCode, KeyEvent event) {
					if(!isGuardando())
						in2.setRelevancia(false, false);
					return false;
				}
			});
		}
		else {
			in1.getView().addTextChangedListener(new TextWatcher() {
				
				@Override
				public void onTextChanged(CharSequence s, int start, int before, int count) {
					
				}
				
				@Override
				public void beforeTextChanged(CharSequence s, int start, int count,
						int after) {
					
				}
				
				@Override
				public void afterTextChanged(Editable s) {
					if(!isGuardando() && in1.isRelevante()) {
//						String text = s.toString();
						boolean r = !(s.length()>0);
						in2.setRelevancia(r, false);
					}
				}
			});
		}
		
		in1.setOnCambioValorInternoListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(!isLimpiando() && in1.isRelevante()) {
					in1.setRelevancia(true, false);
					in2.setRelevancia(valor==null || valor.trim().isEmpty(), false);
				}
			}
		});
		
		if(onkey) {
			in2.getView().setOnKeyListener(new View.OnKeyListener() {			
				@Override
				public boolean onKey(View v, int keyCode, KeyEvent event) {
					if(!isGuardando())
						in1.setRelevancia(false, false);
					return false;
				}
			});
		}
		else {
			in2.getView().addTextChangedListener(new TextWatcher() {
				
				@Override
				public void onTextChanged(CharSequence s, int start, int before, int count) {
					
				}
				
				@Override
				public void beforeTextChanged(CharSequence s, int start, int count,
						int after) {
					
				}
				
				@Override
				public void afterTextChanged(Editable s) {	
					if(!isGuardando() && in2.isRelevante()) {
//						String text = s.toString();
						boolean r = !(s.length()>0);
						in1.setRelevancia(r, false);
					}
				}
			});
		}
		
		in2.setOnCambioValorInternoListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {	
				if(!isLimpiando() && in2.isRelevante()) {
					in1.setRelevancia(valor==null || valor.trim().isEmpty(), false);
					in2.setRelevancia(true, false);
				}
			}
		});
		
	}

	public EditTextInput setOnCambioTextoListener(OnCambioValor1Listener onCambioValorListener) {
		this.listenerOnCambioTexto = true;
		this.setOnCambioValorListener(onCambioValorListener);
		return this;
	}

	//public OnBuscarListener getOnBuscarListener() {
	//	return onBuscarListener;
	//}	
		
	@Override
	public EditTextInput setOmitible(boolean omitible) {
		return (EditTextInput) super.setOmitible(omitible);
	}
	
	@Override
	public EditTextInput setOmitible(boolean omitible, String missing) {	
		return (EditTextInput) super.setOmitible(omitible, missing);
	}
	
	@Override
	public EditTextInput setSaltoAutomatico(boolean saltoAutomatico) {
		return (EditTextInput) super.setSaltoAutomatico(saltoAutomatico);
	}
	
	@Override
	public EditTextInput setLongitudMaxima(int longitudMaxima) {
		return (EditTextInput) super.setLongitudMaxima(longitudMaxima);
	}
	
	@Override
	public EditTextInput addRestriccion(Restriccion1 restriccion) {
		return (EditTextInput) super.addRestriccion(restriccion);
	}
	
	@Override
	public EditTextInput setEtiquetaCorta(String etiqueta) {
		return (EditTextInput) super.setEtiquetaCorta(etiqueta);
	}

	//FALTA IMPLEMENTAR
	public EditTextInput setSoloTexto() {
		return this;
	}

	

}
