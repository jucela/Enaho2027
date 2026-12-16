package util.form.respuesta.listener;

import util.android.window.OnAceptarCancelarListener;

public interface OnInputInvalidoListener {
	void onInvalidoRestriccion(String mensaje);
	void onInvalidoAdvertencia(String mensaje, OnAceptarCancelarListener onAceptarCancelarListener);
	void onAceptarAdvertencia() throws Exception;
}
