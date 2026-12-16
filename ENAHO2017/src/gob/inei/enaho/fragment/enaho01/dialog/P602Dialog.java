package gob.inei.enaho.fragment.enaho01.dialog;

import java.util.List;

import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap602Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class P602Dialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	@FieldAnnotation(orderIndex=1)
	public IntegerField txt602a;
	Input1 in602a;
	@FieldAnnotation(orderIndex=2)
	public IntegerField txt602b;
	Input1 in602b;
	@FieldAnnotation(orderIndex=3)
	public IntegerField txt602c;
	Input1 in602c;	
	public CheckGroupOtherField cg602d1;
	Input1 in602d1;
	@FieldAnnotation(orderIndex=4)
	public DecimalField txt602e1;
	Input1 in602e1;
	@FieldAnnotation(orderIndex=5)
	public DecimalField txt602e2;
	Input1 in602e2;
	@FieldAnnotation(orderIndex=6)
	public RadioGroupOtherField rg602d1_3;
	Input1 in602d1_3;
	
	private LinearLayout ly602e1;
	private LinearLayout ly602e2;
			
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P602N", codigo);				
				reg.agregar("P602", "1");				
				reg.agregar("COMPLETO", "1");				
				enaho01Service.guardarCap602(reg);
			}
		});
		
		txt602a = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in602a = new IntegerFieldInput(txt602a).setLongitudMaxima(2)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				//PREGUNTA: P602-A	GENERALMENTE, ¿CUÁNTAS VECES POR SEMANA?
				int n602a = StringUtil.StringtoInt(valor);
				if(n602a>7)
					return "Verificar Nº de veces por semana < 7";
				return null;
			}
		})
		;
		f.agregar("P602A",in602a);
		
		txt602b = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in602b = new IntegerFieldInput(txt602b).setLongitudMaxima(2);
		f.agregar("P602B",in602b);
		
		txt602c = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in602c = new IntegerFieldInput(txt602c).setLongitudMaxima(2)
		.addRestriccion(new Restriccion1() {		
			@Override
			public String validar(String valor) throws Exception {
				List<Cap200Entity> lista = enaho01Service.findCap200EntitySoloMiembrosHogar(hogar);
				int nro_Miembros = lista.size();
				
				//PREGUNTA: P602-C	¿GENERALMENTE, ¿CUÁNTOS MIEMBROS DE SU HOGAR CONSUMIERON CADA VEZ ?
				int n602c = Integer.parseInt(valor);
				if(n602c>nro_Miembros) {
					return "El Nº de miembros del Hogar declarados (" + n602c + "), excede el total de miembros del hogar (" + nro_Miembros + ")";
				}
				
				return null;
			}
		});
		f.agregar("P602C",in602c);
		
		cg602d1 = new CheckGroupOtherField(getActivity(), "0", altoComponente+10, 700);
		in602d1 = new CheckGroupOtherFieldInput(cg602d1)
		.agregar("1", "Por el alimento?","P602D1")
		.agregar("2", "Por otros pagos Asociados (transporte del alimento, kerosene, cocinera, etc.)?","P602D2")
		.agregarExclusivo("3", "NO SE REALIZÓ NINGUN PAGO","P602D3")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if (valor.contains("1")) in602e1.setRelevancia(true);
					else in602e1.setRelevancia(false);
					
				if (valor.contains("2")) in602e2.setRelevancia(true);
					else in602e2.setRelevancia(false);
				
				if (valor.contains("3")) {
					in602e1.setRelevancia(false);
					in602e2.setRelevancia(false);
					in602d1_3.setRelevancia(true);
				}
				else {
					in602d1_3.setRelevancia(false);
				}
				
			}
		})
		;
		f.agregar("P602D1",in602d1);
		
		txt602e1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7, 1);
		in602e1 = new DecimalFieldInput(txt602e1)
		.setOmitible(true,Input.MISSING_7_1)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				Double n = Double.valueOf(valor);
				if(!(n>0))
					return "Debe ingresar un monto mayor que cero";
				return null;
			}
		})
		;		
		f.agregar("P602E1",in602e1);
		
		txt602e2 = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7, 1);
		in602e2 = new DecimalFieldInput(txt602e2)
		.setOmitible(true,Input.MISSING_7_1)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				Double n = Double.valueOf(valor);
				if(!(n>0))
					return "Debe ingresar un monto mayor que cero";
				return null;
			}
		})
		;
		f.agregar("P602E2",in602e2);
		
		rg602d1_3 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in602d1_3 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg602d1_3)
		.agregar("1", "¿Apoya en la preparación de alimentos?")
		.agregar("2", "¿Apoya en otras labores?")
		.agregar("3", "¿Es caso social?")
		.agregar("4", "NO REALIZÓ NINGÚN PAGO")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				
			}
		})
		;
		f.agregar("P602D1_3",in602d1_3);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		contenedor.addView(createQuestionSection(R.string.p602a,txt602a));
		contenedor.addView(createQuestionSection(R.string.p602b,txt602b));
		contenedor.addView(createQuestionSection(R.string.p602c,txt602c));
		contenedor.addView(createQuestionSection(R.string.p602d1,cg602d1));
		contenedor.addView(ly602e1 =  createQuestionSection(R.string.p602e1,txt602e1));
		in602e1.setContenedor(new ContenedorGoneView(ly602e1));
		contenedor.addView(ly602e2 = createQuestionSection(R.string.p602e2,txt602e2));
		in602e2.setContenedor(new ContenedorGoneView(ly602e2));
		LinearLayout ly;
		contenedor.addView(ly = createQuestionSection(R.string.p602d1_3,rg602d1_3));
		in602d1_3.setContenedor(new ContenedorGoneView(ly));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		Cap602Entity e = enaho01Service.findCap602Entity(hogar, codigo);
		UtilDNCE.entityToFormulario(e, f);
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
		
	
}
