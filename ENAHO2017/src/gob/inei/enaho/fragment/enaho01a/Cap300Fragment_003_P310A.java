package gob.inei.enaho.fragment.enaho01a;


import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import android.support.v4.app.FragmentManager;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.GridFormComponent.Valor;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.GridFormComponentRestriccion;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.listeners.OnSetValueEspecifique;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P311Dialog;
import gob.inei.enaho.fragment.enaho01a.dialog.P312Dialog;
import gob.inei.enaho.fragment.enaho01a.dialog.P610C1Dialog;
import gob.inei.enaho.fragment.enaho01a.dialog.P610EDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.tiempo.PeriodoTrabajo;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.UbigeoEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.SpinnerInput;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap300Fragment_003_P310A 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "300_3";
	private RegistroImpl rlt;
	
	//ver porque 310-C1 se vuelve relevante al retroceder y regresar
	
	// TODO Agregar declaración de componentes aquí
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rgP310A;
	ButtonComponent btnP310A;
	Input1 in310A;
//	@FieldAnnotation(orderIndex=2) 
//	public RadioGroupOtherField rgP310A1;
//	Input1 in310A1;
	@FieldAnnotation(orderIndex=2) 
	public RadioGroupOtherField rgP310B1;
	Input1 in310B1;
	@FieldAnnotation(orderIndex=3) 
	public CheckBoxField cbP310C10;
	Input1 in310C10;
	@FieldAnnotation(orderIndex=4) 
	public TextAreaField txtP310C11;
	public Input1 in310C11;
	@FieldAnnotation(orderIndex=5) 
	public TextField txtP310C12;
	public Input1 in310C12;	
	ButtonComponent btnP310C1;
	
	@FieldAnnotation(orderIndex=6) 
	public IntegerField txtP310D1;
	Input1 in310D1;
	@FieldAnnotation(orderIndex=7) 
	public IntegerField txtP310D2;	
	GridComponentEnaho gc310D;
	
	Input1 in310D2;
 	@FieldAnnotation(orderIndex=8) 
	public CheckBoxField cbP310E0;
	Input1 in310E0;
	@FieldAnnotation(orderIndex=9) 
	public TextAreaField txtP310E1;
	public Input1 in310E1;
	@FieldAnnotation(orderIndex=10) 
	public TextField txtP310E2;
	public Input1 in310E2;
	public SpinnerField spnP310E3;
	public SpinnerInput inP310E3;
	ButtonComponent btnP310E;
	public Hogar hogar;
	
	GridFormComponent gf311;
//	GridFormComponentInput ingf311;
	@FieldAnnotation(orderIndex=11) 
	public RadioGroupOtherField rg311_1;
	Input1 in311;
	@FieldAnnotation(orderIndex=12) 
	public RadioGroupOtherField rg311_2;
	@FieldAnnotation(orderIndex=13) 
	public RadioGroupOtherField rg311_3;
	@FieldAnnotation(orderIndex=14)
	public RadioGroupOtherField rg311_4;
	@FieldAnnotation(orderIndex=15) 
	public RadioGroupOtherField rg311_5;
	@FieldAnnotation(orderIndex=16) 
	public RadioGroupOtherField rg311_6;
	@FieldAnnotation(orderIndex=17) 
	public RadioGroupOtherField rg311_7;
	@FieldAnnotation(orderIndex=18) 
	public RadioGroupOtherField rg311_8;
	@FieldAnnotation(orderIndex=19) 
	public RadioGroupOtherField rg311_9;
	ButtonComponent btnP311;
	
	GridFormComponent gf312;
//	GridFormComponentInput ingf312;
	@FieldAnnotation(orderIndex=20) 
	public RadioGroupOtherField rg312_1;
	@FieldAnnotation(orderIndex=21) 
	public RadioGroupOtherField rg312_2;
	
	@FieldAnnotation(orderIndex=22) 
	public RadioGroupOtherField rgP313A;
	Input1 in313A;
	@FieldAnnotation(orderIndex=23)
	public TextField txtP313_O;
	
//	@FieldAnnotation(orderIndex=23)
//	public CheckGroupOtherField cg0313b;
//	CheckGroupOtherFieldInput inCg0313b;


	
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final UbigeoService ubigeoService = AppContext.getServices().getUbigeoService();
	
	private Formulario f;
	public Cap200Entity miembro;		
	public CAMPOENA01A_CAP_300 cap300;
	
	LinearLayout ly310A;
	LinearLayout ly311;
	LinearLayout ly312;
	public TextField textOtro;
	public CAMPOENA01A_CAP_300A c300A;
	public String sNivelEducacion;
	//Boolean librosTextos;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 300";
	}
	
	@Override
	protected void buildFields() throws Exception {
		miembro = getActivityParent().getMiembro();
		hogar = this.getActivityParent().getHogar();
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);				
				enaho01AService.guardarCap300(reg,true);
				hogarService.guadarLogTiempo(rlt);
			}
		});
			
		// TODO Inicializar componentes aquí
		rgP310A = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in310A = new RadioGroupOtherFieldInput(rgP310A)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				recuadroA();
				textOtro.readOnly();
//				in310A1s.setRelevancia("1".equals(valor));
			}
		})
		;
		f.agregar("P310A", in310A);
		
