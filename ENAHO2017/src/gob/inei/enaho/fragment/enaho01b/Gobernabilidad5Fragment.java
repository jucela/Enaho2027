package gob.inei.enaho.fragment.enaho01b;

import java.sql.SQLException;

import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01B_A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.android.form.ContenedorGoneView;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Gobernabilidad5Fragment 
extends Enaho01BFragment {
	
	private static final String FRAGMENTO = "01B_GOB5";
	private RegistroImpl rlt;
	
	Formulario f;	
	public Hogar hogar;
	protected Cap200Entity miembro;
	
	public LinearLayout ly2b[] = new LinearLayout[18];
	public LinearLayout lyCorrupcion;
	
	public String[] p2b = new String[18];
	
	public RadioGroupOtherField[] rgP2c = new RadioGroupOtherField[18];
	public Input1[] inP2c = new Input1[18];
	
	public RadioGroupOtherField[] rgP2d = new RadioGroupOtherField[18];
	public Input1[] inP2d = new Input1[18];
	
	public RadioGroupOtherField[] rgP2e = new RadioGroupOtherField[18];
	public Input1[] inP2e = new Input1[18];
	
	public RadioGroupOtherField[] rgP2f = new RadioGroupOtherField[18];
	public Input1[] inP2f = new Input1[18];
		
	//@FieldAnnotation(orderIndex=69)
	public RadioGroupOtherField rgP003;
	Input1 inP003;
	
	//@FieldAnnotation(orderIndex=70)
	public RadioGroupOtherField rgP004;
	Input1 inP004;
	
	//@FieldAnnotation(orderIndex=71)
	public CheckGroupOtherField cgProblemas;
	CheckGroupOtherFieldInput inCgProblemas;
	
	//@FieldAnnotation(orderIndex=72)
	public RadioGroupOtherField rgP006;
	Input1 inP006;
	
	//@FieldAnnotation(orderIndex=73)
	public RadioGroupOtherField rgP007;
	Input1 inP007;
	
	//@FieldAnnotation(orderIndex=74)
	public CheckGroupOtherField cg008;
	CheckGroupOtherFieldInput inCg008;	
	
	//@FieldAnnotation(orderIndex=75)
	public RadioGroupOtherField rgP009;
	Input1 inP009;
	
		
//	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
//	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	@Override
	protected void buildFields() throws Exception {
		
		f = new Formulario(getCuestionarioContext());
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {				
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				enaho01BService.guardarCap1BA(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		
			for (Integer i = 1; i <= 17 ; i++) {
				final Integer ii=i;
				rgP2c[i] = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
				inP2c[i] = new RadioGroupOtherFieldInput(rgP2c[i])		 
				.agregar("1", getResources().getString(R.string.campoena01b_cap_10p2c_1))
				.agregar("2", getResources().getString(R.string.campoena01b_cap_10p2c_2))
				.agregar("3", getResources().getString(R.string.campoena01b_cap_10p2c_3))
				.agregar("4", getResources().getString(R.string.campoena01b_cap_10p2c_4))
				.setOnCambioValorListener(new OnCambioValor1Listener() {			
					@Override
					public void onCambioValor(String valor) throws Exception {
						boolean r = !valor.equals("4");
						inP2d[ii].setRelevancia(r);				
						inP2e[ii].setRelevancia(r);
					}
					
				})
				;
				f.agregar("P2C"+i, inP2c[i]);
				
				rgP2d[i] = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
				inP2d[i] = new RadioGroupOtherFieldInput(rgP2d[i])		 
				.agregar("1", getResources().getString(R.string.campoena01b_cap_10p2d_1))
				.agregar("2", getResources().getString(R.string.campoena01b_cap_10p2d_2))
				.setOnCambioValorListener(new OnCambioValor1Listener() {			
					@Override
					public void onCambioValor(String valor) throws Exception {
						boolean r = valor.equals("2");				
						inP2e[ii].setRelevancia(r);
					}
				})
				;
				f.agregar("P2D"+i, inP2d[i]);
				
				rgP2e[i] = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
				inP2e[i] = new RadioGroupOtherFieldInput(rgP2e[i])		 
				.agregar("1", getResources().getString(R.string.campoena01b_cap_10p2e_1))
				.agregar("2", getResources().getString(R.string.campoena01b_cap_10p2e_2))
				.agregar("3", getResources().getString(R.string.campoena01b_cap_10p2e_3))
				.agregar("4", getResources().getString(R.string.campoena01b_cap_10p2e_4))
				.agregar("5", getResources().getString(R.string.campoena01b_cap_10p2e_5))
				.agregar("6", getResources().getString(R.string.campoena01b_cap_10p2e_6))		
				.agregarOtro("7", getResources().getString(R.string.campoena01b_cap_10p2e_7),new Input1Listener() {			
					@Override
					public String onSetValor() throws Exception {
						return enaho01BService.findDescripcionOtrosHogarById(hogar, "P2E"+ii, "1");
					}
					
					@Override
					public void onGuardar(String valor) throws Exception {
						enaho01BService.guardarOtrosHogar(hogar, "P2E1"+ii, "1", valor);
					}
				})
				;
				f.agregar("P2E"+i, inP2e[i]);				
				rgP2f[i] = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
				inP2f[i] = new RadioGroupOtherFieldInput(rgP2f[i])		 
				.agregar("1", getResources().getString(R.string.campoena01b_cap_10p2f_1))
				.agregar("2", getResources().getString(R.string.campoena01b_cap_10p2f_2))
				.agregar("3", getResources().getString(R.string.campoena01b_cap_10p2f_3))
				.agregar("4", getResources().getString(R.string.campoena01b_cap_10p2f_4))
				.agregar("5", getResources().getString(R.string.campoena01b_cap_10p2f_5))
				;
				f.agregar("P2F"+i, inP2f[i]);
			}
		
		
		rgP003 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP003 = new RadioGroupOtherFieldInput(rgP003)
		.agregar("1", "Si")
		.agregar("2", "No")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if (!(valor.contains("1"))){
					inP004.setRelevancia(false);
					inCgProblemas.setRelevancia(false);
					inP006.requestFocus();
				} else {
					inP004.setRelevancia(true);
					inCgProblemas.setRelevancia(true);
					inP004.requestFocus();					
				}
			}
		})
		;
		f.agregar("P3", inP003);		
		
		rgP004 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP004 = new RadioGroupOtherFieldInput(rgP004)
		
		.agregar("1", getResources().getString(R.string.campoena01b_cap_10p4_1))
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p4_2))
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p4_3))
		.agregar("4", getResources().getString(R.string.campoena01b_cap_10p4_4))
		.agregar("5", getResources().getString(R.string.campoena01b_cap_10p4_5))
		.agregar("6", getResources().getString(R.string.campoena01b_cap_10p4_6))
		.agregarOtro("7",getResources().getString(R.string.campoena01b_cap_10p4_7) ,new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P4", "1"); 
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P4", "1", valor); 
			}
		})
		.agregar("8", getResources().getString(R.string.campoena01b_cap_10p4_8))
		;		
		f.agregar("P4", inP004);		

		cgProblemas = new CheckGroupOtherField(getActivity(), "0", altoComponente+15, 740);
		inCgProblemas = new CheckGroupOtherFieldInput(cgProblemas);
		inCgProblemas.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				//onCambioCgGrupo(valor);			
			}
			
		});

		inCgProblemas.agregar("1", getResources().getString(R.string.campoena01b_cap_10p5_1), "P5_1")
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p5_2), "P5_2")
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p5_3), "P5_3")
		.agregar("4", getResources().getString(R.string.campoena01b_cap_10p5_4), "P5_4")
		.agregarExclusivo("5", getResources().getString(R.string.campoena01b_cap_10p5_5), "P5_5")
		;		
		f.agregar(inCgProblemas);
		
		rgP006 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP006 = new RadioGroupOtherFieldInput(rgP006)
		.agregar("4", getResources().getString(R.string.campoena01b_cap_10p6_1))
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p6_2))
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p6_3))
		.agregar("1", getResources().getString(R.string.campoena01b_cap_10p6_4))
		.agregar("5", getResources().getString(R.string.campoena01b_cap_10p6_5))		
		;		
		f.agregar("P6", inP006);		
		
		rgP007 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP007 = new RadioGroupOtherFieldInput(rgP007)
		.agregar("4", getResources().getString(R.string.campoena01b_cap_10p7_1))
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p7_2))
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p7_3))
		.agregar("1", getResources().getString(R.string.campoena01b_cap_10p7_4))
		.agregar("5", getResources().getString(R.string.campoena01b_cap_10p7_5))
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if ((valor.matches("[345]"))){
					inCg008.setRelevancia(false);
					inP009.requestFocus();
				} else {
					inCg008.setRelevancia(true);
					inCg008.requestFocus();					
				}
			}
		})
		;
		f.agregar("P7", inP007);		

		cg008 = new CheckGroupOtherField(getActivity(), "0", altoComponente+15, 740);
		inCg008 = new CheckGroupOtherFieldInput(cg008);
		inCg008.agregar("1", getResources().getString(R.string.campoena01b_cap_10p8_1), "P8_1")
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p8_2), "P8_2")
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p8_3), "P8_3")
		.agregarOtro("4",getResources().getString(R.string.campoena01b_cap_10p8_4),"P8_4", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P8", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P8", "1", valor);				
			}
		})		
		;
		f.agregar(inCg008);
		
		rgP009 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP009 = new RadioGroupOtherFieldInput(rgP009)
		.agregar("1", getResources().getString(R.string.campoena01b_cap_10p9_1))
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p9_2))
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p9_3))
		.agregar("4", getResources().getString(R.string.campoena01b_cap_10p9_4))		
		;
		f.agregar("P9", inP009);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException {
		
				
			LinearLayout ly2c[] = new LinearLayout[18];
			LinearLayout ly2d[] = new LinearLayout[18];
			LinearLayout ly2e[] = new LinearLayout[18];
			LinearLayout ly2f[] = new LinearLayout[18];
			LabelComponent lblTitulo = EnahoUtil.getSubTituloCapitulo(this.getActivity(), R.string.campoena01b_cap_10p2b_sub);
			LabelComponent lblAviso = EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_10p2b_hint);
			contenedor.addView((lyCorrupcion = createQuestionSection(lblTitulo, lblAviso)));
			
			for (Integer i = 1; i <= 17 ; i++) {
				ly2c[i] =createQuestionSection(R.string.campoena01b_cap_10p2c,rgP2c[i]);		
				ly2d[i] = createQuestionSection(R.string.campoena01b_cap_10p2d,rgP2d[i]);
				inP2d[i].setContenedor(new ContenedorGoneView(ly2d[i]));
				ly2e[i] = createQuestionSection(R.string.campoena01b_cap_10p2e,rgP2e[i]);
				inP2e[i].setContenedor(new ContenedorGoneView(ly2e[i]));
				ly2f[i] =createQuestionSection(R.string.campoena01b_cap_10p2f,rgP2f[i]);		
			}
			contenedor.addView(ly2b[1] = createQuestionSection(R.string.campoena01b_cap_10p2b_1,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[1],ly2d[1],ly2e[1],ly2f[1]));
			contenedor.addView(ly2b[2] = createQuestionSection(R.string.campoena01b_cap_10p2b_2,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[2],ly2d[2],ly2e[2],ly2f[2]));
			contenedor.addView(ly2b[3] = createQuestionSection(R.string.campoena01b_cap_10p2b_3,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[3],ly2d[3],ly2e[3],ly2f[3]));
			contenedor.addView(ly2b[4] = createQuestionSection(R.string.campoena01b_cap_10p2b_4,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[4],ly2d[4],ly2e[4],ly2f[4]));
			contenedor.addView(ly2b[5] = createQuestionSection(R.string.campoena01b_cap_10p2b_5,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[5],ly2d[5],ly2e[5],ly2f[5]));
			contenedor.addView(ly2b[6] = createQuestionSection(R.string.campoena01b_cap_10p2b_6,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[6],ly2d[6],ly2e[6],ly2f[6]));
			contenedor.addView(ly2b[7] = createQuestionSection(R.string.campoena01b_cap_10p2b_7,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[7],ly2d[7],ly2e[7],ly2f[7]));
			contenedor.addView(ly2b[8] = createQuestionSection(R.string.campoena01b_cap_10p2b_8,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[8],ly2d[8],ly2e[8],ly2f[8]));
			contenedor.addView(ly2b[9] = createQuestionSection(R.string.campoena01b_cap_10p2b_9,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[9],ly2d[9],ly2e[9],ly2f[9]));
			contenedor.addView(ly2b[10] = createQuestionSection(R.string.campoena01b_cap_10p2b_10,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[10],ly2d[10],ly2e[10],ly2f[10]));
			contenedor.addView(ly2b[11] = createQuestionSection(R.string.campoena01b_cap_10p2b_11,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[11],ly2d[11],ly2e[11],ly2f[11]));
			contenedor.addView(ly2b[12] = createQuestionSection(R.string.campoena01b_cap_10p2b_12,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[12],ly2d[12],ly2e[12],ly2f[12]));
			contenedor.addView(ly2b[13] = createQuestionSection(R.string.campoena01b_cap_10p2b_13,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[13],ly2d[13],ly2e[13],ly2f[13]));
			contenedor.addView(ly2b[14] = createQuestionSection(R.string.campoena01b_cap_10p2b_14,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[14],ly2d[14],ly2e[14],ly2f[14]));
			contenedor.addView(ly2b[15] = createQuestionSection(R.string.campoena01b_cap_10p2b_15,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[15],ly2d[15],ly2e[15],ly2f[15]));
			contenedor.addView(ly2b[16] = createQuestionSection(R.string.campoena01b_cap_10p2b_16,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[16],ly2d[16],ly2e[16],ly2f[16]));
			contenedor.addView(ly2b[17] = createQuestionSection(R.string.campoena01b_cap_10p2b_17,
					Gravity.START|Gravity.CENTER_VERTICAL,ly2c[17],ly2d[17],ly2e[17],ly2f[17]));
		
			for (Integer i = 1; i <= 17 ; i++) {
				inP2c[i].setContenedor(new ContenedorGoneView(ly2b[i]));
					
			}
		
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10p3,rgP003));	
		LinearLayout lyp4;
		contenedor.addView(lyp4 = createQuestionSection(R.string.campoena01b_cap_10p4,createQuestionLabel(R.string.campoena01b_cap_10_hint2), rgP004));		
		inP004.setContenedor(new ContenedorGoneView(lyp4));
		LinearLayout lyp5;
		contenedor.addView(lyp5 =  createQuestionSection(R.string.campoena01b_cap_10p5,createQuestionLabel(R.string.acepte_alternativas),cgProblemas));		
		inCgProblemas.setContenedor(new ContenedorGoneView(lyp5));		
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_10p6_hint));		
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10p6,Gravity.START|Gravity.CENTER_VERTICAL,rgP006));		
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10p7,Gravity.START|Gravity.CENTER_VERTICAL,rgP007));				
		LinearLayout lyp8;
		contenedor.addView(lyp8 = createQuestionSection(R.string.campoena01b_cap_10p8,createQuestionLabel(R.string.acepte_alternativas),cg008));
		inCg008.setContenedor(new ContenedorGoneView(lyp8));
		LinearLayout lyp9;
		contenedor.addView(lyp9 = createQuestionSection(R.string.campoena01b_cap_10p9,createQuestionLabel(R.string.campoena01b_cap_10_hint3) ,rgP009));
		inP009.setContenedor(new ContenedorGoneView(lyp9));
		
	}
	
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		miembro = getActivityParent().getMiembro();
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,miembro)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
		return super.preCargarDatos(adelantar);
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		miembro = getActivityParent().getMiembro();
		CAMPOENA01B_A e = enaho01BService.findCap01BAEntity(hogar);
		
				
			p2b[1] = e.p2b1; 		p2b[2] = e.p2b2; 		p2b[3] = e.p2b3;		p2b[4] = e.p2b4;
			p2b[5] = e.p2b5;		p2b[6] = e.p2b6;		p2b[7] = e.p2b7;		p2b[8] = e.p2b8;
			p2b[9] = e.p2b9;		p2b[10] = e.p2b10;		p2b[11] = e.p2b11;		p2b[12] = e.p2b12;
			p2b[13] = e.p2b13;		p2b[14] = e.p2b14;		p2b[15] = e.p2b15;		p2b[16] = e.p2b16;
			p2b[17] = e.p2b17;
			lyCorrupcion.setVisibility(View.GONE);
			Boolean tituloCorrupcion = true;
			for (int i = 1; i <= 17 ; i++)
				if (p2b[i] != null && p2b[i].equals("1")) {				
					if (tituloCorrupcion) {
						lyCorrupcion.setVisibility(View.VISIBLE);
						tituloCorrupcion = false;
					}				 
					inP2c[i].setRelevancia(true);
					inP2d[i].setRelevancia(true);
					inP2e[i].setRelevancia(true);
					inP2f[i].setRelevancia(true);
					
					
				} else {
					inP2c[i].setRelevancia(false);
					inP2d[i].setRelevancia(false);
					inP2e[i].setRelevancia(false);
					inP2f[i].setRelevancia(false);
				}
		
		entityToFormulario(e, f);
		
		
		Boolean p2bFocus = true;
		for (int i = 1; i <= 17 ; i++) 
			if (p2b[i] != null && p2b[i].equals("1")) {
				if (p2bFocus){
					inP2c[i].requestFocus();
					p2bFocus = false;
				}
			}
		
		//inP003.requestFocus();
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
	public String getTitulo() {
		return super.getTitulo()+" - GOBERNABILIDAD";	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01B(miembro, "01B", "01", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}	
	
}
