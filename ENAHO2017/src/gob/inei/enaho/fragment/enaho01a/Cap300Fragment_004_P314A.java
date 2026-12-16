package gob.inei.enaho.fragment.enaho01a;


import java.util.List;

import android.annotation.SuppressLint;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01.Cap200_BFragment;
import gob.inei.enaho.fragment.enaho01.Cap600ABC;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.TelefonoEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.NumberUtil;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.CheckBoxInput;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInput;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command;
import util.patron.command.Command1;

public class Cap300Fragment_004_P314A 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "300_4";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	public LinearLayout ly314b;
	public LinearLayout ly314b1;
//	public LinearLayout ly314c;
	public LinearLayout ly314d;
	public LinearLayout ly315m;
	public LinearLayout ly315;
	public LinearLayout ly315a;
	public LinearLayout ly315b;
	public LinearLayout ly316;

	//@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rgP314a;
	Input1 in314a;
	
	//@FieldAnnotation(orderIndex=2) 
	//public CheckBoxField cb314b;
	public CheckGroupOtherField cg314b;
	CheckGroupOtherFieldInput in314b;
	public CheckBoxFieldInput in314b1;
	ButtonComponent btnP314B;
	
	public CheckGroupOtherField cg314b_1;
	CheckGroupOtherFieldInput in314b_1;
		
	//@FieldAnnotation(orderIndex=3) 
//	public SpinnerField spn314c;
//	SpinnerFieldInput in314c;
	
	//@FieldAnnotation(orderIndex=4) 
	public RadioGroupOtherField rg314d;
	Input1 in314d;
	
	//@FieldAnnotation(orderIndex=5)
	public CheckBoxField cb315;
	public CheckGroupOtherField cg315;
	CheckGroupOtherFieldInput in315;
	
	//@FieldAnnotation(orderIndex=6)
	public IntegerField txt315a;
	Input1 in315a;
	
	//@FieldAnnotation(orderIndex=7)
	public IntegerField txt315b;
	//Input1 in315b_;
		
	Input1 in315b;
	private GridComponent2 gridC;
	
	GrupoInput gP316;
		
	//@FieldAnnotation(orderIndex=8) 
	public RadioGroupOtherField rgP316_1;
	Input1 in316_1;
	
	//@FieldAnnotation(orderIndex=9) 
	public RadioGroupOtherField rgP316_2;
	Input1 in316_2;
	
	//@FieldAnnotation(orderIndex=10) 
	public RadioGroupOtherField rgP316_3;
	Input1 in316_3;
	
	//@FieldAnnotation(orderIndex=11) 
	public RadioGroupOtherField rgP316_4;
	Input1 in316_4;
	
	//@FieldAnnotation(orderIndex=12) 
	public RadioGroupOtherField rgP316_5;
	Input1 in316_5;
	
	//@FieldAnnotation(orderIndex=13) 
	public RadioGroupOtherField rgP316_6;
	Input1 in316_6;
	
	//@FieldAnnotation(orderIndex=14) 
	public RadioGroupOtherField rgP316_7;
	Input1 in316_7;
	
	//@FieldAnnotation(orderIndex=15) 
	public RadioGroupOtherField rgP316_8;
	Input1 in316_8;
	
	public RadioGroupOtherField rgP316_12;
	Input1 in316_12;
	
