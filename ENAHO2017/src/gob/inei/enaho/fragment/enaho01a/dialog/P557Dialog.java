package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class P557Dialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private CAMPOENA01A_CAP_500B cap;
	private Cap200Entity miembro;
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();

	@FieldAnnotation(orderIndex=1)
	public SpinnerField spn557B;
	SpinnerFieldInput in557B;
	
	@FieldAnnotation(orderIndex=2)
	public IntegerField txt557C;
	Input1 in557C;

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
				enaho01AService.guardarCap500B(reg);
			}
		});
				
		spn557B = new SpinnerField(getActivity()).size(altoComponente+20, 400);
		in557B = new SpinnerFieldInput(spn557B,true)
		.agregar("1", "Diario")
		.agregar("2", "Semanal")
		.agregar("3", "Quincenal")
		.agregar("4", "Mensual")
		.agregar("5", "Bimestral")
		.agregar("6", "Trimestral")
		.agregar("7", "Semestral")
		.agregar("8", "Anual");
		
		f.agregar("P557" + codigo + "B",in557B);
		
		txt557C = new IntegerField(getActivity()).size(altoComponente, 200);
		in557C = new IntegerFieldInput(txt557C)
		.setLongitudMaxima(6)
		.setOmitible(true,Input.MISSING_6)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int v = Integer.parseInt(valor);
//				if(!(v>0))
//					return "Debe ingresar una cantidad mayor que cero";
//				if(valor.length()>5)
//					return "Sólo se permiten números de 5 cifras";
				if(v==0)
					return "El monto en S/. no puede ser 0";
				return null;
			}
		})
		;
		f.agregar("P557" + codigo + "C",in557C);
		
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents( LinearLayout contenedor, String codigo) {		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p557a,in557B.getComponente()));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p557b,txt557C));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		miembro = ((Enaho01AFragment) this.getParent()).getMiembro();
		cap = enaho01AService.findCap500BEntity(miembro);
		
		UtilDNCE.entityToFormulario(cap, f);		

		/*
		replaceText(ly311a, Util.getListHashMap("$", getItem().replace("¿","").replace("?","") ));
		replaceText(ly311b, Util.getListHashMap("$", getItem().replace("¿","").replace("?","") ));
		replaceText(ly311c, Util.getListHashMap("$", getItem().replace("¿","").replace("?","") ));
		*/
		
		/////////////////////////////
				
		/*
		if(!codigo.equals("3")) {
			in556C1.setRelevanciaFija(false);
			in556F.setRelevanciaFija(false);
			in556G.setRelevanciaFija(false);
			
		}
		*/
		
		/*
		if(codigo.equals("8")) {
			in311a.iterarButtons(new Command1<CheckBoxInput>() {				
				@Override
				public void execute(CheckBoxInput obj) throws Exception {
					String c = obj.getValorTag();
					if(!c.equals("6"))
						obj.setRelevanciaFija(false);
				}
			});
			in311B.setRelevanciaFija(false);
			in311C.setRelevanciaFija(false);
			in311D.setRelevanciaFija(false);
			in311E.setRelevanciaFija(false);
		}
		*/
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
	
}
