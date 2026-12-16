package gob.inei.enaho.fragment;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.IncentivoEntity;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class IncentivosFragment 
extends Enaho01Fragment {
	
	@FieldAnnotation(orderIndex = 1)
	public RadioGroupOtherField rgI1;
	public Input1 inI1;
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txtI1A;
	public Input1 inI1A;
	@FieldAnnotation(orderIndex = 3)
	public CheckGroupOtherField cgI2;
	public Input1 inI2;
	@FieldAnnotation(orderIndex = 3)
	public CheckGroupOtherField cgI3;
	public Input1 inI3;
	
	private Formulario f;
	private IncentivoEntity incentivo;
//	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - ENTREGA DE INCENTIVOS";
	}
	
	@Override
	public String getSubtitulo() {
		return getSubtituloVivienda();
	}
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		String conglomerado = a.getCodigoConglomerado();		
		ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(conglomerado);
		int mes = StringUtil.StringtoInt(c.mes);
		boolean modoLetras;
		if(Configuracion.nANHO<=2021 && mes<6) {
			modoLetras = true;
		}
		else {
			String vivienda = a.getVivienda();
			incentivo = viviendaService.findIncentivoEntity(conglomerado, vivienda);
			modoLetras = incentivo!=null && !StringUtil.esVacioONulo(incentivo.i2_a);
		}		
		
		f = new Formulario(this.getCuestionarioContext());
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)getActivity());
				String conglomerado = a.getCodigoConglomerado();
				String vivienda = a.getVivienda();
				reg.agregar("CONGLOME", conglomerado);
				reg.agregar("VIVIENDA", vivienda);
				viviendaService.saveOrUpdateIncentivo(reg);
			}
		});
		
	
		rgI1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rgI1.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inI1 = new RadioGroupOtherFieldInput(rgI1)
		.agregar("1", "SI")
		.agregar("2", "NO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				inI1A.setRelevancia(r);
				inI2.setRelevancia(r);
				inI3.setRelevancia(r);
			}
		})		
		;
		f.agregar("I1", inI1);
		
		/////////////////////////
		txtI1A = EnahoUtil.getIntegerField(this.getActivity(),altoComponente);	
		inI1A = new IntegerFieldInput(txtI1A);		
		f.agregar("I1A", inI1A);
		///////////////////////////
		
		cgI2 = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		//cgI2.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		if(modoLetras) {
			inI2 = new CheckGroupOtherFieldInput(cgI2)		
			.agregar("a", "Informativos (CD, textos, boletines)","I2_A")
			.agregar("b", "Para uso del Hogar (Bolso de lona, Bolsa de tela, Neceser hombre, Neceser mujer, Toalla)","I2_B")
			.agregarOtro("c", "Otro?","I2_C",new Input1Listener() {
				@Override
				public String onSetValor() throws Exception {
					return incentivo!=null ? incentivo.i2_otro : "";
				}
				
				@Override
				public void onGuardar(String valor) throws Exception {
					RegistroImpl reg = new RegistroImpl();						
					CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)getActivity());
					String conglomerado = a.getCodigoConglomerado();
					String vivienda = a.getVivienda();
					reg.agregar("CONGLOME", conglomerado);
					reg.agregar("VIVIENDA", vivienda);
					reg.agregar("I2_OTRO", valor);
					viviendaService.saveOrUpdateIncentivo(reg);		
				}
			})	
			;
		}
		else {
			inI2 = new CheckGroupOtherFieldInput(cgI2)		
			.agregar("1", "Bolsas con cierre","I2_1")
			.agregar("2", "Calendarios de mesa","I2_2")
			.agregar("3", "Publicaciones","I2_3")
			.agregar("4", "Neceser","I2_4")
			.agregar("5", "Resaltadores","I2_5")
			.agregar("6", "Bolso tocuyo","I2_6")
			.agregar("7", "Toallas","I2_7")
			.agregar("8", "Bolsas con pega pega","I2_8")
			.agregar("9", "Bolso azul taslan","I2_9")
			.agregarOtro("98", "Otro?","I2_98",new Input1Listener() {
				@Override
				public String onSetValor() throws Exception {
					return incentivo!=null ? incentivo.i2_otro : "";
				}
				
				@Override
				public void onGuardar(String valor) throws Exception {
					RegistroImpl reg = new RegistroImpl();						
					CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)getActivity());
					String conglomerado = a.getCodigoConglomerado();
					String vivienda = a.getVivienda();
					reg.agregar("CONGLOME", conglomerado);
					reg.agregar("VIVIENDA", vivienda);
					reg.agregar("I2_OTRO", valor);
					viviendaService.saveOrUpdateIncentivo(reg);		
				}
			})	
			;
		}
		
		//f.agregar("I2", inI2);
		f.agregar(inI2);		
		
		///////////////////////////
				
		cgI3 = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
//		rgI3.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		
		inI3 = new CheckGroupOtherFieldInput(cgI3)
		.agregar("a", "Por rechazo (parcial y/o total)","I3_A")
		.agregar("b", "Para difundir cultura estadística","I3_B")
		.agregar("d", "Por ser vivienda panel","I3_D")
		.agregarOtro("c", "Otro?", "I3_C", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return incentivo!=null ? incentivo.i3_otro : "";
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				RegistroImpl reg = new RegistroImpl();						
				CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)getActivity());
				String conglomerado = a.getCodigoConglomerado();
				String vivienda = a.getVivienda();
				reg.agregar("CONGLOME", conglomerado);
				reg.agregar("VIVIENDA", vivienda);
				reg.agregar("I3_OTRO", valor);
				viviendaService.saveOrUpdateIncentivo(reg);				
			}
		})
		;
		//f.agregar("I3", inI3);
		f.agregar(inI3);
		
		f.setRequeridoInicial(true);
	}

	@Override
	protected void addComponents(LinearLayout contenedor) {	
		LinearLayout ly;
		contenedor.addView(createQuestionSection(R.string.I1,rgI1));	
		contenedor.addView(ly=createQuestionSection(R.string.I1A,txtI1A));
		inI1A.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(createQuestionSection(R.string.I2,cgI2));
		contenedor.addView(createQuestionSection(R.string.I3,cgI3));
	}
	
	@Override
	public void cargarDatosOrThrow() throws Exception {
		f.limpiar();
		
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		String conglomerado = a.getCodigoConglomerado();
		String vivienda = a.getVivienda();		
		incentivo = viviendaService.findIncentivoEntity(conglomerado, vivienda);	
		
		f.agregar("CONGLOME", conglomerado);
		f.agregar("VIVIENDA", vivienda);
		entityToFormulario(incentivo,f);
		
//		CheckGroupOtherFieldInput incgI2 = (CheckGroupOtherFieldInput)inI2;
//		incgI2.getCheckBoxInput("I2_A").setRelevanciaFija(false);
//		incgI2.getCheckBoxInput("I2_B").setRelevanciaFija(false);		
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
		
	}

	@Override
	public Integer getPaginaSiguiente() throws Exception {
		return FragmentoEnaho.MARCO.ordinal();
	}
	
	
	
}
