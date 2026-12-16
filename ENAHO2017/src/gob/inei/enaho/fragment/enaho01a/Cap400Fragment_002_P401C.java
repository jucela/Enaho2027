package gob.inei.enaho.fragment.enaho01a;

import android.view.Gravity;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.UbigeoComponentInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.UbigeoComponent;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap400Fragment_002_P401C 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "400_2";
	private RegistroImpl rlt;
	
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rgP401C;
	Input1 inP401C;
	
	public CheckGroupOtherField cgP401D;
	CheckGroupOtherFieldInput inP401D;
	
	@FieldAnnotation(orderIndex=2) 
	public TextField txtP401D_O;
	
	public CheckGroupOtherField cgP401E;
	CheckGroupOtherFieldInput inP401E;
	
	@FieldAnnotation(orderIndex=3) 
	public TextField txtP401E_O;
	@FieldAnnotation(orderIndex=4) 
	public RadioGroupOtherField rgP401F; 
	Input1 inP401F;
		
	Input1 inP401G;
	UbigeoComponent ubP401G;
	
	@FieldAnnotation(orderIndex=5)
	public RadioGroupOtherField rgP401G1;
	Input1 inP401G1;
	
	UbigeoComponent ubP401G2;
	Input1 inP401G2;
	
//	@FieldAnnotation(orderIndex=6) 
//	public RadioGroupOtherField rgP401H1;
//	Input1 inP401H1;	
//	@FieldAnnotation(orderIndex=7)
//	public RadioGroupOtherField rgP401H2;
//	Input1 inP401H2;
//	@FieldAnnotation(orderIndex=8)
//	public RadioGroupOtherField rgP401H3;
//	Input1 inP401H3;
//	@FieldAnnotation(orderIndex=9)
//	public RadioGroupOtherField rgP401H4;
//	Input1 inP401H4;
//	@FieldAnnotation(orderIndex=10)
//	public RadioGroupOtherField rgP401H5;
//	Input1 inP401H5;
//	@FieldAnnotation(orderIndex=11)
//	public RadioGroupOtherField rgP401H6;
//	Input1 inP401H6;
	
	@FieldAnnotation(orderIndex=6) 
	public RadioGroupOtherField rgP401H11;
	Input1 inP401H11;	
	@FieldAnnotation(orderIndex=7)
	public RadioGroupOtherField rgP401H12;
	Input1 inP401H12;
	@FieldAnnotation(orderIndex=8)
	public RadioGroupOtherField rgP401H13;
	Input1 inP401H13;
	@FieldAnnotation(orderIndex=9)
	public RadioGroupOtherField rgP401H14;
	Input1 inP401H14;
	@FieldAnnotation(orderIndex=10)
	public RadioGroupOtherField rgP401H15;
	Input1 inP401H15;
	@FieldAnnotation(orderIndex=11)
	public RadioGroupOtherField rgP401H16;
	Input1 inP401H16;
	@FieldAnnotation(orderIndex=12)
	public RadioGroupOtherField rgP401H17;
	Input1 inP401H17;
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private PersonaPanelEntity personaPanel;
	
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_400 cap;
	
	LinearLayout ly401f;
	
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
				
				enaho01AService.guardarCap400(reg,true);
				hogarService.guadarLogTiempo(rlt);
			}
		});
			
		rgP401C=new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_400p401c_1,R.string.campoena01a_cap_400p401c_2,R.string.campoena01a_cap_400p401c_3).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP401C = new RadioGroupOtherFieldInput(rgP401C)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("2");
				inP401D.setRelevancia(r);
				//inP401E.setRelevancia(r);
				if (!r) inP401F.requestFocus();
			}
		})
		;
		f.agregar("P401C",inP401C);
		
		cgP401D = new CheckGroupOtherField(getActivity(), "0", altoComponente, MATCH_PARENT );		 
		inP401D = new CheckGroupOtherFieldInput(cgP401D);
		inP401D
		.agregar("1", R.string.campoena01a_cap_400p401d1,"P401D1")
		.agregar("2", R.string.campoena01a_cap_400p401d2,"P401D2")
		.agregar("3", R.string.campoena01a_cap_400p401d3,"P401D3")
		.agregar("4", R.string.campoena01a_cap_400p401d4,"P401D4")
		.agregar("5", R.string.campoena01a_cap_400p401d5,"P401D5")
		.agregar("6", R.string.campoena01a_cap_400p401d6,"P401D6")
		.agregar("7", R.string.campoena01a_cap_400p401d7,"P401D7")
		.agregar("8", R.string.campoena01a_cap_400p401d8,"P401D8")
		.agregarOtro("9", R.string.campoena01a_cap_400p401d9,"P401D9", new Input1Listener() {		
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P401D", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P401D", "1", valor);				
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.contains("1");
				//inP401E.setRelevancia(r);
			}
		})
		.setEtiquetaCorta("P401D")
		;
		f.agregar(inP401D);
		//txtP401D_O=new TextField(this.getActivity()).maxLength(70).size(altoComponente, 500);
		
		cgP401E = new CheckGroupOtherField(getActivity(), "0", altoComponente, MATCH_PARENT);		 
