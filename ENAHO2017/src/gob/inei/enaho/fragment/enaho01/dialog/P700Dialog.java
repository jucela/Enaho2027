package gob.inei.enaho.fragment.enaho01.dialog;

import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.fragment.enaho01.Cap700Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap700BEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.android.form.ContenedorGoneView;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class P700Dialog
extends DialogFragmentComponentWithoutXML
{
	private String p702n;
	private String p702;
	private String p703;
	
	public TextField txt702;
	
	@FieldAnnotation(orderIndex = 1)
	public SpinnerField spn704;
	Input1 in704;
	@FieldAnnotation(orderIndex = 2)
	public TextField txt704;
	
	@FieldAnnotation(orderIndex = 3)
	public SpinnerField spn705;
	Input1 in705;
	@FieldAnnotation(orderIndex = 4)
	public TextField txt705;
	
	@FieldAnnotation(orderIndex = 5)
	public CheckBoxField cb706;
	public CheckGroupOtherField cg706;
	Input1 in706;
	
	@FieldAnnotation(orderIndex = 6)
	public CheckBoxField cb706A;
	public CheckGroupOtherField cg706A;
	Input1 in706A;
	public String fecha;
	
	Formulario f;
	private Hogar hogar;	
	//private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());				
				reg.agregar("P702N", p702n);
				
				reg.agregar("P702", p702);
				reg.agregar("P703", p703);
				
				reg.agregar("COMPLETO", "1");
				enaho01Service.guardarCap700Personas(reg);
				
				enaho01Service.guardarFecha700(getActivity(),hogar,fecha);
			}
		});
		
		txt702 = EnahoUtil.getTextField(getActivity(), altoComponente)
				.size(altoComponente, 600).readOnly();
						
		spn704 = EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		in704 = new SpinnerFieldInput(spn704)
		.agregar("01", "Institución Educativa o PRONOEI")
		.agregar("02", "Local comunal")
		.agregar("03", "Comedor popular")
		.agregar("04", "Establecimiento de Salud")
		.agregar("05", "En su casa")
		.agregar("06", "Municipio")
		.agregar("07", "Casa coordinadora, presidenta, socia, vecino, particular")
		.agregar("08", "Local Wawa Wasi")
		.agregar("09", "INABIF(CEDIF-Centro Comunal Familiar)")
		.agregar("10", "Iglesia")
		.agregarOtro("11", "Otro lugar", new Input1Listener() {
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P704", p702n);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P704", p702n, valor);				
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				//PREGUNTA: P704 PROGRAMAS DE AYUDA ALIMENTARIA – SEGÚN LUGAR ¿DÓNDE LO RECIBIÓ?
				if(p703.equals("03") || p703.equals("04"))
					if(!valor.equals("01"))
						return "Ver ayuda alimentaria según lugar donde lo recibió";
				
				//PREGUNTA: P704 PROGRAMAS DE AYUDA ALIMENTARIA – SEGÚN LUGAR ¿DÓNDE LO RECIBIÓ?
				if(p703.equals("05"))
					if(!valor.equals("08"))
						return "Ver ayuda alimentaria según lugar donde lo recibió";
				
				//PREGUNTA: P704 PROGRAMAS DE AYUDA ALIMENTARIA – SEGÚN LUGAR ¿DÓNDE LO RECIBIÓ?
				if(p703.equals("02"))
					if(!(valor.equals("02") 
							|| valor.equals("03") || valor.equals("05") 
							|| valor.equals("06") || valor.equals("07")
							|| valor.equals("10") || valor.equals("11")
							))
						return "Ver ayuda alimentaria según lugar donde lo recibió";
				
				return null;
			}
		})
		;
		txt704 = ((SpinnerFieldInput)in704).getTxtOTRO();
		f.agregar("P704",in704);
		
		spn705 = EnahoUtil.getSpinnerField(getActivity(), altoComponente+5);
		in705 = new SpinnerFieldInput(spn705)
		.agregar("01", "Diario")
		.agregar("02", "Semanal")
		.agregar("03", "Quincenal")
		.agregar("04", "Mensual")
		.agregar("05", "Bimestral")
		.agregar("06", "Trimestral")
		.agregar("07", "(2 veces x semana)")
		.agregar("08", "(3 veces x semana)")
		.agregar("09", "(4 veces x semana)")
		.agregarOtro("10", "Otra frecuencia", new Input1Listener() {
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P705", p702n);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P705", p702n, valor);				
			}
		})
		;
		txt705 = ((SpinnerFieldInput)in705).getTxtOTRO();
		f.agregar("P705",in705);
		
		cg706 = new CheckGroupOtherField(getActivity(), "0", altoComponente, 600);
		in706 = new CheckGroupOtherFieldInput(cg706)
		.agregar("1", "Sí, con dinero", "P706_1")
		.agregar("2", "Sí, realizando alguna labor", "P706_2")
		.agregar("3", "Sí, en especie", "P706_3")
		.agregarExclusivo("4", "No pagaron", "P706_4")
		.agregarExclusivo("5", "NO SABE", "P706_5")		
		.setEtiquetaCorta("P706")		
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				in706A.setRelevancia(valor.contains("1"));
			}
		})
		
		;
		f.agregar(in706);
		cb706 = cg706.getCheckBoxField("5");
		
		cg706A = new CheckGroupOtherField(getActivity(), "0", altoComponente, 750);
		in706A = new CheckGroupOtherFieldInput(cg706A)
		.agregar("1", "Por el alimento o ración?", "P706A_1")
		.agregar("2", "Por la preparación del alimento?", "P706A_2")
		.agregar("3", "Por el transporte del alimento, aviso por la radio?", "P706A_3")
		//.agregarOtroExclusivo("4", "Otros pagos?", "P706A_4", new Input1Listener() {			
		.agregarOtro("4", "Otros pagos?", "P706A_4", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P706", p702n);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P706", p702n, valor);
			}
		})
		.agregarExclusivo("5", "NO SABE", "P706A_5")
		.setEtiquetaCorta("P706A")
		;
		f.agregar(in706A);
		cb706A = cg706A.getCheckBoxField("5");
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.persona, txt702));
		contenedor.addView(createQuestionSection(R.string.p704, spn704, txt704));
		contenedor.addView(createQuestionSection(R.string.p705, spn705, txt705));
		contenedor.addView(createQuestionSection(R.string.p706, createQuestionLabel(R.string.acepte_alternativas), cg706));
		LinearLayout ly706a;
		contenedor.addView(ly706a = createQuestionSection(R.string.p706a, createQuestionLabel(R.string.acepte_alternativas), cg706A));
		in706A.setContenedor(new ContenedorGoneView(ly706a));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
						
		Cap200Entity persona = enaho01Service.findCap200EntityByID(hogar, p702);
		txt702.setValue(persona.getOrdenNombresApellidosYMas());
		
		Cap700BEntity e = enaho01Service.findCap700PersonaEntity(hogar,p702,p703);
		UtilDNCE.entityToFormulario(e, f);
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.getParentActivity(),hogar)) {
			in704.setRelevanciaFija(false);
			in705.setRelevanciaFija(false);
			in706.setRelevanciaFija(false);
			in706A.setRelevanciaFija(false);
		}
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
			((Cap700Fragment)getParent()).limpiarGrupoProgramas();
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((Cap700Fragment)getParent()).cargarTabla();
		super.onCerrar();
	}

	public String getP702() {
		return p702;
	}
	public void setP702(String p702) {
		this.p702 = p702;
	}
	public String getP703() {
		return p703;
	}
	public void setP703(String p703) {
		this.p703 = p703;
	}


	public String getP702n() {
		return p702n;
	}

	public void setP702n(String p702n) {
		this.p702n = p702n;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	
}
