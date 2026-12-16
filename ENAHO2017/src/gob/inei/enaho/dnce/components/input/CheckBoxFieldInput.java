package gob.inei.enaho.dnce.components.input;

import android.graphics.drawable.Drawable;
import android.view.View;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho2027.R;
import util.android.form.respuesta.CheckBoxInput;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

/**
 * 
 * @author Rdelacruz
 *
 */
public class CheckBoxFieldInput 
extends CheckBoxInput
{

	
	private Drawable bgNoFocus;
	private boolean noCambiarColorOnFocus;
	private SubItems subitems;
	
	public CheckBoxFieldInput(CheckBoxField cb) {
		super(cb);
		
		cb.setTextSize(Parameters.TAMANHO_TEXTO);	
	}
	
	@Override
	protected void setOnCheckedChangeListener() {
		//Para cuando usa OrderIndex para el FragmentForm
		getView().setOnCheckedChangeListenerAlterno(this);
		
		//Para cuando no usa OrderIndex
		getView().setOnCheckedChangeListener(this);
	}

	@Override
	protected void soloLectura(boolean soloLectura) {
		getView().setReadOnly(soloLectura); 
	}
	
	@Override
	public String getValorTag() {
		String t = (String) view.getTag();
		String s[] = t.split(":");
		if(s.length>0)
			return s[0];
		return null;
	}

	@Override
	public String getValorPorDefecto() {
		String t = (String) view.getTag();
		String s[] = t.split(":");
		if(s.length>1)
			return s[1];		
		return "";
	}

	public TextFieldInput agregarOtro(String valor, String nombreCheck, TextField tf, Input1Listener listener) throws Exception {
		TextFieldInput inOtro = new TextFieldInput(tf);		
		agregarOtro(valor,nombreCheck,inOtro,listener);	
		return inOtro;
	}
	
	@Override
	public CheckBoxField getView() {
		return (CheckBoxField) super.getView();
	}
	
	@Override
	public void onSetRelevancia(boolean relevancia) throws Exception {
		Util.lockView(getView().getContext(), !relevancia, getView());	
		super.onSetRelevancia(relevancia);
	}

	public boolean isNoCambiarColorOnFocus() {
		return noCambiarColorOnFocus;
	}

	public void setNoCambiarColorOnFocus(boolean noCambiarColorOnFocus) {
		this.noCambiarColorOnFocus = noCambiarColorOnFocus;
		if(noCambiarColorOnFocus) {
			getView().setTag(R.id.onFocusChangeListenerInicio, new View.OnFocusChangeListener() {			
				@Override
				public void onFocusChange(View v, boolean hasFocus) {
					if(hasFocus) {
						if(bgNoFocus==null)
							bgNoFocus = v.getBackground();
					}	
				}
			});
			
			getView().setTag(R.id.onFocusChangeListenerFin, new View.OnFocusChangeListener() {			
				@SuppressWarnings("deprecation")
				@Override
				public void onFocusChange(View v, boolean hasFocus) {
					v.setBackgroundDrawable(bgNoFocus);
				}
			});
		}
		else {
			getView().setTag(R.id.onFocusChangeListenerInicio,null);
			getView().setTag(R.id.onFocusChangeListenerFin,null);
		}
	}

	public SubItems getSubitems() {
		return subitems;
	}

	public void setSubitems(SubItems subitems) {
		this.subitems = subitems;
	}
	
	@Override
	public boolean onPostGuardar() throws Exception {
		boolean guardar1 = super.onPostGuardar();	
		if(subitems!=null) {
			if(!getView().isChecked()) {
				//subitems.onLimpiar();
				Formulario f = new Formulario(getContext());
				f.setOnGuardarListener(new OnGuardarRegistroListener() {			
					@Override
					public void onGuardar(RegistroImpl reg) throws Exception {
						subitems.onGuardar(reg);
					}
				});
				
				CheckGroupOtherField cg = new CheckGroupOtherField(subitems.getFragmento().getActivity(),"0",10,10);
				CheckGroupOtherFieldInput cgi = new CheckGroupOtherFieldInput(cg);
				subitems.definirCheckGroup(cgi);
				f.agregar(cgi);
				//getBtnAceptar().setVisibility(View.GONE);
				cgi.setRelevancia(false);
				
				f.guardarSinValidar();
			}
		}
		return guardar1;
	}
	
}
