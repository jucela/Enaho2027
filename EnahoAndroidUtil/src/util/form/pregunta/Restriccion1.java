package util.form.pregunta;

public interface Restriccion1
{
	
	//Valida: 		retorno NULO 
	//No valida: 	retorno DIFERENTE DE NULO. 
				//"abc": muestra mensaje; 
				//   "": no muestra mensaje 
	String validar(String valor) throws Exception;

}
