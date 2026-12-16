package gob.inei.enaho.fragment.enaho01a.dialog;


import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.IntegerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01.Cap600ABC;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;
import util.android.form.ContenedorGoneView;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.View;
import android.widget.LinearLayout;

public class P312Dialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private CAMPOENA01A_CAP_300 cap;
	private Cap200Entity miembro;
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();

	public CheckGroupOtherField cg312a;
	CheckGroupOtherFieldInput in312a;
	
	@FieldAnnotation(orderIndex=1)
	public IntegerField txt312B;
	Input1 in312B;
	
	@FieldAnnotation(orderIndex=2)
	public IntegerField txt312C;
	Input1 in312C;
	
	
	Input1 in603c;	
	private GridComponent2 gridC;
	
	@FieldAnnotation(orderIndex=3)
	public IntegerField txt312D;
	Input1 in312D;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		final String p = "P312"+codigo;
			
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar(p, "1");
				//enaho01AService.guardarCap311(reg);
				//enaho01AService.guardarCap311(reg);
				enaho01AService.guardarCap300(reg,true);
			}
		});
		
		cg312a = new CheckGroupOtherField(getActivity(), "0", altoComponente, 600);		 
		in312a = new CheckGroupOtherFieldInput(cg312a);
		in312a 
		.agregar("1", "Comprado?",p+"A1")
		.agregar("2", "Autosuministro?",p+"A2")
		.agregar("3", "Pago en especie?",p+"A3")
		.agregar("4", "Otros hogares?",p+"A4")
		.agregar("5", "Programa social?",p+"A5")
		.agregarOtro("6", "Otro?",p+"A6", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P312A", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P312A", codigo, valor);				
			}
		})
		.agregarExclusivo("8", "NO SABE / NO RESPONDE?",null)
		
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				
				if(!valor.isEmpty()) {					
					if (valor.contains("1")) {
						in312B.setRelevancia(true);										
					} else {
						in312B.setRelevancia(false);						
					}
					/*
					if ((valor.contains("2")) || (valor.contains("3")) || (valor.contains("4")) || (valor.contains("5")) 
							|| (valor.contains("6"))) 
					{
						in312C.setRelevancia(true);
					} else in312C.setRelevancia(false);*/
					
					} else {
						in312B.setRelevancia(false);
						////in312C.setRelevancia(false);
					}

				
				
			}
		})
		.setEtiquetaCorta("P312A");
		in312a.getUltimoCheckBoxInput().getView().setVisibility(View.GONE);
		f.agregar(in312a);
				
		txt312B = new IntegerField(getActivity()).size(altoComponente, 200);
		in312B = new IntegerFieldInput(txt312B)
		.setOmitible(true, Input.MISSING_6)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int v = Integer.parseInt(valor);
				if(!(v>0))
					return "Debe ingresar una cantidad mayor que cero";
				if(valor.length()>4)
					return "Sólo se permiten números de 4 cifras";
				return null;
			}
		})
		;
		f.agregar(p+"B",in312B);
		
		
		/*txt312C = new IntegerField(getActivity()).size(altoComponente, 200);
		in312C = new IntegerFieldInput(txt312C)
		.setOmitible(true, Input.MISSING_6)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int v = Integer.parseInt(valor);
				if(!(v>0))
					return "Debe ingresar una cantidad mayor que cero";
				if(valor.length()>4)
					return "Sólo puede ingresar un número de 4 cifras";
				return null;
			}
		})
		;
		f.agregar(p+"C",in312C);*/
		
		
		Cap600ABC c = EnahoUtil.validarCap312((CheckGroupOtherFieldInput)in312a, in312B,	f, p+"C"); //in603a
		gridC = c.gridC;
		in603c= c.in600C;
		
		
		txt312D = new IntegerField(getActivity()).size(altoComponente, 200);
		in312D = new IntegerFieldInput(txt312D)
		.setOmitible(true, Input.MISSING_4)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int v = Integer.parseInt(valor);
				if(!(v>0))
					return "Debe ingresar una cantidad mayor que cero";
				if(valor.length()>2)
					return "Sólo puede ingresar números de 2 cifras";
				
				int n312d = Integer.parseInt(valor);
				if(!(n312d>=1 && n312d<=12)) {
					return "Debe aceptar un número entre 1 y 12";
				}
				return null;
			}
		})
		;
		f.agregar(p+"D",in312D);
		
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_300p312a,cg312a));
		LinearLayout ly312b;
		contenedor.addView(ly312b = createQuestionSection(R.string.campoena01a_cap_300p312b,txt312B));
		in312B.setContenedor(new ContenedorGoneView(ly312b));
		LinearLayout ly312c;
		//contenedor.addView(ly312c = createQuestionSection(R.string.campoena01a_cap_300p312c,txt312C));
		
		contenedor.addView(ly312c = createQuestionSection(R.string.campoena01a_cap_300p312c,gridC));
		in603c.setContenedor(new ContenedorGoneView(ly312c));
		
		
		//in312C.setContenedor(new ContenedorGoneView(ly312c));
		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_300p312d,txt312D));
		
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		miembro = ((Enaho01AFragment) this.getParent()).getMiembro();
		//cap = ((Cap300Fragment_003) this.getParent()).cap300;
		cap = enaho01AService.findCap300Entity(miembro);
		UtilDNCE.entityToFormulario(cap, f);
	}

	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}
		
	
}
