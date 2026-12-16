package rmdl.util.funcion.string;

public class ExpresionConLetrasParseada 
extends ExpresionConVariablesParseada
{

	public ExpresionConLetrasParseada(String expresion) {
		super(expresion);
	}
	
	@Override
	protected String variableToString(String variable) {
		return variable;
	}
}
