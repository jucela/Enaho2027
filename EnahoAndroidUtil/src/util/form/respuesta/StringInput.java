package util.form.respuesta;

import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;

public class StringInput 
extends AbstractInput1<StringInput>
{
	private String valor;

	@Override
	public String getValor() {
		return valor;
	}

	@Override
	protected void soloSetValor(String valor) throws Exception {
		this.valor = valor;
	}
	
	@Override
	public boolean soloPreguntarPorOmisiones(
			OnAceptarCancelarListener dialogAceptarCancelarListener) {
		return false;
	}

	@Override
	protected void soloLectura(boolean soloLectura) {
		
	}

	@Override
	public void requestFocus() {
		
	}

	@Override
	protected void soloLimpiar() throws Exception {
		soloSetValor("");
	}

	@Override
	public Object getView() {
		return null;
	}

	@Override
	protected CuestionarioContext getCuestionarioContextDefault() {		
		return null;
	}

	
}