//		rgP310A1 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
//		in310A1 = new RadioGroupOtherFieldInput(rgP310A1)
//		;
//		f.agregar("P310A1", in310A1);
		
		btnP310A = new ButtonComponent(getActivity());
		btnP310A.setSize(200, altoComponente);
		btnP310A.setText("Anexo");
		btnP310A.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {				
				abrirAnexo("310A", "01", "01");
			}
		});
				
		rgP310B1=new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in310B1 = new RadioGroupOtherFieldInput(rgP310B1)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				relevancia310C1_310E(valor.equals("1"), false);
				//if(valor.equals("2"))
					recuadroA();
			}
		})
		;
		f.agregar("P310B1", in310B1);
		
		//////////////////////////////////////////////////////////////
				
		cbP310C10 = new CheckBoxField(this.getActivity());
		cbP310C10.setTag("1:0");
		cbP310C10.setText("NO SABE");
		cbP310C10.setSize(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
		in310C10 = new CheckBoxFieldInput(cbP310C10)
		.setRequeridoInicial(false)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !valor.equals("1");
				in310C11.setRelevancia(r);
				in310C12.setRelevancia(r);
			}
		})
		;
		f.agregar("P310C10", in310C10);
		
		txtP310C11 = new TextAreaField(this.getActivity()).maxLength(200).size(2*altoComponente, 500);		
		in310C11 = new TextAreaFieldInput(txtP310C11);
		in310C10.agregar(in310C11);
		f.agregar("P310C11", in310C11);
		
		txtP310C12 = new TextField(this.getActivity()).maxLength(9).size(altoComponente, 150).readOnly().alfanumerico();
		in310C12= new TextFieldInput(txtP310C12);
		in310C12.setRequeridoInicial(false);
		in310C10.agregar(in310C12);
		//in310C10.setRequeridoInicial(false);
		f.agregar("P310C12", in310C12);
				
		btnP310C1 = new ButtonComponent(getActivity());
		btnP310C1.setSize(300, altoComponente);
		btnP310C1.setText("Buscar Carrera");
		btnP310C1.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				if(in310C11.isRelevante()) {
					P610C1Dialog d = new P610C1Dialog(Cap300Fragment_003_P310A.this);
					d.setTitulo("Ingrese el Nombre de la Carrera Técnica");
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
				}
			}
		});
		
		/////////////////////////////////////////////////////////
		
		txtP310D1 = new IntegerField(this.getActivity()).maxLength(9).size(altoComponente, 150);
		txtP310D1.setHint("(0-2)");
		in310D1= new IntegerFieldInput(txtP310D1)
		.setLongitud(1)		
		.addRestriccionInmediata(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c310c12 = in310C12.getValor(); if (c310c12==null) c310c12="";
				String c310d2 = in310D2.getValor(); if (c310d2==null) c310d2="0";
				
				if(!valor.isEmpty()) {
				
				int n310d1 = StringUtil.StringtoInt(valor);
				 if(!(n310d1>= 0 && n310d1<= 2))
		            return "No puede exceder más de 2 años de estudios";
				
				if(!c310c12.isEmpty()) {
					String c = c310c12.substring(5, 5+1);
					if (c.equals("3") && StringUtil.StringtoInt(valor) > 0) return "No puede exceder más de 1 años de estudios";
					if (c.equals("4") && StringUtil.StringtoInt(valor) > 2 && StringUtil.StringtoInt(c310d2) > 0) return "No puede exceder más de 2 años de estudios";
					}
				
				}
				return null;
			}
		})
		;
		f.agregar("P310D1", in310D1);
		
		txtP310D2 = new IntegerField(this.getActivity()).maxLength(9).size(altoComponente, 150);
		txtP310D2.setHint("(0-11)");
		in310D2= new IntegerFieldInput(txtP310D2)
		.setLongitudMaxima(2)
		.addRestriccionInmediata(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				
				if(!valor.isEmpty()) {
				int n310d1 = StringUtil.StringtoInt(in310D1.getValor());
				int n310d2 = StringUtil.StringtoInt(valor);
				String c310c12 = in310C12.getValor();
				
				if(!(n310d2>= 0 && n310d2<= 11))
		            return "Mes inválido";				 
				if(n310d1== 0 && n310d2==0)
					return "El año y el mes no pueden ser ceros";
				
				if(!c310c12.isEmpty()) {
					String c = c310c12.substring(5, 5+1);
					if(c.equals("4")) {
						if(!(n310d1==1 || n310d1==2))
							return "Por el nivel de la carrera seleccionada debe indicar 1 o 2 años de estudios";
					}					
					if(c.equals("3")) {
						if(n310d1==1 || n310d1==2)
							return "Por el nivel de la carrera seleccionada debe indicar sólo meses de estudio";
					}					
				}
				}
				return null;
			}
		})
		;
		in310D1.agregar(in310D2);
		f.agregar("P310D2", in310D2);
		
		gc310D = new GridComponentEnaho(this.getActivity(),2);
		gc310D.agregarLabelComponent(R.string.anhos, altoComponente, 200);
		gc310D.addComponent(txtP310D1);
		gc310D.agregarLabelComponent(R.string.meses, altoComponente, 200);
		gc310D.addComponent(txtP310D2);
		
		////////////////////////////////////////////////////////////
		
		cbP310E0 = new CheckBoxField(this.getActivity());
		cbP310E0.setTag("1:0");
		cbP310E0.setText("NO SABE/NO RECUERDA");
		cbP310E0.setSize(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
		in310E0 = new CheckBoxFieldInput(cbP310E0)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !valor.equals("1");
				in310E1.setRelevancia(r);
				in310E2.setRelevancia(r);
			}
		})
		;
		f.agregar("P310E0", in310E0);
		
		txtP310E1 = new TextAreaField(this.getActivity()).maxLength(200).size(2*altoComponente, 500);		
		in310E1 = new TextAreaFieldInput(txtP310E1);
		in310E0.agregar(in310E1);
		f.agregar("P310E1", in310E1);
		
		txtP310E2 = new TextField(this.getActivity()).maxLength(9).size(altoComponente, 150).readOnly().alfanumerico();
		in310E2= new TextFieldInput(txtP310E2)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {				
				inP310E3.setRelevancia(valor.isEmpty());				
			}
		})
		;
		in310E2.setRequeridoInicial(false);
		in310E0.agregar(in310E2);
		in310E0.setRequeridoInicial(false);
				
		f.agregar("P310E2", in310E2);
		
		spnP310E3 = EnahoUtil.getSpinnerField(getActivity(), altoComponente,500);
		inP310E3 = new SpinnerFieldInput(spnP310E3);
		in310E1.agregar(inP310E3);
		f.agregar("P310E3", inP310E3);
		
		btnP310E = new ButtonComponent(getActivity());
		btnP310E.setSize(300, altoComponente);
		btnP310E.setText("Buscar");
		btnP310E.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				if(in310E1.isRelevante()) {
					P610EDialog d = new P610EDialog(Cap300Fragment_003_P310A.this);
					d.setTitulo("Ingrese el Nombre del CETPRO");
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");
				}
			}
		});
		
		/////////////////////////////////////////////////
		boolean mostrarDialogo = true;		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			mostrarDialogo = false;
		}
		
		gf311 = new GridFormComponent(this, altoComponente, 560, P311Dialog.class);		
