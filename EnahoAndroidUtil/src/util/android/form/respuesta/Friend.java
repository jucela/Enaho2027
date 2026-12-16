package util.android.form.respuesta;

import util.android.widgets.deprecated.StringSpinner3View;

@SuppressWarnings("deprecation")
public class Friend {
	
	public static void setear(StringSpinner3View ss3v, String valor) throws Exception {
		ss3v.getInput().soloSetValor(valor);
	}
}
