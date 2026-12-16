package util.form;

import util.android.window.OnAceptarCancelarListener;
import util.exception.ManejarExcepcion;

public interface CuestionarioContext 
extends ManejarExcepcion
{
	void mostrarMensaje(String mensaje);
	void mostrarDialogo(String mensaje,	OnAceptarCancelarListener onAceptarCancelarListener);
}
