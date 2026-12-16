package util.form.pregunta;

import util.android.window.OnAceptarCancelarListener;
import util.form.respuesta.InputInvalidoException;
import util.form.respuesta.listener.OnInputInvalidoListener;
import util.form.respuesta.listener.AdvertenciaListener;

public abstract class RestriccionImpl<R> 
implements Restriccion
{	
	private final R restriccion;
	private final AdvertenciaListener advertenciaListener;
	private final boolean mostrarPrefijo;
	private final boolean opcional;
	
	private boolean aceptar;
	
	public RestriccionImpl(R restriccion, AdvertenciaListener advertenciaListener) {
		this(restriccion,advertenciaListener,true,false);
	}
	
	public RestriccionImpl(R restriccion, AdvertenciaListener advertenciaListener, boolean mostrarPrefijo, boolean opcional) {
		this.restriccion = restriccion;
		this.advertenciaListener = advertenciaListener;
		this.mostrarPrefijo = mostrarPrefijo;
		this.opcional = opcional;
		this.aceptar = false;//cuando se presionar Aceptar en mensaje de Advertencia
	}
	
	protected abstract String validar(String valores[]) throws Exception;

	@Override
	public boolean validar(OnInputInvalidoListener listener) throws Exception {
		return validar(listener,null,null);
	}
	
	@Override
	public boolean validar(OnInputInvalidoListener listener, 
			String prefijo, 
			String valores[]) throws Exception {
		try {
			validar(prefijo,valores);			
		}
		catch(InputInvalidoException e) {
			manejarInputInvalidoException(listener,e);
			return false;
		}		
		return true;		
	}
	
	private void validar(String prefijo, String valores[]) throws Exception {
		//if(r!=null) {
			/*
			//No validar el valor MISSING
			String v0 = valores[0];
			if(v0!=null && v0.equals(missing)) {
					return ;				
			}
			*/
			
			Restriccion r = this;
			String msj = validar(valores);
			if(msj!=null) {
				if(!r.isOpcional() || (r.isOpcional() && !aceptar) ) {				
					if(msj.isEmpty())
						throw new InputInvalidoException(msj,r);
					else {
						if(r.isMostrarPrefijo()) {
							throw new InputInvalidoException(prefijo+msj,r);
						}
						else {
							throw new InputInvalidoException(msj,r);
						}
					}				
				}
			}				
		//}
	}
	
	private void manejarInputInvalidoException(
			final OnInputInvalidoListener listener, 
			InputInvalidoException e
			) {
		final Restriccion r = e.getRestriccion();
		String msj = e.getMessage();
		
		if(listener!=null && msj!=null && !msj.isEmpty()) {
			if(r.isOpcional()) {//ADVERTENCIA
				listener.onInvalidoAdvertencia(msj, new OnAceptarCancelarListener() {					
					@Override
					public void onCerrar() throws Exception {
						
					}
					
					@Override
					public void onCancelar() throws Exception {
						
					}
					
					@Override
					public boolean onAceptar() throws Exception {
						aceptar = true;//para que la proxima vez no salga la advertencia
						listener.onAceptarAdvertencia();
						if(advertenciaListener!=null) {
							advertenciaListener.onAceptarAdvertencia();
						}
						return true;//para que se cierre el dialogo
					}
				});
			}
			else {//RESTRICCION
				listener.onInvalidoRestriccion(msj);			
			}			
		}
	}
	
	@Override
	public final boolean isMostrarPrefijo() {
		return mostrarPrefijo;
	}

	@Override
	public final boolean isOpcional() {
		return opcional;
	}

	public final R getRestriccion() {
		return restriccion;
	}
	
	
}
