package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho01.Cap200Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.util.List;

import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class IntercambioPersonasDialog
extends DialogFragmentComponentWithoutXML
{
	private String codperso;
	private String persona;
	private String actual;
	private String dia;
	private String seleccion;
	
	GrupoInputImpl grid01;
	GridComponentEnaho gridIntercambio;
	
	public SpinnerField spnNuevo; 
	SpinnerFieldInput inNuevo;
	
	public LabelComponent txtActual;
	
	public TextField txtPersona;
	Input1 inPersona;
			
	Formulario f;
	private Hogar hogar;

	private final Cap200Fragment fragmento;
	
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	public IntercambioPersonasDialog(Cap200Fragment fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl regActual) throws Exception {
				RegistroImpl regNuevo = new RegistroImpl();
				Cap200Entity cActual = enaho01Service.findCap200EntityByOrden(hogar, actual);
				Cap200Entity cNuevo = enaho01Service.findCap200EntityByOrden(hogar, inNuevo.getValor()); //modificar orden--
				
				regActual.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				regActual.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				regActual.agregar("HOGAR", hogar.getCodigoString());
				regActual.agregar("P201", cActual.p201);
				regActual.agregar("P201_ORDEN", inNuevo.getValor());
								
				regNuevo.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				regNuevo.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				regNuevo.agregar("HOGAR", hogar.getCodigoString());
				regNuevo.agregar("P201", cNuevo.p201);
				regNuevo.agregar("P201_ORDEN", actual);
				
				if (inNuevo.getValor().equals("01")) {					
					regNuevo.agregar("P203","7");
					regNuevo.agregar("P203A","0");
					regActual.agregar("P203", "1");										
					regActual.agregar("P203A", "1");					
				} 
				
				if (actual.equals("01")) {					
					regNuevo.agregar("P203","1");
					regNuevo.agregar("P203A","1");
					regActual.agregar("P203", "7");
					regActual.agregar("P203A", "0");
				}
				
				corregirP201P_PorIntercambio(cActual,regActual);
				corregirP201P_PorIntercambio(cNuevo,regNuevo);
				
				enaho01Service.guardarCap200(regActual,true);
				enaho01Service.guardarCap200(regNuevo,true);				
			}
		});
		
		txtPersona = new TextField(this.getActivity()).size(altoComponente, 500).readOnly().centrar();
		inPersona = new TextFieldInput(txtPersona);
		
		grid01 = new GrupoInputImpl(null);
		
		spnNuevo=EnahoUtil.getSpinnerField(getActivity(), altoComponente, 200);
		inNuevo = new SpinnerFieldInput(spnNuevo);		
		inNuevo
		.setMostrarSoloEtiqueta()
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {				
			}
		})
		.setEtiquetaCorta("Nuevo")		
		;
		grid01.agregar(inNuevo);		
		txtActual = new LabelComponent(this.getActivity()).size(altoComponente, 100);		
		gridIntercambio = new GridComponentEnaho(this.getActivity(),2);		
		gridIntercambio.agregarLabelComponent(R.string.p200_numActual, altoComponente, 200);
		gridIntercambio.addComponent(txtActual);
		gridIntercambio.agregarLabelComponent(R.string.p200_numNuevo, altoComponente, 200);
		gridIntercambio.addComponent(spnNuevo);
		f.agregar("P215", inNuevo);
		f.setRequeridoInicial(true);
	}
	
	
	public void corregirP201P_PorIntercambio(Cap200Entity c200, RegistroImpl reg) {
		String p201p = c200.p201p;
		if(p201p!=null && p201p.startsWith(""+Configuracion.nANHO)) {
			String orden = p201p.substring(p201p.length()-2);			
			p201p = p201p.substring(0,p201p.length()-2)+reg.getValorString("P201_ORDEN");
			reg.agregar("P201P",p201p);			
		}
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(0,txtPersona, gridIntercambio.component()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		List<Cap200Entity> lista = enaho01Service.findCap200ByHogar(hogar);
		for (Cap200Entity item: lista){
			if (!item.p201_orden.equals(actual)) inNuevo.agregar(item.p201_orden,item.p201_orden);
		}
		if (!(persona==null)) inPersona.setValor(persona);
		if (!(actual==null)) txtActual.setText(actual);		
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((Cap200Fragment)getParent()).cap200Controller.buscar();
		super.onCerrar();
	}

	public String getCodperso() {
		return codperso;
	}

	public void setCodperso(String codperso) {
		this.codperso = codperso;
	}	

	public String getActual() {
		return actual;
	}

	public void setActual(String actual) {
		this.actual = actual;
	}

	public String getDia() {
		return dia;
	}

	public void setDia(String dia) {
		this.dia = dia;
	}

	public String getSeleccion() {
		return seleccion;
	}

	public void setSeleccion(String seleccion) {
		this.seleccion = seleccion;
	}

	public Cap200Fragment getFragmento() {
		return fragmento;
	}

	public String getPersona() {
		return persona;
	}

	public void setPersona(String persona) {
		this.persona = persona;
	}
}