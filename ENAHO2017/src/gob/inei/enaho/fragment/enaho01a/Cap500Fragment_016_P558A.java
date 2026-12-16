package gob.inei.enaho.fragment.enaho01a;


import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.UbigeoComponentInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.UbigeoComponent;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500D;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap500Fragment_016_P558A 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_16";
	private RegistroImpl rlt;
	
	public CheckGroupOtherField cgP558A;
	CheckGroupOtherFieldInput inP558A;
	
	LinearLayout ly558b;
	LinearLayout ly558b1;
	LinearLayout ly558b2;
	LinearLayout ly558b3;
		
	//Pregunta 558B - mes
	@FieldAnnotation(orderIndex=1)
	public SpinnerField spn558B1;
	SpinnerFieldInput in558B1;

	//Pregunta 558B - anhos
	@FieldAnnotation(orderIndex=2)
	public IntegerField txt558B2;
	Input1 in558B2;
	
	//Pregunta 558B - no sabe
	public CheckGroupOtherField cgP558B3;
	CheckGroupOtherFieldInput inP558B3;
	
//	//Pregunta 558B1 - años
//	LinearLayout ly558b1_;
//	@FieldAnnotation(orderIndex=3)
//	public IntegerField txt558B1_1;
//	Input1 in558B1_1;
//	
//	//Pregunta 558B1 - meses
//	@FieldAnnotation(orderIndex=4)
//	public IntegerField txt558B1_2;
//	Input1 in558B1_2;
//	
//	//Pregunta 558B1 - no sabe
//	public CheckGroupOtherField cgP558B1_3;
//	CheckGroupOtherFieldInput inP558B1_3;
	
//	@FieldAnnotation(orderIndex=3) 
//	public RadioGroupOtherField rgP558C; 
//	Input1 inP558C;
	
	@FieldAnnotation(orderIndex=3) 
	public RadioGroupOtherField rgP558C1;
	RadioGroupOtherFieldInput inP558C1;
	//Input1 inP558C1;

//	@FieldAnnotation(orderIndex=4) 
//	public RadioGroupOtherField rgP558D; 
//	Input1 inP558D;
//
//	@FieldAnnotation(orderIndex=5)
//	public TextField txt558D1;
//	Input1 in558D1;
	
