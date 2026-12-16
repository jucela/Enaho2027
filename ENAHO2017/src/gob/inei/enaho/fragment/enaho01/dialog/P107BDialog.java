package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.fragment.enaho01.Cap100_2Fragment_P105;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;

public class P107BDialog
extends DialogFragmentComponentItem
{
	
	public CheckGroupOtherField cg107C;
	public Input1 in107C;
	
	public IntegerField txt107D;
	public Input1 in107D;
	
	private Formulario f;
	private Hogar hogar;
	
	private Cap100_2Fragment_P105 fragmento;
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		//detalle = (P3Det) getArguments().getSerializable("detalle");
		//index = (Integer) getArguments().getSerializable("index");
	}

	
	@Override
	protected void buildFields(final String codigo) throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		fragmento = (Cap100_2Fragment_P105) getParent(); 
		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				enaho01Service.guardarCap100(reg);
				
				fragmento.actualizar107b();
			}
		});
		
		cg107C = new CheckGroupOtherField(this.getActivity(), "0",altoComponente+15,800);
		in107C = new CheckGroupOtherFieldInput(cg107C)		
		.agregar("1", "Banco Privado?","P107C"+codigo+"1")
		.agregar("2", "Banco de la Nación?","P107C"+codigo+"2")
		.agregar("3", "Caja Municipal?","P107C"+codigo+"3")
		.agregar("4", "Persona Particular?","P107C"+codigo+"4")
		//.agregar("5", "Banco de Materiales?","P107C"+codigo+"5")
		.agregar("6", "Techo propio?","P107C"+codigo+"6")
		.agregar("7", "Financiera de Ahorro y Crédito?","P107C"+codigo+"7")
		.agregarOtro("8", "Otro?","P107C"+codigo+"8", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P107C", codigo);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P107C", codigo, valor);				
			}
		})
		.agregar("9", "Cooperativa de Ahorro y Crédito?","P107C"+codigo+"9")
		.agregar("10", "Derrama Magisterial?","P107C"+codigo+"10")
		.setEtiquetaCorta("P107C")
		;
		f.agregar(in107C);
		
		/*
		 input.setOnGuardarListener(new ValorCommand1() {					
				@Override
				public void execute(String valor) throws Exception {
					ena01OtrosHogarService.guardar(hogar, "P107C", numero, valor);
				}
			});
			input.setValor(ena01OtrosHogarService.findDescripcionById(hogar, "P107C", numero)); 
		 */
		
		txt107D = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in107D = new IntegerFieldInput(txt107D)
		.setPositivo().setLongitudMaxima(6).setOmitible(true, Input.MISSING_6)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int v = Integer.parseInt(valor);
				if(!(v>50))
					return "Monto debe ser mayor a 50";					
				return null;
			}
		})
		;
		f.agregar("P107D"+codigo,in107D);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		contenedor.addView(createQuestionSection(R.string.p107c,createQuestionLabel(R.string.acepte_alternativas), cg107C));
		contenedor.addView(createQuestionSection(R.string.p107d,Gravity.CENTER, LinearLayout.HORIZONTAL, new LabelComponent(this.getActivity()).negrita().text("S/."),txt107D));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		f.update(enaho01Service.findCap100ByHogar(hogar,f.getNombresInputsEnTotal()));
	}
	

	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}
	
}
