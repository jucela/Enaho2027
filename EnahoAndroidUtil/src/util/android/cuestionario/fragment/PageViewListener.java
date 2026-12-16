package util.android.cuestionario.fragment;

public interface PageViewListener {
	//Retorna si debe volver a la pagina anterior
	boolean onAnteriorPagina(PageView pv) throws Exception;

	//Retorna si debe pasar la pagina
	boolean onSiguientePagina(PageView pv) throws Exception;
	
	void onPaginaSeleccionada(boolean avanzando, PageView pv) throws Exception;

	//Retorna si el cambio de pagina debe ser pausado
	void onAntesCambioPagina(boolean avanzando, PageView pv, CambioPagina cambioPagina) throws Exception;
}
