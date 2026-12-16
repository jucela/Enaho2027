package gob.inei.enaho.fragment.enaho01.dialog;

import android.widget.LinearLayout;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.fragment.enaho01.CapTelefonosFragment;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

public class TelefonosDialog
extends DialogFragmentComponentWithoutXML
{
	private Cap200Entity miembro;

	public TextField txtCelular;
	Input1 inCelular;
	
	public TextField txtFijo;
	Input1 inFijo;
			
	Formulario f;
	
//	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
		
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				
				reg.iterar(new Command1<ValorObject>() {					
					@Override
					public void execute(ValorObject obj) throws Exception {
						enaho01AService.guardarOtrosPersona(miembro, obj.getColumna(), "0", obj.toString());
					}
				});			
			}
		});
		
		txtCelular = new TextField(this.getActivity()).size(altoComponente, 500).soloTelefono().centrar();
		inCelular = new TextFieldInput(txtCelular).setLongitud(9);
		f.agregar("TELEFONO1",inCelular);
		
		txtFijo = new TextField(this.getActivity()).size(altoComponente, 500).soloTelefono().centrar();
		inFijo = new TextFieldInput(txtFijo).addRestriccion(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				if(!valor.isEmpty() ) {
					int n = valor.length();
					if(!(n==6 || n==7))
						return "EL telefono fijo debe tener 6 o 7 dígitos";
				}
				return null;
			}
		});
		f.agregar("TELEFONO2",inFijo);
		
//		TipoCuestionario t = EnahoUtil.aplicarCuestionario(getActivity(), miembro);
		boolean esReducido = EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro);
		if(esReducido) {
			f.setRequeridoInicial(true);		
			inFijo.setRequerido(false);
		}
//		else if(t==TipoCuestionario.COVID19_COMPLETO) {
//			
//		}
		
	}	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.t_tel1,txtCelular));
		contenedor.addView(createQuestionSection(R.string.t_tel2,txtFijo));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		f.iterarInputs1(new Command1<Input1>() {			
			@Override
			public void execute(Input1 in) throws Exception {
				String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, in.getPregunta().getNombre(), "0");
				in.setValor(val);
			}
		});
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		if(!f.guardar())
			return false;
		CapTelefonosFragment fragmento = (CapTelefonosFragment)getParent();
		fragmento.cargarDatosOrThrow();
		return true;
	}

	public Cap200Entity getMiembro() {
		return miembro;
	}

	public void setMiembro(Cap200Entity miembro) {
		this.miembro = miembro;
	}

	
//	@Override
//	protected void onCerrar() throws Exception {
//		((Cap200Fragment)getParent()).cap200Controller.buscar();
//		super.onCerrar();
//	}

}