//		ingf311 = new GridFormComponentInput(gf311);
		rg311_1 = gf311.agregar("1","01", "Uniforme escolar?",new OpcionesGridForm().setBoton(crearBotonSondeo("311", "01")).setMostrarDialogo(mostrarDialogo));
		rg311_2 = gf311.agregar("2","01", "Calzado escolar?",new OpcionesGridForm().setBoton(crearBotonSondeo("311", "02")).setMostrarDialogo(mostrarDialogo));
		rg311_3 = gf311.agregar("3","01", "Libros y textos?",new OpcionesGridForm().setBoton(crearBotonSondeo("311", "03")).setMostrarDialogo(mostrarDialogo));
		rg311_4 = gf311.agregar("4","01", "Útiles escolares?",new OpcionesGridForm().setBoton(crearBotonSondeo("311", "04")).setMostrarDialogo(mostrarDialogo));		
		rg311_5 = gf311.agregar("5","01", "Matrícula?",new OpcionesGridForm().setBoton(crearBotonSondeo("311", "05")).setMostrarDialogo(mostrarDialogo));
		
//		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
//			rg311_6 = new RadioGroupOtherField(getActivity());
//			textOtro = new TextField(getActivity());
//			rg311_8 = new RadioGroupOtherField(getActivity());
//			rg311_9 = new RadioGroupOtherField(getActivity());			
//		}
//		else {
//		}
		
		rg311_6 = gf311.agregar("6","01", "APAFA?",new OpcionesGridForm().setBoton(crearBotonSondeo("311", "06")).setMostrarDialogo(mostrarDialogo));
		textOtro = gf311.agregarEspecifiqueSoloLectura("7","00","Otros (fotocopias, cuotas extraordinarias, etc.)?",new OpcionesGridForm().setBoton(crearBotonSondeoEspecial("311", "07")).setMostrarDialogo(mostrarDialogo)).textField;
		//gf311.agregarEspecifiqueSoloLectura("7","00","Otros (fotocopias, cuotas extraordinarias, etc.)?").textField.setEnabled(false);
		
		rg311_8 = gf311.agregar("8","01","Laptop del Programa \"Una Laptop por Niño\"?",new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));
		rg311_9 = gf311.agregar("9","01","Tablet - MINEDU",new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));

		
		gf311.setRequerido(true);
		//in311 = new RadioGroupOtherFieldInput(rg311_1);
		//gf311.setOmitible(true);
			
		gf311.setRestriccionInmediata(new GridFormComponentRestriccion() {
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				String c301a = cap300.p301a == null ? "" : cap300.p301a;
				int n301a = StringUtil.StringtoInt(cap300.p301a);
				String c303 = cap300.p303 == null ? "" : cap300.p303;
				String c304a = cap300.p304a; if (c304a==null) c304a="";
				String c304b = cap300.p304b; if (c304b==null) c304b="";
				String c305 = cap300.p305; if (c305==null) c305="";
				int n304a = StringUtil.StringtoInt(c304a);
				String c306 = cap300.p306 == null ? "" : cap300.p306;
				String c307 = cap300.p307 == null ? "" : cap300.p307;
				String c308a = cap300.p308a == null ? "" : cap300.p308a;
				int n308a = StringUtil.StringtoInt(cap300.p308a);
				//String c310a = cap300.p310a;
				String c310a = in310A.getValor(); 
				
				if(valor==Valor.SI) {					
					if(codigo.equals("1")) {
						if(c301a.equals("06") && c303.equals("2"))
							return "Por tener Secundaria completa, no le corresponde el gasto";					
						if(c303.equals("2") && c306.equals("2") && !c307.equals("1"))
							return "No corresponde el gasto";					
						if(c304a.matches("[456]"))
							return "Si el Nivel Educativo al que asistió el año pasado ( Pregunta 304 ) es : 4 Sup. No Universitaria, (5) Sup. Universitaria ó (6) Postgrado. El informante no puede declarar gastos por Uniforme Escolar";
						if(c308a.equals("6"))
							return "Si el Nivel Educativo al que asiste ( Pregunta 308 ) es : (6) Postgrado. El informante no puede declarar gastos por Uniforme Escolar";
						//if(n301a>=7 && n301a<=11)
						if((n301a>=7 && n301a<=11) || n301a==13 || n301a==14)
							return "Si tiene estudios superiores no puede indicar gastos escolares";
					}
					
					if(codigo.equals("2")) {
						if(c301a.equals("06") && c303.equals("2"))
							return "Por tener Secundaria completa, no le corresponde el gasto";
						if(c303.equals("2") && c306.equals("2") && !c307.equals("1"))
							return "No corresponde el gasto";
						if(c304a.matches("[456]"))
							return "Si el Nivel Educativo al que asistió el año pasado ( Pregunta 304 ) es : 4 Sup. No Universitaria, (5) Sup. Universitaria ó (6) Postgrado. El informante no puede declarar gastos por Calzado Escolar";
						if(c308a.equals("6"))
							return "Si el Nivel Educativo al que asiste ( Pregunta 308 ) es : 4 Sup. No Universitaria, (5) Sup. Universitaria ó (6) Postgrado. El informante no puede declarar gastos por Calzado Escolar";
						//if(n301a>=7 && n301a<=11)
						if((n301a>=7 && n301a<=11) || n301a==13 || n301a==14)
							return "Si tiene estudios superiores no puede indicar gastos escolares";
					}
					
					if(codigo.equals("3")) {
						if(((c304a!=null && c304a.matches("[12]") || (c308a!=null && c308a.matches("[123]")))|| //c304a.matches("[123]")
							((c304a!=null && c304a.matches("[3]")&&c304b.matches("[5]") && c305.matches("[2345]")) && (c308a!=null && c308a.matches("[123]")))||
							((c304a!=null && c304a.matches("[3]")&&c304b.matches("[1234]")))) &&
						   (c310a.equals("") || c310a.equals("2")))
							return "Por tener nivel educativo  1,2 ó 3 en las preguntas 304 y/o 308 además de responder NO en la Pregunta 310A, NO DEBERÍA DECLARAR GASTOS POR LIBROS Y TEXTOS";
					}
					
					if(codigo.equals("4")) {
						if(c301a.equals("06") && c303.equals("2"))
							return "Por tener Secundaria completa, no le corresponde el gasto";
						if(c303.equals("2") && c306.equals("2") && !c307.equals("1"))
							return "No corresponde el gasto";
						if(c304a.matches("[456]"))
							return "Si el Nivel Educativo al que asistió el año pasado ( Pregunta 304 ) es : 4 Sup. No Universitaria, (5) Sup. Universitaria ó (6) Postgrado. El informante no puede declarar gastos por Útiles escolares";
						if(c308a.equals("6"))
							return "Si el Nivel Educativo al que asiste ( Pregunta 308 ) es : 4 Sup. No Universitaria, (5) Sup. Universitaria ó (6) Postgrado. El informante no puede declarar gastos por Útiles escolares";
						//if(n301a>=7 && n301a<=11)
						if((n301a>=7 && n301a<=11) || n301a==13 || n301a==14)
							return "Si tiene estudios superiores no puede indicar gastos escolares";
					}
					
					if(codigo.equals("6")) {
						if(c301a.equals("06") && c303.equals("2"))
							return "Por tener Secundaria completa, no le corresponde el gasto";
						if(c303.equals("2") && c306.equals("2") && !c307.equals("1"))
							return "No corresponde el gasto";
						if(c304a.matches("[456]"))
							return "Si el Nivel Educativo al que asistió el año pasado ( Pregunta 304 ) es : 4 Sup. No Universitaria, (5) Sup. Universitaria ó (6) Postgrado. El informante no puede declarar gastos por APAFA";
						if(c308a.equals("6"))
							return "Si el Nivel Educativo al que asiste ( Pregunta 308 ) es : 4 Sup. No Universitaria, (5) Sup. Universitaria ó (6) Postgrado. El informante no puede declarar gastos por APAFA";
						//if(n301a>=7 && n301a<=11)
						if((n301a>=7 && n301a<=11) || n301a==13 || n301a==14)
							return "Si tiene estudios superiores no puede indicar gastos escolares";
					}
					
					if(codigo.equals("8")) {
						//int edad = Integer.parseInt(miembro.p208a;
						if(c303.equals("2") && c306.equals("2"))
							return "No le corresponde ser beneficiario del Programa Una Laptop por Niño";
						if (!c304a.isEmpty() && !(n304a>=2 && n304a<=3))
							return "El programa Una Laptop por Niño solo puede aplicarse para los niveles Primaria y Secundaria en la Pregunta 304";
						if (!c308a.isEmpty() && !(n308a>=2 && n308a<=3))
							return "El programa Una Laptop por Niño solo puede aplicarse para los niveles Primaria y Secundaria en la Pregunta 308";
					}
				}
				return null;
			}
		});	
		
		gf311.setAdvertenciaInmediata(new GridFormComponentRestriccion() {			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				if(valor==Valor.NO) {
					String c304a = cap300.p304a; if (c304a==null) c304a="";
					String c308a = cap300.p308a == null ? "" : cap300.p308a;
					String c310a = in310A.getValor();
					
					if(codigo.equals("3")) {
						if((c304a!=null && c304a.matches("[123]") || (c308a!=null && c308a.matches("[123]")) ) && (c310a!=null && c310a.equals("1"))) {
							return "Por responder SI en la Pregunta 310A, podría corresponderle GASTOS POR LIBROS Y TEXTOS";							
						}							
					}
				}
				return null;
			}
		});
	
		
		gf311.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public void onLimpiar(Pregunta pregunta) throws Exception {
				if(!EnahoUtil.aplicar311_312_414_ENAHO01(getActivity(),hogar)
				&& !EnahoUtil.aplicarSubsistemaReentrevista(getActivity())		
						) {
					RegistroImpl reg = new RegistroImpl();
					reg.agregar("CONGLOME", miembro.conglome);
					reg.agregar("VIVIENDA", miembro.vivienda);
					reg.agregar("HOGAR", miembro.hogar);
					reg.agregar("CODPERSO", miembro.p201);
					reg.agregar("P311N", pregunta.getCodigo());
					reg.agregar("P311N1", pregunta.getSubCodigo());
					
					reg.agregar("P311", pregunta.getRespuesta().getValor());
					reg.agregar("P311A1", null);
					reg.agregar("P311A2", null);
					reg.agregar("P311A3", null);
					reg.agregar("P311A4", null);
					reg.agregar("P311A5", null);
					reg.agregar("P311A6", null);
					reg.agregar("P311A7", null);
					
					reg.agregar("P311B", null);
					reg.agregar("P311C", null);
					reg.agregar("P311D", null);
					reg.agregar("P311E", null);
					
					reg.agregar("COMPLETO", "1");				
					enaho01AService.guardarCap311(reg);	
					if("00".equals(pregunta.getSubCodigo()))
						enaho01AService.eliminar311OtrosAll(hogar, pregunta.getCodigo(), pregunta.getSubCodigo(), "P311A-"+pregunta.getCodigo(),"P311A",pregunta.getCodigo()+pregunta.getSubCodigo(),miembro.p201);
				}
			}
			
			@Override
			public void onGuardar(Pregunta pregunta) throws Exception {				
				if(pregunta.isEspecifique()) {
					//enaho01AService.guardarOtrosPersona(miembro, "P311", pregunta.getCodigo(), pregunta.getEspecifique());
				}
				if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity()) || !pregunta.isMostrarDialogo()) {
					RegistroImpl reg = new RegistroImpl();
					reg.agregar("CONGLOME", miembro.conglome);
					reg.agregar("VIVIENDA", miembro.vivienda);
					reg.agregar("HOGAR", miembro.hogar);
					reg.agregar("CODPERSO", miembro.p201);
					reg.agregar("P311N", pregunta.getCodigo());
					reg.agregar("P311N1", pregunta.getSubCodigo());
					
					reg.agregar("P311", pregunta.getRespuesta().getValor());
					reg.agregar("COMPLETO", "1");				
					enaho01AService.guardarCap311(reg);
				}
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				return null;
			}
		});
		
		btnP311 = new ButtonComponent(getActivity());
		btnP311.setSize(200, altoComponente);
		btnP311.setText("Anexo");
		btnP311.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {				
				abrirAnexo("311", "01", "01");
			}
		});
		
		/////////////////////////////////////////////////
		
		gf312 = new GridFormComponent(this, altoComponente, 560, P312Dialog.class);
