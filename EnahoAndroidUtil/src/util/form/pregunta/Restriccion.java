package util.form.pregunta;

import util.form.respuesta.listener.OnInputInvalidoListener;

public interface Restriccion {
	//Valida: 		retorno NULO 
	//No valida: 	retorno DIFERENTE DE NULO 
	//String validar(String valores[]) throws Exception;	
	boolean isMostrarPrefijo();
	boolean isOpcional();
	
	boolean validar(OnInputInvalidoListener listener) throws Exception;
	boolean validar(OnInputInvalidoListener listener,
			String prefijo, 
			String valores[]) throws Exception;
}
