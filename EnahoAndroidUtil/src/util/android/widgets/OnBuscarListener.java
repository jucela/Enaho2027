package util.android.widgets;

import android.widget.TextView;

public interface OnBuscarListener {
	//Retorna true si la busqueda fue exitosa
	void onBuscar(String valor, TextView tvResultado) throws Exception;
}
