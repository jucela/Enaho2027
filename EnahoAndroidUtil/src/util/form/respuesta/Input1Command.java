package util.form.respuesta;

import util.patron.command.Command1;

public interface Input1Command 
extends Command1<Input1>
{
	void execute(Input1 input) throws Exception;
}
