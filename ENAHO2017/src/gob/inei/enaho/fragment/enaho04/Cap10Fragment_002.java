package gob.inei.enaho.fragment.enaho04;


import java.util.HashMap;
import java.util.Map;

import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho04Fragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.android.form.ContenedorGoneView;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap10Fragment_002 
extends Enaho04Fragment {
	
	private static final String FRAGMENTO = "04_10_2";
	private RegistroImpl rlt;
	
	private LabelComponent lblTitulo; 
//	private LabelComponent lblmensaje;	
	public TextView tv1b;
	
	public LinearLayout ly3;
	public LinearLayout ly4;	
	public LinearLayout ly4a1;
	public LinearLayout ly4a2;
	public LinearLayout ly4a3;
	public LinearLayout ly4a4;
	public LinearLayout ly4a5;
	
	//arreglar el orden en que se ejecutan onCambioValor(). Debug a 301B0 
	

	public RadioGroupOtherField rgE10A; 
	Input1 inE10A;
	
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rgE1B; 
	Input1 inE1B;
	@FieldAnnotation(orderIndex=2) 
	public RadioGroupOtherField rgE2; 
	Input1 inE2;
	ButtonComponent btnP02;
	@FieldAnnotation(orderIndex=3) 
	public TextField txtE2_11_O;
	@FieldAnnotation(orderIndex=4) 
	public RadioGroupOtherField rgE3; 
	Input1 inE3;
	@FieldAnnotation(orderIndex=5) 
	public TextField txtE3_4_O;
	@FieldAnnotation(orderIndex=6)
	public RadioGroupOtherField rgE4A1; 
	Input1 inE4A1;
	@FieldAnnotation(orderIndex=7)
	public RadioGroupOtherField rgE4B1; 
	Input1 inE4B1;
	@FieldAnnotation(orderIndex=8)
	public RadioGroupOtherField rgE4A2; 
	Input1 inE4A2;
	@FieldAnnotation(orderIndex=9)
	public RadioGroupOtherField rgE4B2; 
	Input1 inE4B2;
	@FieldAnnotation(orderIndex=10)
	public RadioGroupOtherField rgE4A3; 
	Input1 inE4A3;
	@FieldAnnotation(orderIndex=11)
	public RadioGroupOtherField rgE4B3; 
	Input1 inE4B3;
	@FieldAnnotation(orderIndex=12)
	public RadioGroupOtherField rgE4A4; 
	Input1 inE4A4;
	@FieldAnnotation(orderIndex=13)
	public RadioGroupOtherField rgE4B4; 
	Input1 inE4B4;
	@FieldAnnotation(orderIndex=14)
	public RadioGroupOtherField rgE4A5; 
	Input1 inE4A5;
	@FieldAnnotation(orderIndex=15)
	public RadioGroupOtherField rgE4B5; 
	Input1 inE4B5;
	
//	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	public Cap200Entity miembro;
	public CAMPOENA01A_CAP_500 cap500;
	public CAMPOENA04_CAP_1 cap;
	//P301A r301;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 10";
	}
	
	protected String getSubtitulo(String subtituloAnterior) {
		return subtituloAnterior+" Persona="+miembro.p201;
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
				
				//getCuestionarioContext().mostrarMensaje(JsonUtil.toJSON(f));				
				enaho04Service.guardarCap10(reg);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("ACTIVID", inE10A.getValor());
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
			
		// TODO INICIALIZAR COMPONENTES AQUI
		//lblTitulo=new LabelComponent(this.getActivity()).size(MATCH_PARENT, MATCH_PARENT).text(R.string.campoena01a_cap_300).textSize(21).centrar().negrita().colorFondo(R.color.griscabece);
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_10);
		/*lblmensaje = new LabelComponent(getActivity());   
		lblmensaje.setTextSize(18);
		lblmensaje.setTextBold();	
		*/
		
		tv1b = new TextView(getActivity());
		tv1b.setTextSize(18);
		tv1b.setPadding(5, 8, 5, 8);
		tv1b.setGravity(Gravity.CENTER);
		tv1b.setTypeface(null, Typeface.BOLD);
		
		rgE10A=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e10ac_1,R.string.campoena04_cap_10e10ac_2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE10A = new RadioGroupOtherFieldInput(rgE10A)
		//.setRequeridoInicial(false)
		;
		f.agregar("ACTIVID",inE10A);

		rgE1B=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e1b_1,R.string.campoena04_cap_10e1b_2,R.string.campoena04_cap_10e1b_3,R.string.campoena04_cap_10e1b_4).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inE1B = new RadioGroupOtherFieldInput(rgE1B)
		//.setRequeridoInicial(false)
		;
		f.agregar("E1B",inE1B);
				
		
		txtE2_11_O=new TextField(this.getActivity()).maxLength(70).size(altoComponente, 500); 
		rgE2=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e2_1,R.string.campoena04_cap_10e2_2,R.string.campoena04_cap_10e2_3,R.string.campoena04_cap_10e2_4,R.string.campoena04_cap_10e2_5,R.string.campoena04_cap_10e2_6,R.string.campoena04_cap_10e2_7,R.string.campoena04_cap_10e2_8,R.string.campoena04_cap_10e2_9,R.string.campoena04_cap_10e2_10,R.string.campoena04_cap_10e2_11).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inE2 = new RadioGroupOtherFieldInput(rgE2)
		.agregarOtro("11",txtE2_11_O, new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho04Service.findDescripcionOtrosIngresosById(cap, "E2", "1");

			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho04Service.guardarOtrosIngresos(cap, "E2", "1", valor);
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
												
				if(valor.equals("1") || valor.equals("2") || valor.equals("3") || valor.equals("4") || valor.equals("5")) {
					inE3.setRelevancia(false);
					inE4A1.setRelevancia(false);
					inE4A2.setRelevancia(false);
					inE4A3.setRelevancia(false);
					inE4A4.setRelevancia(false);
					inE4A5.setRelevancia(false);	
				}
				else {
					inE3.setRelevancia(true);
					inE4A1.setRelevancia(true);
					inE4A2.setRelevancia(true);
					inE4A3.setRelevancia(true);
					inE4A4.setRelevancia(true);
					inE4A5.setRelevancia(true);
					inE3.requestFocus();
				}								
				
				//////////SALTOS////////////////////
//				boolean r3 = true;				
				
				
			//	if(valor.equals("3"))  {
			//		r1A1 = true;					
			//	}
								
			//	inE1A1.setRelevancia(r1A1); 
			}
		})
		
		;		
		f.agregar("E2",inE2);
		
		btnP02 = new ButtonComponent(getActivity());
		btnP02.setSize(120, altoComponente-10);
		btnP02.setText("Anexo");
		btnP02.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {				
				abrirAnexo("2", "10", "01");
			}
		});
					
		//////////////////////////////////////
					
		txtE3_4_O=new TextField(this.getActivity()).maxLength(70).size(altoComponente, 500);
		rgE3=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e3_1,R.string.campoena04_cap_10e3_2,R.string.campoena04_cap_10e3_3,R.string.campoena04_cap_10e3_4).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inE3 = new RadioGroupOtherFieldInput(rgE3)
		.agregarOtro("4",txtE3_4_O, new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho04Service.findDescripcionOtrosIngresosById(cap, "E3", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho04Service.guardarOtrosIngresos(cap, "E3", "1", valor);
			}
		})
		//.setRequeridoInicial(false)
		;
		f.agregar("E3",inE3);
		
		
		rgE4A1=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE4A1 = new RadioGroupOtherFieldInput(rgE4A1)
		.agregar("1", "Si")
		.agregar("2", "No")		
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
												
				if(valor.equals("1")) {
					inE4B1.setRelevancia(true);	
					rgE4B1.requestFocus();
				}
				else {
					inE4B1.setRelevancia(false);
					
				}								
				
				//////////SALTOS////////////////////
