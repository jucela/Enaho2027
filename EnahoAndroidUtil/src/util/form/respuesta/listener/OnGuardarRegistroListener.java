package util.form.respuesta.listener;

import util.form.respuesta.RegistroImpl;

public interface OnGuardarRegistroListener 
{
	void onGuardar(RegistroImpl reg) throws Exception;
	//void onMostrarMensaje(String mensaje);
}
