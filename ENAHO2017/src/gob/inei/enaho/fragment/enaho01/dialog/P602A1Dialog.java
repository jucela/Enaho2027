package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.IntegerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap602AEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.util.List;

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
import android.widget.LinearLayout;

public class P602A1Dialog
extends DialogFragmentComponentItem
{
	
	Formulario f;
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	@FieldAnnotation(orderIndex=1)
	public IntegerField txt602a2;
	Input1 in602a2;
	@FieldAnnotation(orderIndex=2)
	public IntegerField txt602b2;
	Input1 in602b2;
	@FieldAnnotation(orderIndex=3)
	public IntegerField txt602c2;
	Input1 in602c2;
	//@FieldAnnotation(orderIndex=4)
	public CheckGroupOtherField rg602d2;
	Input1 in602d2;
	@FieldAnnotation(orderIndex=4)
	public DecimalField txt602e3;
	Input1 in602e3;
	@FieldAnnotation(orderIndex=5)
	public DecimalField txt602e4;
	Input1 in602e4;
	
	private LinearLayout ly602e3;
	private LinearLayout ly602e4;
			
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
				reg.agregar("P602AN", codigo);				
				reg.agregar("P602A1", "1");				
				reg.agregar("COMPLETO", "1");				
				enaho01Service.guardarCap602A(reg);
			}
		});
		
		txt602a2 = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in602a2 = new IntegerFieldInput(txt602a2)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				//PREGUNTA: P602-A2	GENERALMENTE, ¿CUÁNTAS VECES POR SEMANA?
				int n602a = StringUtil.StringtoInt(valor);
				if(n602a>7)
					return "Verificar Nº de veces por semana <= 7";
				return null;
			}
		})
		;
		f.agregar("P602A2",in602a2);
		
		txt602b2 = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in602b2 = new IntegerFieldInput(txt602b2);
		f.agregar("P602B2",in602b2);
		
		txt602c2 = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in602c2 = new IntegerFieldInput(txt602c2)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				//List<Cap200Entity> lista = enaho01Service.findCap200EntitySoloMiembrosHogarByHogar(hogar);
				List<Cap200Entity> lista = enaho01Service.findCap200Menores14ParaCap602ByHogar(hogar);
				
				int nro_Miembros = lista.size();
				
				//PREGUNTA: P602-C2	¿GENERALMENTE, ¿CUÁNTOS MIEMBROS DE SU HOGAR CONSUMIERON CADA VEZ ?
				int c602c2 = Integer.parseInt(valor);
				if(c602c2>nro_Miembros) {
					return "El Nº de miembros del Hogar declarados (" + c602c2 + "), excede el total de miembros menores de 14 años (" + nro_Miembros + ") del hogar";
				}
				
				return null;
			}
		});
		f.agregar("P602C2",in602c2);
		
		rg602d2 = new CheckGroupOtherField(getActivity(), "0",  altoComponente+10, 700);
		in602d2 = new CheckGroupOtherFieldInput(rg602d2)
		.agregar("1", "Por el alimento?","P602DA1")
		.agregar("2", "Por otros pagos Asociados (transporte del alimento, kerosene, cocinera, etc.)?","P602DA2")
		.agregarExclusivo("3", "NO SE REALIZÓ NINGUN PAGO","P602DA3")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if (valor.contains("1")) in602e3.setRelevancia(true);
				else in602e3.setRelevancia(false);
				
			if (valor.contains("2")) in602e4.setRelevancia(true);
				else in602e4.setRelevancia(false);
			
			if (valor.contains("3")) {
				in602e3.setRelevancia(false);
				in602e4.setRelevancia(false);
			}				
			}
		})
		;
		f.agregar(in602d2);
		
		txt602e3 = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7, 1);
		in602e3 = new DecimalFieldInput(txt602e3)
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
		f.agregar("P602E3",in602e3);
		
		txt602e4 = EnahoUtil.getDecimalField(getActivity(), altoComponente).numeric(7, 1);
		in602e4 = new DecimalFieldInput(txt602e4)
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
		f.agregar("P602E4",in602e4);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		contenedor.addView(createQuestionSection(R.string.p602a2,txt602a2));
		contenedor.addView(createQuestionSection(R.string.p602b2,txt602b2));
		contenedor.addView(createQuestionSection(R.string.p602c2,txt602c2));
		contenedor.addView(createQuestionSection(R.string.p602d2,rg602d2));
		contenedor.addView(ly602e3 = createQuestionSection(R.string.p602e3,txt602e3));
		in602e3.setContenedor(new ContenedorGoneView(ly602e3));
		contenedor.addView(ly602e4 = createQuestionSection(R.string.p602e4,txt602e4));
		in602e4.setContenedor(new ContenedorGoneView(ly602e4));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		Cap602AEntity e = enaho01Service.findCap602AEntity(hogar, codigo);
		UtilDNCE.entityToFormulario(e, f);
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
		
	
}
