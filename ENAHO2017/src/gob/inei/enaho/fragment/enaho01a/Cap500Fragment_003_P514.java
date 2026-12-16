package gob.inei.enaho.fragment.enaho01a;


import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.listeners.GridFormComponentListener;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.GridFormComponentInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap500Fragment_003_P514 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_3";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	
	//private LabelComponent lblPeriodo;
	private LinearLayout ly514;
	public LinearLayout ly515;
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rg514;
	Input1 in514;
	
	GridFormComponent grid515;
	GridFormComponentInput inP515;
	
	@FieldAnnotation(orderIndex=2) 
	public RadioGroupOtherField rgP5151;	
	
	@FieldAnnotation(orderIndex=3) 
	public RadioGroupOtherField rgP5152;
	
	@FieldAnnotation(orderIndex=4) 
	public RadioGroupOtherField rgP5153;
	
	@FieldAnnotation(orderIndex=5) 
	public RadioGroupOtherField rgP5154;
	
	@FieldAnnotation(orderIndex=6) 
	public RadioGroupOtherField rgP5155;	
	
	@FieldAnnotation(orderIndex=7) 
	public RadioGroupOtherField rgP5156;	
	
	@FieldAnnotation(orderIndex=8) 
	public RadioGroupOtherField rgP5157;	
	
	@FieldAnnotation(orderIndex=9) 
	public RadioGroupOtherField rgP5158;
	
	@FieldAnnotation(orderIndex=10) 
	public RadioGroupOtherField rgP5159;	
	
	@FieldAnnotation(orderIndex=11) 
	public RadioGroupOtherField rgP51510;	
	
	@FieldAnnotation(orderIndex=12) 
	public RadioGroupOtherField rgP51511;
	
	@FieldAnnotation(orderIndex=14) 
	public RadioGroupOtherField rgP51512;	
	
	@FieldAnnotation(orderIndex=13) 
	public TextField txtP51511;
			
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500 cap;
	
	boolean adelantar;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500 - Ocupacion secundaria";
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
				
				enaho01AService.guardarCap500(reg,true);
				hogarService.guadarLogTiempo(rlt);
			}
		});
			
		// TODO Inicializar componentes aquí
		
		//lblPeriodo = new LabelComponent(getActivity()).size(altoComponente, WRAP_CONTENT);
		//lblPeriodo.setText(R.string.campoena01a_cap_500p500_periodo_referencia_fechas);
		//lblPeriodo.textSize(22).negrita();
				
		
		/*INICIO P514*/
		rg514 = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		in514 = new RadioGroupOtherFieldInput(rg514)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				if(!valor.isEmpty()) {
					boolean bval = valor.equals("1");
					inP515.setRelevancia(!bval);
					
				}
			}
		});
		f.agregar("P514",in514);
		/*FIN P514*/
		
		/*INICIO P515*/
		grid515 = new GridFormComponent(this,altoComponente,700,null);
		inP515 = new GridFormComponentInput(grid515);		
		rgP5151 = inP515.agregar("1", R.string.campoena01a_cap_500p5151,"P5151").getView().size(WRAP_CONTENT, 250);
		rgP5152 = inP515.agregar("2", R.string.campoena01a_cap_500p5152,"P5152").getView().size(WRAP_CONTENT, 250);
		rgP5153 = inP515.agregar("3", R.string.campoena01a_cap_500p5153,"P5153").getView().size(WRAP_CONTENT, 250);
		rgP5154 = inP515.agregar("4", R.string.campoena01a_cap_500p5154,"P5154").getView().size(WRAP_CONTENT, 250);
		rgP5155 = inP515.agregar("5", R.string.campoena01a_cap_500p5155,"P5155").getView().size(WRAP_CONTENT, 250);
		rgP5156 = inP515.agregar("6", R.string.campoena01a_cap_500p5156,"P5156").getView().size(WRAP_CONTENT, 250);
		rgP5157 = inP515.agregar("7", R.string.campoena01a_cap_500p5157,"P5157").getView().size(WRAP_CONTENT, 250);
		rgP5158 = inP515.agregar("8", R.string.campoena01a_cap_500p5158,"P5158").getView().size(WRAP_CONTENT, 250);
		rgP5159 = inP515.agregar("9", R.string.campoena01a_cap_500p5159,"P5159").getView().size(WRAP_CONTENT, 250);
		rgP51510 = inP515.agregar("10", R.string.campoena01a_cap_500p51510,"P51510").getView().size(WRAP_CONTENT, 250);
		rgP51512 = inP515.agregar("12", R.string.campoena01a_cap_500p51512,"P51512").getView().size(WRAP_CONTENT, 250);
		rgP51511 = inP515.agregarOtro("11", R.string.campoena01a_cap_500p51511,"P51511",
				new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P515", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P515", "1", valor);
			}
		}).radioGroup.size(WRAP_CONTENT, 250);
		
		grid515.setListener(new GridFormComponentListener() {			
			@Override
			public void onTodosNo() throws Exception {
				
			}
			
			@Override
			public void onCambioValor(String codigo, String subcodigo, boolean si) throws Exception {
//				boolean r = inP515.contieneValor("1");
//				in516.setRelevancia(r);
//				in517.setRelevancia(r);
//				in517A.setRelevancia(r);
//				in517B1.setRelevancia(r);
//				in517C.setRelevancia(r);
//				in517D.setRelevancia(r);
//				in518.setRelevancia(r);				
			}
		});
	
		f.agregar(inP515);
		/*FIN P515*/
		
		f.setRequeridoInicial(true);
		
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p514_tit));
		
		contenedor.addView(ly514=createQuestionSection(R.string.campoena01a_cap_500p514,Gravity.START|Gravity.CENTER_VERTICAL, rg514));
		contenedor.addView(ly515 =  createQuestionSection(R.string.campoena01a_cap_500p515, Gravity.START, grid515.component() ));	
		grid515.setContenedor(ly515);
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		this.adelantar = adelantar; 
		return true;//para que continue con cargarDatosOrThrow()
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();		
		
		cap = enaho01AService.findCap500Entity(miembro);
		entityToFormulario(cap, f);
		
		//TextView view = (TextView)lblPeriodo;
		//String temp = view.getText().toString();				
		//String tempPreg = getResources().getString(R.string.campoena01a_cap_500p500_periodo_referencia_fechas);
		//replaceText(lblPeriodo, Util.getListHashMap(temp, tempPreg));
		//replaceText(lblPeriodo, Util.getListHashMap("$",cap.getInicioPeriodoReferencia(),"#",cap.getFinPeriodoReferencia()));
		
		TextView view1 = (TextView)ly514.getChildAt(0);
		String temp1 = view1.getText().toString();				
		String tempPreg1 = getResources().getString(R.string.campoena01a_cap_500p514);
		//replaceText(lblPeriodo, Util.getListHashMap(temp1, tempPreg1));			
		replaceText(ly514, Util.getListHashMap("$",cap.getInicioPeriodoReferencia(),"#",cap.getFinPeriodoReferencia()));
		
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			grid515.setRelevanciaFija(false);
			inP515.setRelevanciaFija(false);
		}
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			grid515.setRelevanciaFija(false);
			inP515.setRelevanciaFija(false);
		}
		
		if(!adelantar) {
			if(f.isVacioDeValores())
				getActivityParent().retroceder();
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
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
}
