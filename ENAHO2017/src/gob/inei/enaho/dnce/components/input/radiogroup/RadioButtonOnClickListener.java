
package gob.inei.enaho.dnce.components.input.radiogroup;

import java.sql.SQLException;

import android.support.v4.app.Fragment;


public interface RadioButtonOnClickListener {
	void agregarSubvalores(String keyOpcion, RadioGroupOtherFieldInput in) throws Exception;
	void guardar(String keyOpcion, String keySubopcion) throws SQLException;
	String getValor(String keyOpcion) throws SQLException;
	Fragment getFragmento();
}
