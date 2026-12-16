package util.form.respuesta.listener;

public interface OnSetRelevanciaListener {
	//Pregunta si debe volver relevante al hijo
	boolean onPadreRelevanteSetHijoRelevante() throws Exception;
}
