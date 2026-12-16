package util.form.respuesta;

import java.util.List;

import android.view.View;
import util.android.window.AceptarCancelarDialog;
import util.android.window.OnAceptarCancelarListener;
import util.form.Contenedor;
import util.form.CuestionarioContext;
import util.form.pregunta.Pregunta;
import util.form.pregunta.PreguntaImpl;
import util.form.pregunta.Restriccion;
import util.form.respuesta.listener.OnSetRelevanciaListener;
import util.form.respuesta.listener.ValorCommand;
import util.patron.command.Command1;

public abstract class AbstractInput<
C extends AbstractInput<C,I,VC>, 
I extends Input,
VC extends ValorCommand<I>> 
implements Input, View.OnLongClickListener
{
	
	private Formulario formulario;
//	private GrupoInput grupoInputPadre;
	private Input inputPadre;
	
	private PreguntaImpl pregunta;
	
	//Reemplazados por Inpu1Listener
//	private VC onGuardarListener;
//	private OnSetValorListener onPadreCambioValorListener;
	
	private final GrupoInputImpl subInputs;
	
	private String tituloPreguntaOmision;
			
	private Boolean relevanciaFija;
	private boolean relevancia;
	//false: pregunta es saltada
	//true: pregunta no es saltada

	private OnSetRelevanciaListener onSetRelevanciaListener;

	private Contenedor contenedor;
	private CuestionarioContext context;
	
	private boolean limpiando;
	
	private boolean saltoAutomatico;
	
	private boolean preguntarSiOmitir;
	
	private EventoListener onLimpiarListener;
	
	public AbstractInput() {		
		pregunta = new PreguntaImpl();		
		//pregunta.setMissing(Input.MISSING_1);//algunos RadioGroup pueden tener item '9'
		//onSetRelevanciaListener = this;
		contenedor = null;
		inputPadre = null;
		subInputs = new GrupoInputImpl(this);
		relevancia = true;
		relevanciaFija = null;
		formulario = null;
		limpiando = false;
		saltoAutomatico = false;
		preguntarSiOmitir = true;
	}
	
	///////// Metodos GrupoInput ////////////////
	
	@SuppressWarnings("unchecked")
	@Override
	public final C agregar(GrupoInput grupo) {
		this.subInputs.agregar(grupo);
		return (C)this;
	}

	@SuppressWarnings("unchecked")
	@Override
	public final C agregar(Input input) {
		this.subInputs.agregar(input);
		return (C)this;
	}
	
	@Override
	public final Input1 agregar(String nombre, Input1 input) throws Exception {		
		return subInputs.agregar(nombre, input);
	}
	
	@Override
	public final void getInputs(List<Input> lista, boolean incluirSubinputs) {
		lista.add(this);
		
		if(incluirSubinputs)
			subInputs.getInputs(lista,incluirSubinputs);
	}
	
	protected abstract void agregarInputs1(List<Input1> lista);
	
	@Override
	public final void getInputs1(List<Input1> lista, boolean incluirSubinputs) {
		agregarInputs1(lista);
		
		if(incluirSubinputs)
			subInputs.getInputs1(lista,incluirSubinputs);
	}
	////////////////////////////////////////////
	
	public abstract void onCambioValor() throws Exception;
	protected abstract void soloLimpiar() throws Exception;
	
	protected final void notificarCambioValorPadre() throws Exception {
		if(formulario!=null && formulario.isGuardarOnCambioValor()) {
			formulario.guardarSinValidar(this, false);
		}
	}
	
	protected abstract void registrarValor(RegistroImpl registro) throws Exception;
	
	public final void registrarValor(final RegistroImpl registro, boolean incluirSubinputs) throws Exception {
		registrarValor(registro);
		if(incluirSubinputs) {
			subInputs.iterar(new Command1<GrupoInput>() {				
				@Override
				public void execute(GrupoInput obj) throws Exception {
					obj.registrarValor(registro, true);
				}
			});
		}
	}

	protected final boolean isLimpiando() {
		return limpiando;
	}
	
	@SuppressWarnings("unchecked")
	public final C limpiar() throws Exception {
		limpiando = true;
		try {
			soloLimpiar();
			if(onLimpiarListener!=null)
				onLimpiarListener.onProcesar();
			onCambioValor();			
		}
		finally {
			limpiando = false;
		}
		return (C)this;
	}
	
	@SuppressWarnings("unused")
	private void testPreguntaPadre(String nombre) {
		testPregunta(nombre,true);
	}
	
	@SuppressWarnings("unused")
	private void testPregunta(String nombre) {
		testPregunta(nombre,false);
	}
	
	@SuppressWarnings("unused")
	private void testPregunta(String nombre, boolean esPreguntaPadre) {
		Pregunta p = null;
		
		if(esPreguntaPadre) {
			if(getInputPadre()!=null)
				p = getInputPadre().getPregunta();
		}
		else {
			p = getPregunta();
		}
		
		String nom = p!=null? p.getNombre() : "";
		boolean b = false;
		if(nom!=null && nom.trim().equals(nombre)) {
			b = true;//agregar BREAKPOINT aquí
		}
	}
	
	@Override
	public final C setRelevancia(boolean relevancia) {
		return setRelevancia(relevancia,true);
	}
	
	public final C setRelevancia(boolean relevancia, boolean limpiar) {
		return this.setRelevancia(relevancia,limpiar,true);
	}
	
	@SuppressWarnings("unchecked")		
	public final C setRelevancia(boolean relevancia, boolean limpiar, boolean ocultar) {
		try {
			//testPregunta("P302B");
			//testPregunta("P301B1");
			//testPregunta("P310C10");
			//testPregunta("P208A");
//			testPregunta("INFORMANTE");
//			testPregunta("P407H1");
			//testPregunta("P417");
//			testPregunta("P211C");
//			testPreguntaPadre("P217");
			//testPreguntaPadre("P601B4");
			
			//1. Para optimizar, solo se setea una nueva relevancia, sino se ignora.
			if(this.relevancia!=relevancia && relevanciaFija==null) {
				
				//2. Validando si debe setear la relevancia				
				if(debeSetearRelevancia(relevancia)) {				
					//3. Seteando la relevancia
					this.relevancia = relevancia;
					
					//RESPUESTA ACTUAL	
					onSetRelevancia(relevancia);
										
					//SUBRESPUESTAS
					setRelevanciaSubInputs(relevancia);			
					
					if(limpiar && !relevancia) {
						//1) Limpiar 
						//2) Ejecutar onCambioValor("") para actualizar cambios de relevancias definidas allí
						limpiar();
					}					
					
					if(ocultar) {
						mostrar(relevancia);
					}
					
					//onPostRelevanciaRelevancia(relevancia);
				}
			}
		} catch (Exception e) {
			getContext().manejarExcepcion(e);
		}
		return (C)this;
	}
	
	private boolean debeSetearRelevancia(boolean relevancia) throws Exception {
		boolean continuar = true;
		if(inputPadre!=null) {
			if(inputPadre.isRelevante()) {
				if(relevancia) {
					if(onSetRelevanciaListener!=null)
						continuar = onSetRelevanciaListener.onPadreRelevanteSetHijoRelevante();
				}
			}
			else {
				if(relevancia)
					continuar = false;
			}					
		}
//		else if(grupoInputPadre!=null) {
//			if(grupoInputPadre.isRelevante())
//				continuar = true;
//			else
//				continuar = false;
//		}
		
		return continuar;
	}
	
	//protected void onPostRelevanciaRelevancia(boolean relevancia) throws Exception {		
	//}
	
	protected void onSetRelevancia(boolean relevancia) throws Exception {
//		mostrar(relevancia);
	}
	
	private void mostrar(boolean mostrar) {
		if(contenedor!=null) {
			if(relevancia) {				 
				this.contenedor.mostrar();					
				//LO HACE APARECER O DESAPARECER
				//inicializar();
			}
			else {			
				this.contenedor.ocultar();						
			}	
		}
	}
	
	private void setRelevanciaSubInputs(boolean relevancia) throws Exception {
		subInputs.setRelevancia(relevancia);
		
//		for(Input in : subInputs.getInputs()) {
//			in.setRelevancia(relevancia);
//		}		
	}
	
	
	@SuppressWarnings("unchecked")
	/**
	 * Establece la relevancia siempre tendrá el componente. 
	 * Esta relevancia no podrá ser cambiada con setRelevancia() y setRelevanciaFija()
	 */
	public final C setRelevanciaFija(Boolean relevancia) {
		relevanciaFija = null;
		if(relevancia!=null) {
			setRelevancia(relevancia);
			relevanciaFija = relevancia;
		}
		return (C)this;
	}
	
	public void setGrupoInput(GrupoInputImpl grupoInput) {
//		this.grupoInputPadre = grupoInput;
		if(grupoInput instanceof Formulario)
			this.formulario = (Formulario) grupoInput;
	}
	
	@SuppressWarnings("unchecked")
	protected final C addRestriccion(Restriccion restriccion) {
		pregunta.addRestriccion(restriccion);
		return (C) this;
	}
	
		
	/*
	 * Retorna si se ejecutó correctamente alguno de los onGuardarListener 
	 */
	@Override
	public boolean onPostGuardar() throws Exception {
		return subInputs.onPostGuardar();
	}
	
	@Override
	public void onPadreCambioValor() throws Exception {
		
	}
	
	protected final void notificarCambioValorHijos() throws Exception {
		subInputs.onPadreCambioValor();		
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public C setOmitible(boolean omitible) {
		this.pregunta.setOmitible(omitible);
		return (C)this;
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public C setTituloPreguntaOmision(String titulo) {
		this.tituloPreguntaOmision = titulo;
		return (C)this;
	}
	
	@Override
	public PreguntaImpl getPregunta() {
		return pregunta;
	}
		
	@SuppressWarnings("unchecked")
	@Override
	public final C setSoloLectura(boolean soloLectura) {
		pregunta.setSoloLectura(soloLectura);
		soloLectura(soloLectura);
		return (C)this;
	}
	

	protected abstract void soloLectura(boolean soloLectura) ;
	
	@SuppressWarnings("unchecked")
	@Override
	public final C setRequerido(boolean requerido) {
		pregunta.setRequerido(requerido);
		setRequeridoSubInputs(requerido);
		return (C)this;
	}
	
	/**
	 * Solo asigna valor si requerido no ha sido inicializado anteriormente
	 */
	@SuppressWarnings("unchecked")
	public final C setRequeridoInicial(boolean requerido) {
		if(!pregunta.isRequeridoInicializado())
			return this.setRequerido(requerido);
		return (C)this;
	}
	
	protected void setRequeridoSubInputs(boolean requerido) {
		subInputs.setRequeridoInicial(requerido);
	}
	
	@Override
	public final boolean isRelevante() {
		return relevancia;
	}
		
	@Override
	public final boolean isValido() throws Exception {
		return isValido(null);
	}
	
	//Preprocesa el valor antes de validar.
	//1. Para el EditTextInput llama a onCambioValor()
	@Override
	public void onPreValidar() throws Exception {
		if(isExisteOmisionParaPreguntar()) {//si existe omision
			if(!preguntarSiOmitir) {//y no se debe preguntar
				setMissing();//llena con omision la pregunta
			}
		}
	}
			
//	@Override
//	public final GrupoInputImpl getSubInputs() {
//		return subInputs;
//	}
	
	public final boolean preguntarPorOmisiones(OnAceptarCancelarListener dialogAceptarCancelarListener) throws Exception {
		if(preguntarSiOmitir) {
			if(isExisteOmisionParaPreguntar()) {
				return soloPreguntarPorOmisiones(dialogAceptarCancelarListener);
			}
		}
		return false;
	}
	
	protected abstract boolean soloPreguntarPorOmisiones(OnAceptarCancelarListener dialogAceptarCancelarListener) throws Exception;
	
	public boolean isExisteOmisionParaPreguntar() throws Exception {
		return pregunta.isOmitible() && isVacio();
		//return pregunta.isOmitible() && pregunta.isRequerido() && isVacio();
		//return preguntarOmision && isRelevante() && isVacio();
	}

	//public boolean isPreguntarOmision() {
	//	return preguntarOmision;
	//}
	
	
	@Override
	public final String getMissing() {
		return pregunta.getMissing();
	}

	@SuppressWarnings("unchecked")
	public C setMissing(String missing) {
		pregunta.setMissing(missing);
		return (C)this;
	}
		
	@Override
	public String getTituloPreguntaOmision() {
		if(tituloPreguntaOmision!=null)
			return tituloPreguntaOmision;		
		return "¿Desea omitir: '"+pregunta.getEtiquetaCorta()+"'?";
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public C setContenedor(Contenedor contenedor) {
		this.contenedor = contenedor;
		return (C)this;
	}
	

	@SuppressWarnings("unchecked")
	public C setMensajeRequerido(String mensajeRequerido) {
		pregunta.setMensajeRequerido(mensajeRequerido);
		return (C)this;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public C setEtiquetaCorta(String etiqueta) {
		pregunta.setEtiquetaCorta(etiqueta);
		return (C)this;
	}

	
	public void setContext(CuestionarioContext context) {
		this.context = context;
	}

	public final CuestionarioContext getContext() {
		if(context==null)
			return getCuestionarioContextDefault();
		return context;
	}
	
	protected abstract CuestionarioContext getCuestionarioContextDefault();

	public Input getInputPadre() {
		return inputPadre;
	}
	
	@Override
	public void setInputPadre(Input inputPadre) {
		if(inputPadre!=null) {
			this.inputPadre = inputPadre;
			this.pregunta.setPreguntaPadre(inputPadre.getPregunta());
		}
	}

//	public void setOnPadreCambioValorListener(
//			OnSetValorListener onPadreCambioValorListener) {
//		this.onPadreCambioValorListener = onPadreCambioValorListener;
//	}
//	
//	@SuppressWarnings("unchecked")
//	public C setOnGuardarListener(VC onGuardarListener) {
//		this.onGuardarListener = onGuardarListener;
//		return (C)this;
//	}
	
	@Override
	public boolean onLongClick(View v) {
		if(!getPregunta().isSoloLectura()) {
			AceptarCancelarDialog d = new AceptarCancelarDialog(v.getContext(), this.getContext());
			d.setTitle("¿Desea limpiar el valor de '"+getPregunta().getEtiquetaCorta()+"'?");
			d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {			
				@Override
				public void onCerrar() throws Exception {
					
				}
				
				@Override
				public void onCancelar() throws Exception {
					
				}
				
				@Override
				public boolean onAceptar() throws Exception {
					//EditTextInput.this.setValor("");
					limpiar();
					return true;
				}
			});
			
			d.show();
		}
		
		return false;
	}
	
	public final boolean isGuardando() {
		if(formulario!=null)
			return formulario.isGuardando();
		
		if(inputPadre!=null)
			return inputPadre.isGuardando();
		
		return false;
	}
	
	public void setOnSetRelevanciaListener(OnSetRelevanciaListener onSetRelevanciaListener) {
		this.onSetRelevanciaListener = onSetRelevanciaListener;
	}
	
	public final void saltarSiguiente() {
		if(formulario!=null)
			formulario.saltar(this);
	}

	@Override
	public boolean isSaltoAutomatico() {
		return saltoAutomatico;
	}

	@SuppressWarnings("unchecked")
	@Override
	public C setSaltoAutomatico(boolean saltoAutomatico) {
		this.saltoAutomatico = saltoAutomatico;
		return (C)this;
	}
	
	protected final Formulario getFormulario() {
		return formulario;
	}

	public boolean isPreguntarSiOmitir() {
		return preguntarSiOmitir;
	}

	@SuppressWarnings("unchecked")
	public C setPreguntarSiOmitir(boolean preguntarSiOmitir) {
		this.preguntarSiOmitir = preguntarSiOmitir;
		return (C)this;
	}
	
	@Override
	public boolean isHijoDirectoDeFormulario() {
		return this.formulario!=null;
	}

	public void setOnLimpiarListener(EventoListener onLimpiarListener) {
		this.onLimpiarListener = onLimpiarListener;
	}
	
}
