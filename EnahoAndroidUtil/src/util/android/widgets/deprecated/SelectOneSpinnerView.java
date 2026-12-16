package util.android.widgets.deprecated;

import util.android.ViewUtil;
import util.android.form.respuesta.deprecated.SpinnerInput;
import util.android.widgets.AbstractView1;

import com.androidutil.R;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Spinner;


/**
*
* @author Ramón De la Cruz Lázaro
*/

@Deprecated
public class SelectOneSpinnerView
extends AbstractView1<SpinnerInput,SelectOneSpinnerView>
{

	
	public SelectOneSpinnerView(Context context, AttributeSet attrs) {
		super(context, attrs);
	}
	
	@Override
	protected SpinnerInput crearInput_agregarVistas() {
		SpinnerInput inValor = new SpinnerInput( 
				(Spinner) View.inflate(getContext(), R.layout.spinner,null));
		
		ViewUtil.addViewMatch_Wrap(this.getLayoutRespuesta(), inValor.getView());
		//lyRespuesta.addView(inValor.getSpinner());
		return inValor;
	}
	
	/*
	private EditTextInput agregarOtro(String key, String etiqueta, String columnaOtro) throws Exception {
		EditText etOtro = (EditText) View.inflate(getContext(), R.layout.edit_text_multi_line, null);		
		this.getLayoutRespuesta().addView(etOtro);		
		EditTextInput inputOtro = this.getInput().agregarSubInputOtro(key,etOtro,columnaOtro);		
		agregar(key,etiqueta);
		return inputOtro;
	}
	
	public SelectOneSpinnerView agregar(String key, String etiqueta, String columnaOtro) throws Exception {
		agregarOtro(key,etiqueta,columnaOtro);		
		return this;
	}
	
	public SelectOneSpinnerView agregar(String key, String etiqueta, OnGuardarInput1Listener onGuardar) throws Exception {
		agregarOtro(key,etiqueta,null).setOnGuardarListener(onGuardar);		
		return this;
	}
	*/
		
}