//		ingf312 = new GridFormComponentInput(gf312);
		rg312_1 = gf312.agregar("1", "Pensión mensual de enseñanza?",new OpcionesGridForm().setMostrarDialogo(mostrarDialogo));
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			rg312_2 = new RadioGroupOtherField(getActivity());
		}
		else {
			rg312_2 = gf312.agregar("2", "Movilidad particular al centro de enseñanza?");
		}
		gf312.setRequerido(true);
		//gf312.setOmitible(true);
		
		gf312.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public void onLimpiar(Pregunta pregunta) throws Exception {
				if(!EnahoUtil.aplicar311_312_414_ENAHO01(getActivity(),hogar)
				&& !EnahoUtil.aplicarSubsistemaReentrevista(getActivity())		
						) {				
					RegistroImpl reg = new RegistroImpl();
					reg.agregar("CONGLOME", miembro.conglome);
					reg.agregar("VIVIENDA", miembro.vivienda);
					reg.agregar("HOGAR", miembro.hogar);
					reg.agregar("CODPERSO", miembro.p201);
					
					String p = "P312"+pregunta.getCodigo();
					reg.agregar(p, pregunta.getRespuesta().getValor());
					
					reg.agregar(p+"A1", null);
					reg.agregar(p+"A2", null);
					reg.agregar(p+"A3", null);
					reg.agregar(p+"A4", null);
					reg.agregar(p+"A5", null);
					reg.agregar(p+"A6", null);
					
					reg.agregar(p+"B", null);
					reg.agregar(p+"C", null);
					reg.agregar(p+"D", null);
					
					enaho01AService.guardarCap300(reg,true);
				}
			}
			
			@Override
			public void onGuardar(Pregunta pregunta) throws Exception {
				if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
					RegistroImpl reg = new RegistroImpl();
					reg.agregar("CONGLOME", miembro.conglome);
					reg.agregar("VIVIENDA", miembro.vivienda);
					reg.agregar("HOGAR", miembro.hogar);
					reg.agregar("CODPERSO", miembro.p201);
					
					String p = "P312"+pregunta.getCodigo();
					reg.agregar(p, pregunta.getRespuesta().getValor());
					
					enaho01AService.guardarCap300(reg,true);
				}
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				return null;
			}
		});
		
		gf312.setRestriccionInmediata(new GridFormComponentRestriccion() {
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				String c303 = cap300.p303;   if (c303==null) c303="";
				String c304a = cap300.p304a;   if (c304a==null) c304a="";
				String c304d = cap300.p304d == null ? "" : cap300.p304d;
				String c306  = cap300.p306 == null ? "" : cap300.p306;
				String c308a = cap300.p308a;  if (c308a==null) c308a="";
				String c308d = cap300.p308d == null ? "" : cap300.p308d;
				String c310a = in310A.getValor();
				
				PeriodoTrabajo pt = hogarService.findPeriodoTrabajo(miembro.conglome);
				
				if(codigo.equals("1")) {				
					if(valor==Valor.SI && !c304a.equals("6") && !c308a.equals("6")) {
						if(c304d!=null && c304d.equals("1") && c308d.isEmpty() && c310a.equals("2"))
							return "Si el centro de estudios es ESTATAL en las preguntas 304 y/o 308, además en la pregunta 310A declara NO, no debería tener gasto en pensión mensual de enseñanza";
						if(c308d!=null && c308d.equals("1") && c310a.equals("2"))
							return "Si el centro de estudios es ESTATAL en las preguntas 304 y/o 308, además en la pregunta 310A declara NO, no debería tener gasto en pensión mensual de enseñanza";
					} 
					//Sistema de Entrevistas -error en P312(con indicacion de Yamile).doc
					/*else if(valor==Valor.NO && !c304a.equals("6") && !c308a.equals("6")){
						if((c304d!=null && c304d.equals("2") || (c308d!=null && c308d.equals("2")) ) && c310a.equals("1"))
						//EDGAR://if(((c304d!=null && c304d.equals("2") && c306.equals("2")) || (c308d!=null && c308d.equals("2")) ) && c310a.equals("1"))
							return "Si el centro de estudios es NO ESTATAL en las preguntas 304 y/o 308, además en la pregunta 310A declara SI, debería tener gasto en pensión mensual de enseñanza";
					}*/
					if(pt.mes!=1) {
						if(valor==Valor.SI && c303.equals("2") && c306.equals("2") && c310a.equals("2")) {
							return "Si responde P303=2, P306=2 y P310A=2, no debe declarar gasto en pensión mensual de enseñanza";
						}
					}
				}
				return null;
			}
		});
		
		
		gf312.setAdvertenciaInmediata(new GridFormComponentRestriccion() {
			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				// TODO Auto-generated method stub
				String c304a = cap300.p304a;   if (c304a==null) c304a="";
				String c304d = cap300.p304d == null ? "" : cap300.p304d;
//				String c306  = cap300.p306 == null ? "" : cap300.p306;
				String c308a = cap300.p308a;  if (c308a==null) c308a="";
				String c308d = cap300.p308d == null ? "" : cap300.p308d;
				String c310a = in310A.getValor();
				
				//Sistema de Entrevistas -error en P312(con indicacion de Yamile).doc
				if(valor==Valor.NO && !c304a.equals("6") && !c308a.equals("6")){
					if((c304d!=null && c304d.equals("2") || (c308d!=null && c308d.equals("2")) ) && c310a.equals("1"))
					//EDGAR://if(((c304d!=null && c304d.equals("2") && c306.equals("2")) || (c308d!=null && c308d.equals("2")) ) && c310a.equals("1"))
						return "Si el centro de estudios es NO ESTATAL en las preguntas 304 y/o 308, además en la pregunta 310A declara SI, debería tener gasto en pensión mensual de enseñanza";
				}
				return null;
			}
		});
		
		////////////////////////////////////////////////
		
		rgP313A = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_300p313_1,R.string.campoena01a_cap_300p313_2,R.string.campoena01a_cap_300p313_3,R.string.campoena01a_cap_300p313_4,R.string.campoena01a_cap_300p313_5,R.string.campoena01a_cap_300p313_6,R.string.campoena01a_cap_300p313_7,R.string.campoena01a_cap_300p313_8,R.string.campoena01a_cap_300p313_9,R.string.campoena01a_cap_300p313_10,R.string.campoena01a_cap_300p313_11).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL); 
		txtP313_O = new TextField(this.getActivity()).maxLength(70).size(altoComponente, 500);
		in313A = new RadioGroupOtherFieldInput(rgP313A)
		.agregarOtro("11", txtP313_O, new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P313A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P313A", "1", valor);
			}
		})
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				String c313a = valor;				
				String c310b1 = in310B1.getValor();
				
				int edad = Integer.parseInt(miembro.p208a);
				ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(miembro.conglome);
				int nEstrato = StringUtil.StringtoInt(c.estrato); 
				
				if(c313a.equals("2") && edad<6)
					return "No le corresponde por la edad";
				if(c313a.equals("3") && edad<16)
					return "No le corresponde por no estar dentro del grupo de edad";
				if(c313a.equals("4") && (edad < 3 || edad > 5))
					return "No le corresponde por no estar dentro del grupo de edad";
				if(c313a.equals("7") && nEstrato<5)
					return "No le corresponde por ser área urbana";
				if(c313a.equals("8") && c310b1.equals("2"))
					return "No se relaciona con P310B";
				if(c313a.equals("9") && edad<7)
					return "No le corresponde por no tener la edad suficiente";
				return null;
			}
		})
		;
		//rgP313A.agregarEspecifique(10,txtP313_O); 
		f.agregar("P313", in313A);
		
		//////////////////////////////////////////////
		
