package gob.inei.enaho.fragment.enaho01b;


import java.util.Date;
import java.util.List;

import android.view.Gravity;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.GridFormComponentInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01BFragment;
import gob.inei.enaho.fragment.enaho01b.dialog.P221Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01B_A;
import gob.inei.enaho.model.entity.CAMPOENA01B_A_221;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Gobernabilidad6Fragment 
extends Enaho01BFragment {
	
	private static final String FRAGMENTO = "01B_GOB6";
	private RegistroImpl rlt;
	
	Formulario f;	
	public Hogar hogar;
	protected Cap200Entity miembro;
	private ConglomeradoEntity conglomerado;
	public Hogar hogarx;
	private int mes;
	
	GrupoInputImpl g010;
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgP0101;
	Input1 inP0101;
	
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rgP0102;
	Input1 inP0102;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rgP0103;
	Input1 inP0103;
	
	@FieldAnnotation(orderIndex=4)
	public RadioGroupOtherField rgP0104;
	Input1 inP0104;
	
	@FieldAnnotation(orderIndex=5)
	public RadioGroupOtherField rgP021;
	Input1 inP021;
	
	@FieldAnnotation(orderIndex=6)
	public RadioGroupOtherField rgP0221;
	Input1 inP0221;
	
	@FieldAnnotation(orderIndex=7)
	public RadioGroupOtherField rgP0222;
	Input1 inP0222;
	
	public RadioGroupOtherField rgP22b1;
	Input1 inP22b1;
	
	GridFormComponent gf022b2;
	GridFormComponentInput in022b2;
	GridFormComponent gf022b3;
	GridFormComponentInput in022b3;
	
	@FieldAnnotation(orderIndex=8)
	public RadioGroupOtherField rgP22s1;
	Input1 inP22s1;
	
	@FieldAnnotation(orderIndex=9)
	public RadioGroupOtherField rgP22s2;
	RadioGroupOtherFieldInput inP22s2;
	
	
	public CheckGroupOtherField cg022s3;
	CheckGroupOtherFieldInput inCg022s3;	
	
	//GridFormComponent gf022;
	//GridFormComponent gf022A;
	GridFormComponent gf221;
	
	public LinearLayout ly221;
	public LinearLayout ly22B1;
	public LinearLayout ly22B2;
		
//	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	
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
	protected void buildFields() throws Exception {
		hogarx = getActivityParent().getHogar();
		conglomerado = segmentacionService.findConglomeradoEntity(hogarx.getVivienda().getConglomerado().getCodigo());
		mes = Integer.parseInt(conglomerado.mes);
		
		f = new Formulario(getCuestionarioContext());		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {				
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("COMPLETO","1");
				enaho01BService.guardarCap1BA(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		g010 = new GrupoInputImpl(null);
		rgP0101 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP0101 = new RadioGroupOtherFieldInput(rgP0101);
		g010.agregar(inP0101);
		f.agregar("P10_1", inP0101);
		
		rgP0102 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP0102 = new RadioGroupOtherFieldInput(rgP0102);
		g010.agregar(inP0102);
		f.agregar("P10_2", inP0102);
		
		rgP0103 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP0103 = new RadioGroupOtherFieldInput(rgP0103);
		g010.agregar(inP0103);
		f.agregar("P10_3", inP0103);
		
		rgP0104 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p101,R.string.campoena01a_cap_10p102,R.string.campoena01a_cap_10p103,R.string.campoena01a_cap_10p104,R.string.campoena01a_cap_10p105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP0104 = new RadioGroupOtherFieldInput(rgP0104);
		g010.agregar(inP0104);
		f.agregar("P10_4", inP0104);
		
		rgP021 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP021 = new RadioGroupOtherFieldInput(rgP021)
		.agregar("1", getResources().getString(R.string.campoena01b_cap_10p21_1))
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p21_2))
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p21_3))
		.agregar("4", getResources().getString(R.string.campoena01b_cap_10p21_4))
		.agregarOtro("5",getResources().getString(R.string.campoena01b_cap_10p21_5) ,new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P21", "1"); 
			}			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P21", "1", valor); 
			}
		})
		;
		f.agregar("P21", inP021);
		
		/////////////////////////////////////////
		
		/*
		gf022 = new GridFormComponent(this, altoComponente+10, 550, P22ADialog.class);
		gf022.setActivarNoCorresponde(true);		
		gf022.agregar("1", getResources().getString(R.string.campoena01b_cap_10p22_1));
		gf022.setOnGuardar(new OnGuardarPregunta() {
			@Override
			public void onGuardar(Pregunta pregunta, boolean limpiar)
					throws Exception {
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("COMPLETO","1");
				if(pregunta.isRelevante()) {
					String v = pregunta.getRespuesta().getValor();					
					reg.agregar("P22_1", v);
				} else
					reg.agregar("P22_1", "3");
				if(limpiar) {
					reg.agregar("P22A_1", (String)null);
				}
				enaho01BService.guardarCap1BA(reg);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				// TODO Auto-generated method stub
				return null;
			}

			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta)
					throws Exception {
				// TODO Auto-generated method stub				
			}			

		});
		gf022.setRequerido(true);
		
		gf022A = new GridFormComponent(this, altoComponente, 550, P22ADialog.class);
		gf022A.setAnchoRadioGroup(270);		
		gf022A.agregar("2", getResources().getString(R.string.campoena01b_cap_10p22_2));
		gf022A.agregar("3", getResources().getString(R.string.campoena01b_cap_10p22_3));
		gf022A.agregar("4", getResources().getString(R.string.campoena01b_cap_10p22_4));
		gf022A.agregar("5", getResources().getString(R.string.campoena01b_cap_10p22_5));
		gf022A.agregar("6", getResources().getString(R.string.campoena01b_cap_10p22_6));
		gf022A.agregar("7", getResources().getString(R.string.campoena01b_cap_10p22_7));
		gf022A.agregar("8", getResources().getString(R.string.campoena01b_cap_10p22_8));
		gf022A.agregarEspecifique("9", getResources().getString(R.string.campoena01b_cap_10p22_9));
		
		gf022A.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {			
				return null;
			}			
			@Override
			public void onDespuesGuardar() throws Exception {				
			}			
			@Override
			public void onGuardar(Pregunta item) throws Exception {				
				if(item.isEspecifique()) {
					enaho01Service.guardarOtrosHogar(hogar, "P22", "1", item.getEspecifique());
				}
			}			
			@Override	
			public void onLimpiar(Pregunta item) throws Exception {				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P22_"+item.getCodigo(), "2");
				reg.agregar("P22A_"+item.getCodigo(), null);				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				enaho01BService.guardarCap1BA(reg);
			}			

		});
		gf022A.setRequerido(true);
		*/
		
		gf221 = new GridFormComponent(this, altoComponente, 550, P221Dialog.class);
		gf221.setAnchoRadioGroup(270);		
		gf221.agregar("1", getResources().getString(R.string.campoena01b_cap_10p221_1));
		gf221.agregar("2", getResources().getString(R.string.campoena01b_cap_10p221_2));
		gf221.agregar("3", getResources().getString(R.string.campoena01b_cap_10p221_3));
		gf221.agregar("4", getResources().getString(R.string.campoena01b_cap_10p221_4));
		gf221.agregar("5", getResources().getString(R.string.campoena01b_cap_10p221_5));
		gf221.agregar("6", getResources().getString(R.string.campoena01b_cap_10p221_6));
		gf221.agregar("7", getResources().getString(R.string.campoena01b_cap_10p221_7));
		gf221.agregar("8", getResources().getString(R.string.campoena01b_cap_10p221_8));
		gf221.agregar("9", getResources().getString(R.string.campoena01b_cap_10p221_9));
		gf221.agregar("10", getResources().getString(R.string.campoena01b_cap_10p221_10));
		gf221.agregar("11", getResources().getString(R.string.campoena01b_cap_10p221_11));
		gf221.agregarEspecifique("12", getResources().getString(R.string.campoena01b_cap_10p221_12));
		
		gf221.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {			
				return null;
			}			
			@Override
			public void onDespuesGuardar() throws Exception {				
			}			
			@Override
			public void onGuardar(Pregunta item) throws Exception {
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P221N", item.getCodigo());
				reg.agregar("P221", "1");				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				enaho01BService.guardarCap1BA221(reg);
				
				if(item.isEspecifique()) {
					enaho01BService.guardarOtrosHogar(hogar, "P221", "1", item.getEspecifique());
				}
			}			
			@Override	
			public void onLimpiar(Pregunta item) throws Exception {				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P221N", item.getCodigo());
				reg.agregar("P221", "2");
				for(int i=1;i<=11;i++) {
					reg.agregar("P22A1_"+i, null);
				}
				String p2 = "P22A1_11";
				enaho01BService.guardarOtrosHogar(hogar, p2, "1", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				enaho01BService.guardarCap1BA221(reg);
			}			

		});
		gf221.setRequerido(true);
		
		
		rgP22b1 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_10p22b1_1,R.string.campoena01b_cap_10p22b1_2,R.string.campoena01b_cap_10p22b1_3).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP22b1 = new RadioGroupOtherFieldInput(rgP22b1);
		g010.agregar(inP22b1);
		f.agregar("P22_B1", inP22b1);
		
		gf022b2 = new GridFormComponent(this, altoComponente+30,550,null);
		gf022b2.setActivarNoCorresponde(true,R.string.no_tiene);
		
		in022b2 = new GridFormComponentInput(gf022b2);		
		in022b2.agregar("1", R.string.campoena01b_cap_10p22b2_1,"P22_B2_1");
		in022b2.agregar("2", R.string.campoena01b_cap_10p22b2_2,"P22_B2_2");
		in022b2.agregar("3", R.string.campoena01b_cap_10p22b2_3,"P22_B2_3");
		in022b2.agregar("4", R.string.campoena01b_cap_10p22b2_4,"P22_B2_4");
		in022b2.agregar("5", R.string.campoena01b_cap_10p22b2_5,"P22_B2_5");
		in022b2.agregar("6", R.string.campoena01b_cap_10p22b2_6,"P22_B2_6");
		in022b2.agregar("7", R.string.campoena01b_cap_10p22b2_7,"P22_B2_7");
		in022b2.agregar("8", R.string.campoena01b_cap_10p22b2_8,"P22_B2_8");		
		gf022b2.setRequerido(true);
		f.agregar(in022b2);
		
		gf022b3 = new GridFormComponent(this, altoComponente,550,null);
		gf022b3.setAnchoRadioGroup(270);
		in022b3 = new GridFormComponentInput(gf022b3);
		in022b3.agregar("9", R.string.campoena01b_cap_10p22b2_9,"P22_B2_9");
		in022b3.agregar("10", R.string.campoena01b_cap_10p22b2_10,"P22_B2_10");
		in022b3.agregar("11", R.string.campoena01b_cap_10p22b2_11,"P22_B2_11");
		in022b3.agregar("12", R.string.campoena01b_cap_10p22b2_12,"P22_B2_12");
		in022b3.agregar("13", R.string.campoena01b_cap_10p22b2_13,"P22_B2_13");
		in022b3.agregar("14", R.string.campoena01b_cap_10p22b2_14,"P22_B2_14");
		in022b3.agregar("15", R.string.campoena01b_cap_10p22b2_15,"P22_B2_15");
		in022b3.agregar("16", R.string.campoena01b_cap_10p22b2_16,"P22_B2_16");		
		in022b3.agregar("17", R.string.campoena01b_cap_10p22b2_17,"P22_B2_17");
		in022b3.agregar("18", R.string.campoena01b_cap_10p22b2_18,"P22_B2_18");
		in022b3.agregarOtro("19", R.string.campoena01b_cap_10p22b2_19,"P22_B2_19",new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P22B2", "19");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P22B2", "19", valor);
			}
		});
		in022b3.agregarOtro("20", R.string.campoena01b_cap_10p22b2_19,"P22_B2_20",new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P22B2", "20");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P22B2", "20", valor);
			}
		});
		gf022b3.setRequerido(true);
		f.agregar(in022b3);		
		
		// MODULO SUSALUD
		if(Configuracion.nANHO>=2026 && mes>=10){
		rgP22s1 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_22s1_1,R.string.campoena01b_cap_22s1_2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP22s1 = new RadioGroupOtherFieldInput(rgP22s1)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("2");
				inP22s2.setRelevancia(!r);
				
			}
		})		;
		f.agregar("P22S1", inP22s1);
		
		rgP22s2 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP22s2 = new RadioGroupOtherFieldInput(rgP22s2);		
		inP22s2.agregar("1", "Proteger los derechos en salud de las personas");
		inP22s2.agregar("2", "Promover los deberes y derechos en salud a las personas");	
		inP22s2.agregar("3", "Supervisar la adecuada atención de los establecimientos de salud y de las aseguradoras");	
		inP22s2.agregar("4", "Restituir/Corregir/Devolver el derecho a la salud que se haya vulnerado ");	
		inP22s2.agregarOtro("5", "Otro: Especificar", new Input1Listener() {			
					@Override
					public String onSetValor() throws Exception {
						//return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558C1", "3");
						return enaho01BService.findDescripcionOtrosHogarById(hogar, "P22S2", "5");
					}
					
					@Override
					public void onGuardar(String valor) throws Exception {
						//enaho01AService.guardarOtrosPersona(miembro, "P558C1", "3", valor);
						enaho01BService.guardarOtrosHogar(hogar, "P22S2", "5", valor);
					}
				});		
		inP22s2.agregar("6", "NO SABE");
		f.agregar("P22S2",inP22s2);
		
		cg022s3 = new CheckGroupOtherField(getActivity(), "0", altoComponente+15, 800);
		inCg022s3 = new CheckGroupOtherFieldInput(cg022s3);		
		inCg022s3
		.agregar("1", "Derecho al acceso a los servicios de salud.", "P22S3_1")
		.agregar("2", "Derecho al acceso a la información de salud.", "P22S3_2")
		.agregar("3", "Derecho a la Atención y Recuperación en Salud.", "P22S3_3")
		.agregar("4", "Derecho a que le expliquen y le pidan autorización antes que le hagan un procedimiento u operación.", "P22S3_4")
		.agregar("5", "Derecho a la proteccion de los derechos en salud.", "P22S3_5")
		.agregarOtro("6","Otro (especifique)","P22S3_6", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P22S3", "6");
			}			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P22S3", "6", valor);				
			}
		})
		.agregarExclusivo("7", "NO SABE", "P22S3_7")
		.setEtiquetaCorta("P22S3")
		//.setRequerido(true)
		;		
		f.agregar(inCg022s3);
		}
		
		
		
		
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		LinearLayout q1 = createQuestionSection(R.string.campoena01b_cap_10p10_1,Gravity.START|Gravity.CENTER_VERTICAL,rgP0101); 
		LinearLayout q2 = createQuestionSection(R.string.campoena01b_cap_10p10_2,Gravity.START|Gravity.CENTER_VERTICAL,rgP0102);
		LinearLayout q3 = createQuestionSection(R.string.campoena01b_cap_10p10_3,Gravity.START|Gravity.CENTER_VERTICAL,rgP0103); 
		LinearLayout q4 = createQuestionSection(R.string.campoena01b_cap_10p10_4,Gravity.START|Gravity.CENTER_VERTICAL,rgP0104);		
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10p10,
				Gravity.START|Gravity.CENTER_VERTICAL,createQuestionLabel(R.string.campoena01b_cap_10_hint1),q1,q2,q3,q4));	
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10p21,Gravity.START|Gravity.CENTER_VERTICAL,rgP021));
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(this.getActivity(), R.string.campoena01b_cap_10p22_hint));
		contenedor.addView(ly221 = createQuestionSection(R.string.campoena01b_cap_10p221, gf221.component()));
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(this.getActivity(), R.string.campoena01b_cap_10p22b_subtitulo));
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_10p22b1_hint));
		contenedor.addView(ly22B1 = createQuestionSection(R.string.campoena01b_cap_10p22b1,Gravity.START|Gravity.CENTER_VERTICAL,rgP22b1));
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(this.getActivity(), R.string.campoena01b_cap_10p22b2_subtitulo));
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_10p22b2_hint));
		contenedor.addView(ly22B2 = createQuestionSection(R.string.campoena01b_cap_10p22b2,gf022b2.component(),gf022b3.component()));
		if(Configuracion.nANHO>=2026 && mes>=10){
		//SUSALUD
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.campoena01b_cap_title_susalud));
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_22s1,Gravity.START|Gravity.CENTER_VERTICAL, rgP22s1));
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_22s2,Gravity.START|Gravity.CENTER_VERTICAL, rgP22s2));
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_22s3,Gravity.START|Gravity.CENTER_VERTICAL,createQuestionLabel(R.string.acepte_alternativas), cg022s3));
		}
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		miembro = getActivityParent().getMiembro();
		final CAMPOENA01B_A e = enaho01BService.findCap01BAEntity(hogar);
		entityToFormulario(e, f);
		rgP0101.requestFocus();
		
		Date fecha = enaho01BService.getFechaCap01BA(hogar);				
