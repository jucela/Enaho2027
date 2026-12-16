package util.form.pregunta;

public interface Restriccion2 
{
	//Valida: 		retorno NULO 
	//No valida: 	retorno DIFERENTE DE NULO 
	String validar(String valor1, String valor2) throws Exception;

}