//	public RadioGroupOtherField rgP316_13;
//	Input1 in316_13;
	
	//@FieldAnnotation(orderIndex=16) 
	public RadioGroupOtherField rgP316_9;
	RadioGroupOtherFieldInput in316_9;
	public TextField txt316o_9;
	
	//@FieldAnnotation(orderIndex=17) 
	public RadioGroupOtherField rgP316_10;
	RadioGroupOtherFieldInput in316_10;
	public TextField txt316o_10;
	
	//@FieldAnnotation(orderIndex=18) 
	public RadioGroupOtherField rgP316_11;
	RadioGroupOtherFieldInput in316_11;
	public TextField txt316o_11;
		
	public CheckGroupOtherField cg316a;
	CheckGroupOtherFieldInput in316a;
	
	LinearLayout ly300t;
	public RadioGroupOtherField rg300t;
	Input1 in300t;	
	LinearLayout ly300tabla;	
	GridComponentEnaho grid300T;
	public TableComponentEnaho1 tabla300T;
	
	private GrupoInputImpl gTICS;
	
	public RadioGroupOtherField rg316b;
	Input1 in316b;
	
	private GrupoInputImpl g316c;	
	public RadioGroupOtherField rgP316c_1;
	Input1 in316c_1;
	public RadioGroupOtherField rgP316c_2;
	Input1 in316c_2;
	public RadioGroupOtherField rgP316c_3;
	Input1 in316c_3;
	public RadioGroupOtherField rgP316c_4;
	Input1 in316c_4;
	public RadioGroupOtherField rgP316c_5;
	Input1 in316c_5;
	public RadioGroupOtherField rgP316c_6;
	Input1 in316c_6;
	public RadioGroupOtherField rgP316c_7;
	Input1 in316c_7;
	public RadioGroupOtherField rgP316c_8;
	Input1 in316c_8;
	public RadioGroupOtherField rgP316c_9;
	Input1 in316c_9;
	public RadioGroupOtherField rgP316c_10;
	Input1 in316c_10;
	public TextField txt316c_10;
		
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();	
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_300 cap;
	private Cap200Entity miembroTelefono;
	boolean pasar = true;
	public String ultimoValor314b = "";
	public String actualValor314b = "";
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 300 - Internet";
	}
	
	@SuppressLint("ClickableViewAccessibility") @Override
	protected void buildFields() throws Exception {
		
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("COMPLETO", "1");
				enaho01AService.guardarCap300(reg,true);
				hogarService.guadarLogTiempo(rlt);
			}
		});
			
		// TODO Inicializar componentes aquí
		rgP314a = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in314a = new RadioGroupOtherFieldInput(rgP314a)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				
				in314b.setRelevancia(r);
				in314b_1.setRelevancia(r);
//				in314c.setRelevancia(r);
				in314d.setRelevancia(r);
				
				in315.setRelevancia(r);
				in315a.setRelevancia(r);
				//in315b_.setRelevancia(r);
				in315b.setRelevancia(r);
				
				/*
				in316_1.setRelevancia(r);
				in316_2.setRelevancia(r);
				in316_3.setRelevancia(r);
				in316_4.setRelevancia(r);
				in316_5.setRelevancia(r);
				in316_6.setRelevancia(r);
				in316_7.setRelevancia(r);
				in316_8.setRelevancia(r);
				in316_9.setRelevancia(r);
				in316_10.setRelevancia(r);
				in316_11.setRelevancia(r);
				in316_12.setRelevancia(r);
				*/
				gP316.setRelevancia(r);
			}
		})
		;
		f.agregar("P314A", in314a);
		
		cg314b = new CheckGroupOtherField(getActivity(), "0", altoComponente, 600);		 
		in314b = new CheckGroupOtherFieldInput(cg314b);
		in314b
		.agregar("1", "El hogar?","P314B1")
		.agregar("2", "El trabajo?","P314B2")
		.agregar("3", "Un establecimiento educativo?","P314B3")
		.agregar("4", "Una cabina pública?","P314B4")
		.agregar("5", "En casa de otra persona?","P314B5")
		.agregar("7", "Acceso móvil a Internet?","P314B7")//ENAHO2019
		.agregarOtro("6", "Otro?","P314B6", new Input1Listener() {			
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P314B", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P314B", "1", valor);				
			}
		}, crearBotonSondeo("314B", "06"))		
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				pasar = true;
//				in314c.limpiarItems();
				
				in314b.iterarButtons(new Command1<CheckBoxInput>() {					
					@Override
					public void execute(CheckBoxInput obj) throws Exception {
						if(obj.isChecked()) {
//							in314c.agregar(obj.getValorTag(), obj.getSoloEtiqueta());
							}
					}
				});
				//////////////////////////////
				boolean r = in314b.getValor().contains("4");
				in315.setRelevancia(r);
				in315a.setRelevancia(r);
				in315b.setRelevancia(r);
			}
		})
		.setEtiquetaCorta("P314B")
		;
		
		btnP314B = new ButtonComponent(getActivity());
		btnP314B.setSize(200, altoComponente);
		btnP314B.setText("Anexo");
		btnP314B.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {				
				abrirAnexo("314B", "01", "01");
			}
		});

		
		in314b1 = (CheckBoxFieldInput) in314b.getCheckBoxInput("P314B1");
		f.agregar(in314b);
		
		
		
		cg314b_1 = new CheckGroupOtherField(getActivity(), "0", altoComponente, 600);		 
		in314b_1 = new CheckGroupOtherFieldInput(cg314b_1);
		in314b_1
		.agregar("1", "Computadora?","P314B1_1")
		.agregar("2", "Laptop?","P314B1_2")
