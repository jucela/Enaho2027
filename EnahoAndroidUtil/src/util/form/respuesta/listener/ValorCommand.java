package util.form.respuesta.listener;

import util.form.respuesta.Input;


public interface ValorCommand<I extends Input> 
{
	void execute(I in) throws Exception;	
	void executeRelevante(I in) throws Exception;
}
