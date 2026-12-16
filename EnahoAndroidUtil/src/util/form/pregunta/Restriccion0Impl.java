package util.form.pregunta;

import util.form.respuesta.listener.AdvertenciaListener;

public class Restriccion0Impl
extends RestriccionImpl<Restriccion0>
{
	
	public Restriccion0Impl(Restriccion0 restriccion, AdvertenciaListener advertenciaListener, boolean mostrarPrefijo, boolean opcional) {
		super(restriccion,advertenciaListener,mostrarPrefijo,opcional);
	}
	
	@Override
	protected final String validar(String valores[]) throws Exception {
		return getRestriccion().validar();
	}



}
