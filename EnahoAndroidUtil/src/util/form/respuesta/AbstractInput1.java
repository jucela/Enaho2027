package util.form.respuesta;

import java.util.ArrayList;
import java.util.List;

import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Pregunta;
import util.form.pregunta.Restriccion;
import util.form.pregunta.Restriccion1;
import util.form.pregunta.Restriccion1Impl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnInputInvalidoListener;
import util.form.respuesta.listener.OnSetNombre1Listener;
import util.form.respuesta.listener.AdvertenciaListener;
import util.form.respuesta.listener.ValorCommand1;

public abstract class AbstractInput1<C extends AbstractInput1<C>> 
extends AbstractInput<C,Input1,ValorCommand1>
implements Input1, Restriccion1
{
	private String valorPorDefecto = null;	
	
	//private OnGuardar1Listener onGuardarListener;
	//private OnCambioValor1Listener onPrimerSetValor;
	private OnCambioValor1Listener onCambioValorListener;
	private OnCambioValor1Listener onCambioValorAlternoListener;
	//private OnCambioValor1Listener onPostCambioValorPadreListener;
	private OnSetNombre1Listener onSetNombreListener;
	
	private OnCambioValor1Listener onCambioValorInternoListener;//protegido
	//private boolean limpiando = false;	
	//private boolean validando = false;
	
	private String valorAnterior;
	
	private List<Restriccion> restriccionesInmediatas;
	
	private Input1Listener subInputListener;
	
	public AbstractInput1() {
		addRestriccion(this);
		valorAnterior = null;
		restriccionesInmediatas = new ArrayList<Restriccion>();
	}
	
	@Override
	public boolean onPostGuardar() throws Exception {
		boolean guardar1 = false;
		if(subInputListener!=null) {
			subInputListener.onGuardar(getValorRelevante());
			guardar1 = true;
		}

		//va en una linea separada para que super.onPostGuardar() se ejecute
		boolean guardar2 = super.onPostGuardar();
		return guardar1 || guardar2;
	}
	
	@Override
	public final void onPadreCambioValor() throws Exception {
		if(subInputListener!=null) {
			this.setValor(subInputListener.onSetValor());
		}
		super.onPadreCambioValor();
	}
	
	@Override
	protected void agregarInputs1(List<Input1> lista) {
		lista.add(this);
	}
		
	@Override
	public void registrarValor(RegistroImpl registro) throws Exception {
		String nombre = getPregunta().getNombre();
		if(nombre!=null) {
			if(!registro.isExisteValor(nombre)) {//si el valor es nuevo
				registro.agregar(nombre,getValorRelevante());
			}
			else {//si ya existe un valor con ese nombre
				if(isRelevante()) {//reemplaza el valor, solo si es el nuevo valor es relevante
					registro.agregar(nombre,getValorRelevante());
				}
			}
		}
	}
	
	@SuppressWarnings("unchecked")
	//@Override
	public C setNombre(String nombre) throws Exception {
		this.getPregunta().setNombre(nombre);
		if(onSetNombreListener!=null) {
			onSetNombreListener.onSetNombre(this);
		}
		return (C)this;
	}
	
	@Override
	public boolean contieneValor(String valor) throws Exception {
		String v = this.getValor(); 
		return v!=null && v.equals(valor);
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public final C setValor(String valor) throws Exception {
		if(isRelevante()) {//nuevo
			onPreCambioValor(valor);
			
			if(valor!=null) {//para evitar setear nulo.
				soloSetValor(valor);				
			}
			onCambioValor(valor);
		}
		return (C)this;
	}
		
	protected void onPreCambioValor(String valor) {
		
	}

	protected abstract void soloSetValor(String valor) throws Exception;
	
	public final void onCambioValor() throws Exception {
//		String valor = this.getValor();
		String valor = this.getValorRelevante();
		
		if( (valorAnterior==null && valor!=null) || (valorAnterior!=null && !valorAnterior.equals(valor)) ) {
			onCambioValor(valor);//en el caso de CheckGroup exlusivo si modifica el valor al rechazar el check presionado
			
			valor = this.getValorRelevante();//porque quizas se haya modificado
			valorAnterior = valor;
		}		
	}	
	
	protected void onCambioValor(String valor) throws Exception {	
		if(!isGuardando()) {
			
			if(validarRestriccionInmediata(valor)) {			
				//if(onPostCambioValorListener!=null && valor!=null)
				if(valor!=null) {
					if(onCambioValorListener!=null)
						onCambioValorListener.onCambioValor(valor);
					
					if(onCambioValorAlternoListener!=null)
						onCambioValorAlternoListener.onCambioValor(valor);
				}
				
				if(onCambioValorInternoListener!=null)
					onCambioValorInternoListener.onCambioValor(valor);
				
				notificarCambioValorPadre();
				notificarCambioValorHijos();
								
			}			
		}		
		
	}

	@SuppressWarnings("unchecked")
	public C ejecutar(Input1Command comando) throws Exception {
		comando.execute(this);
		return (C)this;
	}
		
	@Override
	public final String getValorRelevante() throws Exception {
		if(isRelevante()) {
			String v = getValor();
			String vd = getValorPorDefecto(); 
			if(vd!=null && isVacio(v))
				return vd;
			else
				return v;
		}
		else
			return null;
	}		
	
	//////////////// VALIDACION ////////////////
	@Override
	public final boolean isValido(OnInputInvalidoListener listener) throws Exception {
		onPreValidar();
		
		boolean valido = true;
		
		//1. VALIDACION DE VACIO Y MISSING 
		Pregunta p = this.getPregunta();
		String valor = getValor();
		
		if(isVacio(valor)) {
			if(p.isRequerido()) {
				if(!p.isSoloLectura()) {
					//requestFocus();//repetido
					//throw new InputInvalidoException(p.getMensajeRequerido());
					listener.onInvalidoRestriccion(p.getMensajeRequerido());
					valido = false;
				}
			}
		}
		else {
			if(isMissing(valor)) {
				if(!p.isOmitible()) {
					listener.onInvalidoRestriccion(p.getPrefijo()+"No acepta valor por omisión");
					valido = false;
				}
			}
		}
		
		//2. VALIDACION DE RESTRICCIONES
		if(valido && !isMissing(valor))
			valido = getPregunta().validarRestricciones(listener,new String[]{valor});
		
		if(!valido)
			requestFocus();
		
		return valido;	
	}
	
	protected final boolean validarRestriccionInmediata(String valor) throws Exception {
		if(valor!=null && !restriccionesInmediatas.isEmpty()) {
			OnInputInvalidoListener listener = new OnInputInvalidoListener() {
				@Override
				public void onInvalidoRestriccion(String mensaje) {
					getContext().mostrarMensaje(mensaje);
				}
	
				@Override
				public void onInvalidoAdvertencia(String mensaje, OnAceptarCancelarListener onAceptarCancelarListener) {
					getContext().mostrarDialogo(mensaje, onAceptarCancelarListener);
				}

				@Override
				public void onAceptarAdvertencia() throws Exception {
					Formulario f = getFormulario();
					if(f!=null) {
						f.onAceptarAdvertencia();
					}
					
				}
			};
			
			if(!isMissing(valor))
				return getPregunta().validarRestricciones(listener, restriccionesInmediatas, new String[]{valor});
		}
		return true;
	}
		
	
	@Override
	public String validar(String valor) throws Exception {
		//if(!getPregunta().isOmitible() && valor!=null && valor.equals(getPregunta().getMissing()))
		//	return "No se acepta valor por omisión";
		return null;
	}
	
	//protected void validarValor(String valor) throws InputInvalidoException {		
	//}
	
/////////////////////////////////////////////////////////////
	
	
	
	protected final boolean isMissing(String valor) {
		return valor!=null && valor.equals(getPregunta().getMissing());
	}

	protected final boolean isVacio(String valor) {
		return valor==null || valor.trim().isEmpty();
	}
	
	@Override
	public final boolean isMissing() throws Exception {
		return isMissing(getValor());
	}	

	@Override
	public final boolean isVacio() throws Exception {
		return isVacio(getValor());
	}
	
	@Override
	public final boolean isVacioOMissing() throws Exception {
		String v = getValor();
		return isVacio(v) || isMissing(v);
	}
	
	@Override
	public final void setMissing() throws Exception {
		//if(isVacio()) {
		setValor(getMissing());
		//}
	}
	
	public String getValorPorDefecto() {
		return valorPorDefecto;
	}

	@SuppressWarnings("unchecked")
	public C setValorPorDefecto(String valorPorDefecto) {
		this.valorPorDefecto = valorPorDefecto;
		return (C)this;
	}
	
	@Override
	protected void soloLectura(boolean soloLectura) {
		
	}
				
	//public OnCambioValor1Listener getOnPostCambioValorListener() {
	//	return onCambioValorListener;
	//}

	@SuppressWarnings("unchecked")
	public C setOnCambioValorListener(OnCambioValor1Listener onCambioValorListener) {
		this.onCambioValorListener = onCambioValorListener;
		return (C)this;
	}
	
	@SuppressWarnings("unchecked")
	public C setOnCambioValorAlternoListener(OnCambioValor1Listener onCambioValorAlternoListener) {
		this.onCambioValorAlternoListener = onCambioValorAlternoListener;
		return (C)this;
	}

	//protected OnCambioValor1Listener getOnPostCambioValorInternoListener() {
	//	return onCambioValorInternoListener;
	//}

	protected void setOnCambioValorInternoListener(
			OnCambioValor1Listener onCambioValorInternoListener) {
		this.onCambioValorInternoListener = onCambioValorInternoListener;
	}

	public OnSetNombre1Listener getOnSetNombreListener() {
		return onSetNombreListener;
	}

	public void setOnSetNombreListener(OnSetNombre1Listener onSetNombreListener) {
		this.onSetNombreListener = onSetNombreListener;
	}

	//protected final boolean isValidando() {
	//	return validando;
	//}	
	

	@Override
	public C setOmitible(boolean omitible, String missing) {		
		return setOmitible(omitible).setMissing(missing);
	}
	
	public final boolean isOmitible() {
		return getPregunta().isOmitible();
	}
	
	@Override
	public C addRestriccion(Restriccion1 restriccion) {
		return super.addRestriccion(new Restriccion1Impl(restriccion,null,true,false));
	}
	
	@Override
	public C addRestriccionInmediata(Restriccion1 restriccion1) {
		restriccionesInmediatas.add(new Restriccion1Impl(restriccion1,null));
		return addRestriccion(restriccion1);
	}
	
	@Override
	public C addRestriccionSinPrefijo(Restriccion1 restriccion) {
		return super.addRestriccion(new Restriccion1Impl(restriccion,null,false,false));
	}
	
	
	public C addAdvertencia(Restriccion1 restriccion) {
		return addAdvertencia(restriccion,null);
	}
	
	public C addAdvertencia(Restriccion1 restriccion, AdvertenciaListener advertenciaListener) {
		return super.addRestriccion(new Restriccion1Impl(restriccion,advertenciaListener,true,true));
	}
	

	public void setSubInputListener(Input1Listener subInputListener) {
		this.subInputListener = subInputListener;
	}

}