//				boolean r3 = true;				
						
			}
		})
		//.setRequeridoInicial(false)
		;
		f.agregar("E4A1",inE4A1);
		
		rgE4B1=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE4B1 = new RadioGroupOtherFieldInput(rgE4B1)
		.agregar("1", "¿Exclusivo?")
		.agregar("2", "¿Compartido? - Hogar")
		.agregar("3", "¿Compartido? - Otros Establecimientos")	
		//.setRequeridoInicial(false)
		;
		f.agregar("E4B1",inE4B1);
		
		
		rgE4A2=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE4A2 = new RadioGroupOtherFieldInput(rgE4A2)
		.agregar("1", "Si")
		.agregar("2", "No")		
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
												
				if(valor.equals("1")) {
					inE4B2.setRelevancia(true);
					rgE4B2.requestFocus();
				}
				else {
					inE4B2.setRelevancia(false);					
				}								
				
				//////////SALTOS////////////////////
//				boolean r3 = true;				
						
			}
		})
		//.setRequeridoInicial(false)
		;
		f.agregar("E4A2",inE4A2);
		
		
		rgE4B2=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE4B2 = new RadioGroupOtherFieldInput(rgE4B2)
		.agregar("1", "¿Exclusivo?")
		.agregar("2", "¿Compartido? - Hogar")
		.agregar("3", "¿Compartido? - Otros Establecimientos")	
		//.setRequeridoInicial(false)
		;
		f.agregar("E4B2",inE4B2);
		
		rgE4A3=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE4A3 = new RadioGroupOtherFieldInput(rgE4A3)
		.agregar("1", "Si")
		.agregar("2", "No")		
		//.setRequeridoInicial(false)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
												
				if(valor.equals("1")) {
					inE4B3.setRelevancia(true);
					rgE4B3.requestFocus();
				}
				else {
					inE4B3.setRelevancia(false);					
				}								
				
				//////////SALTOS////////////////////