//		inP401E = new CheckGroupOtherFieldInput(cgP401E);
//		inP401E
//		.agregar("1", R.string.campoena01a_cap_400p401e1,"P401E1")
//		.agregar("2", R.string.campoena01a_cap_400p401e2,"P401E2")
//		.agregar("3", R.string.campoena01a_cap_400p401e3,"P401E3")
//		.agregar("4", R.string.campoena01a_cap_400p401e4,"P401E4")
//		.agregar("5", R.string.campoena01a_cap_400p401e5,"P401E5")
//		.agregar("6", R.string.campoena01a_cap_400p401e6,"P401E6")
//		.agregarOtro("7", R.string.campoena01a_cap_400p401e7,"P401E7", new Input1Listener() {		
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P401E", "1");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P401E", "1", valor);				
//			}
//		})
//		.setOnCambioValorListener(new OnCambioValor1Listener() {			
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				
//			}
//		})
//		.setEtiquetaCorta("P401E")
//		;
//		f.agregar(inP401E);		
		//txtP401E_O=new TextField(this.getActivity()).maxLength(70).size(altoComponente, 500);
		
		rgP401F=new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_400p401f_1,R.string.campoena01a_cap_400p401f_2,R.string.campoena01a_cap_400p401f_3).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP401F =new RadioGroupOtherFieldInput(rgP401F)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("2");				
				inP401G.setRelevanciaFija(r);				
			}
		})
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				String fechaNac = cap.getFechaNacimiento();
				int edadActual = DateUtil.getEdad(fechaNac);
				if(valor.contains("3")) {
					if(edadActual>5)
						return "Si la persona tiene " + edadActual + " años, no le corresponde esta alternativa";
				}
				
				return null;
			}
		})
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				String fechaNac = cap.getFechaNacimiento();
				int edadActual = DateUtil.getEdad(fechaNac);
				
				if(valor.contains("1")) {
					if(edadActual<5)
						return "Si la persona tiene " + edadActual + " años, no le corresponde esta alternativa";
				}
				
				if(valor.contains("2")) {
					if(edadActual<5)
						return "Si la persona tiene " + edadActual + " años, no le corresponde esta alternativa";
				}
				
				if(valor.contains("3")) {
					if(edadActual>5)
						return "Si la persona tiene " + edadActual + " años, no le corresponde esta alternativa";
				}
				
				return null;
			}
		})
		;
		f.agregar("P401F",inP401F);
		
		//////////////
		//txtP401G = new TextField(this.getActivity()).maxLength(6).size(altoComponente, 500);
		ubP401G = new UbigeoComponent(this, altoComponente, true);
		inP401G = new UbigeoComponentInput(ubP401G)
		.setOmitible(true,"999999")
		;
		f.agregar("P401G",inP401G);
		
		rgP401G1=new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_400p401c_1,R.string.campoena01a_cap_400p401c_2,R.string.campoena01a_cap_400p401c_3).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP401G1 = new RadioGroupOtherFieldInput(rgP401G1)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("2");
				inP401G2.setRelevancia(r);				
				if (r) inP401G2.requestFocus();
			}
		})
		;
		f.agregar("P401G1",inP401G1);
		
		ubP401G2 = new UbigeoComponent(this, altoComponente, true);
		inP401G2 = new UbigeoComponentInput(ubP401G2)
		.setOmitible(true,"999999")
		;
		f.agregar("P401G2",inP401G2);
		
		
		//////////////////
		
