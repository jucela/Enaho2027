package gob.inei.enaho.fragment.enaho01.dialog;


import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho01.Cap900Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_900A;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.NumberUtil;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.EditTextInput;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.LinearLayout;

public class Cap900Dialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();	
	
	private String conglomerado;
	private String vivienda;
	private String hogar;
	private String persona;
	private String modo;
	
	private Hogar hog;
	
	TextField txt903;
	Input1 in903;
	
	GridComponentEnaho grid904;
	//@FieldAnnotation(orderIndex = 1)
	public TextField txt904;
	Input1 in904;
	
	//@FieldAnnotation(orderIndex = 2)
	public RadioGroupOtherField rg905;
	public Input1 in905;
	
	//@FieldAnnotation(orderIndex = 3)
	public IntegerField txt906;
	//public TextField txt906;
	public Input1 in906;
	
	
	GrupoInputImpl grid907;
	GridComponentEnaho gc907;
	
	//@FieldAnnotation(orderIndex = 4)
	public IntegerField txtMes;
	Input1 inMes;
	
	//@FieldAnnotation(orderIndex = 5)
	public IntegerField txtYear;
	Input1 inYear;	
	
	//@FieldAnnotation(orderIndex = 6)
	public RadioGroupOtherField rg908;
	public Input1 in908;
	
	private final Cap900Fragment fragmento;
	
	public Cap900Dialog(Cap900Fragment fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
	
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();			
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", conglomerado);
				reg.agregar("VIVIENDA", vivienda);
				reg.agregar("HOGAR", hogar);
				reg.agregar("COMPLETO", "1");
				enaho01Service.guardarCap900A(reg);
			}
		});
		
		grid904 = new GridComponentEnaho(this.getActivity(),2);
		
		txt903 = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();	
		in903 = new TextFieldInput(txt903);
		f.agregar("P903", in903);
		
		grid904.agregarLabelComponent(R.string.P12_nom, altoComponente, 200);
		txt904 = grid904.agregarTextField(altoComponente, 400);
		txt904.soloTexto();
		in904 = new EditTextInput(txt904);
		f.agregar("P904", in904);
		
		rg905 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);				
		in905 = new RadioGroupOtherFieldInput(rg905)
		.agregar("1", "Hombre")
		.agregar("2", "Mujer")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				int p905 = StringUtil.StringtoInt(valor);				
				if (p905==2) in908.setRelevancia(true);
					else in908.setRelevancia(false);
			}
		})		
		;
		;
		f.agregar("p905",in905);
		
				
		txt906 = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		txt906.addTextChangedListener(new TextWatcher() {			
			@Override
			public void onTextChanged(CharSequence arg0, int arg1, int arg2, int arg3) {
				Integer edad = StringUtil.StringtoInt(arg0.toString());
				Log.d("cambio906", "cambio906"+arg0.toString());
				try {
					if (edad>=12 && edad<=49 && StringUtil.StringtoInt(in905.getValor())==2) in908.setRelevancia(true);
					else in908.setRelevancia(false);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
			@Override
			public void beforeTextChanged(CharSequence arg0, int arg1, int arg2,
					int arg3) {
			}
			
			@Override
			public void afterTextChanged(Editable arg0) {
				
			}
		});
		
		in906 = new IntegerFieldInput(txt906)		
		.setMinimo(0)
		.setLongitudMaxima(3)		
		.setMaximo(130)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				Integer n906 = StringUtil.StringtoInt(valor);			    
			    if (n906>130) return "DEBE INGRESAR UN NUMERO ENTRE 0 Y 130";
				return null;
			}
		})
