package util.form.respuesta;

import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.pregunta.Pregunta;
import util.form.respuesta.listener.OnInputInvalidoListener;

public interface Input 
extends GrupoInput
{
	
	public static final String MISSING_1 = "9";	
	public static final String MISSING_1_1 = "9.9";
	public static final String MISSING_2 = "99";
	public static final String MISSING_3 = "999";
	public static final String MISSING_4 = "9999";
	public static final String MISSING_5 = "99999";
	public static final String MISSING_6 = "999999";
	public static final String MISSING_7_1 = "999999.9";
	public static final String MISSING_7_2 = "999999.99";
	
	//void inicializar() throws Exception;
	
	Pregunta getPregunta(); 	
	Input setRequerido(boolean requerido);
	
	boolean isValido(OnInputInvalidoListener onInvalidoInputListener) throws Exception;
	boolean isValido() throws Exception;
	
	boolean isVacio() throws Exception;//isVacio()
	
//	GrupoInputImpl getSubInputs();
	
	//Retorna si se mostrará por lo menos un Dialog
	boolean isExisteOmisionParaPreguntar() throws Exception;
	
	//Retorna si se mostrará el Dialog
	boolean preguntarPorOmisiones(OnAceptarCancelarListener dialogAceptarCancelarListener) throws Exception;
	
	String getMissing();
	void setMissing() throws Exception;
	
	Input setTituloPreguntaOmision(String titulo);
	String getTituloPreguntaOmision();
	
	void requestFocus();
	
	Input setSoloLectura(boolean soloLectura);
	Input setEtiquetaCorta(String etiqueta);

	void setInputPadre(Input inputPadre);
	void setGrupoInput(GrupoInputImpl grupoInput);
	boolean isGuardando();
	
	CuestionarioContext getContext();
	void setContext(CuestionarioContext context);
	
	Input setOmitible(boolean omitible);
	
	Input setSaltoAutomatico(boolean saltoAutomatico);
	boolean isSaltoAutomatico();
	
	boolean isHijoDirectoDeFormulario();
}
