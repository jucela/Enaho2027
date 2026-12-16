package gob.inei.enaho.fragment.dialog;

import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.fragment.PercepcionFuncionarioCampoFragment;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

public class PFC_3Dialog
extends DialogFragmentComponentItem
{	
	Formulario f;
	
	private Cap200Entity miembro;	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
//	@FieldAnnotation(orderIndex=1)
//	public TextAreaField txtPreguntas;
//	public Input1 inPreguntas;
	
	@FieldAnnotation(orderIndex=1)
	public TextField txt1;
	Input1 in1;
	
	@FieldAnnotation(orderIndex=2)
	public TextField txt2;
	Input1 in2;
	
	@FieldAnnotation(orderIndex=3)
	public TextField txt3;
	Input1 in3;
	
	@FieldAnnotation(orderIndex=4)
	public TextField txt4;
	Input1 in4;
	
	@FieldAnnotation(orderIndex=5)
	public TextField txt5;
	Input1 in5;
	
	@FieldAnnotation(orderIndex = 6)
	public CheckGroupOtherField cgDificultad;
	public Input1 inDificultad;
	
	private PercepcionFuncionarioCampoFragment fragmento;
			
	@Override
	protected void buildFields(final String codigo) throws Exception {		
	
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
		
		
		int ancho = 100;
		txt1 = new TextField(getActivity()).alfanumerico().size(altoComponente, ancho);
		in1 = new TextFieldInput(txt1)
		.setLongitudMaxima(5);
		f.agregar("PFC_3"+codigo+"_A1",in1);
		
		txt2 = new TextField(getActivity()).alfanumerico().size(altoComponente, ancho);
		in2 = new TextFieldInput(txt2)
		.setLongitudMaxima(5);
		f.agregar("PFC_3"+codigo+"_A2",in2);
		
		txt3 = new TextField(getActivity()).alfanumerico().size(altoComponente, ancho);
		in3 = new TextFieldInput(txt3)
		.setLongitudMaxima(5);
		f.agregar("PFC_3"+codigo+"_A3",in3);
		
		txt4 = new TextField(getActivity()).alfanumerico().size(altoComponente, ancho);
		in4 = new TextFieldInput(txt4)
		.setLongitudMaxima(5);
		f.agregar("PFC_3"+codigo+"_A4",in4);
		
		txt5 = new TextField(getActivity()).alfanumerico().size(altoComponente, ancho);
		in5 = new TextFieldInput(txt5)
		.setLongitudMaxima(5);
		f.agregar("PFC_3"+codigo+"_A5",in5);
		
		cgDificultad = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		inDificultad = new CheckGroupOtherFieldInput(cgDificultad)		
		.agregar("1", "Cansancio/agotamiento","PFC_3"+codigo+"_1B")
		.agregar("2", "Desconfianza","PFC_3"+codigo+"_2B")
		.agregar("3", "Contestó con molestia y de forma rápida","PFC_3"+codigo+"_3B")
		.agregar("4", "Cortó la entrevista sin dar explicación","PFC_3"+codigo+"_4B")
		.agregarOtro("5", "Otro","PFC_3"+codigo+"_5B",new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "PFC_3"+codigo+"_B", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "PFC_3"+codigo+"_B", "1", valor);				
			}
		})
		;
		f.agregar(inDificultad);
		
		f.setRequeridoInicial(true);
		
		in2.setRequerido(false);
		in3.setRequerido(false);
		in4.setRequerido(false);
		in5.setRequerido(false);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		
		contenedor.addView(createQuestionSection(R.string.pfc_P3A,txt1,txt2,txt3,txt4,txt5));
		contenedor.addView(createQuestionSection(R.string.pfc_P3B,cgDificultad));
		
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {

		fragmento = (PercepcionFuncionarioCampoFragment)this.getParent();
		miembro = fragmento.getMiembro();
		
		f.iterarInputs1(new Command1<Input1>() {			
			@Override
			public void execute(Input1 in) throws Exception {
				try {
					String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, in.getPregunta().getNombre(), "0");
					in.setValor(val);
				} catch(Exception ex) {
					
				}
			}
		});
	}
		
	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
	
}