//	public RadioGroupOtherField rg558d21_1;
//	Input1 in558d21_1;	
//	UbigeoComponent ub558d21_2;	
//	public TextField txt558d212;
//	Input1 in558d212;		
//	
//	public RadioGroupOtherField rg558d22_1;
//	Input1 in558d22_1;	
//	UbigeoComponent ub558d22_2;	
//	public TextField txt558d222;
//	Input1 in558d222;
//	
//	public RadioGroupOtherField rg558d23_1;
//	Input1 in558d23_1;	
//	UbigeoComponent ub558d23_2;	
//	public TextField txt558d232;
//	Input1 in558d232;
	
	public RadioGroupOtherField rg558d2_1;
	Input1 in558d2_1;	
	UbigeoComponent ub558d2_2;	
	public TextField txt558d22;
	Input1 in558d22;

	
	ButtonComponent btnP558d2Obs;
		
	CAMPOENA01A_CAP_300 cap300;
	
	public Hogar hogar;

	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	HogarService hogarService = AppContext.getServices().getHogarService();
		
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500 cap500;
	private CAMPOENA01A_CAP_500D cap;
	private CAMPOENA01A_CAP_500B cap500b;
	
	LinearLayout ly401f;
	
	private PersonaPanelEntity personaPanel;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	@Override
	protected void buildFields() throws Exception {
		System.out.println("RORO_500_INI");
		miembro = getActivityParent().getMiembro();
		System.out.println("RORO_500_CONGLOMEX:"+miembro.conglome);

		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				System.out.println("RORO_500_CONGLOME:"+miembro.conglome);
				System.out.println("RORO_500_VIVIENDA:"+miembro.vivienda);
				System.out.println("RORO_500_HOGAR:"+miembro.hogar);
				System.out.println("RORO_500_PERSONA:"+miembro.p201);
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				enaho01AService.guardarCap500D(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		
			
		cgP558A = new CheckGroupOtherField(getActivity(), "0", altoComponente, MATCH_PARENT );		 
		inP558A = new CheckGroupOtherFieldInput(cgP558A);
		inP558A
		.agregar("1", R.string.campoena01a_cap_500p558a_1,"P558A1")
		.agregar("2", R.string.campoena01a_cap_500p558a_2,"P558A2")
		.agregar("3", R.string.campoena01a_cap_500p558a_3,"P558A3")		
		.agregarOtro("4", R.string.campoena01a_cap_500p558a_4,"P558A4", new Input1Listener() {		
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P558A", "1", valor);				
			}
		})
		.agregarExclusivo("5", R.string.campoena01a_cap_500p558a_5,"P558A5")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				
				boolean r = !valor.equals("5");
				//P558B
				in558B1.setRelevancia(r);
				in558B2.setRelevancia(r);
				inP558B3.setRelevancia(r);
				
				//P558B1
//				in558B1_1.setRelevancia(r);
//				in558B1_2.setRelevancia(r);
//				inP558B1_3.setRelevancia(r);
				
				if(in558B1.isRelevante()) {//por relevancia fija podria ser no relevante
					inP558B3.setValor("0");
					ly558b.setVisibility(View.VISIBLE);
					
//					inP558B1_3.setValor("0");					
//					ly558b1_.setVisibility(View.VISIBLE);
				}
				else {
					ly558b.setVisibility(View.GONE);
//					ly558b1_.setVisibility(View.GONE);
				}
			}
		})
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				
				if(personaPanel!=null) {
					String x1 = convertPregunta(personaPanel.p558a1);
					String x2 = convertPregunta(personaPanel.p558a2);
					String x3 = convertPregunta(personaPanel.p558a3);
					String x4 = convertPregunta(personaPanel.p558a4);
					String x5 = convertPregunta(personaPanel.p558a5);
					
					String cadena = x1+""+x2+""+x3+""+x4+""+x5;
					System.out.println("JUXE_6:"+cadena);
					
					
					if((!valor.isEmpty()) && personaPanel!=null && !cadena.equals("")) {
						//return ""+valor+"/"+cadena;
						if(!valor.equals(cadena)) {
							return "Verificar el sistema de pensiones de la persona panel.\n El año Anterior está afiliado a un sistema de pensión distinto al año anterior";
						}					
					}										
				}

				return null;
			}
		})	
		.setEtiquetaCorta("P558A");
		
		f.agregar(inP558A);
		
		//Pregunta 558B//////////////////////////////
		spn558B1 = new SpinnerField(getActivity()).size(altoComponente+20, 400);
		in558B1 = new SpinnerFieldInput(spn558B1,true);
		in558B1
		.setOmitible(true, "99")
		.agregar("01", "Enero")
		.agregar("02", "Febrero")
		.agregar("03", "Marzo")
		.agregar("04", "Abril")
		.agregar("05", "Mayo")
		.agregar("06", "Junio")
		.agregar("07", "Julio")
		.agregar("08", "Agosto")
		.agregar("09", "Setiembre")
		.agregar("10", "Octubre")
		.agregar("11", "Noviembre")
		.agregar("12", "Diciembre")
		.agregar("99", "No sabe")
		;
		
		f.agregar("P558B1",in558B1);
		
		txt558B2 = new IntegerField(getActivity()).size(altoComponente, 200);
		in558B2 = new IntegerFieldInput(txt558B2)
		.setLongitudMaxima(4)
		.setOmitible(true,Input.MISSING_4)
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				if(!valor.isEmpty() ) {
													
				int n558b2 = Integer.parseInt(valor);	
				//validar constante de año actual
				int anhoActual = DateUtil.getAnhoActual();
				if(!(n558b2>=1910 && n558b2<=anhoActual)){
					inP558B3.setRequerido(true);
					return "Año fuera de rango";}
				
				if(!in558B1.isVacioOMissing()) {
					int n558b1 = Integer.parseInt(in558B1.getValor()); 
					if(n558b2==anhoActual) {
						int mesActual = DateUtil.getMesActual();
						if(n558b1>mesActual) {
							inP558B3.setRequerido(true);
							return "El último mes que pagó no puede ser mayor al mes actual";
							}
						}
					else {
						if(n558b2>anhoActual) {
							inP558B3.setRequerido(true);
						return "El año declarado no puede ser mayor al año actual";
						}
					}
				}
					inP558B3.setRequerido(false);		
				
				}
				
				return null;
			}
		})	
		;
		f.agregar("P558B2",in558B2);
		
		cgP558B3 = new CheckGroupOtherField(getActivity(), "0", altoComponente, MATCH_PARENT );			
		cgP558B3.setTag("1:0");
		inP558B3 = new CheckGroupOtherFieldInput(cgP558B3);
		inP558B3
		.agregar("1", R.string.campoena01a_cap_500p558b3,"P558B3")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {				
				boolean r = valor.contains("1");
				in558B1.setRelevancia(!r);
				in558B2.setRelevancia(!r);			
			}
		});
		f.agregar("P558B3",inP558B3);
		
		/*
		///Pregunta 558B1////////////////////	
		txt558B1_1 = new IntegerField(getActivity()).size(altoComponente, 200);
		in558B1_1 = new IntegerFieldInput(txt558B1_1)
		.setLongitudMaxima(2)
		.setOmitible(true,Input.MISSING_2)	
		;
		f.agregar("P558B1_1",in558B1_1);
		
		txt558B1_2 = new IntegerField(getActivity()).size(altoComponente, 200);
		in558B1_2 = new IntegerFieldInput(txt558B1_2)
		.setLongitudMaxima(2)
		.setOmitible(true,Input.MISSING_2)	
		;
		f.agregar("P558B1_2",in558B1_2);
		
		cgP558B1_3 = new CheckGroupOtherField(getActivity(), "0", altoComponente, MATCH_PARENT );			
		cgP558B1_3.setTag("1:0");
		inP558B1_3 = new CheckGroupOtherFieldInput(cgP558B1_3);
		inP558B1_3
		.agregar("1", R.string.campoena01a_cap_500p558b1_3,"P558B1_3")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {				
				boolean r = valor.contains("1");
				in558B1_1.setRelevancia(!r);
				in558B1_2.setRelevancia(!r);					
			}
		});
		inP558B1_3.setRequerido(false);//TEMP: SOLO PARA QUE PASE
		f.agregar("P558B1_3",inP558B1_3);
		*/
		
		///////pregunta 558C/////////////
		
