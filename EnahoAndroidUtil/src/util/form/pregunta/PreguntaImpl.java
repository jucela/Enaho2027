package util.form.pregunta;

import java.util.ArrayList;
import java.util.List;

import util.form.respuesta.listener.OnInputInvalidoListener;

public class PreguntaImpl
implements Pregunta
{
	private Pregunta preguntaPadre;
	
	private final String MENSAJE_REQUERIDO = "Valor requerido";
	private String mensajeRequerido;
	
	private String nombre;
	private String etiquetaCorta;
	//private String etiqueta;	
	private boolean soloLectura = false;
	private Boolean requerido = null;
	private boolean omitible = false;
	
	//private Restriccion restriccionUsuario;//constraint
	private final List<Restriccion> restricciones = new ArrayList<Restriccion>();//constraints
	//private final List<Restriccion> restriccionesOpcionalesValidadas = new ArrayList<Restriccion>();
	private String missing;
	
	//@Override
	public PreguntaImpl setSoloLectura(boolean soloLectura) {
		this.soloLectura = soloLectura;
		return this;
	}
	
	@Override
	public boolean isSoloLectura() {
		return soloLectura;
	}
	
	/*
	public String getEtiqueta() {
		return etiqueta;
	}

	public PreguntaImpl setEtiqueta(String etiqueta) {
		this.etiqueta = etiqueta;
		return this;
	}
	*/
	
	public boolean isRequeridoInicializado() {
		return requerido!=null;
	}
	
	public boolean isRequerido() {
		return requerido!=null && requerido;
	}

	public PreguntaImpl setRequerido(boolean requerido) {
		this.requerido = requerido;
		return this;
	}

	public final String getNombre() {
		return nombre;
	}

	public PreguntaImpl setNombre(String nombre)  throws Exception {
		this.nombre = nombre;
		return this;
	}

	public PreguntaImpl setEtiquetaCorta(String etiquetaCorta) {
		this.etiquetaCorta = etiquetaCorta;
		return this;
	}
	
	public final void addRestriccion(Restriccion restriccion) {
		this.restricciones.add(restriccion);
	}
	
	@Override
	public boolean validarRestricciones(OnInputInvalidoListener listener, String valores[]) throws Exception {
		return validarRestricciones(listener, restricciones, valores)	;
	}
	
	public boolean validarRestricciones(OnInputInvalidoListener listener, List<Restriccion> restricciones, String valores[]) throws Exception {
		for(Restriccion r : restricciones) {
			if(!validarRestriccion(listener,r,valores) )
				return false;
		}
		return true;	
	}
	
	public boolean validarRestriccion(OnInputInvalidoListener listener, Restriccion r, String valores[]) throws Exception {
		return r.validar(listener,getPrefijo(),valores);
	}	
		
	public String getEtiquetaCorta() {
		if(etiquetaCorta!=null)
			return etiquetaCorta;
		return nombre==null?"":nombre;
	}
	
	
	/**
	 *	Concatena las etiquetas cortas del padre, hijo y los dos puntos (:) 
	 */
	@Override
	public String getPrefijo() {
		StringBuilder sb = new StringBuilder();
		if(preguntaPadre!=null) {
			sb.append(preguntaPadre.getEtiquetaCorta());
			sb.append(" ");
		}		
		
		String et = getEtiquetaCorta();
		if(et!=null && !et.trim().isEmpty()) {
			sb.append(et);
			sb.append(": ");
		}
		return sb.toString();
	}
	
	public String getMensajeRequerido() {
		if(mensajeRequerido!=null)
			return mensajeRequerido.replace("$", getPrefijo());
		return getPrefijo()+MENSAJE_REQUERIDO;
	}

	/**
	 * Usar $ para referirse a la pregunta
	 * @param mensajeRequerido
	 */
	public void setMensajeRequerido(String mensajeRequerido) {
		this.mensajeRequerido = mensajeRequerido;
	}

	public boolean isOmitible() {
		return omitible;
	}

	public void setOmitible(boolean omitible) {
		this.omitible = omitible;
	}

	public Pregunta getPreguntaPadre() {
		return preguntaPadre;
	}

	public void setPreguntaPadre(Pregunta preguntaPadre) {
		this.preguntaPadre = preguntaPadre;
	}
	
	public String getMissing() {
		return missing;
	}
	
	public Pregunta setMissing(String missing) {
		this.missing = missing;
		return this;
	}
}