//		cg0313b = new CheckGroupOtherField(getActivity(), "0", altoComponente+15, 740);
//		inCg0313b = new CheckGroupOtherFieldInput(cg0313b);
//		inCg0313b
//		.agregar("1", "Comunicación?", "P313B1")
//		.agregar("2", "Matemáticas?", "P313B2")
//		.agregar("3", "Ciencia, tecnología y ambiente?", "P313B3")
//		.agregarExclusivo("4", "No ha utilizado?", "P313B4")
//		.agregarExclusivo("5", "No sabe", "P313B5")
//		;		
//		
//		f.agregar(inCg0313b);
		
		f.setRequeridoInicial(true);
					
	}
	
	public ButtonComponent crearBotonSondeoEspecial(final String pregunta, final String item) {
		ButtonComponent btn = new ButtonComponent(getActivity());
		btn.setSize(200, altoComponente);
		btn.setText("Anexo");
		
		btn.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				String sNivelEducacion="00";
				try {
					sNivelEducacion=enaho01AService.findNivelCap300Entity(miembro);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				if (sNivelEducacion.equals("01") || sNivelEducacion.equals("02") ||sNivelEducacion.equals("03") ||sNivelEducacion.equals("04") ||sNivelEducacion.equals("05") ||sNivelEducacion.equals("06"))
					sNivelEducacion="01";
				else sNivelEducacion="02";
				
				abrirAnexo(pregunta, item, sNivelEducacion);
			}
		});
		return btn;
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_vivienda));
		LinearLayout ly;
		contenedor.addView(ly310A = createQuestionSection(R.string.campoena01a_cap_300p310a,Gravity.START|Gravity.CENTER_VERTICAL,btnP310A,rgP310A));
