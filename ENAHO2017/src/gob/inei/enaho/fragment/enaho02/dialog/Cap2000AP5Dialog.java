package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.enaho02.Cap2000Fragment_002;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2000A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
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
import android.view.Gravity;
import android.widget.LinearLayout;

public class Cap2000AP5Dialog extends DialogFragmentComponentWithoutXML
{
	private String p2005a;
	private String p2B1;
	private String p2B2;
	private String p2B3;
	private LinearLayout ly5e;
	
	public DecimalField txt5B;
	Input1 inP5B;

	public CheckGroupOtherField cgP5C;
	CheckGroupOtherFieldInput inP5C;
	public CheckBoxFieldInput inP5C1;	
	
	public RadioGroupOtherField rgP5D;
	Input1 inP5D;
	
	public RadioGroupOtherField rgP5E;
	Input1 inP5E;
	
	public CheckGroupOtherField cgP5F;
	CheckGroupOtherFieldInput inP5F;

	public TextField txtP5D_5_O;
	public TextFieldInput inOtro5D;
	
	public TextField txtP5E_5_O;
	public TextFieldInput inOtro5E;
	
	Formulario f;
	private Hogar hogar;
	protected Cap200Entity miembro;

	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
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
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("P2005A", p2005a);
				reg.agregar("COMPLETO", "1");
				
