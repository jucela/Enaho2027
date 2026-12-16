package gob.inei.enaho.fragment.enaho01a;


import java.util.List;

import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.GridFormComponent.Valor;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.GridFormComponentRestriccion;
import gob.inei.dnce.listeners.OnGuardarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.GridFormComponentInput;
import gob.inei.enaho.dnce.components.input.UbigeoComponentInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.UbigeoComponent;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P419Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.TextViewInput;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap400Fragment_005_P419 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "400_5";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	private GridFormComponent gridP419;
	GridFormComponentInput ingP419;
//	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
		
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_400 cap;
	
//	private GrupoInputImpl g420;
	@FieldAnnotation(orderIndex = 1)
	//public CheckBoxField cb4201;	
	public RadioGroupOtherField rg4201;
	private Input1 in4201;
	private UbigeoComponent ub420;
	@FieldAnnotation(orderIndex = 2)
	public TextField txt420;
	private TextViewInput in4202;
	
	public RadioGroupOtherField rg420;
	
//	@FieldAnnotation(orderIndex = 3)
//	public RadioGroupOtherField rg422;
//	private Input1 in422;
	
	public Hogar hogar;
	
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 400";
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("COMPLETO", "1");
				enaho01AService.guardarCap400(reg,true);
				hogarService.guadarLogTiempo(rlt);
			}
		});
			
		// TODO Inicializar componentes aquí		
		//////////////////////////////////////////////////////////////
		gridP419 = new GridFormComponent(this, altoComponente, 550, P419Dialog.class);
		ingP419 = new GridFormComponentInput(gridP419);
		
		gridP419.agregar("1", R.string.campoena01a_cap_400p4191);
		gridP419.agregar("2", R.string.campoena01a_cap_400p4192);
		gridP419.agregar("3", R.string.campoena01a_cap_400p4193);
		gridP419.agregar("4", R.string.campoena01a_cap_400p4194);
		gridP419.agregar("5", R.string.campoena01a_cap_400p4195);
		gridP419.agregar("6", R.string.campoena01a_cap_400p4196);
		gridP419.agregar("7", R.string.campoena01a_cap_400p4197);
		gridP419.agregarEspecifique("8", R.string.campoena01a_cap_400p4198);
		gridP419.setRequerido(true);
		
		gridP419.setRestriccionInmediata(new GridFormComponentRestriccion() {
			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				// TODO Auto-generated method stub
				boolean a = enaho01AService.existeEsSaludCap414Entity(miembro);
				if(codigo.equals("1") && valor.equals(Valor.NO) && a) {
					return "Se declaro que se atendio en ESSALUD";
				}
				return null;
			}
		});
		
		gridP419.setOnGuardar(new OnGuardarPregunta() {			
			@Override
			public void onGuardar(Pregunta pregunta, boolean limpiar) throws Exception {
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("COMPLETO", "1");
				reg.agregar("P419"+pregunta.getCodigo(), pregunta.getRespuesta().getValor());
				
				String especifique = pregunta.getEspecifique();				
				if(limpiar) {
					reg.agregar("P419B"+pregunta.getCodigo(), (String) null);
					especifique = null;
				}
				
				if(pregunta.isEspecifique()) {
					enaho01AService.guardarOtrosPersona(miembro, "P419", pregunta.getCodigo(), especifique);
				}
				enaho01AService.guardarCap400(reg,true);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				return null;
			}

			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta)
					throws Exception {
				// TODO Auto-generated method stub
				
			}
		});
		
		
//		g420 = new GrupoInputImpl(null);		
//		cb4201 = new CheckBoxField(this.getActivity())
//		.size(altoComponente, 350)
//		.callback("onChangeNacioDistrito");
//		cb4201.setTag("1:0");		
//		cb4201.setText(R.string.p308c);		
//		in4201 = new CheckBoxFieldInput(cb4201);
//		f.agregar("P4201",in4201);
//		g420.agregar(in4201);
		
		rg4201 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);		
		in4201 = new RadioGroupOtherFieldInput(rg4201)
		.agregar("1", "Aquí en este distrito?")
		.agregar("2", "En Otro distrito")		
		.agregar("3", "No acude a establecimiento de salud")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {				
				if(valor.equals("2"))
				{
					in4202.setRelevancia(true);
					ub420.lockView(false);
					ub420.setValor("");
				}				
				
				if(valor.equals("1"))
				{	
					in4202.setRelevancia(true);					
					ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
					in4202.setValor(c.dpto+c.prov+c.dist);
					ub420.lockView(true);
				}				
				
				if(valor.equals("3"))
				{					
					in4202.setRelevancia(false);
					ub420.setValor("");
					ub420.lockView(true);					
				} 
					
			}
		})
		;
		f.agregar("P4201",in4201);
		
		ub420 = new UbigeoComponent(this,altoComponente, true);						
		txt420 = ub420.getTxtUBIGEO();
		in4202 = new UbigeoComponentInput(ub420)		
		.setOmitible(true);
		f.agregar("P4202",in4202);
		//g420.agregar(in4202);
		
		
//		rg422 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);		
//		in422 = new RadioGroupOtherFieldInput(rg422)
//		.agregar("1", "Si")
//		.agregar("2", "No")		
//		.agregar("3", "No sabe / No está segura");
//		f.agregar("P422",in4202);
				
		f.setRequeridoInicial(true);
		/*f.setRestriccion(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				if (!ingP419.contieneValor("1")) return "Verificar en la pregunta 415 si, en las 4 últimas semanas si fue cubierto por el seguro";	
				return null;
			}
		});*/
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		hogar = getActivityParent().getHogar();
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_vivienda));		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_400p419,createQuestionLabel(R.string.acepte_alternativas), gridP419.component()));
		
		LinearLayout q = createQuestionSection(rg4201,ub420.getBtnBuscarDistrito(),ub420.getComponent() );
		
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_300Ap420,q));
		in4201.setContenedor(new ContenedorGoneView(ly));
		
		in4202.setContenedor(new ContenedorGoneView(ub420.getBtnBuscarDistrito(),ub420.getComponent()));
		
//		contenedor.addView(q=createQuestionSection(R.string.campoena01a_cap_400p422,rg422));
//		in422.setContenedor(new ContenedorGoneView(q));
	}

	@Override
	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();			
		cap = enaho01AService.findCap400Entity(miembro);
		
//		Cap200Entity c200 = enaho01Service.findCap200EntityByID(miembro);
//		int edad = StringUtil.StringtoInt(c200.p208a);
//		in422.setRelevancia("2".equals(c200.p207) && (edad>=12 && edad <=49));
		
		entityToFormulario(cap, f);		
		gridP419.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {
				return cap.getValorString("P419"+it.getCodigo());
			}			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P419", it.getCodigo());
			}
		});
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,miembro)) {
			in4201.setRelevanciaFija(false);
			in4202.setRelevanciaFija(false);
		}
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			in4201.setRelevanciaFija(false);
			in4202.setRelevanciaFija(false);
		}
		
	}
	
	public void onChangeNacioDistrito(FieldComponent field) {
		CheckBoxField cb = (CheckBoxField)field;
		if(cb.isChecked()) {
			try {
				ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(miembro.conglome);
				in4202.setValor(c.dpto+c.prov+c.dist);
				ub420.lockView(true);
			} catch (Exception e) {
				getCuestionarioContext().manejarExcepcion(e);
			}
		}
		else {
				ub420.lockView(false);
		}
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {		
		return gridP419.guardar() 
				&& f.guardar();//f.guardar() debe estar al ultimo
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gridP419.guardarSinValidar()
				&& f.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "400", "1", this);
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
}
