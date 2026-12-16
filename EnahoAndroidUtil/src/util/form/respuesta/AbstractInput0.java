package util.form.respuesta;

import java.util.List;

import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion0Impl;
import util.form.respuesta.listener.OnInputInvalidoListener;
import util.form.respuesta.listener.ValorCommand;

public abstract class AbstractInput0<C extends AbstractInput0<C>> 
extends AbstractInput<C,Input,ValorCommand<Input>> {

	@Override
	public final void onCambioValor() throws Exception {
		
	}
	
	@Override
	public void registrarValor(RegistroImpl registro) throws Exception {
		
	}
	
	@Override
	public boolean contieneValor(String valor) {
		return false;
	}
	
	@Override
	protected void agregarInputs1(List<Input1> lista) {
		
	}
	
	@Override
	public boolean isValido(OnInputInvalidoListener listener)
			throws Exception {
				
		if(!this.getPregunta().validarRestricciones(listener, null)) {
			requestFocus();
			return false;
		}
		return true;
	}
	
	@Override
	public boolean isVacio() {
		return false;
	}

	
	@Override
	public void setMissing() throws Exception {
		// TODO Auto-generated method stub
		
	}
	
	
	//////////////////
	
	/*
	@Override
	public C setRequerido(boolean requerido) {
		getSubInputs().setRequerido(requerido);
		return super.setRequerido(requerido);
	}
	*/
	
	//@Override
	public final C setRestriccion(Restriccion0 restriccion) {
		return super.addRestriccion(new Restriccion0Impl(restriccion,null,true,false));
	}
	
}
