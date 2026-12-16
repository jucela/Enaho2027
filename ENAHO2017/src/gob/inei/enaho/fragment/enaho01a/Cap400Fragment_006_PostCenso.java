package gob.inei.enaho.fragment.enaho01a;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.android.form.ContenedorGoneView;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

import java.util.HashMap;
import java.util.Map;

import android.widget.LinearLayout;

public class Cap400Fragment_006_PostCenso 

extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "400_6";
	private RegistroImpl rlt;
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgP101;
	Input1 inP101;
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgP102;
	Input1 inP102;
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgP103;
	Input1 inP103;
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
		
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_400 cap;
	
	public Hogar hogar;
	
	@Override
	public String getTitulo() {
		return "ENCUESTA POST CENSAL";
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
				reg.agregar("CODINFOR", cap.codinfor);
//				reg.agregar("COMPLETO", "1");
				enaho01AService.guardarCap400(reg,true);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("CODINFOR", cap.codinfor);				
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
		
		rgP101 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP101 = new RadioGroupOtherFieldInput(rgP101)
		.agregar("1", "En este hogar?")
		.agregar("2", "Empadronamiento especial: En el centro de trabajo y dejó cédula en su hogar?")
		.agregar("3", "Empadronamiento especial: En el hospital, aeropuerto, garitas de control ?")
		.agregar("4", "En otro lugar?")
		.agregar("5", "No fue censado")
		.agregar("6", "No sabe")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(valor.equals("1") || valor.equals("2") || valor.equals("3") || valor.equals("6")) {
					inP102.setRelevancia(false);
					inP103.setRelevancia(false);
				}				
				
				if(valor.equals("4")) { 					
					inP102.setRelevancia(true);
					inP103.setRelevancia(false);
				}
				
				if(valor.equals("5")) { 					
					inP102.setRelevancia(false);
					inP103.setRelevancia(true);
				}									
			}
		})	
		;
		
		
		
		f.agregar("C101", inP101);
		
		rgP102 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP102 = new RadioGroupOtherFieldInput(rgP102)
		.agregar("1", "En este distrito?")
		.agregar("2", "En otro distrito?")		
		;
		f.agregar("C102", inP102);
		
		rgP103 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP103 = new RadioGroupOtherFieldInput(rgP103)
		.agregar("1", "Hubo límite de personas a empadronar")
		.agregar("2", "No empadronaron los hogares secundarios")
		.agregar("3", "No fue empadronado/a por formar parte de otro hogar")
		.agregar("4", "No fue empadronado/a por ser pensionista")
		.agregar("5", "Discapacidad severa (Limitación para responder)")
		.agregar("6", "A las personas menores no les correspondía")
		.agregar("7", "Esperó al empadronador/a hasta las 5:00 de la tarde")
		.agregar("8", "El empadronador se retiró antes de las 5:00 de la tarde")
		.agregar("9", "Rechazó empadronamiento")
		.agregar("10", "Por falta de material")
		.agregar("11", "No llegó el/la empadronador/a")
		.agregar("12", "Nació posteriormente al día del Censo")
		.agregarOtro("13","Otro (Especifique)" ,new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {				
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "Censo103", "1");
			}			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "Censo103", "1", valor);
				 
			}
		})
		;
		f.agregar("C103", inP103);

		f.setRequeridoInicial(true);
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena01a_cap_400_censos));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_400_c101,rgP101));
		LinearLayout ly102;
		contenedor.addView(ly102 = createQuestionSection(R.string.campoena01a_cap_400_c102,rgP102));
		inP102.setContenedor(new ContenedorGoneView(ly102));
		LinearLayout ly103;
		contenedor.addView(ly103 = createQuestionSection(R.string.campoena01a_cap_400_c103,rgP103));
		inP103.setContenedor(new ContenedorGoneView(ly103));
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();			
		cap = enaho01AService.findCap400Entity(miembro);
		entityToFormulario(cap, f);
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		hogar = getActivityParent().getHogar();
		Conglomerado conglome = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo()); 
		Integer mes = Integer.valueOf(conglome.getMes().getCodigo());
		Integer year = Configuracion.nANHO;	
		
		if (year == 2018 && mes <= 4) {	
			return true;//para que continue con cargarDatosOrThrow()
		} else {
			if(adelantar)
				getActivityParent().continuar();
			else
				//getActivityParent().nextFragment(FragmentoEnaho.CAP500_1.ordinal());
				getActivityParent().retroceder();
			return false;
		}		
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {		
		return f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "Censo", "1", this);
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
}

