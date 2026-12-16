package gob.inei.enaho.fragment.enaho01;

import android.annotation.SuppressLint;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap613HEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.android.form.ContenedorGoneView;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

@SuppressLint("DefaultLocale")
public class Cap613HDialog
extends DialogFragmentComponentItem
{
	private static final String FRAGMENTO = "613H";
	private RegistroImpl rlt;
	
	Formulario f;
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rg613h1;
	Input1 in613h1;
	
	@FieldAnnotation(orderIndex=2)
	public IntegerField txt613h2;
	Input1 in613h2;
	LabelComponent lbl613h2;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rg613h3;
	Input1 in613h3;
	
	@FieldAnnotation(orderIndex = 4)
	public DecimalField txt613h4;
	Input1 in613h4;
	LabelComponent lbl613h4;
	
	@FieldAnnotation(orderIndex=5)
	public RadioGroupOtherField rg613h5;
	Input1 in613h5;
	
	private LinearLayout ly613h2;
			
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P613HN", codigo);				
				reg.agregar("P613H", "1");				
				reg.agregar("COMPLETO", "1");				
				enaho01Service.guardarCap613H(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		rg613h1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in613h1 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg613h1)
		.agregar("1", "De lunes a viernes")
		.agregar("2", "De lunes a sábado")
		.agregar("3", "1 vez x semana")
		.agregar("4", "2 veces x semana")
		.agregar("5", "3 veces x semana")
		.agregarOtro("6", "Otra frecuencia",new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P613H1", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P613H1", "1", valor);
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				
			}
		})
		;
		f.agregar("P613H1",in613h1);
		
		lbl613h2 = new LabelComponent(this.getActivity())
		.size(altoComponente, 500)
		.negrita()
		.text("Número de raciones");		
		txt613h2 = new IntegerField(this.getActivity()).maxLength(2).size(altoComponente, 100);
		in613h2 = new IntegerFieldInput(txt613h2)
		.setOmitible(true,Input.MISSING_2)
		.setMinimo(1)
		;
		f.agregar("P613H2",in613h2);
		
		rg613h3 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rg613h3.setOrientation(ORIENTATION.VERTICAL);
		in613h3 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg613h3)
		.agregar("1", "Por el alimento?")
		.agregar("2", "Por otros pagos asociados (transporte del alimento, kerosene, cocinera, etc.)?")
		.agregar("3", "NO REALIZÓ NINGÚN PAGO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				in613h4.setRelevancia(!"3".equals(valor));
				in613h5.setRelevancia("3".equals(valor));
			}
		})
		;
		f.agregar("P613H3",in613h3);
		
		
		lbl613h4 = new LabelComponent(this.getActivity())
		.size(altoComponente, 300)
		.negrita()
		.text("3. Otro (Monto S/)");
		txt613h4 = new DecimalField(getActivity()).size(altoComponente, 250).maxLength(7);
		txt613h4.setDecimales(1);//numeric(7,1)		
		in613h4 = new DecimalFieldInput(txt613h4)
		.setOmitible(true,Input.MISSING_7_1);
		f.agregar("P613H4", in613h4);
		
		rg613h5 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in613h5 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg613h5)
		.agregar("1", "¿Apoya en la preparación de alimentos?")
		.agregar("2", "¿Apoya en otras labores?")
		.agregar("3", "¿Es caso social?")
		.agregar("4", "NO REALIZO NINGÚN PAGO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				
			}
		})
		;
		f.agregar("P613H5",in613h5);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		contenedor.addView(createQuestionSection(R.string.p613h1,rg613h1));
		contenedor.addView(ly613h2=createQuestionSection(R.string.p613h2,txt613h2));
		contenedor.addView(createQuestionSection(R.string.p613h3,rg613h3));
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.p613h4,txt613h4));
		in613h4.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(ly=createQuestionSection(R.string.p613h5,rg613h5));
		in613h5.setContenedor(new ContenedorGoneView(ly));		
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {		
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		rlt = hogarService.guardarLogTiempo(hogar,null,null,FRAGMENTO);
		Cap613HEntity e = enaho01Service.findCap613HEntity(hogar, codigo);
		UtilDNCE.entityToFormulario(e, f);
		
		replaceText(ly613h2, Util.getListHashMap("$", getNombreItem().replaceAll("\\?", "").toLowerCase()));
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}

}