//		contenedor.addView(ly = createQuestionSection(R.string.campoena01a_cap_300p310a1,Gravity.START|Gravity.CENTER_VERTICAL,rgP310A1));
//		in310A1.setContenedor(new ContenedorGoneView(ly));
		LinearLayout ly01;
		LinearLayout ly02;
		LinearLayout ly03;
		LinearLayout ly04;
		contenedor.addView(ly01 =  createQuestionSection(R.string.campoena01a_cap_300p310b1,Gravity.START|Gravity.CENTER_VERTICAL,rgP310B1)); 
		in310B1.setContenedor(new ContenedorGoneView(ly01));
		contenedor.addView(ly02 = createQuestionSection(R.string.campoena01a_cap_300p310c0,Gravity.CENTER|Gravity.CENTER_VERTICAL,txtP310C11,cbP310C10,txtP310C12,btnP310C1)); 
		in310C10.setContenedor(new ContenedorGoneView(ly02));
		contenedor.addView(ly03 = createQuestionSection(R.string.campoena01a_cap_300p310d1,gc310D.component())); 
		in310D1.setContenedor(new ContenedorGoneView(ly03));
		contenedor.addView(ly04 = createQuestionSection(R.string.campoena01a_cap_300p310e0,Gravity.CENTER|Gravity.CENTER_VERTICAL,txtP310E1,cbP310E0,txtP310E2,spnP310E3,btnP310E)); 
		in310E0.setContenedor(new ContenedorGoneView(ly04));
		contenedor.addView(ly311 = createQuestionSection(R.string.campoena01a_cap_300p311, gf311.component()));
		gf311.setContenedor(ly311);
		contenedor.addView(ly312 = createQuestionSection(R.string.campoena01a_cap_300p312, gf312.component())); 
		gf312.setContenedor(ly312);

		contenedor.addView(ly = createQuestionSection(R.string.campoena01a_cap_300p313a,Gravity.START|Gravity.CENTER_VERTICAL,rgP313A));
		in313A.setContenedor(new ContenedorGoneView(ly));
