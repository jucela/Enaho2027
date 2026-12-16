package util.form.respuesta;

import util.form.pregunta.Restriccion2;

public interface Input2 
extends Input
{	
	Input2 setValor(String valor1, String valor2) throws Exception;
	Input1 getInput1();
	Input1 getInput2();
	Input2 setRestriccion(Restriccion2 restriccion);
}
