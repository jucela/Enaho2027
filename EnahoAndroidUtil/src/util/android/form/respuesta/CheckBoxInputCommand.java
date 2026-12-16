package util.android.form.respuesta;

import util.patron.command.Command1;


public interface CheckBoxInputCommand 
extends Command1<CheckBoxInput>
{
	void execute(CheckBoxInput input) throws Exception;
}