//		rgP558C = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);				
//		inP558C = new RadioGroupOtherFieldInput(rgP558C)
//		.agregar("1", "Quechua?")
//		.agregar("2", "Aymara?")		
//		.agregarOtroV("3", "Nativo o Indígena de la Amazonía?", new Input1Listener() {			
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558C", "3");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P558C", "3", valor);
//			}
//		})		
//		.agregarOtroV("9","Perteneciente o parte de otro Pueblo indígena u originario?", new Input1Listener() {			
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558C", "9");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P558C", "9", valor);
//			}
//		})
//		.agregar("4", "Negro/Moreno/Zambo/Mulato/Pueblo Afro peruano o Afrodescendiente?")
//		.agregar("5", "Blanco?")		
//		.agregar("6", "Mestizo?")
//		.agregarOtro("7","Otro?", new Input1Listener() {			
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558C", "7");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P558C", "7", valor);	
//			}
//		})
//		.agregar("8", "NO SABE/NO RESPONDE")
//		.addAdvertencia(new Restriccion1() {			
//			@Override
//			public String validar(String valor) throws Exception {
//				if((!valor.isEmpty()) && personaPanel!=null) {				
//					if( "1".equals(personaPanel.p558c) && !"1".equals(valor) )
//						return "Siendo vivienda panel la información registrada es inconsistente al año anterior.\nVerifique respuesta registrada, corrija o registre en observaciones";
//				}
//				return null;
//			}
//		})
//		;
//		f.agregar("P558C",inP558C);
		
		cap500 = enaho01AService.findCap500Entity(miembro);
		System.out.println("RORO_500_INI2:"+cap500);
		System.out.println("RORO_500:"+cap500.codperso+"|"+cap500.codinfor);
		//INICIO P558C1
		rgP558C1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		//rgP558C1 = RadioGroupOtherField(getActivity(), altoComponente);
		inP558C1 = new RadioGroupOtherFieldInput(rgP558C1);		
		inP558C1.agregar("1", "Quechua?");
		inP558C1.agregar("2", "Aymara?");		
		inP558C1.agregarOtroV("3", "De un pueblo indigena u originario de la amazonia?", new Input1Listener() {			
					@Override
					public String onSetValor() throws Exception {
						return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558C1", "3");
					}
					
					@Override
					public void onGuardar(String valor) throws Exception {
						enaho01AService.guardarOtrosPersona(miembro, "P558C1", "3", valor);
					}
				});		
		inP558C1.agregarOtroV("4","De un pueblo indigena u originario?", new Input1Listener() {			
					@Override
					public String onSetValor() throws Exception {
						return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558C1", "4");
					}
					
					@Override
					public void onGuardar(String valor) throws Exception {
						enaho01AService.guardarOtrosPersona(miembro, "P558C1", "4", valor);
					}
				});
		inP558C1.agregar("5", "Negro/Moreno/Zambo/Mulato del pueblo afroperuano o afrodescendiente?");
		inP558C1.agregar("6", "Nikkei?");
		inP558C1.agregar("7", "Tusan?");		
		inP558C1.agregar("8", "Blanco?");
		inP558C1.agregar("9", "Mestizo?");
		inP558C1.agregarOtro("10","Otro?", new Input1Listener() {			
					@Override
					public String onSetValor() throws Exception {
						return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558C1", "10");
					}
					
					@Override
					public void onGuardar(String valor) throws Exception {
						enaho01AService.guardarOtrosPersona(miembro, "P558C1", "10", valor);	
					}
				})
				;
		
		if(cap500.codperso.equals(cap500.codinfor)) {
			inP558C1.agregar("11", "Otro - No Sabe");
			inP558C1.agregar("12", "Otro - No Responde");
		}

		f.agregar("P558C1",inP558C1);
		//FIN P558C1
			
		/*
		rgP558D = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p558d_1,R.string.campoena01a_cap_500p558d_2,R.string.campoena01a_cap_500p558d_3).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);		
		inP558D = new RadioGroupOtherFieldInput(rgP558D)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				in558D1.setRelevancia(r);
				
				if(!isCargaInicial() && in558D1.isRelevante())
					in558D1.requestFocus();
			}
		});
		
		f.agregar("P558D",inP558D);
		
		txt558D1 = new TextField(getActivity()).size(altoComponente, 500).soloTexto();
		in558D1 = new TextFieldInput(txt558D1)
		.setLongitudMaxima(250)
		.setMensajeRequerido("Ingrese el nombre del pueblo indígena")		
		;
		f.agregar("P558D1",in558D1);
		*/			
		
		rg558d2_1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);		
		in558d2_1 = new RadioGroupOtherFieldInput(rg558d2_1)
		.agregar("1", "En este distrito?")
		.agregar("2", "Otro distrito")		
		.agregar("3", "No corresponde")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {				
				if(valor.equals("2"))
				{
					in558d22.setRelevancia(true);
					ub558d2_2.lockView(false);
					ub558d2_2.setValor("");
				}				
				
				if(valor.equals("1"))
				{	
					in558d22.setRelevancia(true);					
					ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
					in558d22.setValor(c.dpto+c.prov+c.dist);
					ub558d2_2.lockView(true);
				}				
				
				if(valor.equals("3"))
				{					
					in558d22.setRelevancia(false);
					ub558d2_2.setValor("");
					ub558d2_2.lockView(true);					
				} 
					
			}
		})
		;
		f.agregar("P558D2_1",in558d2_1);
		
		
		ub558d2_2 = new UbigeoComponent(this,altoComponente, true);						
		txt558d22 = ub558d2_2.getTxtUBIGEO();
		in558d22 = new UbigeoComponentInput(ub558d2_2)		
		.setOmitible(true);		
		f.agregar("P558D2_2",in558d22);
		
		btnP558d2Obs = new ButtonComponent(getActivity());
		btnP558d2Obs.setSize(200, altoComponente);
		btnP558d2Obs.setText("Observación");
		btnP558d2Obs.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				abrirObservacionesP558();
			}
		});
				
				
		f.setRequeridoInicial(true);
		
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		hogar = getActivityParent().getHogar();
		LinearLayout ly1d;
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p558a_tit));
		contenedor.addView(ly1d = createQuestionSection(R.string.campoena01a_cap_500p558a,Gravity.START|Gravity.CENTER_VERTICAL,cgP558A));		
		inP558A.setContenedor(new ContenedorGoneView(ly1d));
		
		ly558b1 = createQuestionSection(R.string.campoena01a_cap_500p558b1,Gravity.START|Gravity.CENTER_VERTICAL,in558B1.getComponente());
		ly558b2 = createQuestionSection(R.string.campoena01a_cap_500p558b2,Gravity.START|Gravity.CENTER_VERTICAL,txt558B2);
		ly558b3 = createQuestionSection(R.string.vacio,Gravity.START|Gravity.CENTER_VERTICAL,cgP558B3);		
		contenedor.addView(ly558b = createQuestionSection(R.string.campoena01a_cap_500p558b,Gravity.START|Gravity.CENTER_VERTICAL,ly558b1,ly558b2,ly558b3));
		//solamente si desaparece b3 no se deberia mostrar toda la pregunta
		inP558B3.setContenedor(new ContenedorGoneView(ly558b));
		
