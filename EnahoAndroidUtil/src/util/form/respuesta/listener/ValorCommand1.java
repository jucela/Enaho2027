package util.form.respuesta.listener;

import util.form.respuesta.Input1;

public abstract class ValorCommand1 
implements ValorCommand<Input1>
{
	public final void execute(Input1 in) throws Exception {
		execute(in.getValor());
	}
	
	public final void executeRelevante(Input1 in) throws Exception {
		execute(in.getValorRelevante());
	}
	
	public abstract void execute(String valor) throws Exception;
}