//		.setOnCambioValorListener(new OnCambioValor1Listener() {			
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				int edad = StringUtil.StringtoInt(valor);				
//				if (edad>=12 && edad<=49 && StringUtil.StringtoInt(in905.getValor())==2) in908.setRelevancia(true);
//					else in908.setRelevancia(false);
//			}
//		})		
		;
		f.agregar("p906",in906);		
		
		/*
		txt906 = new TextField(this.getActivity()).size(altoComponente, 150).callback("onChange906").maxLength(3)
				.inputType(INPUT_TYPE.ENTEROS).alfanumerico();
		in906 = new EditTextInput(txt906)		
		.setRequerido(true)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {				
				return null;
			}
		})
		;
		f.agregar("p906",in906);
		*/
		grid907 = new GrupoInputImpl(null);
		
		txtMes = new IntegerField(this.getActivity()).maxLength(2).size(altoComponente, 160);
		inMes = new IntegerFieldInput(txtMes)		
		.setEtiquetaCorta("Mes de Fallecimiento")
		.setMaximo(12)
		.setMinimo(1)
		;
		f.agregar("p907a",inMes);		
		grid907.agregar(inMes);
		
		txtYear = new IntegerField(this.getActivity()).maxLength(4).size(altoComponente, 160);
		inYear = new IntegerFieldInput(txtYear)		
		.setEtiquetaCorta("Año de Fallecimiento")
		.setMaximo(Configuracion.nANHO)
		.setMinimo(2012)
		;
		f.agregar("p907b",inYear);				
		grid907.agregar(inYear);
		
		gc907 = new GridComponentEnaho(this.getActivity(),2);		
		gc907.agregarLabelComponent(R.string.p900_mes, altoComponente+20, 120);
		gc907.addComponent(txtMes);
		gc907.agregarLabelComponent(R.string.p900_year, altoComponente+20, 120);
		gc907.addComponent(txtYear);
		
		rg908 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);				
		in908 = new RadioGroupOtherFieldInput(rg908)
		.agregar("1", "Embarazo?")
		.agregar("2", "Parto?")
		.agregar("3", "Sobreparto?")
		.agregarOtro("4","Otra causa?" ,new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hog, "p908", ""+StringUtil.StringtoInt(in903.getValor())); 
			}			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hog, "p908", ""+StringUtil.StringtoInt(in903.getValor()), valor); 
			}
		})
		;
		f.agregar("p908",in908);		
		
		f.setRequeridoInicial(true);
	}
	
	/*
	public void onChange906(FieldComponent field) {
		IntegerField cb = (IntegerField)field;
		//Input1 in903temp = new TextFieldInput(cb);
		try {
			int edad = StringUtil.StringtoInt(cb.getValue().toString());
			Log.d("cap900", "906:"+edad);
			if (edad>=12 && edad<=49 && StringUtil.StringtoInt(in905.getValor())==2) in908.setRelevancia(true);
				else in908.setRelevancia(false);
		} catch (Exception e) {
			((CuestionarioFragmentActivity)this.getActivity()).manejarExcepcion(e);
		}		
	}*/
	

	public void onChange906() {
		try {
			//int edad = StringUtil.StringtoInt(cb.getValue().toString());
			Log.d("cap900", "906:");			
		} catch (Exception e) {
			((CuestionarioFragmentActivity)this.getActivity()).manejarExcepcion(e);
		}
	}		
	
	
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		contenedor.addView(createQuestionSection(R.string.p903,txt903));
		contenedor.addView(createQuestionSection(R.string.p904,EnahoUtil.getAviso(this.getActivity(), R.string.p904_hint),txt904));
		contenedor.addView(createQuestionSection(R.string.p905,rg905));
		contenedor.addView(createQuestionSection(R.string.p906,EnahoUtil.getAviso(this.getActivity(), R.string.p906_hint),txt906));
		contenedor.addView(createQuestionSection(R.string.p907,gc907.component()));
		LinearLayout ly908;
		contenedor.addView(ly908 = createQuestionSection(R.string.p908,EnahoUtil.getAviso(this.getActivity(), R.string.p908_hint),rg908));
		in908.setContenedor(new ContenedorGoneView(ly908));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		hog = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();		
		if (modo.equals("nuevo")) {
			int cod = enaho01Service.findListaCap900AEntity(hog).size()+1;
			String codPersona = NumberUtil.intStringToString(""+cod, 2);
			in903.setValor(codPersona);
		} else {			
			CAMPOENA01A_CAP_900A e = enaho01Service.findCap900AEntity(hog, persona);
			UtilDNCE.entityToFormulario(e, f);
		}		 
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((Cap900Fragment)getParent()).cargarTabla();
		super.onCerrar();
	}

	public String getConglomerado() {
		return conglomerado;
	}

	public void setConglomerado(String conglomerado) {
		this.conglomerado = conglomerado;
	}

	public String getVivienda() {
		return vivienda;
	}

	public void setVivienda(String vivienda) {
		this.vivienda = vivienda;
	}

	public String getHogar() {
		return hogar;
	}

	public void setHogar(String hogar) {
		this.hogar = hogar;
	}

	public String getPersona() {
		return persona;
	}

	public void setPersona(String persona) {
		this.persona = persona;
	}

	public String getModo() {
		return modo;
	}

	public void setModo(String modo) {
		this.modo = modo;
	}
	
		
	
}