//		LinearLayout ly1,ly2,ly3;
//		ly1 = createQuestionSection(R.string.campoena01a_cap_500p558b1_1,Gravity.LEFT|Gravity.CENTER_VERTICAL,txt558B1_1);
//		ly2 = createQuestionSection(R.string.campoena01a_cap_500p558b1_2,Gravity.LEFT|Gravity.CENTER_VERTICAL,txt558B1_2);
//		ly3 = createQuestionSection(R.string.vacio,Gravity.LEFT|Gravity.CENTER_VERTICAL,cgP558B1_3);
//		contenedor.addView(ly558b1_ = createQuestionSection(R.string.campoena01a_cap_500p558b1_,Gravity.LEFT|Gravity.CENTER_VERTICAL,ly1,ly2,ly3));
		
		LinearLayout ly;
		View v1;
//		contenedor.addView(v1=EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p558c_tit));
//		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_500p558c, Gravity.START|Gravity.CENTER_VERTICAL, rgP558C));
//		inP558C.setContenedor(new ContenedorGoneView(v1,ly));
		
		
		contenedor.addView(v1=EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p558c_tit));
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_500p558c1, Gravity.START|Gravity.CENTER_VERTICAL, rgP558C1));
		inP558C1.setContenedor(new ContenedorGoneView(v1,ly));
		
		