//				boolean r3 = true;				
						
			}
		})
		;
		f.agregar("E4A3",inE4A3);
		
		rgE4B3=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE4B3 = new RadioGroupOtherFieldInput(rgE4B3)
		.agregar("1", "¿Exclusivo?")
		.agregar("2", "¿Compartido? - Hogar")
		.agregar("3", "¿Compartido? - Otros Establecimientos")	
		//.setRequeridoInicial(false)
		;
		f.agregar("E4B3",inE4B3);
		
		rgE4A4=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE4A4 = new RadioGroupOtherFieldInput(rgE4A4)
		.agregar("1", "Si")
		.agregar("2", "No")		
		//.setRequeridoInicial(false)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
												
				if(valor.equals("1")) {
					inE4B4.setRelevancia(true);	
					rgE4B4.requestFocus();
				}
				else {
					inE4B4.setRelevancia(false);					
				}								
				
				//////////SALTOS////////////////////
//				boolean r3 = true;				
						
			}
		})
		;
		f.agregar("E4A4",inE4A4);
		
		rgE4B4=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE4B4 = new RadioGroupOtherFieldInput(rgE4B4)
		.agregar("1", "¿Exclusivo?")
		.agregar("2", "¿Compartido? - Hogar")
		.agregar("3", "¿Compartido? - Otros Establecimientos")	
		//.setRequeridoInicial(false)
		;
		f.agregar("E4B4",inE4B4);
		
				
		rgE4A5=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE4A5 = new RadioGroupOtherFieldInput(rgE4A5)
		.agregar("1", "Si")
		.agregar("2", "No")		
		//.setRequeridoInicial(false)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
												
				if(valor.equals("1")) {
					inE4B5.setRelevancia(true);
					rgE4B5.requestFocus();
				}
				else {
					inE4B5.setRelevancia(false);					
				}								
				
				//////////SALTOS////////////////////
