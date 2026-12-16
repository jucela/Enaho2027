package util.form.pregunta;

import util.form.respuesta.listener.AdvertenciaListener;

public class Restriccion1Impl
extends RestriccionImpl<Restriccion1>
{

	public Restriccion1Impl(Restriccion1 restriccion, AdvertenciaListener advertenciaListener) {
		super(restriccion,advertenciaListener);
	}
	
	public Restriccion1Impl(Restriccion1 restriccion, AdvertenciaListener advertenciaListener, boolean mostrarPrefijo, boolean opcional) {
		super(restriccion,advertenciaListener,mostrarPrefijo,opcional);
	}

	@Override
	protected final String validar(String valores[]) throws Exception {
		return getRestriccion().validar(valores[0]);
	}
}