//		.agregar("3", "Celular propio (con o sin plan de datos)?","P314B1_3") //ENAHO2019
//		.agregar("4", "Celular de un familiar o amigo?","P314B1_4") //ENAHO2019
//		.agregar("5", "Celular de su centro de trabajo?","P314B1_5") //ENAHO2019
		.agregar("6", "Tablet?","P314B1_6")		
		.agregar("8", "Celular sin plan de datos?","P314B1_8")
		.agregar("9", "Celular con plan de datos?","P314B1_9")
		.agregarOtro("7", "Otro?","P314B1_7", new Input1Listener() {			
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P314B1", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P314B1", "1", valor);				
			}
		})
		.setEtiquetaCorta("P314B1")
		;
		f.agregar(in314b_1);
		
		/*
		 * ENAHO2019. Se elimina pregunta 314C
		spn314c = new SpinnerField(getActivity()).size(altoComponente+20, 600);
		spn314c.setOnTouchListener(new View.OnTouchListener() {			
			@Override
			public boolean onTouch(View v, MotionEvent event) {
				try {					
					if(pasar) {	
						pasar = false;
					actualizarSpnGrupo();
					ultimoValor314b = in314b.getUltimoCheckBoxInput().getSoloEtiqueta();
					}
					else {
						actualValor314b = in314b.getUltimoCheckBoxInput().getSoloEtiqueta();
						if(!ultimoValor314b.equals(actualValor314b)) {
							actualizarSpnGrupo();
						}						
					}
					
				} catch (Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
				return false;
			}
		});
		
		in314c = new SpinnerFieldInput(spn314c);
		
		f.agregar("P314C",in314c);
		*/
		
		rg314d = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_300p314d_1, R.string.campoena01a_cap_300p314d_2, R.string.campoena01a_cap_300p314d_3, R.string.campoena01a_cap_300p314d_4).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in314d = new RadioGroupOtherFieldInput(rg314d)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = in314b.getValor().contains("4");
				if(!r) {
					rgP316_1.requestFocus();					
				}
			}
		})
		;
		f.agregar("P314D", in314d);
		
		///////////////////////////////////
		
		cg315 = new CheckGroupOtherField(getActivity(), "0", altoComponente, 600);		 
		in315 = new CheckGroupOtherFieldInput(cg315);
		in315
		.agregar("1", "Comprado?","P3151")
		.agregar("2", "Autosuministro?","P3152")
		.agregar("3", "Pago en especie?","P3153")
		.agregar("4", "Otros hogares?","P3154")
		.agregar("5", "Programa social?","P3155")
		.agregarOtro("6", "Otro?","P3156", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P315", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P315", "1", valor);				
			}
		})
		.agregarExclusivo("7", "NO SABE / NO RESPONDE?",null)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(!valor.isEmpty()) {
				boolean r = valor.contains("1");
				//boolean s = valor.matches("[2-6]+");
				//boolean t = valor.matches("[1][2-6]+");
								
				in315a.setRelevancia(r);
				//in315b_.setRelevancia(((t) || s));
				}
				else {
				in315a.setRelevancia(true);
				//in315b_.setRelevancia(true);	
				}
			}
		})
		.setEtiquetaCorta("P315");
		in315.getUltimoCheckBoxInput().getView().setVisibility(View.GONE);
		f.agregar(in315);
		
		txt315a = new IntegerField(getActivity()).size(altoComponente, 200).maxLength(6);
		in315a = new IntegerFieldInput(txt315a)
		.setOmitible(true,Input.MISSING_6)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int v = Integer.parseInt(valor);
				if(!(v>0))
					return "Debe ingresar una cantidad mayor que cero";
				return null;
			}
		})
		;
		f.agregar("P315A",in315a);
		
		/*txt315b = new IntegerField(getActivity()).size(altoComponente, 200).maxLength(6);
		in315b_ = new IntegerFieldInput(txt315b)
		.setOmitible(true,Input.MISSING_6)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int v = Integer.parseInt(valor);
				if(!(v>0))
					return "Debe ingresar una cantidad mayor que cero";
				return null;
			}
		})
		;*/
		//f.agregar("P315B",in315b_);
		
		Cap600ABC c = EnahoUtil.validarCap315((CheckGroupOtherFieldInput)in315, in315a,	f, "P315B"); //in603a
		gridC = c.gridC;		 
		in315b= c.in600C;
		
		gP316 = new GrupoInputImpl(null);
		
		rgP316_1 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316_1 = new RadioGroupOtherFieldInput(rgP316_1);
		gP316.agregar(in316_1);
		f.agregar("P3161", in316_1);
		
		rgP316_2 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316_2 = new RadioGroupOtherFieldInput(rgP316_2);
		gP316.agregar(in316_2);
		f.agregar("P3162", in316_2);
		
		rgP316_3 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316_3 = new RadioGroupOtherFieldInput(rgP316_3);
		gP316.agregar(in316_3);
		f.agregar("P3163", in316_3);
		
		rgP316_4 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316_4 = new RadioGroupOtherFieldInput(rgP316_4);
		gP316.agregar(in316_4);
		f.agregar("P3164", in316_4);
		
		rgP316_5 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316_5 = new RadioGroupOtherFieldInput(rgP316_5);
		gP316.agregar(in316_5);
		f.agregar("P3165", in316_5);
		
		rgP316_6 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316_6 = new RadioGroupOtherFieldInput(rgP316_6);
		gP316.agregar(in316_6);
		f.agregar("P3166", in316_6);
		
		rgP316_7 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316_7 = new RadioGroupOtherFieldInput(rgP316_7);
		gP316.agregar(in316_7);
		f.agregar("P3167", in316_7);
		
		rgP316_8 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316_8 = new RadioGroupOtherFieldInput(rgP316_8);
		gP316.agregar(in316_8);
		f.agregar("P3168", in316_8);
		
		rgP316_12 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316_12 = new RadioGroupOtherFieldInput(rgP316_12);
		gP316.agregar(in316_12);
		f.agregar("P31612", in316_12);
		