//		rgP401H1 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
//		inP401H1 = new RadioGroupOtherFieldInput(rgP401H1)
//		.addAdvertencia(new Restriccion1() {					
//			@Override
//			public String validar(String valor) throws Exception {
//				if((!valor.isEmpty()) && personaPanel!=null && personaPanel.p401h1!=null ) {							
//					String x = personaPanel.p401h1;						
//					if(valor.equals("2") && x.equals("1")) {
//						return "El año anterior tenía limitación en P401H1, ahora año Actual no tiene limitación) ";	
//					}
//				}
//				return null;
//			}
//	    })
//		;
//		f.agregar("P401H1",inP401H1);
//		
//		rgP401H2 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
//		inP401H2 = new RadioGroupOtherFieldInput(rgP401H2)
//		.addAdvertencia(new Restriccion1() {					
//			@Override
//			public String validar(String valor) throws Exception {
//				if((!valor.isEmpty()) && personaPanel!=null && personaPanel.p401h2!=null) {							
//					String x = personaPanel.p401h2;						
//					if(valor.equals("2") && x.equals("1")) {
//						return "El año anterior tenía limitación en P401H2, ahora año Actual no tiene limitación) ";	
//					}
//				}
//				return null;
//			}
//		})		
//		;
//		f.agregar("P401H2",inP401H2);
//		
//		rgP401H3 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
//		inP401H3 = new RadioGroupOtherFieldInput(rgP401H3)
//		.addAdvertencia(new Restriccion1() {					
//			@Override
//			public String validar(String valor) throws Exception {
//				if((!valor.isEmpty()) && personaPanel!=null && personaPanel.p401h3!=null) {							
//					String x = personaPanel.p401h3;						
//					if(valor.equals("2") && x.equals("1")) {
//						return "El año anterior tenía limitación en P401H3, ahora año Actual no tiene limitación) ";	
//					}
//				}
//				return null;
//			}
//		})		
//		;
//		f.agregar("P401H3",inP401H3);
//		
//		rgP401H4 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
//		inP401H4 = new RadioGroupOtherFieldInput(rgP401H4)
//		.addAdvertencia(new Restriccion1() {					
//			@Override
//			public String validar(String valor) throws Exception {
//				if((!valor.isEmpty()) && personaPanel!=null && personaPanel.p401h4!=null) {							
//					String x = personaPanel.p401h4;						
//					if(valor.equals("2") && x.equals("1")) {
//						return "El año anterior tenía limitación en P401H4, ahora año Actual no tiene limitación) ";	
//					}
//				}
//				return null;
//			}
//		})		
//		;				
//		f.agregar("P401H4",inP401H4);
//		
//		rgP401H5 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
//		inP401H5 = new RadioGroupOtherFieldInput(rgP401H5)
//		.addAdvertencia(new Restriccion1() {					
//			@Override
//			public String validar(String valor) throws Exception {
//				if((!valor.isEmpty()) && personaPanel!=null && personaPanel.p401h5!=null) {							
//					String x = personaPanel.p401h5;						
//					if(valor.equals("2") && x.equals("1")) {
//						return "El año anterior tenía limitación en P401H5, ahora año Actual no tiene limitación) ";	
//					}
//				}
//				return null;
//			}
//		})		
//		;
//	    f.agregar("P401H5",inP401H5);
//		
//		rgP401H6 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
//		inP401H6 = new RadioGroupOtherFieldInput(rgP401H6)
//		.addAdvertencia(new Restriccion1() {					
//			@Override
//			public String validar(String valor) throws Exception {
//				if((!valor.isEmpty()) && personaPanel!=null && personaPanel.p401h6!=null) {							
//					String x = personaPanel.p401h6;						
//					if(valor.equals("2") && x.equals("1")) {
//						return "El año anterior tenía limitación en P401H6, ahora año Actual no tiene limitación) ";	
//					}
//				}
//				return null;
//			}
//		})		
//		;				
//		f.agregar("P401H6",inP401H6);
		
		rgP401H11 = new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP401H11 = new RadioGroupOtherFieldInput(rgP401H11)
		.agregar("1", R.string.campoena01a_cap_400p401hop1)
		.agregar("2", R.string.campoena01a_cap_400p401hop2)
		.agregar("3", R.string.campoena01a_cap_400p401hop3)
		.agregar("4", R.string.campoena01a_cap_400p401hop4)
		;
		f.agregar("P401H11",inP401H11);
		
		rgP401H12 = new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inP401H12 = new RadioGroupOtherFieldInput(rgP401H12)	
		.agregar("1", R.string.campoena01a_cap_400p401hop1)
		.agregar("2", R.string.campoena01a_cap_400p401hop2)
		.agregar("3", R.string.campoena01a_cap_400p401hop3)
		.agregar("4", R.string.campoena01a_cap_400p401hop4)
		;
		f.agregar("P401H12",inP401H12);
		
		rgP401H13 = new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inP401H13 = new RadioGroupOtherFieldInput(rgP401H13)
		.agregar("1", R.string.campoena01a_cap_400p401hop1)
		.agregar("2", R.string.campoena01a_cap_400p401hop2)
		.agregar("3", R.string.campoena01a_cap_400p401hop3)
		.agregar("4", R.string.campoena01a_cap_400p401hop4)
		;
		f.agregar("P401H13",inP401H13);
		
		rgP401H14 = new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inP401H14 = new RadioGroupOtherFieldInput(rgP401H14)	
		.agregar("1", R.string.campoena01a_cap_400p401hop1)
		.agregar("2", R.string.campoena01a_cap_400p401hop2)
		.agregar("3", R.string.campoena01a_cap_400p401hop3)
		.agregar("4", R.string.campoena01a_cap_400p401hop4)
		;				
		f.agregar("P401H14",inP401H14);
		
		rgP401H15 = new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inP401H15 = new RadioGroupOtherFieldInput(rgP401H15)
		.agregar("1", R.string.campoena01a_cap_400p401hop1)
		.agregar("2", R.string.campoena01a_cap_400p401hop2)
		.agregar("3", R.string.campoena01a_cap_400p401hop3)
		.agregar("4", R.string.campoena01a_cap_400p401hop4)
		;
	    f.agregar("P401H15",inP401H15);
		
		rgP401H16 = new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inP401H16 = new RadioGroupOtherFieldInput(rgP401H16)
		.agregar("1", R.string.campoena01a_cap_400p401hop1)
		.agregar("2", R.string.campoena01a_cap_400p401hop2)
		.agregar("3", R.string.campoena01a_cap_400p401hop3)
		.agregar("4", R.string.campoena01a_cap_400p401hop4)
		;				
		f.agregar("P401H16",inP401H16);
		
		rgP401H17 = new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inP401H17 = new RadioGroupOtherFieldInput(rgP401H17)
		.agregar("1", R.string.campoena01a_cap_400p401hop1)
		.agregar("2", R.string.campoena01a_cap_400p401hop2)
		.agregar("3", R.string.campoena01a_cap_400p401hop3)
		.agregar("4", R.string.campoena01a_cap_400p401hop4)
		;				
		f.agregar("P401H17",inP401H17);
		
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
//		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.campoena01a_cap_400));		
		
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_400p401c,Gravity.START|Gravity.CENTER_VERTICAL,rgP401C));	
		inP401C.setContenedor(new ContenedorGoneView(ly));
		
		LinearLayout ly1d;
		contenedor.addView(ly1d = createQuestionSection(R.string.campoena01a_cap_400p401d,Gravity.START|Gravity.CENTER_VERTICAL,cgP401D));		
		inP401D.setContenedor(new ContenedorGoneView(ly1d));