//		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558d, Gravity.LEFT|Gravity.CENTER_VERTICAL, rgP558D));
//		LinearLayout ly558d1;
//		contenedor.addView(ly558d1 = createQuestionSection(R.string.campoena01a_cap_500p558d1,txt558D1));
//		in558D1.setContenedor(new ContenedorGoneView(ly558d1));
		
		/*
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p558i,btnP558d2Obs
				,createQuestionSection(R.string.campoena01a_cap_500p558i_1,rg558d21_1,ub558d21_2.getBtnBuscarDistrito(),ub558d21_2.getComponent()),
				 createQuestionSection(R.string.campoena01a_cap_500p558i_2,rg558d22_1,ub558d22_2.getBtnBuscarDistrito(),ub558d22_2.getComponent()),
				 createQuestionSection(R.string.campoena01a_cap_500p558i_3,rg558d23_1,ub558d23_2.getBtnBuscarDistrito(),ub558d23_2.getComponent())
						));		
		in558d212.setContenedor(new ContenedorGoneView(ub558d21_2.getBtnBuscarDistrito(),ub558d21_2.getComponent()));
		in558d222.setContenedor(new ContenedorGoneView(ub558d22_2.getBtnBuscarDistrito(),ub558d22_2.getComponent()));
		in558d232.setContenedor(new ContenedorGoneView(ub558d23_2.getBtnBuscarDistrito(),ub558d23_2.getComponent()));
		*/
	
	
		contenedor.addView(ly = createQuestionSection(R.string.campoena01a_cap_500p558d2,btnP558d2Obs,rg558d2_1,ub558d2_2.getBtnBuscarDistrito(),ub558d2_2.getComponent()));
		in558d2_1.setContenedor(new ContenedorGoneView(ly));
		in558d22.setContenedor(new ContenedorGoneView(ub558d2_2.getBtnBuscarDistrito(),ub558d2_2.getComponent()));

	}
	
	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		
		cap = enaho01AService.findCap500DEntity(miembro);
		cap500b = enaho01AService.findCap500BEntity(miembro);
		personaPanel = hogarService.findPersonaPanel(miembro);
		
		boolean esDesocupado = cap500b.tieneP545_P551();
		in558d2_1.setRelevancia(!esDesocupado);
		in558d22.setRelevancia(!esDesocupado);
		
		entityToFormulario(cap, f);	
		System.out.println("RORO_500_CARGAR");
	   		
		if(1==1) {
//			inP558C1 = new RadioGroupOtherFieldInput(rgP558C1)
//			.agregar("1", "Quechua?")
//			.agregar("2", "Aymara?")		
//			.agregarOtroV("3", "De un pueblo indigena u originario de la amazonia?", new Input1Listener() {			
//				@Override
//				public String onSetValor() throws Exception {
//					return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558C1", "3");
//				}
//				
//				@Override
//				public void onGuardar(String valor) throws Exception {
//					enaho01AService.guardarOtrosPersona(miembro, "P558C1", "3", valor);
//				}
//			})		
//			.agregarOtroV("4","De un pueblo indigena u originario?", new Input1Listener() {			
//				@Override
//				public String onSetValor() throws Exception {
//					return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558C1", "4");
//				}
//				
//				@Override
//				public void onGuardar(String valor) throws Exception {
//					enaho01AService.guardarOtrosPersona(miembro, "P558C1", "4", valor);
//				}
//			})
//			.agregar("5", "Negro/Moreno/Zambo/Mulato del pueblo afroperuano o afrodescendiente?")
//			.agregar("6", "Nikkei?")
//			.agregar("7", "Tusan?")		
//			.agregar("8", "Blanco?")
//			.agregar("9", "Mestizo?")
//			.agregarOtro("10","Otro?", new Input1Listener() {			
//				@Override
//				public String onSetValor() throws Exception {
//					return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P558C1", "10");
//				}
//				
//				@Override
//				public void onGuardar(String valor) throws Exception {
//					enaho01AService.guardarOtrosPersona(miembro, "P558C1", "10", valor);	
//				}
//			})
//			;
		}
		
		cap300 = enaho01AService.findCap300Entity(miembro);
		/*
		String p302 = "";		
		String p306 = "";
		if (cap300 != null){
			p302 = cap300.p302==null?"":cap300.p302;
			p306 = cap300.p306==null?"":cap300.p306;
			if (p302.equals("2")) {
				in558d21_1.setValor("2");				
				in558d21_1.setSoloLectura(true);
			}			
			
			if (p302.equals("1")) {
				((RadioGroupOtherFieldInput)in558d21_1).setRelevancia("2", false);
			}
			
			if (p306.equals("2")) {
				in558d21_1.setValor("2");
				in558d21_1.setSoloLectura(true);
				//((RadioGroupOtherFieldInput)in558d21_1).setRelevancia("2", false);
			}
						
		}		
		
		CAMPOENA01A_CAP_500 cap500 = enaho01AService.findCap500Entity(miembro);
		if (cap500.p501.equals("2") && cap500.p502.equals("2") && cap500.p503.equals("2") && cap500.p5041.equals("2") && cap500.p5042.equals("2") && cap500.p5043.equals("2")
				&& cap500.p5044.equals("2") && cap500.p5045.equals("2") && cap500.p5046.equals("2") && cap500.p5047.equals("2") && cap500.p5048.equals("2") 
				&& cap500.p5049.equals("2") && cap500.p50410.equals("2") && cap500.p50411.equals("2")) {
			in558d23_1.setValor("2");
			in558d23_1.setSoloLectura(true);
		}		
		
		if (cap500.p501.equals("1") || cap500.p502.equals("1") || cap500.p503.equals("1") || cap500.p5041.equals("1") || cap500.p5042.equals("1") || cap500.p5043.equals("1")
				|| cap500.p5044.equals("1") || cap500.p5045.equals("1") || cap500.p5046.equals("1") || cap500.p5047.equals("1") || cap500.p5048.equals("1") 
				|| cap500.p5049.equals("1") || cap500.p50410.equals("1") || cap500.p50411.equals("1")) {
			((RadioGroupOtherFieldInput)in558d23_1).setRelevancia("2", false);			
		}
		*/
		
