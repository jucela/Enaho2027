package util.form.respuesta;

import util.form.pregunta.Restriccion1;

public interface Input1
extends Input
{
		
	void onCambioValor() throws Exception;
	String getValor() throws Exception;
	//int getValorInt();
	Input1 setValor(String valor) throws Exception;//void para que se aplique al ultimo		
	String getValorRelevante() throws Exception;

	Input1 setNombre(String columna) throws Exception;
	Input1 addAdvertencia(Restriccion1 restriccion);
	Input1 addRestriccion(Restriccion1 restriccion);
	Input1 addRestriccionInmediata(Restriccion1 restriccion);
	Input1 addRestriccionSinPrefijo(Restriccion1 restriccion);
	Input1 setOmitible(boolean omitible, String missing);
	boolean isMissing() throws Exception;
	boolean isVacioOMissing() throws Exception;
	
	Object getView();	
}
