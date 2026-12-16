package util.form.pregunta;

import util.form.respuesta.listener.AdvertenciaListener;

public class Restriccion2Impl 
extends RestriccionImpl<Restriccion2>
{
	
	public Restriccion2Impl(Restriccion2 restriccion, AdvertenciaListener advertenciaListener, boolean mostrarPrefijo, boolean opcional) {
		super(restriccion,advertenciaListener,mostrarPrefijo,opcional);
	}
	
	@Override
	protected final String validar(String valores[]) throws Exception {
		return getRestriccion().validar(valores[0],valores[1]);
	}	
}