				enaho02Service.guardarCap2000A(reg);
			}
		});
		//B
		txt5B = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(3, 3).size(48, 130);
		inP5B= new DecimalFieldInput(txt5B)
		;
		f.agregar("P2005B", inP5B);
		//
		txtP5D_5_O=new TextField(this.getActivity()).maxLength(70).size(altoComponente, 500);
		inOtro5D = new TextFieldInput(txtP5D_5_O);
		
		txtP5E_5_O=new TextField(this.getActivity()).maxLength(70).size(altoComponente, 500);
		inOtro5E = new TextFieldInput(txtP5E_5_O);
		
		//C
		cgP5C = new CheckGroupOtherField(getActivity(), "0", altoComponente, MATCH_PARENT );
		inP5C = new CheckGroupOtherFieldInput(cgP5C);
		inP5C
		.agregar("1", R.string.campoena02a_cap_2000p5c_1,"P2005C1")
		.agregar("2", R.string.campoena02a_cap_2000p5c_2,"P2005C2")
		.agregar("3", R.string.campoena02a_cap_2000p5c_3,"P2005C3")
		.agregar("4", R.string.campoena02a_cap_2000p5c_4,"P2005C4")
		.agregar("5", R.string.campoena02a_cap_2000p5c_5,"P2005C5")
		.agregar("6", R.string.campoena02a_cap_2000p5c_6,"P2005C6")
		.agregarOtro("7", R.string.campoena02a_cap_2000p5c_7, "P2005C7", new Input1Listener() {
			
			@Override
			public String onSetValor() throws Exception {
				return enaho02Service.findDescripcionOtrosProductoById(miembro, "5C", p2005a);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho02Service.guardarOtrosProducto(miembro, "5C", p2005a, valor);
			}
		})
		;
		inP5C1 = (CheckBoxFieldInput) inP5C.getCheckBoxInput("P2005C7");
		f.agregar(inP5C);
		//D
		rgP5D = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rgP5D.setOrientation(ORIENTATION.VERTICAL);
		inP5D = new RadioGroupOtherFieldInput(rgP5D)		
		.agregar("1", "Propia?")				
		.agregar("2", "Alquilada?")
		.agregar("3", "Prestada o cedida?")
		.agregar("4", "Al partir?")
		.agregar("5", "Otro?")
		.agregarOtro("5",txtP5D_5_O, new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				
				return enaho02Service.findDescripcionOtrosProductoById(miembro, "5D", p2005a);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {

				enaho02Service.guardarOtrosProducto(miembro, "5D", p2005a, inOtro5D.getValor());
			}
		})
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				String msj1 = "Error: se declaró parcela No propia en P2B";
				String msj2 = "Error: se declaró parcela propia en P2B";
				if(valor.equals("1") && (!p2B1.equals("1") && p2B3.equals("3")))
					return msj1;
				if (valor.matches("[2345]") && (p2B1.equals("1") && !p2B3.equals("3"))) {
					return msj2;
				}
				return null;
			}
		})
        .setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				
				inP5E.setRelevancia(!valor.matches("[2345]"));
			}
		})
		;
		f.agregar("P2005D",inP5D);
		//E
		rgP5E = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rgP5E.setOrientation(ORIENTATION.VERTICAL);
		inP5E = new RadioGroupOtherFieldInput(rgP5E)		
		.agregar("1", "Título inscrito en registros públicos?")				
		.agregar("2", "Título PETT no inscrito?")
		.agregar("3", "Título sin registrar?")
		.agregar("4", "Título en tramite?")
		.agregar("5", "Certificado de posesión del Ministerio de Agricultura?")
		.agregar("6", "Certificado de posesión de la Comunidad Campesina o Comunidad Nativa?")
		.agregar("7", "Contrato de compra y venta?")
		.agregar("8", "Propietario sin título?")
		.agregar("9", "Herencia (hijuelas, declaratoria de herederos, etc.)?")
		.agregar("10", "Otro?")
		.agregarOtro("10",txtP5E_5_O, new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				
				return enaho02Service.findDescripcionOtrosProductoById(miembro, "5E", p2005a);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho02Service.guardarOtrosProducto(miembro, "5E", p2005a, inOtro5E.getValor());
			}
		});
		
		f.agregar("P2005E",inP5E);
		//F
		cgP5F = new CheckGroupOtherField(getActivity(), "0", altoComponente, MATCH_PARENT );
		inP5F = new CheckGroupOtherFieldInput(cgP5F);
		inP5F
		.agregar("1", R.string.campoena02a_cap_2000p5f_1,"P2005F1")
		.agregar("2", R.string.campoena02a_cap_2000p5f_2,"P2005F2")
		.agregar("3", R.string.campoena02a_cap_2000p5f_3,"P2005F3")
		.agregar("4", R.string.campoena02a_cap_2000p5f_4,"P2005F4")
		;
		f.agregar(inP5F);
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena02a_cap_2000p5b,txt5B));
		contenedor.addView(createQuestionSection(R.string.campoena02a_cap_2000p5c,Gravity.LEFT|Gravity.CENTER_VERTICAL,cgP5C));
		contenedor.addView(createQuestionSection(R.string.campoena02a_cap_2000p5d,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgP5D));
		contenedor.addView(ly5e=createQuestionSection(R.string.campoena02a_cap_2000p5e,rgP5E));
		inP5E.setContenedor(new ContenedorGoneView(ly5e));
		contenedor.addView(createQuestionSection(R.string.campoena02a_cap_2000p5f,Gravity.LEFT|Gravity.CENTER_VERTICAL,cgP5F));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro =  ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();

		CAMPOENA02_CAP_2000A e = enaho02Service.findCap2000APersonaEntityById(hogar,miembro.p201,p2005a);
		
		UtilDNCE.entityToFormulario(e, f);
	}
	
	@Override
	protected boolean onAceptar() throws Exception {

		return f.guardar();
		
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((Cap2000Fragment_002)getParent()).cargarTabla();
		super.onCerrar();
	}

	public String getP2005A() {
		return p2005a;
	}
	
	public void setP2005A(String p2005a) {
		this.p2005a = p2005a;
	}

	public String getP2B1() {
		return p2B1;
	}

	public void setP2B1(String p2b1) {
		this.p2B1 = p2b1;
	}

	public String getP2B2() {
		return p2B2;
	}

	public void setP2B2(String p2b2) {
		this.p2B2 = p2b2;
	}

	public String getP2B3() {
		return p2B3;
	}

	public void setP2B3(String p2b3) {
		this.p2B3 = p2b3;
	}
}