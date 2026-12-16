package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AContext;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500C;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;

import java.util.List;

import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.SpinnerInput;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class P559Dialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private CAMPOENA01A_CAP_500C cap;
	private Cap200Entity miembro;
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	public SpinnerField spn559t;
	SpinnerInput in559t;

	@FieldAnnotation(orderIndex=1)
	public IntegerField txt559a;
	Input1 in559a;

	@FieldAnnotation(orderIndex=2)
	public SpinnerField spn559b;
	SpinnerInput in559b;
	
	@FieldAnnotation(orderIndex=3) 
	public RadioGroupOtherField rgP559c; 
	Input1 inP559c;

	@FieldAnnotation(orderIndex=4)
	public DecimalField txt559d;
	Input1 in559d;

	@FieldAnnotation(orderIndex=5) 
	public RadioGroupOtherField rg559e; 
	Input1 in559e;

	@FieldAnnotation(orderIndex=6)
	public IntegerField txt559f1;
	Input1 in559f1;

	@FieldAnnotation(orderIndex=7)
	public IntegerField txt559f2;
	Input1 in559f2;
	
	LinearLayout ly559b;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
			
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);	
				reg.agregar("P559N", codigo);
				enaho01AService.guardarCap500C(reg);
			}
		});
		
		
		spn559t = new SpinnerField(getActivity()).size(altoComponente+20, 600);
		in559t = new SpinnerFieldInput(spn559t,true)
		.agregar("1", R.string.campoena01a_cap_500p559_1)
		.agregar("2", R.string.campoena01a_cap_500p559_2)
		.agregar("3", R.string.campoena01a_cap_500p559_3)
		.agregar("4", R.string.campoena01a_cap_500p559_4);
		f.agregar("P559T",in559t);

		txt559a = new IntegerField(getActivity()).size(altoComponente, 200);
		in559a = new IntegerFieldInput(txt559a)
		.setLongitudMaxima(2)
		.setOmitible(true,Input.MISSING_2)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int v = Integer.parseInt(valor);
				if(!(v>=1 && v<=15))
					return "Valor debe estar en el rango 1:15";
				return null;
			}
		});
		
		
		f.agregar("P559A" ,in559a);

		spn559b = new SpinnerField(getActivity()).size(altoComponente+20, 600);
		in559b = new SpinnerFieldInput(spn559b,true)
		.agregar("1", R.string.campoena01a_cap_500p559b_1)
		.agregar("2", R.string.campoena01a_cap_500p559b_2)
		.agregar("3", R.string.campoena01a_cap_500p559b_3)
		.agregar("4", R.string.campoena01a_cap_500p559b_4)
		.agregar("5", R.string.campoena01a_cap_500p559b_5)
		.agregar("6", R.string.campoena01a_cap_500p559b_6)
		.agregar("7", R.string.campoena01a_cap_500p559b_7)
		.agregar("8", R.string.campoena01a_cap_500p559b_8)
		.agregarOtro("9", R.string.campoena01a_cap_500p559b_9, new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P559B", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P559B", codigo, valor);
			}
		});
		in559b.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				
				//2 “Almuerzo”, 3 “Cena”, 4 “Otros”.
				if(valor.equals("2")) {
					cambioTitulo("2");
				}
				else if(valor.equals("3")) {
					cambioTitulo("3");
				}
				else if(valor.equals("4")) {
					cambioTitulo("4");
				}
				else {
					cambioTitulo("0");
				}
			}
		});
		f.agregar("P559B",in559b);
		
		
		rgP559c = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		inP559c = new RadioGroupOtherFieldInput(rgP559c)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				in559d.setRelevancia(r);
				in559e.setRelevancia(r);
				//if(!codigo.equals("2")) {
				in559f1.setRelevancia(r);
				in559f2.setRelevancia(r);
				//}
			}
		})
		;
		f.agregar("P559C",inP559c);
		
		txt559d = new DecimalField(getActivity())
		//.size(altoComponente, 250)//no hace caso, hay que ponerlo despues
		.numeric(8, 1);
		in559d = new DecimalFieldInput(txt559d)
        .setOmitible(true, "99999999.9")	
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				double v = Double.parseDouble(valor);				
				if(!(v>0))
					return "Debe ingresar una cantidad mayor que cero";
				return null;
			}
		});
		txt559d.size(altoComponente, 250);

		f.agregar("P559D",in559d);

		rg559e = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		in559e = new RadioGroupOtherFieldInput(rg559e)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("2");
				//if(!codigo.equals("2")) {
					in559f1.setRelevancia(r);
					in559f2.setRelevancia(r);
					//}
				}
		})
		;
		f.agregar("P559E",in559e);

		//total
		txt559f1 = new IntegerField(getActivity()).size(altoComponente, 200);
		in559f1 = new IntegerFieldInput(txt559f1)
		.setOmitible(true,Input.MISSING_2)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int f1= Integer.parseInt(valor);
				if(f1==1)
					return "Si el consumo no fue individual, no puede declarar en el total sólo a una persona";
				if(!(f1>=1 && f1<=20))
					return "El Valor Total debe estar en el rango 1:20";
				return null;
			}
		})
		;

		f.agregar("P559F1",in559f1);

		txt559f2 = new IntegerField(getActivity()).size(altoComponente, 200);
		in559f2 = new IntegerFieldInput(txt559f2)
		.setOmitible(true,Input.MISSING_2)
		.addRestriccion(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				int f2 = Integer.parseInt(valor);
				if(!(f2>=1 && f2<=20))
					return "El Nº de Miembros del Hogar debe estar en el rango 1:20";
				
				if(!in559f1.isVacioOMissing()) {
					int f1 = Integer.parseInt(in559f1.getValor());
					if(f2>f1)
						return "El Nº Total de Personas no puede ser menor al Nº Total de Miembros del Hogar";					
				}
				
				List<Cap200Entity> lista = enaho01Service.findCap200EntitySoloMiembrosHogar(miembro.conglome,miembro.vivienda,miembro.hogar);
				int nroMiembros = lista.size();
				if(f2>nroMiembros)
					return "El Nº de Miembros del Hogar ingresados = " + f2 + ", no puede exceder el Nº de Miembros del Hogar declarados = " + nroMiembros;
				return null;
			}
		})
		;

		f.agregar("P559F2",in559f2);
				
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents( LinearLayout contenedor, String codigo) {
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p559t,in559t.getComponente()));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p559a,txt559a));
		contenedor.addView(ly559b = createQuestionSection(R.string.campoena01a_cap_500p559b,in559b.getComponente()));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p559c,Gravity.LEFT, rgP559c));
		LinearLayout ly559d;
		contenedor.addView(ly559d = createQuestionSection(R.string.campoena01a_cap_500p559d,txt559d));
		in559d.setContenedor(new ContenedorGoneView(ly559d));
		LinearLayout ly559e;
		contenedor.addView(ly559e = createQuestionSection(R.string.campoena01a_cap_500p559e,Gravity.LEFT, rg559e));
		in559e.setContenedor(new ContenedorGoneView(ly559e));
		LinearLayout ly559f1;
		LinearLayout ly559f2;
		contenedor.addView(ly559f1 = createQuestionSection(R.string.campoena01a_cap_500p559f1,txt559f1));
		in559f1.setContenedor(new ContenedorGoneView(ly559f1));
		contenedor.addView(ly559f2 = createQuestionSection(R.string.campoena01a_cap_500p559f2,txt559f2));
		in559f2.setContenedor(new ContenedorGoneView(ly559f2));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		miembro = ((Enaho01AContext) this.getParent()).getMiembro();
		cap = enaho01AService.findCap500CEntity(miembro,codigo);
		
		UtilDNCE.entityToFormulario(cap, f);	
		cambioTitulo(codigo);
		
		if(codigo.equals("1") || codigo.equals("2") || codigo.equals("3")) {
			in559t.setValor(codigo);
			in559t.setSoloLectura(true);
		}
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
	
	public void cambioTitulo(String opc) {
		String palabra="";
		if(opc.equals("1")) {
			palabra = "Desayuno " ;			
		}
		else if(opc.equals("2")) {
			palabra = "Almuerzo";			
		}
		else if(opc.equals("3")) {
			palabra = "Cena";			
		}
		else if(opc.equals("4")) {
			palabra = "Otros";			
		}else {
			palabra = "Otros";			
		}
		
		TextView view = (TextView)ly559b.getChildAt(0);
		  String temp = view.getText().toString();				
		  String tempPreg = getResources().getString(R.string.campoena01a_cap_500p559b); 
		  replaceText(ly559b, Util.getListHashMap(temp, tempPreg));				
		  replaceText(ly559b, Util.getListHashMap("{0}", palabra));
		
	}
	
}
