package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import util.form.CuestionarioContext;

public interface P202ADialogListener {

	void onSelectedPersonaPanel(PersonaPanelEntity p, Cap200Entity cap) throws Exception;

	CuestionarioContext getCuestionarioContext();
}