//		rgP316_13 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
//		in316_13 = new RadioGroupOtherFieldInput(rgP316_13);
//		gP316.agregar(in316_13);
//		f.agregar("P31613", in316_13);
		
		txt316o_9 = new TextField(getActivity()).size(altoComponente, 400).soloTexto();
		rgP316_9 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in316_9 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rgP316_9)		
		.agregarOtro("1", txt316o_9, new Input1Listener() {	
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P316", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P316", "1", valor);				
			}
		})		
		.setRequerido(true) //obs1 Yamile 21-01-2016.docx
		;
		in316_9.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				
				if(!valor.isEmpty())
					if(valor.equals("2")) {
						if(in316_10.isVacio())
							in316_10.setValor("2");
						if(in316_11.isVacio())
							in316_11.setValor("2");
					}
			}
		});
		gP316.agregar(in316_9);
		f.agregar("P3169", in316_9);
		
		txt316o_10 = new TextField(getActivity()).size(altoComponente, 400).soloTexto();
		rgP316_10 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in316_10 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rgP316_10)		
		.agregarOtro("1", txt316o_10, new Input1Listener() {		
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P316", "2");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P316", "2", valor);				
			}
		})
		.setRequerido(true) //obs1 Yamile 21-01-2016.docx
		;
		in316_10.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				
				if(!valor.isEmpty())
					if(valor.equals("2")) {
						if(in316_11.isVacio())
							in316_11.setValor("2");
					}
			}
		});
		gP316.agregar(in316_10);
		f.agregar("P31610", in316_10); 
		
		txt316o_11 = new TextField(getActivity()).size(altoComponente, 400).soloTexto();
		rgP316_11 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in316_11 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rgP316_11)		
		.agregarOtro("1", txt316o_11, new Input1Listener() {		
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P316", "3");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P316", "3", valor);				
			}
		})		
		.setRequerido(true) //obs1 Yamile 21-01-2016.docx
		;
		gP316.agregar(in316_11);
		f.agregar("P31611", in316_11);
		
		
		f.addRestriccion(new Restriccion0() {			
			@Override
			public String validar() throws Exception {
				String c314a = in314a.getValor();
				
				/*
				boolean uso316 = 
							in316_1.getValor().equals("1")						
						|| in316_2.getValor().equals("1")						
						|| in316_3.getValor().equals("1")						
						|| in316_4.getValor().equals("1")						
						|| in316_5.getValor().equals("1")						
						|| in316_6.getValor().equals("1")						
						|| in316_7.getValor().equals("1")						
						|| in316_8.getValor().equals("1")						
						|| in316_9.getValor().equals("1")
						|| in316_10.getValor().equals("1")						
						|| in316_11.getValor().equals("1")
						|| in316_12.getValor().equals("1")
				;
				*/
				if(gP316.isRelevante()) {
					boolean uso316 = gP316.contieneValor("1");
					
					if(c314a.equals("1") && !uso316)
						return "Si en la Pregunta 314 ( USO DE INTERNET ) respondió SI, en la Pregunta 316 debe indicar algún uso que le dió a INTERNET";
				}
				return null;
			}
		});
		
		////////////////ENAHO 2017 /////////////
		
		cg316a = new CheckGroupOtherField(getActivity(), "0", altoComponente, 700);		 
		in316a = new CheckGroupOtherFieldInput(cg316a);
		in316a
		.agregar("1", "Teléfono celular propio?","P316A1")
		.agregar("2", "Teléfono celular de un familiar o amigo?","P316A2")
		.agregar("3", "Teléfono celular de su centro de trabajo?","P316A3")
		.agregar("6", "Teléfono celular alquilado?","P316A6")	
		.agregarOtro("4", "Otro?","P316A4", new Input1Listener() {			
			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P316A", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P316A", "1", valor);				
			}
		})
		.agregarExclusivo("5", "NO UTILIZA", "P316A5")		
		.setEtiquetaCorta("P316A")
		;
		f.agregar(in316a);
		
		//////////////// ENAHO 2018 /////////////
		gTICS = new GrupoInputImpl(null);
		g316c = new GrupoInputImpl(null);
		
		rg316b = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_300p316b_1, R.string.campoena01a_cap_300p316b_2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in316b = new RadioGroupOtherFieldInput(rg316b)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				g316c.setRelevancia(valor.equals("1"));
			}
		})
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {				
				if (valor != null && valor.equals("2")) {
					String p314b1 = in314b_1.getValor();
					if(p314b1!=null && p314b1.matches(".*[126].*"))
						return "Verifique Respuesta ya que el mes anterior utilizó el\nservicio de internet a través de computadora, laptop o tablet";
				}
				return null;
			}
		})
		;
		gTICS.agregar("P316B", in316b);		
		
		rgP316c_1 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316c_1 = new RadioGroupOtherFieldInput(rgP316c_1);
		g316c.agregar("P316C1", in316c_1);
		
		rgP316c_2 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316c_2 = new RadioGroupOtherFieldInput(rgP316c_2);
		g316c.agregar("P316C2", in316c_2);
		
		rgP316c_3 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316c_3 = new RadioGroupOtherFieldInput(rgP316c_3);
		g316c.agregar("P316C3", in316c_3);
		
		rgP316c_4 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316c_4 = new RadioGroupOtherFieldInput(rgP316c_4);
		g316c.agregar("P316C4", in316c_4);
		
		rgP316c_5 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316c_5 = new RadioGroupOtherFieldInput(rgP316c_5);
		g316c.agregar("P316C5", in316c_5);
		
		rgP316c_6 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316c_6 = new RadioGroupOtherFieldInput(rgP316c_6);
		g316c.agregar("P316C6", in316c_6);
		
		rgP316c_7 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316c_7 = new RadioGroupOtherFieldInput(rgP316c_7);
		g316c.agregar("P316C7", in316c_7);
		
		rgP316c_8 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316c_8 = new RadioGroupOtherFieldInput(rgP316c_8);
		g316c.agregar("P316C8", in316c_8);
		
		rgP316c_9 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		in316c_9 = new RadioGroupOtherFieldInput(rgP316c_9);
		g316c.agregar("P316C9", in316c_9);
				
		txt316c_10 = new TextField(getActivity()).size(altoComponente, 400).soloTexto();
		rgP316c_10 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in316c_10 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rgP316c_10)		
		.agregarOtro("1", txt316c_10, new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P316C", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P316C", "1", valor);				
			}
		})		
		.setRequerido(true)
		;		
		g316c.agregar("P316C10", in316c_10);	
		
		gTICS.agregar(g316c);
		f.agregar(gTICS);
		
		rg300t = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		rg300t.setOrientation(ORIENTATION.VERTICAL);
		in300t = new RadioGroupOtherFieldInput(rg300t)
		.agregar("1", "El número es")
		.agregar("2", "No quiere dar el número de su teléfono")
		.agregar("3", "No tiene teléfono celular")
		.agregar("4", "No sabe")
