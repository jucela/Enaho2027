package util.android.form.respuesta;

import util.form.pregunta.TipoDato;

import com.androidutil.R;

import android.annotation.SuppressLint;
import android.text.InputFilter;
import android.text.InputType;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

//Cambiar el estilo del TextView
//http://happyandroidcoders.blogspot.com/2013/02/change-font-type-style-size-and-color.html

public class TextViewInput 
extends AbstractInputAndroid1<TextView,TextViewInput>
implements View.OnTouchListener
{
	private TipoDato tipo;
	private Integer longitud;
	private Integer longitudMaxima;
	private Integer minimo;
	private Integer maximo;
	
	private boolean limpiarOnTouchPrimeraVez;
	private boolean limpiadoOnTouch;

	//protected boolean soloLimpiar = false;
	
	public TextViewInput(TextView textView) {
		super(textView);
		this.tipo = TipoDato.TEXTO;
		this.longitud = null;
		//setSoloLectura(false);//anula el ReadOnly de TextView 
		setValorPorDefecto("");	
		
		limpiarOnTouchPrimeraVez = false;		
		limpiadoOnTouch = false;
				
		setOnTouchListener();
	}
	
	
	protected void setOnTouchListener() {
		//Para implementar el borrado al tocar por primera vez un TextView
		getView().setOnTouchListener(this);
	}
	
	@SuppressLint("ClickableViewAccessibility")
	@Override
	public boolean onTouch(View v, MotionEvent event) {
		if(limpiarOnTouchPrimeraVez) {
			try {
				if(!limpiadoOnTouch) {
					limpiar();
					limpiadoOnTouch = true;
				}
			} catch (Exception e) {
				
			}
		}
		return false;
	}

	@Override
	public String validar(String valor) throws Exception {
		if(!isVacio(valor)) {		
			//Validando TIPO				
			switch(tipo) {
			case ENTERO:
				int v;
				try {
					v = Integer.parseInt(valor);
				}
				catch(Exception e) {
					return "Debe ser un número entero";
				}
				
				if(minimo!=null && v<minimo)
					return "Valor mínimo es "+minimo;
				if(maximo!=null && v>maximo)
					return  "Valor máximo es "+maximo;
				break;
			case TEXTO:
			case DECIMAL:
			}
		
			//Validando Longitud
			if(longitud!=null) {
				if(valor.length()!=longitud)
					return "Longitud debe ser "+longitud;
			}	
		}
		
		return super.validar(valor);
	}

	@Override
	public final String getValor() {
		//String v = getView().getText().toString();
		//return v.isEmpty() ? getValorPorDefecto() : v;
		return getView().getText().toString();
	}

	@Override
	protected void soloSetValor(String valor) throws Exception {
		//soloLimpiar = true;
//		getView().setText(valor==null?"":valor);
		getView().setText(valor);
	}

	
	public TextViewInput setTipo(TipoDato tipo) {
		this.tipo = tipo;
		
		switch(tipo) {
		case ENTERO:
			getView().setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_SIGNED);
			break;
		case DECIMAL:
			getView().setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL | InputType.TYPE_NUMBER_FLAG_SIGNED);
			break;
		case TEXTO:
			break;
		}
		return this;
	}
	
	@SuppressWarnings("incomplete-switch")
	public TextViewInput setPositivo() {
		switch(tipo) {
		case ENTERO:
			getView().setInputType(InputType.TYPE_CLASS_NUMBER);
			break;
		case DECIMAL:
			getView().setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
			break;
		}
		return this;
	}
	
	//http://stackoverflow.com/questions/21299827/how-to-set-maxlength-for-edit-text-programmatically
	public TextViewInput setLongitud(int longitud) {
	    this.longitud = longitud;
	    setLongitudMaxima(longitud);
	    return this;
	}
	
	public TextViewInput setLongitudMaxima(int longitudMaxima) {
		InputFilter[] filterArray = new InputFilter[1];
		filterArray[0] = new InputFilter.LengthFilter(longitudMaxima);
		getView().setFilters(filterArray);
		
		setSoloLongitudMaxima(longitudMaxima);
		
		if(getPregunta().getMissing()==null)
			setMissingCalculado();
		
		return this;
	}
	
	protected final void setSoloLongitudMaxima(int longitudMaxima) {
		this.longitudMaxima = longitudMaxima;
	}
	
	
	
	@Override
	public TextViewInput setOmitible(boolean omitible) {
		if(omitible)
			setMissingCalculado();
		return super.setOmitible(omitible);
	}


	private void setMissingCalculado() {
		if(this.longitudMaxima!=null) {
			StringBuilder sb = new StringBuilder();
			for(int i=0; i<longitudMaxima; i++) {
				sb.append("9");
			}
			setMissing(sb.toString());
		}
	}
	
	@Override
	protected void soloLectura(boolean soloLectura) {
		//http://stackoverflow.com/questions/3928711/how-to-make-edittext-not-editable
		//tvValor.setOnKeyListener(null);
		
		//http://stackoverflow.com/questions/6384004/make-edittext-readonly		
		TextView textView = getView();
		int c;
		if(soloLectura) {
			c = textView.getResources().getColor(R.color.gris);			
		}
		else {
			c = textView.getResources().getColor(R.color.cajaweb);
		}
		textView.setBackgroundColor(c);
		textView.setEnabled(!soloLectura);
	}
	
	public TextViewInput setMinimo(int min) {
		tipo = TipoDato.ENTERO;
		minimo = min;
		return this;
	}
	
	public TextViewInput setMaximo(int max) {
		tipo = TipoDato.ENTERO;
		maximo = max;
		return this;
	}
	
	public final TextViewInput setRangoValores(int min, int max) {
		tipo = TipoDato.ENTERO;
		minimo = min;
		maximo = max;
		return this;
	}

	
	public boolean isTieneLongitud() {
		return longitud!=null;
	}
	
	public Integer getLongitud() {
		return longitud;
	}
	
	public Integer getLongitudMaxima() {
		return longitudMaxima;
	}

	@Override
	protected void soloLimpiar() throws Exception {
		this.soloSetValor("");		
		//this.setValor("");//para que ejecute onCambioValor
	}

	public boolean isLimpiarOnTouchPrimeraVez() {
		return limpiarOnTouchPrimeraVez;
	}

	
	public final TextViewInput setLimpiarOnTouchPrimeraVez(boolean limpiarOnTouch) {
		this.limpiarOnTouchPrimeraVez = limpiarOnTouch;		
		return this;
	}
	
	
}
