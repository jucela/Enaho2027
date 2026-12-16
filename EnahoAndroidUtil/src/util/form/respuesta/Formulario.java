package util.form.respuesta;

import java.util.ArrayList;
import java.util.List;

import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion0Impl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGetValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.form.respuesta.listener.OnInputInvalidoListener;
import util.form.respuesta.listener.OnSetValorListener;
import util.form.respuesta.listener.AdvertenciaListener;

public class Formulario 
extends GrupoInputImpl
{	
	private boolean guardando;
	
	private final CuestionarioContext context;
	
	private OnGuardarRegistroListener onGuardarListener;
	private AdvertenciaListener advertenciaListener;
	
	//restriccion del formulario, para guardar inputs
	private List<Restriccion0Impl> restricciones;
	//private Restriccion0Impl advertencia;
	
	private boolean guardarOnCambioValor;
	
	private boolean valido;
	
	private OnCambioValor1Listener onSetValorListener;
	
	public Formulario(CuestionarioContext context) {
		super(null);
		this.context = context;
		guardando = false;
		guardarOnCambioValor = false;
		valido = false;
		restricciones = new ArrayList<Restriccion0Impl>();
	}
	
	
	@Override
	protected void postAgregar(Input input) {
		input.setContext(context);
	}
	
	public void update(RegistroImpl r) throws Exception {
		setGuardarOnCambioValor(false);
		
		List<Input> inputs = getInputsTotal();
		for(Input input : inputs) {
			if(input instanceof Input1) {
				Input1 in = (Input1) input;
				String nombre = in.getPregunta().getNombre(); 
				if(nombre!=null) {
					String v = r.getValorString(nombre);
					if(v!=null)//para evitar setear nulo
						in.setValor(v);
				}
			}
			else if(input instanceof Input2) {
				Input2 in = (Input2) input;
				Input1 in1 = in.getInput1();
				Input1 in2 = in.getInput2();
				if(in1.getPregunta().getNombre()!=null && in2.getPregunta().getNombre()!=null) {
					String v1 = r.getValorString(in1.getPregunta().getNombre());
					String v2 = r.getValorString(in2.getPregunta().getNombre());
					v1 = (v1==null?"":null);//para evitar setear nulo
					v2 = (v2==null?"":null);//para evitar setear nulo
					in.setValor(v1,v2);
				}
			}
		}
	}
		
	//////////////////////////////////////////////////
	
	public final boolean guardar() throws Exception {
		onPreValidar();
		
		guardando = true;
		try {
			if(onGuardarListener==null)
				throw new Exception("onGuardarListener nulo");
			valido = validar();
			return valido && guardarSinValidar();
			/*
			if(validar()) {
				guardarSinValidar();		
				return true;
			}
			*/
		}
		finally {
			guardando = false;
			valido = false;
		}
		//return false;
	}
	
	protected final boolean guardarSinValidar(Input input, boolean considerarOnPostGuardar) throws Exception {
		if(onGuardarListener==null)
			throw new Exception("onGuardarListener nulo");
		
		boolean guardar1 = false;
		RegistroImpl r = new RegistroImpl();	
		input.registrarValor(r, true);		
		if(!r.isVacio()) {
			onGuardarListener.onGuardar(r);
			guardar1 = true;
		}
		boolean guardar2 = false;
		if(considerarOnPostGuardar)
			guardar2 = input.onPostGuardar();
		return guardar1 || guardar2;
	}

	public final boolean guardarSinValidar() throws Exception {
		if(!isRelevante())
			return true;
		
		boolean guardandoAnterior = guardando;
		guardando = true;
		try {
			if(onGuardarListener==null)
				throw new Exception("onGuardarListener nulo");
			
			boolean guardar1 = false;
			RegistroImpl r = getRegistro();
			if(!r.isVacio()) {
				onGuardarListener.onGuardar(r);
				guardar1 = true;
			}
			
			boolean guardar2 = onPostGuardar();
			
			//if(guardar1 || guardar2)
			//	context.mostrarMensaje("GUARDADO");
			return guardar1 || guardar2;
		}
		finally {
			if(guardandoAnterior==false)
				guardando = false;
		}
	}

	public boolean isValido() {
		return valido;
	}


	@Deprecated
	public boolean preguntarPorOmisiones(OnAceptarCancelarListener dialogAceptarCancelarListener) throws Exception {
		List<Input> inputs = getInputsTotal();
		
		for(Input in : inputs) {
			if(in.isRelevante() && in.preguntarPorOmisiones(dialogAceptarCancelarListener))
				return true;
		}
		return false;
	}
	
	public boolean validarInputs(OnInputInvalidoListener onInvalidoInput) throws Exception {
		List<Input> inputs = getInputsTotal();
		for(Input in : inputs) {
			if(in.isRelevante()) {
				//Primero pregunto por omisiones
				if(in.preguntarPorOmisiones(null))
					return false;				
				
				//Luego valido restricciones
				if(!in.isValido(onInvalidoInput))
					return false;				
			}
		}
		return true;
	}
	
	private boolean validar() throws Exception {
			
		OnInputInvalidoListener listener = new OnInputInvalidoListener() {
			@Override
			public void onInvalidoRestriccion(String mensaje) {
				context.mostrarMensaje(mensaje);
			}

			@Override
			public void onInvalidoAdvertencia(String mensaje,
					OnAceptarCancelarListener onAceptarCancelarListener) {
				context.mostrarDialogo(mensaje, onAceptarCancelarListener);
			}

			@Override
			public void onAceptarAdvertencia() throws Exception {
				Formulario.this.onAceptarAdvertencia();
			}
		}; 
					
		return validarInputs(listener) 
				&& validarRestricciones(listener)
				//&& (advertencia==null || advertencia.validar(listener, null, null))				
		;
	}
	
	private boolean validarRestricciones(OnInputInvalidoListener listener) throws Exception {
		//para 1 restriccion
		//return restriccion==null || restriccion.validar(listener);
		
		//para n restrcciones
		for(Restriccion0Impl r: restricciones) {
			if(!(r==null || r.validar(listener)))
				return false;
		}
		return true;
	}

	public OnGuardarRegistroListener getOnGuardarListener() {
		return onGuardarListener;
	}

	public void setOnGuardarListener(OnGuardarRegistroListener onGuardarListener) {
		this.onGuardarListener = onGuardarListener;
	}


	public void addRestriccion(Restriccion0 restriccion) {
		this.restricciones.add(new Restriccion0Impl(restriccion,null,false,false));
	}
	
	public void addAdvertencia(Restriccion0 advertencia) {
		this.restricciones.add( new Restriccion0Impl(advertencia,null,false,true) );
	}

	public boolean isGuardando() {
		return guardando;
	}

	//lo usa AbstractInput.notificarCambioValorPadre()
	public boolean isGuardarOnCambioValor() {
		return guardarOnCambioValor;
	}

	public void setGuardarOnCambioValor(boolean guardarOnCambioValor) {
		this.guardarOnCambioValor = guardarOnCambioValor;
	}

	public void setAdvertenciaListener(AdvertenciaListener advertenciaListener) {
		this.advertenciaListener = advertenciaListener;
	}
	
	protected final void onAceptarAdvertencia() throws Exception {
		if(advertenciaListener!=null)
			advertenciaListener.onAceptarAdvertencia();
	}

	
	public void setValor(OnGetValor1Listener onGetValorListener) throws Exception {
				
		List<Input> inputs = this.getInputsTotal();
		for(Input input : inputs) {
			if(input instanceof Input1) {
				Input1 in = (Input1) input;
				String nombreCampo = in.getPregunta().getNombre();
				
				if(nombreCampo!=null) {
					
					String v = onGetValorListener.onGetValor(nombreCampo);
					
					if(v!=null) {
						in.setValor(v);
					}
					//NOTA: me borra valores seteados anteriormente. Mejor limpiarlo explicitamente
	//				else {
	//					in.limpiar();					
	//				}
				}
				else {//no tiene nombre
					if(in.isHijoDirectoDeFormulario())
						in.onPadreCambioValor();
				}
			}
		}
		
		
	}
}
