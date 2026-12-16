package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500E;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;

import java.util.List;

import util.android.form.ContenedorGoneView;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;

public class P560Dialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private CAMPOENA01A_CAP_500E cap;	
	private Cap200Entity miembro;
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();

	@FieldAnnotation(orderIndex=1)
	public SpinnerField spn560a1;
	SpinnerFieldInput in560a1;
	
	@FieldAnnotation(orderIndex=2)
	public IntegerField txt560a;
	Input1 in560a;

	@FieldAnnotation(orderIndex=3) 
	public RadioGroupOtherField rgP560c; 
	Input1 inP560c;

	@FieldAnnotation(orderIndex=4)
	public DecimalField txt560d;
	Input1 in560d;

	@FieldAnnotation(orderIndex=5) 
	public RadioGroupOtherField rg560e; 
	Input1 in560e;

	@FieldAnnotation(orderIndex=6)
	public IntegerField txt560f1;
	Input1 in560f1;

	@FieldAnnotation(orderIndex=7)
	public IntegerField txt560f2;
	Input1 in560f2;
	
	public GridComponentEnaho grid560f;
	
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
				reg.agregar("P560N", codigo);
				enaho01AService.guardarCap500E(reg);
			}
		});
				
		spn560a1 = new SpinnerField(getActivity()).size(altoComponente+20, 400);
		in560a1 = new SpinnerFieldInput(spn560a1,true);
		in560a1
		.setOmitible(true, Input.MISSING_2)
		.agregar("1", "Diario")
		.agregar("2", "Interdiario")
		.agregar("3", "Semanal")
		.agregar("4", "Quincenal")
		.agregar("5", "Mensual")
		.agregar("6", "Bimestral")
		.agregar("7", "Trimestral")
		.agregar("8", "Semestral")
		.agregar("9", "2 veces x semana")
		.agregar("10", "3 veces x semana")
		.agregar("11", "4 veces x semana")
		.agregar("12", "Anual")
		;
		f.agregar("P560A1",in560a1);
		
		txt560a = new IntegerField(getActivity()).size(altoComponente, 200);
		in560a = new IntegerFieldInput(txt560a)
		.setLongitudMaxima(2)
		.setOmitible(true,Input.MISSING_2)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int n560a = Integer.parseInt(valor);
				if(!(n560a>=1 && n560a<=50)) {
					return "Valor debe estar en el rango 1:50";
				}
				return null;
			}
		})
		;
		f.agregar("P560A" ,in560a);
		
		rgP560c = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		inP560c = new RadioGroupOtherFieldInput(rgP560c)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				
				in560d.setRelevancia(r);
				
				
				if(codigo.equals("8") || codigo.equals("9") || codigo.equals("10")) {
					in560e.setRelevancia(false);
					in560f1.setRelevancia(false);
					in560f2.setRelevancia(false);
				}else {
					in560e.setRelevancia(r);
					in560f1.setRelevancia(r);
					in560f2.setRelevancia(r);
				}
			}
		})
		;
		f.agregar("P560C",inP560c);
		
		txt560d = new DecimalField(getActivity()).size(altoComponente, 200).numeric(6, 1);
		in560d = new DecimalFieldInput(txt560d)
        .setOmitible(true, Input.MISSING_7_1)
        //.setLongitudMaxima(6)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(!valor.equals("")) {
				double v = Double.parseDouble(valor);
				if(!(v>0))
					return "Debe ingresar una cantidad mayor que cero";
				}
				return null;
			}
		});

		f.agregar("P560D",in560d);

		rg560e = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		in560e = new RadioGroupOtherFieldInput(rg560e)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("2");
				in560f1.setRelevancia(r);
				in560f2.setRelevancia(r);
			}
		})
		;
		f.agregar("P560E",in560e);

		txt560f1 = new IntegerField(getActivity()).size(altoComponente, 200);
		in560f1 = new IntegerFieldInput(txt560f1)
		.setLongitudMaxima(2)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int f1= Integer.parseInt(valor);
				if(!(f1>=1 && f1<=15))
					return "El Valor Total debe estar en el rango 1:15";
				return null;
			}
		})
		;

		f.agregar("P560F1",in560f1);

		txt560f2 = new IntegerField(getActivity()).size(altoComponente, 200);
		in560f2 = new IntegerFieldInput(txt560f2)
		.addRestriccion(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				int f2 = Integer.parseInt(valor);
				if(!(f2>=1 && f2<=20))
					return "El Nº de Miembros del Hogar permitido está entre 1 y 20";
				
				List<Cap200Entity> lista = enaho01Service.findCap200EntitySoloMiembrosHogar(miembro.conglome,miembro.vivienda,miembro.hogar);
				int nroMiembros = lista.size();
				
				if(f2>nroMiembros)
					return "El Nº de miembros permitido está entre 1 y " + nroMiembros;
				
				if(!in560f1.isVacioOMissing()) {
					int f1 = Integer.parseInt(in560f1.getValor());
					if(f1<2)
						return "Si responde que el gasto no fue individual, entonces el total de personas no pueder ser menor que 2";
					
					if(f2>f1)
						return "El Total de Personas no pueder ser menor al Nº de Miembros del Hogar";					
				}
				
				return null;
			}
		})
		;

		f.agregar("P560F2",in560f2);
		
		grid560f = new GridComponentEnaho(this.getActivity(),2);		
		grid560f.agregarLabelComponent(R.string.campoena01a_cap_500p560f1, altoComponente, 300);
		grid560f.addComponent(txt560f1);
		grid560f.agregarLabelComponent(R.string.campoena01a_cap_500p560f2, altoComponente, 150);
		grid560f.addComponent(txt560f2);
				
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents( LinearLayout contenedor, String codigo) {		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p560a1,in560a1.getComponente()));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p560a,txt560a));
		LinearLayout ly560c;
		contenedor.addView(ly560c = createQuestionSection(R.string.campoena01a_cap_500p560c,Gravity.LEFT, rgP560c));
		inP560c.setContenedor(new ContenedorGoneView(ly560c));
		LinearLayout ly560d;
		contenedor.addView(ly560d = createQuestionSection(R.string.campoena01a_cap_500p560d,txt560d));
		in560d.setContenedor(new ContenedorGoneView(ly560d));
		LinearLayout ly560e;
		contenedor.addView(ly560e = createQuestionSection(R.string.campoena01a_cap_500p560e,Gravity.LEFT, rg560e));
		in560e.setContenedor(new ContenedorGoneView(ly560e));
		LinearLayout ly560f;
		contenedor.addView(ly560f = createQuestionSection(R.string.campoena01a_cap_500p560f, grid560f.component()));
		in560f1.setContenedor(new ContenedorGoneView(ly560f));
		in560f2.setContenedor(new ContenedorGoneView(ly560f));
		//contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p560f2,txt560f2));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		miembro = ((Enaho01AFragment) this.getParent()).getMiembro();
		cap = enaho01AService.findCap500EEntity(miembro,codigo);
		
		UtilDNCE.entityToFormulario(cap, f);		
		/*if(codigo.equals("8") || codigo.equals("9") || codigo.equals("10")) {
			inP560c.setRelevancia(false);
		}*/
		
		if(codigo.equals("8") || codigo.equals("9") || codigo.equals("10")) {
			in560e.setRelevancia(false);
			in560f1.setRelevancia(false);
			in560f2.setRelevancia(false);
		}
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
	
}