//		.agregarOtro("4", "Otra razón", new Input1Listener() {
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(informante, "P300T", "1");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(informante, "P300T", "1", valor);
//			}
//		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {				
				ly300tabla.setVisibility(valor.equals("1") ? View.VISIBLE : View.GONE);				
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {				
				List<TelefonoEntity> lista = enaho01Service.findTelefonos(miembroTelefono,3);
				if(valor.equals("1")) {					
					if(lista.isEmpty())
						return "Debe ingresar por lo menos un teléfono";
				}
				else {
					if(!lista.isEmpty())
						return "Existen teléfonos registrados";
				}
				return null;
			}
		})		
			;
//		Cap200_BFragment.validarOtroDeTelefonos((RadioGroupOtherFieldInput)in300t);
		f.agregar("P300T",in300t);
		
		grid300T = Cap200_BFragment.crearGridTelefono(getActivityParent(),new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				enaho01Service.guardarTelefono(miembroTelefono, 3, valor);
				cargarTabla300T();				
			}
		});	
		
		tabla300T = Cap200_BFragment.crearTablaTelefono(this);
				
		
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		Cap200_BFragment.menusTelefono(menu,menuInfo);			
	}
	
	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())//para evitar que se ejecute  al seleccionar otro MenuItem de otro menu contextual
				return false;
			
			Cap200_BFragment.seleccionarMenusTelefono(item,this,miembroTelefono,3,new Command() {				
				@Override
				public void execute() throws Exception {
					cargarTabla300T();
				}
			});
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_300p314_titulo));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_300p314a, rgP314a));
		contenedor.addView(ly314b = createQuestionSection(R.string.campoena01a_cap_300p314b,cg314b));
		in314b.setContenedor(new ContenedorGoneView(ly314b));
		
		contenedor.addView(ly314b1 = createQuestionSection(R.string.campoena01a_cap_300p314b1,cg314b_1));
		in314b_1.setContenedor(new ContenedorGoneView(ly314b1));
		
