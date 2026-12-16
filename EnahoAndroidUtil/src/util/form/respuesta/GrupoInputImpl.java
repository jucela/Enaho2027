package util.form.respuesta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import util.form.Contenedor;
import util.patron.command.Command1;

public class GrupoInputImpl 
implements GrupoInput
{

	private Boolean relevanciaFija;
	private boolean relevancia;
	private final Input inputContenedor;
	
	private final List<GrupoInput> gruposInput;	
	private Map<String,Input1> inputs1Todos = new HashMap<String,Input1>();
	
	private Contenedor contenedor;//es independiente de inputContenedor
//	private CuestionarioContext cuestionarioContext;
	
	public GrupoInputImpl(Input inputContenedor) {
		this.gruposInput = new ArrayList<GrupoInput>();
		this.inputContenedor = inputContenedor; 
		this.relevancia = true;
		this.relevanciaFija = null;
	}
	
	public void saltar(Input desde) {
		if(desde!=null && desde.isSaltoAutomatico()) {
						
			List<Input1> inputs1 = getInputs1Total();
			
			boolean encontrado = false;
			for(Input1 in :inputs1) {
				
				if(encontrado) {					
					in.requestFocus();//salto al siguiente
					break;
				}
				
				if(in.equals(desde))
					encontrado = true;
			}
		}
	}
	
	@Override
	public final GrupoInputImpl agregar(GrupoInput grupo) {
		this.gruposInput.add(grupo);
		return this;
	}

	@Override
	public final GrupoInputImpl agregar(Input input) {
		
		input.setInputPadre(inputContenedor);
		input.setGrupoInput(this);
		
		if(input instanceof Input1) {
			Input1 in = (Input1) input;
			onAgregarInput(in);
		}
		else if(input instanceof Input2) {
			Input2 in = (Input2) input;
			onAgregarInput(in.getInput1());
			onAgregarInput(in.getInput2());
		}	
		this.gruposInput.add(input);
		
		postAgregar(input);
		
		return this;
	}
	
	protected void postAgregar(Input input) {
		
	}
	
	private void onAgregarInput(Input1 input) {
		String nombre = input.getPregunta().getNombre();
		if(nombre!=null) {
			inputs1Todos.put(nombre.toUpperCase(Locale.getDefault()), input);		
		}
	}
	
	public final String findValor(String nombre) throws Exception {
		Input1 in = findInput1(nombre);
		if(in!=null)
			return in.getValor();
		return null;
	}
	
	public final Input1 findInput1(String nombre) throws Exception {
		if(nombre==null)
			return null;
		return inputs1Todos.get(nombre.toUpperCase(Locale.getDefault()));
	}
	
	@Override
	public final GrupoInputImpl setRequeridoInicial(boolean requerido) {
		for(GrupoInput in: gruposInput) {
			in.setRequeridoInicial(requerido);
		}
		return this;
	}
	
	@Override
	public final GrupoInputImpl limpiar() throws Exception {
		for(GrupoInput in: gruposInput) {
			in.limpiar();
		}
		return this;
	}
	
	//se parece a setRelevanciaFija de Input1
	@Override
	public final GrupoInputImpl setRelevanciaFija(Boolean relevancia) {
		relevanciaFija = null;
		if(relevancia!=null) {
			setRelevancia(relevancia);
			relevanciaFija = relevancia;
		}
		return this;
	}
	
	@Override
	public final GrupoInputImpl setRelevancia(boolean relevancia) {
		if(this.relevancia!=relevancia && relevanciaFija==null) {		
			this.relevancia = relevancia;
			
			for(GrupoInput in: gruposInput) {
				in.setRelevancia(relevancia);
			}
			
			if(contenedor!=null) {
				if(relevancia)
					contenedor.mostrar();
				else
					contenedor.ocultar();
			}
		}
		return this;
	}
	
	@Override
	public final boolean isRelevante() {
		return relevancia;
	}
	
	@Override
	public final boolean contieneValor(String valor) throws Exception {
		for(GrupoInput in: gruposInput) {
			if(in.contieneValor(valor)) {
				return true;
			}
		}
		return false;
	}
	
	
	public final void iterar(Command1<GrupoInput> comando) throws Exception {
		for(GrupoInput in: gruposInput) {
			comando.execute(in);
		}
	}
	
	public final void iterarInputs1(Command1<Input1> comando) throws Exception {
		for(Input1 in: getInputs1Total()) {
			comando.execute(in);
		}
	}
	
	@Deprecated
	public final List<Input> getInputsTotal() {
		List<Input> lista = new ArrayList<Input>();		
		getInputs(lista,true);
		//getInputsTotal_recursivo(lista,gruposInput);
		return lista;
	}
	
	private List<Input1> getInputs1Total() {
		List<Input1> lista = new ArrayList<Input1>();
		getInputs1(lista,true);
		//getInputs1Total_recursivo(lista,gruposInput);
		return lista;
	}	
	
	public final List<String> getNombresInputsEnTotal() {
		List<String> lista = new ArrayList<String>();
		List<Input1> inputs1 = getInputs1Total();
		for(Input1 in : inputs1) {
			if(in.getPregunta().getNombre()!=null)
				lista.add(in.getPregunta().getNombre());
		}
		return lista;
	}
	
	public final RegistroImpl getRegistro() throws Exception {
		RegistroImpl registro = new RegistroImpl();		
		List<Input> lista = getInputsTotal();		
		for(Input in : lista) {
			in.registrarValor(registro, false);
		}
		return registro;
	}
	
//	public final RegistroImpl getRegistro() throws Exception {
//		RegistroImpl registro = new RegistroImpl();		
//		agregarInputs_recursivo(registro,gruposInput);		
//		return registro;
//	}
	
//	public final RegistroImpl getRegistroNoRelevante() throws Exception {
//		RegistroImpl registro = new RegistroImpl();		
//		agregarInputs_recursivo(registro,gruposInput);		
//		return registro;
//	}
		
	
	@Override
	public final void onPreValidar() throws Exception {
		for(GrupoInput in : gruposInput) {
			in.onPreValidar();
		}
	}
	
	@Override
	public final boolean onPostGuardar() throws Exception {
		if(gruposInput.isEmpty())
			return true;
		
		boolean guarda = false;
		for(GrupoInput in : gruposInput) {
			if(in.onPostGuardar()) {
				guarda = true;
			}
		}
		return guarda;
	}
	
	public final void agregar(String nombre, String valor) throws Exception {
		Input1 in1 = inputs1Todos.get(nombre);
		if(in1!=null && in1 instanceof StringInput) {
			in1.setValor(valor);
		}
		else {		
			StringInput in = new StringInput();
			in.setNombre(nombre);
			in.setValor(valor);
			agregar(in);
		}
	}
	
	@Override
	public final Input1 agregar(String nombre, Input1 input) throws Exception {		
		input.setNombre(nombre);
		agregar(input);
		return input;
	}
		
	public final void agregar(String nombre1, String nombre2, Input2 input) throws Exception {		
		input.getInput1().setNombre(nombre1);		
		input.getInput2().setNombre(nombre2);
		agregar(input);
	}
	
	public final GrupoInputImpl setContenedor(Contenedor contenedor) {
		this.contenedor = contenedor;
		return this;
	}
	
//	@Override
//	public CuestionarioContext getContext() {
//		return cuestionarioContext;
//	}
//
//	@Override
//	public final void setContext(CuestionarioContext context) {
//		this.cuestionarioContext = context;
//	}

	@Override
	public final void registrarValor(RegistroImpl registro, boolean incluirSubinputs)
			throws Exception {
		for(GrupoInput in : gruposInput) {
			in.registrarValor(registro, incluirSubinputs);
		}
	}

	@Override
	public final void onPadreCambioValor() throws Exception {
		for(GrupoInput in : gruposInput) {
			in.onPadreCambioValor();
		}
	}

	/////  METODOS RECURSIVOS /////////////////////////
	
	@Override
	public final void getInputs(List<Input> lista, boolean incluirSubinputs) {
		for(GrupoInput g : gruposInput) {
			g.getInputs(lista, incluirSubinputs);
		}
	}
	
	@Override
	public final void getInputs1(List<Input1> lista, boolean incluirSubinputs) {
		for(GrupoInput g : gruposInput) {
			g.getInputs1(lista, incluirSubinputs);
		}
	}
	
	/*
	private final void getInputsTotal_recursivo(List<Input> lista, List<GrupoInput> grupos) {
		for(GrupoInput g : grupos) {
			if(g instanceof Input) {
				Input input = (Input) g;
				lista.add(input);			
				GrupoInputImpl subf = input.getSubInputs();
				getInputsTotal_recursivo(lista,subf.gruposInput);
			}
			if(g instanceof GrupoInputImpl) {
				GrupoInputImpl g1 = (GrupoInputImpl) g;
				getInputsTotal_recursivo(lista,g1.gruposInput);
			}
		}
	}
	*/
	
	/*
	private void agregarInputs_recursivo(RegistroImpl registro, List<GrupoInput> grupos) throws Exception {			
		for(GrupoInput g : grupos) {
			if(g instanceof Input) {
				Input input = (Input) g;
				input.registrarValor(registro, false);
			
				GrupoInputImpl subf = input.getSubInputs();
				agregarInputs_recursivo(registro, subf.gruposInput);
			}			
			if(g instanceof GrupoInputImpl) {
				GrupoInputImpl g1 = (GrupoInputImpl) g;
				agregarInputs_recursivo(registro,g1.gruposInput);
			}
		}		
	}
	*/	
	
	
	/*
	private void getInputs1Total_recursivo(List<Input1> lista, List<GrupoInput> grupos) {
		for(GrupoInput g : grupos) {
			if(g instanceof Input) {
				Input input = (Input) g;
				
				if(input instanceof Input1) {
					Input1 in = (Input1) input;
					lista.add(in);
				}
				else if(input instanceof Input2) {
					Input2 in = (Input2) input;
					Input1 in1 = in.getInput1();
					Input1 in2 = in.getInput2();
					lista.add(in1);
					lista.add(in2);
				}
				
				GrupoInputImpl subf = input.getSubInputs();
				getInputs1Total_recursivo(lista,subf.gruposInput);
			}
			
			if(g instanceof GrupoInputImpl) {
				GrupoInputImpl g1 = (GrupoInputImpl) g;
				getInputs1Total_recursivo(lista,g1.gruposInput);
			}
		}
	}
	*/
	
	/////////////////////////////////////////////

	public boolean isVacioDeInputs() {
		return gruposInput.isEmpty();
	}
	
	public final boolean isVacioDeValores() throws Exception {
		for(Map.Entry<String, Input1> e : inputs1Todos.entrySet()) {
			if(!e.getValue().isVacio()) {
				return false;
			}
		}
		return true;
	}
	
//	@Override
	public void eliminarInput(String nombre) {
		String item = nombre.toUpperCase(Locale.getDefault());
		inputs1Todos.remove(item);
		
		int i=0;
		for(GrupoInput g : gruposInput) {
			if(g instanceof Input) {
				Input in = (Input)g;
				if(item.equalsIgnoreCase(in.getPregunta().getNombre())) {
					gruposInput.remove(i);
					break;
				}
			}
			i++;
		}
	}
	
	
}
