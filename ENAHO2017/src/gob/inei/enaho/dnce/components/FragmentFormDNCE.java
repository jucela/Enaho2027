package gob.inei.enaho.dnce.components;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.components.FragmentFormWithoutXML;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import android.support.v4.app.FragmentActivity;
import android.widget.LinearLayout;

/**
 * 
 * @author Rdelacruz
 *
 */
public abstract class FragmentFormDNCE 
extends FragmentFormWithoutXML
{
		
	
	private Formulario form;
	
	public FragmentFormDNCE() {
		this.setEliminarDobleToque(true);
	}
	  
	protected void inicializarFormulario(Formulario f) {
		f.setRequeridoInicial(true);
		form = f;
	}
	
//	@Override
//	protected void onFinalizarCargaInicial() {
//		if(form!=null)
//			form.setGuardarOnCambioValor(true);
//	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		// TODO Auto-generated method stub
		return false;
	}



	@Override
	public void cargarDatosOrThrow() throws Exception {
		// TODO Auto-generated method stub
		
	}



	



	protected final void antesCargarDatos() {
		if(form!=null)
			form.setGuardarOnCambioValor(false);//despues que se carguen los datos, recien se debe hacer true
	}
	
	public void entityToFormulario(EntityWithoutID entity, Formulario f) throws Exception {
		UtilDNCE.entityToFormulario(entity, f);
	}
	
	public void formularioToEntity(Formulario f, EntityWithoutID entity) throws Exception {
		UtilDNCE.formularioToEntity(f,entity);
	}
	
	public final CuestionarioContext getCuestionarioContext() {
		FragmentActivity a = this.getActivity();
		if(a instanceof CuestionarioContext) {
			return (CuestionarioContext) a;
		}
		return null;
	}
	
	@Override
	protected void manejarExcepcion(Exception e) {
		getCuestionarioContext().manejarExcepcion(e);
	}
	
}