//		LinearLayout lyAcceso;
//		LabelComponent lblSubTitulo = EnahoUtil.getSubTituloCapitulo(this.getActivity(),R.string.campoena01a_cap_300_sw_educativo);		
//		contenedor.addView((lyAcceso = createQuestionSection(lblSubTitulo)));
//		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_300p313b,cg0313b));
//		inCg0313b.setContenedor(new ContenedorGoneView(lyAcceso,ly));
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		cap300 = enaho01AService.findCap300Entity(miembro);
			
		sNivelEducacion=enaho01AService.findNivelCap300Entity(miembro);
		if (sNivelEducacion.equals("01") || sNivelEducacion.equals("02") ||sNivelEducacion.equals("03") ||sNivelEducacion.equals("04") ||sNivelEducacion.equals("05") ||sNivelEducacion.equals("06"))
			sNivelEducacion="01";
		else sNivelEducacion="02";
		
		//sNivelEducacion=cap300.p301a;		
		
		/*
		iNivelEducacion = Integer.parseInt(cap300.p301a);
		if (iNivelEducacion<7)
			sNivelEducacion="01";
		else
			sNivelEducacion="02";*/
		
		//Date fecha = hogarService.getFechaEntrevista(miembro);
		Date fecha = cap300.getFechaEntrevistaCapitulo();
		
		Periodo i12 = DateUtil.getUltimosMeses(12, fecha) ;
		
		replaceText(ly310A, Util.getListHashMap("$",i12.getInicioFinStringNombreMes_Anho()));
		replaceText(ly311, Util.getListHashMap("$",i12.getInicioFinStringNombreMes_Anho()));
		
		gf311.setValue(new OnSetValue() {
			@Override
			public String getValue(Pregunta it) throws Exception {
				CAMPOENA01A_CAP_300A c = enaho01AService.findCap311(miembro, it.getCodigo());
				if (it.getCodigo().equals("7")) c300A = c; 
				return c!=null ? c.p311: null;
			}			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P311A", it.getCodigo()+it.getSubCodigo());
			}
		});
				
		gf312.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {
				String codigo = it.getCodigo();
				if(codigo.equals("1"))
					return cap300.p3121;					
				if(codigo.equals("2"))
					return cap300.p3122;					
				return null;
			}
			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return null;
			}
		});
		
		int edad = StringUtil.StringtoInt(miembro.p208a);		
		if(!(edad>=14 ))
			relevancia310B1_310E(false, true);
		
		List<UbigeoEntity> departamentos = ubigeoService.getDepartamentos();
		inP310E3.agregar("", "--DEPARTAMENTO--");
		for(UbigeoEntity u : departamentos) {
			inP310E3.agregar(u.ccdd, u.departamento);
		}
		inP310E3.agregar("98", "En el extranjero");
		
		if(cap300.p308a!=null && !cap300.p308a.isEmpty()) {
			if(cap300.p308a.equals("2") || cap300.p308a.equals("3")) {
				if(edad>18) { 
					rg311_8.setVisibility(View.GONE);
				}
			}			
			else {
					rg311_8.setVisibility(View.GONE);			
			}			
		}
		else {
			rg311_8.setVisibility(View.GONE);			
		}
		entityToFormulario(cap300, f);
		
		if ((Integer.valueOf(miembro.p208a)>2 && Integer.valueOf(miembro.p208a)<25 ) 
				&& ((!(cap300.p307 == null) && cap300.p307.equals("2")) || (!(cap300.p306 == null) && cap300.p306.equals("2"))))    
			in313A.setRelevancia(true); 
		else 
			in313A.setRelevancia(false);
		
		if (c300A!=null && c300A.p311!=null && !c300A.p311.isEmpty()) {
			if(c300A.p311.equals("1")) {				
				textOtro.setTextColor(getResources().getColor(R.color.blue));
				textOtro.setBackgroundColor(getResources().getColor(R.color.blanco));
			} else textOtro.setBackgroundColor(getResources().getColor(R.color.griscabece));
		}
		textOtro.readOnly();
				
