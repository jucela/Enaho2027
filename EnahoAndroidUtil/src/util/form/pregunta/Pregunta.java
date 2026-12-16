package util.form.pregunta;

import util.form.respuesta.listener.OnInputInvalidoListener;

public interface Pregunta {
	boolean isSoloLectura();//readonly
	//Pregunta setSoloLectura(boolean soloLectura);
	
	String getNombre();
	//Pregunta setNombre(String nombre)  throws Exception;
	
	String getEtiquetaCorta();
	//Pregunta setEtiquetaCorta(String etiqueta);
	
	boolean isRequerido();
	//Pregunta setRequerido(boolean requerido);
	
	boolean isOmitible();
	
	boolean validarRestricciones(OnInputInvalidoListener listener, String valores[]) throws Exception;
	//boolean validarRestriccion(OnInputInvalidoListener listener, Restriccion r, String valores[]) throws Exception;
	
	String getMensajeRequerido();
	//void setMensajeRequerido(String mensaje);

	String getPrefijo();
}
