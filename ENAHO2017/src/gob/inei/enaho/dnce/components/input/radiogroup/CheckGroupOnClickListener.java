
package gob.inei.enaho.dnce.components.input.radiogroup;

import java.sql.SQLException;

import android.support.v4.app.Fragment;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;


public interface CheckGroupOnClickListener {
	Fragment getFragmento();
	void agregarSubvalores(String key, CheckGroupOtherFieldInput in1) throws Exception;
	void guardar(String key, String key_subopcion, String valor) throws SQLException;
	String getValor(String key, String key_subopcion) throws SQLException;
}