//				boolean r3 = true;		
			}
		})
		;
		f.agregar("E4A5",inE4A5);
		
		rgE4B5=new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE4B5 = new RadioGroupOtherFieldInput(rgE4B5)
		.agregar("1", "¿Exclusivo?")
		.agregar("2", "¿Compartido? - Hogar")
		.agregar("3", "¿Compartido? - Otros Establecimientos")	
		//.setRequeridoInicial(false)
		;
		f.agregar("E4B5",inE4B5);		
		
		f.setRequeridoInicial(true);
	}
	

	@Override
	protected void addComponents(LinearLayout contenedor) {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_vivienda));
		
		contenedor.addView(createQuestionSection(lblTitulo)); 
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e10ac,Gravity.CENTER_HORIZONTAL|Gravity.CENTER_VERTICAL,rgE10A));
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT);
		params.gravity = Gravity.CENTER;
		LinearLayout ly = new LinearLayout(getActivity());
		ly.setBackgroundColor(getResources().getColor(R.color.amarillo));
		ly.addView(tv1b);
		ly.setLayoutParams(params);
		tv1b.setLayoutParams(params);
		contenedor.addView(ly);
		
				
		//contenedor.addView(EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_300p315_msj));
		
		
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e1b,rgE1B)); 
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e2,rgE2,btnP02));
		contenedor.addView(ly3 = createQuestionSection(R.string.campoena04_cap_10e3,Gravity.START|Gravity.CENTER_VERTICAL,rgE3));
		
		//contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e4A,Gravity.LEFT|Gravity.CENTER_VERTICAL,rgE4A1));
		
		//params.weight = 1.0f;
		params.gravity = Gravity.CENTER;
		LinearLayout q1 = new LinearLayout(getActivity()) ;
		
		q1.addView(createQuestionLabel(R.string.campoena04_cap_10e4A_1),350,-1);		
		q1.addView(rgE4A1);
		q1.setLayoutParams(params);
		

		ly4a1 = new LinearLayout(getActivity()) ;
		ly4a1.setOrientation(LinearLayout.VERTICAL);
		ly4a1.setBackgroundColor(getResources().getColor(R.color.celeste_claro));
		ly4a1.addView(createQuestionLabel(R.string.campoena04_cap_10e4B),350,-1);		
		rgE4B1.setOrientation(LinearLayout.VERTICAL);
		ly4a1.addView(rgE4B1);
		ly4a1.setLayoutParams(params);
		ly4a1.setPadding(0, 10, 0, 20);
	
									
		LinearLayout q2 = new LinearLayout(getActivity()) ;
		q2.addView(createQuestionLabel(R.string.campoena04_cap_10e4A_2),350,-1);
		q2.addView(rgE4A2);
		q2.setLayoutParams(params);
		
		ly4a2 = new LinearLayout(getActivity()) ;
		ly4a2.setOrientation(LinearLayout.VERTICAL);
		ly4a2.setBackgroundColor(getResources().getColor(R.color.celeste_claro));
		ly4a2.addView(createQuestionLabel(R.string.campoena04_cap_10e4B),350,-1);		
		rgE4B2.setOrientation(LinearLayout.VERTICAL);
		ly4a2.addView(rgE4B2);
		ly4a2.setLayoutParams(params);
		ly4a2.setPadding(0, 10, 0, 20);
		
		
		LinearLayout q3 = new LinearLayout(getActivity()) ;
		q3.addView(createQuestionLabel(R.string.campoena04_cap_10e4A_3),350,-1);
		q3.addView(rgE4A3);
		q3.setLayoutParams(params);
		
		ly4a3 = new LinearLayout(getActivity()) ;
		ly4a3.setOrientation(LinearLayout.VERTICAL);
		ly4a3.setBackgroundColor(getResources().getColor(R.color.celeste_claro));
		ly4a3.addView(createQuestionLabel(R.string.campoena04_cap_10e4B),350,-1);		
		rgE4B3.setOrientation(LinearLayout.VERTICAL);
		ly4a3.addView(rgE4B3);
		ly4a3.setLayoutParams(params);
		ly4a3.setPadding(0, 10, 0, 20);
		
		LinearLayout q4 = new LinearLayout(getActivity()) ;
		q4.addView(createQuestionLabel(R.string.campoena04_cap_10e4A_4),350,-1);
		q4.addView(rgE4A4);
		q4.setLayoutParams(params);
		
		ly4a4 = new LinearLayout(getActivity()) ;
		ly4a4.setOrientation(LinearLayout.VERTICAL);
		ly4a4.setBackgroundColor(getResources().getColor(R.color.celeste_claro));
		ly4a4.addView(createQuestionLabel(R.string.campoena04_cap_10e4B),350,-1);		
		rgE4B4.setOrientation(LinearLayout.VERTICAL);
		ly4a4.addView(rgE4B4);
		ly4a4.setLayoutParams(params);
		ly4a4.setPadding(0, 10, 0, 20);
		
		LinearLayout q5 = new LinearLayout(getActivity()) ;
		q5.addView(createQuestionLabel(R.string.campoena04_cap_10e4A_5),350,-1);
		q5.addView(rgE4A5);
		q5.setLayoutParams(params);
		
		ly4a5 = new LinearLayout(getActivity()) ;
		ly4a5.setOrientation(LinearLayout.VERTICAL);
		ly4a5.setBackgroundColor(getResources().getColor(R.color.celeste_claro));
		ly4a5.addView(createQuestionLabel(R.string.campoena04_cap_10e4B),350,-1);		
		rgE4B5.setOrientation(LinearLayout.VERTICAL);
		ly4a5.addView(rgE4B5);
		ly4a5.setLayoutParams(params);
		ly4a5.setPadding(0, 10, 0, 20);
		
		contenedor.addView(ly4 = createQuestionSection(R.string.campoena04_cap_10e4A, q1, ly4a1, q2, ly4a2, q3, ly4a3, q4, ly4a4, q5, ly4a5));
		
		inE3.setContenedor(new ContenedorGoneView(ly3));		
		inE4A1.setContenedor(new ContenedorGoneView(ly4));
		inE4A2.setContenedor(new ContenedorGoneView(ly4));
		inE4A3.setContenedor(new ContenedorGoneView(ly4));
		inE4A4.setContenedor(new ContenedorGoneView(ly4));
		inE4A5.setContenedor(new ContenedorGoneView(ly4));
				
		inE4B1.setContenedor(new ContenedorGoneView(ly4a1));
		inE4B2.setContenedor(new ContenedorGoneView(ly4a2));
		inE4B3.setContenedor(new ContenedorGoneView(ly4a3));
		inE4B4.setContenedor(new ContenedorGoneView(ly4a4));
		inE4B5.setContenedor(new ContenedorGoneView(ly4a5));
						
		
		/*contenedor.addView(ly1a1 = createQuestionSection(R.string.campoena04_cap_10e1a1,rgE1A1));
		inE1A1.setContenedor(new ContenedorGoneView(ly1a1));	*/
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		cap = enaho04Service.findCap1Entity(miembro,miembro.activ);
			
		cap500 = enaho01AService.findCap500Entity(miembro);	
		
		if(cap.activid.equals("1")) {
			String rpta= "";
			if(cap500.p510b.equals("1")) {
				rpta="Si";				
			}
			else if(cap500.p510b.equals("2")) {
				rpta="No";				
			}
			
			tv1b.setText("510B. ¿Lleva cuentas por medio de libros o sistema de contabilidad? - Rpta: " +  rpta);					
		} 
		else if(cap.activid.equals("2")) {
			String rpta= "";
			if(cap500.p517c.equals("1")) {
				rpta="Si";				
			}
			else if(cap500.p517c.equals("2")) {
				rpta="No";				
			}
			else if(cap500.p517c.equals("9")) {
				rpta="Omisión";				
			}
			
			tv1b.setText("517C: ¿Lleva cuentas por medio de libros o sistema de contabilidad? - Rpta:" +  rpta);		
		}
		
		inE4B1.setRelevancia(false);
		inE4B2.setRelevancia(false);
		inE4B3.setRelevancia(false);
		inE4B4.setRelevancia(false);
		inE4B5.setRelevancia(false);
		
		
		entityToFormulario(cap, f);
		
		inE1B.requestFocus();
		inE10A.setSoloLectura(true);
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
//	@Override
//	public void abrirObservaciones() {
//		getActivityParent().abrirObservacionesEnaho04(miembro,"1", "1", this);
//	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
}