//		Periodo interv = DateUtil.getUltimosMeses(12*5,fecha);
//		String a = DateUtil.DateToNombreMes_Anho(interv.getInicio());
//		String b = DateUtil.DateToNombreMes_Anho(interv.getFin());
//		replaceText(ly221, Util.getListHashMap("{0}", a+" a "+b));
		Periodo interv = DateUtil.getUltimosMeses(12,fecha);
		String a = DateUtil.DateToNombreMes_Anho(interv.getInicio());
		String b = DateUtil.DateToNombreMes_Anho(interv.getFin());
		replaceText(ly221, Util.getListHashMap("{0}", a+" a "+b));
		
		Periodo interv2 = DateUtil.getMesesSiguientes(12, fecha);		
		String c = DateUtil.DateToNombreMes_Anho(interv2.getInicio());
		String d = DateUtil.DateToNombreMes_Anho(interv2.getFin());
		replaceText(ly22B1, Util.getListHashMap("{0}", c+" a "+d));
		
		Periodo interv4 = DateUtil.getUltimosMeses(12,fecha);
		String f = DateUtil.DateToNombreMes_Anho(interv4.getInicio());
		String g = DateUtil.DateToNombreMes_Anho(interv4.getFin());
		replaceText(ly22B2, Util.getListHashMap("{0}", f+" a "+g));
			
		/*
		gf022.setValue(new OnSetValue() {			
			@SuppressLint("DefaultLocale")
			@Override
			public String getValue(Pregunta it) throws Exception {				 					
				return e.p22_1;
			}
			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return null; 
			}
		});
		
		gf022A.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {
				String codigo = it.getCodigo();
				if(codigo.equals("2")) return e.p22_2;					
				if(codigo.equals("3")) return e.p22_3;					
				if(codigo.equals("4")) return e.p22_4;
				if(codigo.equals("5")) return e.p22_5;					
				if(codigo.equals("6")) return e.p22_6;
				if(codigo.equals("7")) return e.p22_7;					
				if(codigo.equals("8")) return e.p22_8;
				if(codigo.equals("9")) return e.p22_9;
				return null;
			}
			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {				
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P22", "1"); 
			}
		});
		*/
		
		gf221.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {
				String codigo = it.getCodigo();
				CAMPOENA01B_A_221 c = enaho01BService.findCap01BA221Entity(hogar, codigo);
				return c!=null ? c.p221 : null;
			}
			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {				
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P221", "1"); 
			}
		});
	}
	
	

	@Override
	public boolean grabarOrThrow() throws Exception {
		//return gf022.guardar() && gf022A.guardar() && f.guardar() ;
		return gf221.guardar() && f.guardar() ;
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		//return gf022.guardarSinValidar() && gf022A.guardarSinValidar() && f.guardarSinValidar();
		return gf221.guardarSinValidar() && f.guardarSinValidar();
	}
//	public Integer getPaginaSiguiente() throws SQLException {			
//		return null;
//	}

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

