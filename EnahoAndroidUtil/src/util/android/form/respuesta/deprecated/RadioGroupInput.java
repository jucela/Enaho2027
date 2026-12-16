package util.android.form.respuesta.deprecated;

import util.android.window.AceptarCancelarDialog;
import util.android.window.OnAceptarCancelarListener;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;

@Deprecated
public class RadioGroupInput
extends AbstractSelectButtonInputAndroid<RadioGroupInput,RadioButton>
{
	
	private RadioButton rbSeleccionadoAnterior;
	private RadioButton rbSeleccionado;
	
	public RadioGroupInput(LinearLayout viewGroup) {
		super(viewGroup,RadioButton.class);		
		this.rbSeleccionado = null;
	}
	
	@Override
	protected RadioButton newButton(Context context) {
		return new RadioButton(context);
	}
	
	@Override
	protected void soloSetValor(String valor) throws Exception {
		RadioButton rb = bMap.get(valor);
		if(rb!=null) {
			rb.setChecked(true);
			procesarButtonSeleccionado(rb);
		}
	}
	
	@Override
	protected void hacerCheck(RadioButton bSeleccionado) {
		bSeleccionado.setChecked(true);
	}
	
	@Override
	protected void procesarButtonSeleccionado(RadioButton rbSeleccionado) throws Exception {
		this.rbSeleccionadoAnterior = this.rbSeleccionado;		
		this.rbSeleccionado = rbSeleccionado;
	}
	
	@Override
	protected void onCambioValor(String valor) throws Exception {
		if(rbSeleccionadoAnterior!=null) {				
			//Ocultando el inputText del anterior seleccionado
			setRelevanciaInputOtro(rbSeleccionadoAnterior,false);

			//Quitando check del anterior seleccionado
			//if(rbSeleccionadoAnterior!=null && rbSeleccionado.getId()!=rbSeleccionadoAnterior.getId())
			if(rbSeleccionadoAnterior!=null && rbSeleccionado!=rbSeleccionadoAnterior)
				rbSeleccionadoAnterior.setChecked(false);
		}
		
		//Mostrando el inputText correspondiente al seleccionado
		setRelevanciaInputOtro(rbSeleccionado,true);
				
		//super.procesarButtonSeleccionado(rbSeleccionado);
		super.onCambioValor(valor);
	}

	@Override
	public String getValor() {
		//ViewUtil.getRadioButtonSeleccionado(rg);		
		return getValorFromRadioButtonSeleccionado();
	}
	
	private String getValorFromRadioButtonSeleccionado() {
		if(rbSeleccionado!=null)
			return (String) rbSeleccionado.getTag();
		return null;
	}

	/*
	@Override
	protected boolean isButton(View v) {
		return v instanceof RadioButton;
	}
	*/
	
	@Override
	public boolean onLongClick(View v) {
		//AndroidUtil.mostrarToast(v.getContext(), "CLICK");
		final RadioButton rb = (RadioButton)v;
		if(this.isRelevante() && rb.isChecked()) {
			AceptarCancelarDialog d = new AceptarCancelarDialog(v.getContext(),this.getContext());
			String key = (String)rb.getTag();
			String etiqueta = etiquetas.get(key);
			String texto = key+" "+etiqueta;
			d.setTitle("¿Desea eliminar la opción: '"+texto+"'?");
			d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
				
				@Override
				public void onCerrar() throws Exception {
					
				}
				
				@Override
				public void onCancelar() throws Exception {
					
				}
				
				@Override
				public boolean onAceptar() throws Exception {
					rb.setChecked(false);
					onClick(null);
					return true;
				}
			});
			
			d.show();
		}
		return false;
	}

	@Override
	protected void soloLimpiar() throws Exception {
		for(RadioButton rb : bMap.values()) {
			if(rb.isChecked()) {
				rbSeleccionadoAnterior = rb;
			}			
			rb.setChecked(false);
		}
		rbSeleccionado = null;
	}
	
}