//		LinearLayout ly1e;
//		contenedor.addView(ly1e = createQuestionSection(R.string.campoena01a_cap_400p401e,Gravity.START|Gravity.CENTER_VERTICAL,cgP401E));		
//		inP401E.setContenedor(new ContenedorGoneView(ly1e));
		
		contenedor.addView(ly401f = createQuestionSection(R.string.campoena01a_cap_400p401f,Gravity.START|Gravity.CENTER_VERTICAL,rgP401F));
		inP401F.setContenedor(new ContenedorGoneView(ly401f));
		
		LinearLayout ly1g;
		contenedor.addView(ly1g = createQuestionSection(R.string.campoena01a_cap_400p401g,ubP401G.getBtnBuscarDistrito(),ubP401G.getComponent()));
		inP401G.setContenedor(new ContenedorGoneView(ly1g));
		
		LinearLayout ly1g1;
		contenedor.addView(ly1g1 = createQuestionSection(R.string.campoena01a_cap_400p401g1,rgP401G1));
		inP401G1.setContenedor(new ContenedorGoneView(ly1g1));
		
		LinearLayout ly1g2;
		contenedor.addView(ly1g2 = createQuestionSection(R.string.campoena01a_cap_400p401g2,ubP401G2.getBtnBuscarDistrito(),ubP401G2.getComponent()));
		inP401G2.setContenedor(new ContenedorGoneView(ly1g2));
		
