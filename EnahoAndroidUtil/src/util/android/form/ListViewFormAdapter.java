package util.android.form;

import util.android.cuestionario.fragment.PageView;
import util.form.respuesta.RegistroImpl;

public interface ListViewFormAdapter {
	//Input
	boolean getCompletado(String key) throws Exception;
	boolean getRelevancia(String key);
	
	//Dialog
	int getContentView();
	void onCreateDialog(String key, PageView pv) throws Exception;
	void onGuardar(String key, RegistroImpl r) throws Exception;
	void onSaltar(String key, RegistroImpl r) throws Exception;
	void onCancelar(String key) throws Exception;	
	String getTitulo(String key, String titulo);		
}
