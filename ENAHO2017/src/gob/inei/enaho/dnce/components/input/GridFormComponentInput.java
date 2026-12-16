package gob.inei.enaho.dnce.components.input;

import gob.inei.dnce.R;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.listener.Input1Listener;
import android.widget.RadioButton;

/**
 * 
 * @author Rdelacruz
 *
 */
public class GridFormComponentInput 
extends GrupoInputImpl
{
	private GridFormComponent grid;
	private OnAgregarListener onAgregarListener; 

	public GridFormComponentInput(GridFormComponent grid) {
		super(null);
		this.grid = grid;
		onAgregarListener = null;
	}
	
	public final GridFormComponent getView() {
		return grid;
	}
	
	public RadioGroupOtherFieldInput agregar(String key, int etiquetaID, String nombreRadio, OpcionesGridForm opciones) throws Exception {
		final RadioGroupOtherField rg = grid.agregar(key, null, etiquetaID, opciones);
		
		RadioGroupOtherFieldGridFormComponentInput in = new RadioGroupOtherFieldGridFormComponentInput(rg);
		this.agregar(nombreRadio, in);
		if(onAgregarListener!=null)
			onAgregarListener.onAgregar(key, in);
		return in;
	}
	
	public RadioGroupOtherFieldInput agregar(String key, String etiqueta, String nombreRadio, OpcionesGridForm opciones) throws Exception {
		final RadioGroupOtherField rg = grid.agregar(key, null, etiqueta, opciones);
		
		RadioGroupOtherFieldGridFormComponentInput in = new RadioGroupOtherFieldGridFormComponentInput(rg);
		this.agregar(nombreRadio, in);
		if(onAgregarListener!=null)
			onAgregarListener.onAgregar(key, in);
		return in;
	}
		
	public RadioGroupOtherFieldInput agregar(String key, int etiquetaID, String nombreRadio) throws Exception {
		return agregar(key,etiquetaID,0,nombreRadio,(ButtonComponent)null);
	}
	
	public RadioGroupOtherFieldInput agregar(String key, int etiquetaID, int alto, String nombreRadio) throws Exception {
		return agregar(key,etiquetaID,alto,nombreRadio,(ButtonComponent)null);
	}

	public RadioGroupOtherFieldInput agregar(String key, int etiquetaID, String nombreRadio, ButtonComponent btn) throws Exception {
		return agregar(key,etiquetaID,0,nombreRadio,btn);
	}
	
	public RadioGroupOtherFieldInput agregar(String key, int etiquetaID, int alto, String nombreRadio, ButtonComponent btn) throws Exception {
		return agregar(key,etiquetaID,nombreRadio,new OpcionesGridForm().setAlto(alto).setBoton(btn));
	}
	
	public GridFormComponent.Data agregarOtro(String key, int etiquetaID, String nombreRadio, Input1Listener listener) throws Exception {
		GridFormComponent.Data d = getView().agregarEspecifique(key, etiquetaID);
		
		RadioGroupOtherFieldGridFormComponentInput in = new RadioGroupOtherFieldGridFormComponentInput(d.radioGroup);
		in.agregarOtro("1", d.textField, listener);//agregando TextField a "1. SI"
		this.agregar(nombreRadio, in);
		if(onAgregarListener!=null)
			onAgregarListener.onAgregar(key, in);
		return d;
	}
	
	public static interface OnAgregarListener {
		void onAgregar(String key, RadioGroupOtherFieldInput in) throws Exception;
	}
	
	private class RadioGroupOtherFieldGridFormComponentInput 
	extends RadioGroupOtherFieldInput
	{

		public RadioGroupOtherFieldGridFormComponentInput(RadioGroupOtherField view) {
			super(view);
		}
						
		@Override
		protected void setOnClickListener(RadioButton rb) {
			rb.setTag(R.id.onClickListener, this);
		}
		
		@Override
		protected void setOnLongClickListener(RadioButton rb) {
			rb.setOnLongClickListener(this);
		}
		
		@Override
		protected void setOnCheckedChangeListener(RadioButton rb) {
			rb.setOnCheckedChangeListener(this);
		}
		
		@Override
		public boolean onPostGuardar() throws Exception {
			RadioGroupOtherField rg = getView();
			//gridForm.limpiarDialogo(rg);
			grid.guardar(rg);
			return super.onPostGuardar();			
		}
		
	}
	
	public String getValor(String key) {
		return grid.getValor(key);
	}

	public void setOnAgregarListener(GridFormComponentInput.OnAgregarListener onAgregarListener) {
		this.onAgregarListener = onAgregarListener;
	}	
	
	
}
