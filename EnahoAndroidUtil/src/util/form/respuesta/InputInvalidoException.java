package util.form.respuesta;

import util.form.pregunta.Restriccion;

@SuppressWarnings("serial")
public class InputInvalidoException 
extends Exception
{
	private final Restriccion restriccion;
	
//	public InputInvalidoException(Exception e) {
//		super(e);
//	}
	
	public InputInvalidoException(String mensaje, Restriccion restriccion) {
		super(mensaje);
		this.restriccion = restriccion;
	}

	public Restriccion getRestriccion() {
		return restriccion;
	}
	
	
}