//		contenedor.addView(ly314c = createQuestionSection(R.string.campoena01a_cap_300p314c, spn314c));
		contenedor.addView(ly314d = createQuestionSection(R.string.campoena01a_cap_300p314d, rg314d));
		in314d.setContenedor(new ContenedorGoneView(ly314d));
		
		ly315m = new LinearLayout(this.getActivity());
		ly315m.addView(EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_300p315_msj));
		contenedor.addView(ly315m);
		
		contenedor.addView(ly315 = createQuestionSection(R.string.campoena01a_cap_300p315, cg315));
		in315.setContenedor(new ContenedorGoneView(ly315,ly315m));
		/////////
		
		contenedor.addView(ly315a = createQuestionSection(R.string.campoena01a_cap_300p315a, txt315a));
		//contenedor.addView(ly315b = createQuestionSection(R.string.campoena01a_cap_300p315b, txt315b));
		in315a.setContenedor(new ContenedorGoneView(ly315a));
		
		contenedor.addView(ly315b = createQuestionSection(R.string.campoena01a_cap_300p315b,gridC));
		in315b.setContenedor(new ContenedorGoneView(ly315b));
		
		contenedor.addView(ly316 = createQuestionSection(R.string.campoena01a_cap_300p316
				,createQuestionSection(R.string.campoena01a_cap_300p316_1, Gravity.START, rgP316_1)
				,createQuestionSection(R.string.campoena01a_cap_300p316_2, Gravity.START, rgP316_2)
				,createQuestionSection(R.string.campoena01a_cap_300p316_3, Gravity.START, rgP316_3)
				,createQuestionSection(R.string.campoena01a_cap_300p316_4, Gravity.START, rgP316_4)
				,createQuestionSection(R.string.campoena01a_cap_300p316_5, Gravity.START, rgP316_5)
				,createQuestionSection(R.string.campoena01a_cap_300p316_6, Gravity.START, rgP316_6)
				,createQuestionSection(R.string.campoena01a_cap_300p316_7, Gravity.START, rgP316_7)
				,createQuestionSection(R.string.campoena01a_cap_300p316_8, Gravity.START, rgP316_8)
				,createQuestionSection(R.string.campoena01a_cap_300p316_12, Gravity.START, rgP316_12)
//				,createQuestionSection(R.string.campoena01a_cap_300p316_13, Gravity.START, rgP316_13)
				,createQuestionSection(R.string.campoena01a_cap_300p316_9, Gravity.START, rgP316_9 /*txt316o_9*/)
				,createQuestionSection(R.string.campoena01a_cap_300p316_10, Gravity.START, rgP316_10 /*txt316o_9*/)
				,createQuestionSection(R.string.campoena01a_cap_300p316_11, Gravity.START, rgP316_11 /*txt316o_9*/)
		));
		in316_1.setContenedor(new ContenedorGoneView(ly316));
		in316_2.setContenedor(new ContenedorGoneView(ly316));
		in316_3.setContenedor(new ContenedorGoneView(ly316));
		in316_4.setContenedor(new ContenedorGoneView(ly316));
		in316_5.setContenedor(new ContenedorGoneView(ly316));
		in316_6.setContenedor(new ContenedorGoneView(ly316));
		in316_7.setContenedor(new ContenedorGoneView(ly316));
		in316_8.setContenedor(new ContenedorGoneView(ly316));
		in316_9.setContenedor(new ContenedorGoneView(ly316));
		in316_10.setContenedor(new ContenedorGoneView(ly316));
		in316_11.setContenedor(new ContenedorGoneView(ly316));
		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_300p316a_titulo));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_300p316a, cg316a));
		
		contenedor.addView(ly300t=createQuestionSection(R.string.p300t,rg300t));
		contenedor.addView(ly300tabla=createQuestionSection(grid300T.component()
				,tabla300T.getTableView()));
		in300t.setContenedor(new ContenedorGoneView(ly300t,ly300tabla));
		
		LabelComponent lblSubTitulo = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_300p316b_titulo);
		LinearLayout lytitulo = null;
		LinearLayout ly316b = null;
		contenedor.addView(lytitulo= createQuestionSection(lblSubTitulo));
		contenedor.addView(ly316b = createQuestionSection(R.string.campoena01a_cap_300p316b, rg316b));
		in316b.setContenedor(new ContenedorGoneView(lytitulo,ly316b));
		
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_300p316c
				,createQuestionSection(R.string.campoena01a_cap_300p316c_1, Gravity.START, rgP316c_1)
				,createQuestionSection(R.string.campoena01a_cap_300p316c_2, Gravity.START, rgP316c_2)
				,createQuestionSection(R.string.campoena01a_cap_300p316c_3, Gravity.START, rgP316c_3)
				,createQuestionSection(R.string.campoena01a_cap_300p316c_4, Gravity.START, rgP316c_4)
				,createQuestionSection(R.string.campoena01a_cap_300p316c_5, Gravity.START, rgP316c_5)
				,createQuestionSection(R.string.campoena01a_cap_300p316c_6, Gravity.START, rgP316c_6)
				,createQuestionSection(R.string.campoena01a_cap_300p316c_7, Gravity.START, rgP316c_7)
				,createQuestionSection(R.string.campoena01a_cap_300p316c_8, Gravity.START, rgP316c_8)
				,createQuestionSection(R.string.campoena01a_cap_300p316c_9, Gravity.START, rgP316c_9)
				,createQuestionSection(R.string.campoena01a_cap_300p316c_10, Gravity.START, rgP316c_10)
		));
		g316c.setContenedor(new ContenedorGoneView(ly));
			
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
				
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
		
		miembro = getActivityParent().getMiembro();
				
		if(adelantar) {
			if(!miembro.correspondeCap300Internet()) {
				f.setRelevancia(false);
				getActivityParent().grabarYcontinuar();
				
				//Para que grabe el completo
				f.getOnGuardarListener().onGuardar(new RegistroImpl());
				
				return false;
			}
		}
		else {
			if(!miembro.correspondeCap300Internet()) {
				getActivityParent().nextFragment(FragmentoEnaho.CAP300_3.ordinal());
				return false;
			}
		}
		
		return true;//para que continue con cargarDatosOrThrow()
	}
	
	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		//miembro = getActivityParent().getMiembro();	
		
		cap = enaho01AService.findCap300Entity(miembro);
		int edad = StringUtil.StringtoInt(miembro.p208a); 
		
		//miembroTelefono = enaho01Service.findCap200Entity(cap.conglome, cap.vivienda, cap.hogar, cap.codinfor);
		miembroTelefono = miembro;
		cargarTabla300T();
		List<TelefonoEntity> telefonosCap200Informante = enaho01Service.findTelefonos(miembroTelefono, 2);
		in300t.setRelevancia(telefonosCap200Informante.isEmpty() 
				&& edad>=14
				&& !"3".equals(miembro.p217))//no falleció
		;		
		
		if (edad<14){
			cg316a.getCheckBoxField("3").setReadOnly(true);
			cg316a.getCheckBoxField("3").setTextColor(getResources().getColor(R.color.achurado));
			in316b.setRelevancia(false);
		} else {
			in316b.setRelevancia(true);
		}
			
		f.limpiar();//para que se ejecute onCambioValor de 314B
		
		if(cap != null) {
			entityToFormulario(cap, f);
			actualizarSpnGrupo();
			
//			spn314c.setSelectionKey((Object)cap.p314c);		
		}
		
		gTICS.setRelevancia(edad>=14);
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,miembro)) {
			in314b.setRelevanciaFija(false);
			
			in314d.setRelevanciaFija(false);
			
			in315.setRelevanciaFija(false);
			in315a.setRelevanciaFija(false);
			in315b.setRelevanciaFija(false);
			
			gP316.setRelevanciaFija(false);
			in316b.setRelevanciaFija(false);
			g316c.setRelevanciaFija(false);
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
		getActivityParent().abrirObservacionesEnaho01A(miembro, "300", "1", this);
	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

	
	private void actualizarSpnGrupo() throws Exception {
		
//		in314c.limpiarItems();
		
		in314b.iterarButtons(new Command1<CheckBoxInput>() {					
			@Override
			public void execute(CheckBoxInput obj) throws Exception {
				if(obj.isChecked()) {
					String v = obj.getValorTag();
					v = NumberUtil.intStringToString(v, 2);
//					in314c.agregar(v, obj.getSoloEtiqueta());
				}
				ultimoValor314b = in314b.getUltimoCheckBoxInput().getSoloEtiqueta();
			}		
			
		});
		
		
		
	}

	public void cargarTabla300T() throws Exception {
		List<TelefonoEntity> lista = enaho01Service.findTelefonos(miembroTelefono,3);	
		tabla300T.setData(lista);
		registerForContextMenu(tabla300T.getListView());
	}
}