//		if (cap300!=null && ((cap300.p306!=null && cap300.p306.equals("1")) ||  (cap300.p307!=null && cap300.p307.equals("1")))
//				) { 
//			inCg0313b.setRelevancia(edad>=3 && edad <=17);
//		} else {
//			inCg0313b.setRelevancia(false);
//		}
		
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,miembro)) {
			in310B1.setRelevanciaFija(false);
			
			in310C10.setRelevanciaFija(false);
			in310C11.setRelevanciaFija(false);
			in310C12.setRelevanciaFija(false);
			
			in310D1.setRelevanciaFija(false);
			in310D2.setRelevanciaFija(false);
			
			in310E0.setRelevanciaFija(false);
			in310E1.setRelevanciaFija(false);
			in310E2.setRelevanciaFija(false);
			inP310E3.setRelevanciaFija(false);
			
			if(EnahoUtil.aplicar311_312_414_ENAHO01(getActivity(),hogar)) {
				gf311.setRelevanciaFija(false);
				gf312.setRelevanciaFija(false);
			}
		}
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			in310C10.setRelevanciaFija(false);
			in310C11.setRelevanciaFija(false);
			in310C12.setRelevanciaFija(false);
			
			in310D1.setRelevanciaFija(false);
			in310D2.setRelevanciaFija(false);
			
			in310E0.setRelevanciaFija(false);
			in310E1.setRelevanciaFija(false);
			in310E2.setRelevanciaFija(false);
			inP310E3.setRelevanciaFija(false);
			in313A.setRelevanciaFija(false);
		}
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar() && gf311.guardar() && gf312.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar() && gf311.guardarSinValidar() && gf312.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "300", "1", this);
	}
			
	private void relevancia310C1_310E(boolean r, boolean fija) {
		if(fija) {
			in310C10.setRelevanciaFija(r);
			in310D1.setRelevanciaFija(r);
			in310E0.setRelevanciaFija(r);
			btnP310C1.setEnabled(r);
			btnP310E.setEnabled(r);
		}
		else {
			in310C10.setRelevancia(r);
			in310D1.setRelevancia(r);
			in310E0.setRelevancia(r);	
			btnP310C1.setEnabled(r);
			btnP310E.setEnabled(r);
		}
	}
		
	private void relevancia310B1_310E(boolean r, boolean fija) {
		if(fija)
			in310B1.setRelevancia(r);
		else
			in310B1.setRelevanciaFija(r);		
		relevancia310C1_310E(r, fija);
	}
	
	private void recuadroA() throws Exception {		
		String c303 = cap300.p303 == null ? "" : cap300.p303;
		String c306 = cap300.p306 == null ? "" : cap300.p306;
		String c307 = cap300.p307 == null ? "" : cap300.p307;
		String c310a = in310A.getValor();
		String c310b1 = in310B1.getValor();//Condición agregada a pedido de Yamile Patiño, el 29/03/2017
		//int edad = StringUtil.StringtoInt(miembro.p208a);
//		Boolean p311 = true;
//		if (edad >= 14) 
//			p311 = c310b1.equals("2");
//		else 
//			p311 = true;		
		boolean saltar_311_312;
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			saltar_311_312 = c303.equals("2")&& c307.equals("2") && c310a.equals("2") && (c310b1.equals("2") || c310b1.equals(""));
		}
		else {
			saltar_311_312 = c303.equals("2")&& c306.equals("2") && c310a.equals("2") && (c310b1.equals("2") || c310b1.equals(""));
		}
		
		if(saltar_311_312) {
			gf311.setRelevancia(false);
			gf312.setRelevancia(false);
			recuadroB();
		}
		else {
			gf311.setRelevancia(true);
			gf312.setRelevancia(true);
		}			
	}
	
	private void recuadroB() throws Exception {
		int edad = StringUtil.StringtoInt(miembro.p208a);
		if(edad<25) {
			String c306 = cap300.p306 == null ? "" : cap300.p306;
			String c307 = cap300.p307 == null ? "" : cap300.p307;			
			if(c306.equals("1") && c307.equals("1")) {
				in313A.setRelevancia(false);
			}
			else {
				in313A.setRelevancia(true);
			}
		}
		else {
			in313A.setRelevancia(false);
		}
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
	@Override
	public void actualizarEspecifique() throws Exception {
		gf311.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {		
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P311A", it.getCodigo()+it.getSubCodigo());
			}
		});
	}
	
	
	
}
