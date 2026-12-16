package gob.inei.enaho.dnce.components;

import gob.inei.dnce.components.EntityWithoutID;

import java.util.List;

import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.listener.OnGetValor1Listener;
import android.annotation.SuppressLint;

public class UtilDNCE {
	@SuppressLint("DefaultLocale")
	public static void entityToFormulario(final EntityWithoutID entity, Formulario f) throws Exception{	
		f.setGuardarOnCambioValor(false);
		
		if (entity == null) {
			f.limpiar();
			return;
		}

		f.setValor(new OnGetValor1Listener() {			
			@Override
			public String onGetValor(String nombreInput) throws Exception {
				return entity.getValorString(nombreInput);
			}
		});
	}

	public static void formularioToEntity(Formulario f, EntityWithoutID entity) throws IllegalArgumentException, IllegalAccessException, Exception {
		List<Input> inputs = f.getInputsTotal();
		for(Input input : inputs) {
			if(input instanceof Input1) {
				Input1 in = (Input1) input;
				String nombreCampo = in.getPregunta().getNombre();				
				entity.setValor(nombreCampo, in.getValor());				
			}
		}
	}
}