//		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_400_discapacidad));
//		contenedor.addView(EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_400_discapacidad_hint));
//		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_400p401h,Gravity.START|Gravity.CENTER_VERTICAL
//				,createQuestionSection(R.string.campoena01a_cap_400p401h1,Gravity.START|Gravity.CENTER_VERTICAL,rgP401H1)
//				,createQuestionSection(R.string.campoena01a_cap_400p401h2,Gravity.START|Gravity.CENTER_VERTICAL,rgP401H2)
//				,createQuestionSection(R.string.campoena01a_cap_400p401h3,Gravity.START|Gravity.CENTER_VERTICAL,rgP401H3)
//				,createQuestionSection(R.string.campoena01a_cap_400p401h4,Gravity.START|Gravity.CENTER_VERTICAL,rgP401H4)
//				,createQuestionSection(R.string.campoena01a_cap_400p401h5,Gravity.START|Gravity.CENTER_VERTICAL,rgP401H5)
//				,createQuestionSection(R.string.campoena01a_cap_400p401h6,Gravity.START|Gravity.CENTER_VERTICAL,rgP401H6)				
//				));
//		inP401H1.setContenedor(new ContenedorGoneView(ly));//para ocultar en reentrevista
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_400p401h0,Gravity.START|Gravity.CENTER_VERTICAL
				,createQuestionSection(R.string.campoena01a_cap_400p401h11,Gravity.START|Gravity.CENTER_VERTICAL,rgP401H11)
				,createQuestionSection(R.string.campoena01a_cap_400p401h12,Gravity.START|Gravity.CENTER_VERTICAL,rgP401H12)
				,createQuestionSection(R.string.campoena01a_cap_400p401h13,Gravity.START|Gravity.CENTER_VERTICAL,rgP401H13)
				,createQuestionSection(R.string.campoena01a_cap_400p401h14,Gravity.START|Gravity.CENTER_VERTICAL,rgP401H14)
				,createQuestionSection(R.string.campoena01a_cap_400p401h15,Gravity.START|Gravity.CENTER_VERTICAL,rgP401H15)
				,createQuestionSection(R.string.campoena01a_cap_400p401h16,Gravity.START|Gravity.CENTER_VERTICAL,rgP401H16)	
				,createQuestionSection(R.string.campoena01a_cap_400p401h17,Gravity.START|Gravity.CENTER_VERTICAL,rgP401H17)
				));
		inP401H11.setContenedor(new ContenedorGoneView(ly));//para ocultar en reentrevista
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			if(adelantar) {
				getActivityParent().avanzar();
			}
			else {
				getActivityParent().retroceder();
			}
			return false;
		}
		else {
			return true;
		}
	}
	
	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();		
		personaPanel = hogarService.findPersonaPanel(miembro);
		cap = enaho01AService.findCap400Entity(miembro);	
		entityToFormulario(cap, f);	
		if ( inP401D.getValor()!=null && inP401D.getValor().contains("1"))
		{
			//inP401E.setRelevancia(true);
			
		}
		else 
		{
			//inP401E.setRelevancia(false);
			
		}
		int anho = Configuracion.nANHO;
		replaceText(ly401f, Util.getListHashMap("$", String.valueOf(anho-5)));
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			inP401C.setRelevanciaFija(false);
			inP401D.setRelevanciaFija(false);
			//inP401E.setRelevanciaFija(false);
			
			inP401G1.setRelevanciaFija(false);
			inP401G2.setRelevanciaFija(false);
		}
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			
			inP401C.setRelevanciaFija(false);
			inP401D.setRelevanciaFija(false);
			//inP401E.setRelevanciaFija(false);
			
			inP401F.setRelevanciaFija(false);
			inP401G.setRelevanciaFija(false);
			
			inP401G1.setRelevanciaFija(false);
			inP401G2.setRelevanciaFija(false);
			
//			inP401H1.setRelevanciaFija(false);
//			inP401H2.setRelevanciaFija(false);
//			inP401H3.setRelevanciaFija(false);
//			inP401H4.setRelevanciaFija(false);
//			inP401H5.setRelevanciaFija(false);
//			inP401H6.setRelevanciaFija(false);
			
			inP401H11.setRelevanciaFija(false);
			inP401H12.setRelevanciaFija(false);
			inP401H13.setRelevanciaFija(false);
			inP401H14.setRelevanciaFija(false);
			inP401H15.setRelevanciaFija(false);
			inP401H16.setRelevanciaFija(false);
			inP401H17.setRelevanciaFija(false);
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
		getActivityParent().abrirObservacionesEnaho01A(miembro, "400", "1", this);
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
}