//		CAMPOENA01A_CAP_500 cap500 = enaho01AService.findCap500Entity(miembro);
//		if (cap500.p501.equals("2") && cap500.p502.equals("2") && cap500.p503.equals("2") && cap500.p5041.equals("2") && cap500.p5042.equals("2") && cap500.p5043.equals("2")
//				&& cap500.p5044.equals("2") && cap500.p5045.equals("2") && cap500.p5046.equals("2") && cap500.p5047.equals("2") && cap500.p5048.equals("2") 
//				&& cap500.p5049.equals("2") && cap500.p50410.equals("2") && cap500.p50411.equals("2")) {
//			in558d2_1.setValor("2");
//			in558d2_1.setSoloLectura(true);
//		}		
//		
//		if (cap500.p501.equals("1") || cap500.p502.equals("1") || cap500.p503.equals("1") || cap500.p5041.equals("1") || cap500.p5042.equals("1") || cap500.p5043.equals("1")
//				|| cap500.p5044.equals("1") || cap500.p5045.equals("1") || cap500.p5046.equals("1") || cap500.p5047.equals("1") || cap500.p5048.equals("1") 
//				|| cap500.p5049.equals("1") || cap500.p50410.equals("1") || cap500.p50411.equals("1")) {
//			((RadioGroupOtherFieldInput)in558d2_1).setRelevancia("2", false);			
//		} yamile 03/01/2018
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			in558B1.setRelevanciaFija(false);
			in558B2.setRelevanciaFija(false);
			inP558B3.setRelevanciaFija(false);
			
			in558d2_1.setRelevanciaFija(false);
			in558d22.setRelevanciaFija(false);
		}
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			in558B1.setRelevanciaFija(false);
			in558B2.setRelevanciaFija(false);
			inP558B3.setRelevanciaFija(false);
			//inP558C.setRelevanciaFija(false);
			inP558C1.setRelevanciaFija(false);
			in558d2_1.setRelevanciaFija(false);
			in558d22.setRelevanciaFija(false);
		}
	}
	
	public void abrirObservacionesP558() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "558D2", "1", this);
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
	
	
	public String convertPregunta(String pregunta) {
		String valor = "";
		if(pregunta!=null && !pregunta.trim().equals("")) {
			int x = Integer.valueOf(pregunta) ;
			switch (x) {
			    case 1:
			    	valor = "1";
			        break;
			    case 2:
			    	valor = "2";
			        break;
			    case 3:
			    	valor = "3";
			        break;
			    case 4:
			    	valor = "4";
			        break;
			    case 5:
			    	valor = "5";
			        break;
			    default:
			        System.out.println("");
			}
		} 
		return valor;

	}
}
