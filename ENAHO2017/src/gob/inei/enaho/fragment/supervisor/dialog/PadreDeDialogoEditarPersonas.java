package gob.inei.enaho.fragment.supervisor.dialog;

import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;

public interface PadreDeDialogoEditarPersonas {

	SpinnerFieldInput getInputPersonas();

	void onDespuesActualizarComboPersonas(String p201) throws Exception;

}
