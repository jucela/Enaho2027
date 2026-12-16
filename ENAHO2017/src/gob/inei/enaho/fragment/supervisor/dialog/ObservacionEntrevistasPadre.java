package gob.inei.enaho.fragment.supervisor.dialog;

public interface ObservacionEntrevistasPadre {
	TipoItem getTipoItem();
	String getP201Seleccionado() throws Exception;
	void onDespuesGuardarSubdialogoItems(String codigo) throws Exception;
}
