package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho01.Vivienda2Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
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

public class IntercambioHogarDialog
extends DialogFragmentComponentWithoutXML
{
	private String codperso;
	private String persona;
	private String actualHogarOrden;
	private String actualHogar;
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

	private final Vivienda2Fragment fragmento;
	
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	public IntercambioHogarDialog(Vivienda2Fragment fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				RegistroImpl regNuevo = new RegistroImpl();
				//Cap200Entity cActual = enaho01Service.findCap200EntityByOrden(hogar, actual);
				String cHogarReemplazo = hogarService.findHogaByHogarOrden(hogar, inNuevo.getValor()); //modificar orden--
				
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", actualHogar);
				reg.agregar("HOGAR_ORDEN", inNuevo.getValor());
				
				//reg.agregar("P201", cActual.p201);
				//reg.agregar("P201_ORDEN", inNuevo.getValor());
				regNuevo.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				regNuevo.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				regNuevo.agregar("HOGAR", cHogarReemplazo);
				regNuevo.agregar("HOGAR_ORDEN", actualHogarOrden);
				//regNuevo.agregar("P201", cNuevo.p201);
				//regNuevo.agregar("P201_ORDEN", actual);
				
				/*if (inNuevo.getValor().equals("1")) {
					regNuevo.agregar("P203","7");
					regNuevo.agregar("P203A","0");
					reg.agregar("P203", "1");
					reg.agregar("P203A", "1");
				}				
				if (actual.equals("1")) {
					regNuevo.agregar("P203","1");
					regNuevo.agregar("P203A","1");
					reg.agregar("P203", "7");
					reg.agregar("P203A", "0");
				}*/
				hogarService.actualizarHogarOrden(reg);
				hogarService.actualizarHogarOrden(regNuevo);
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
		f.agregar("HOGAR_ORDEN", inNuevo);
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(0,txtPersona, gridIntercambio.component()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		List<HogarEntity> lista = hogarService.findHogarOrdenByHogar(hogar);
		for (HogarEntity item: lista){
			if (!item.hogar_orden.equals(actualHogarOrden)) inNuevo.agregar(item.hogar_orden,item.hogar_orden);
		}
		if (!(persona==null)) inPersona.setValor(persona);
		if (!(actualHogarOrden==null)) txtActual.setText(actualHogarOrden);
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
		//return true;
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((Vivienda2Fragment)getParent()).actualizarListaHogares();
		super.onCerrar();
	}

	public String getCodperso() {
		return codperso;
	}

	public void setCodperso(String codperso) {
		this.codperso = codperso;
	}	

	public String getActualHogarOrden() {
		return actualHogarOrden;
	}

	public void setActualHogarOrden(String actualHogarOrden) {
		this.actualHogarOrden = actualHogarOrden;
	}

	public String getActualHogar() {
		return actualHogar;
	}

	public void setActualHogar(String actualHogar) {
		this.actualHogar = actualHogar;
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

	/*public Cap200Fragment getFragmento() {
		return fragmento;
	}*/

	public String getPersona() {
		return persona;
	}

	public void setPersona(String persona) {
		this.persona = persona;
	}
}