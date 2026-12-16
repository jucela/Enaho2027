package gob.inei.enaho.fragment.enaho01a;

import java.sql.SQLException;

import org.json.JSONException;

import android.support.v4.app.FragmentManager;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.dialog.P554Dialog2;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

//PREGUNTA 545
public class Cap500Fragment_012_P552 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_12";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rgP552; 
	Input1 inP552;
		
	@FieldAnnotation(orderIndex=2)
	public TextAreaField txt554;
	public Input1 in554;
	ButtonComponent btnP554_;        //Buscar Actividad Economica

	@FieldAnnotation(orderIndex=3) 
	public RadioGroupOtherField rgP555; 
	Input1 in555;
	
	public TextField txt554cod;
	public TextField txt554r3;
	public TextField txt554r4;
	public TextFieldInput in554r3;
	public TextFieldInput in554r4;
	
	///////////////////////////////////////
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_500B cap;
//	private CAMPOENA01A_CAP_500 cap500;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	@Override
	protected void buildFields() throws Exception {
		miembro = getActivityParent().getMiembro();
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				enaho01AService.guardarCap500B(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
				
		rgP552 = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		inP552 = new RadioGroupOtherFieldInput(rgP552)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
					
				}
				else {
					in554.setRelevancia(r);
					in555.setRelevancia(r);
				}
			}
		})
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				//@Observacion Yamile pidió retirar esta validación a través del chat - 26/01/2016, 9:40am				
				/*
				String msj = "Error. Si en la pregunta P507 = 5,7  y P513T<15 debe marcar NO";				
				if(!(cap500.p507==null) && (cap500.p507.matches("[5,7]")) &&  StringUtil.StringtoInt(cap500.p513t)<15 && valor.equals("1") ) {					
					inP552.setValor("");
					return msj;										
				}
				 */
				return null;
			}
		})
		;
		f.agregar("P552",inP552);
		
				

		/*********************************/
//		btnP554 = new ButtonComponent(getActivity());
//		btnP554.setSize(300, altoComponente+20);
//		btnP554.setText("Buscar Actividad Económica");
//		btnP554.setOnClickListener(new View.OnClickListener() {
//			@Override
//			public void onClick(View v) {
//				
//				try {
//					P554Dialog d = new P554Dialog(Cap500Fragment_012_P552.this);
//						d.setTitulo("Ingrese el Nombre de la Actividad");
//						FragmentManager fm = getFragmentManager();
//						d.show(fm, "dialog");
//				} catch (Exception e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//			}
//		});
		
		/*txt554cod=EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();
		in554cod = new TextFieldInput(txt554cod);
		f.agregar("P554COD",in554cod);*/
		
		txt554r3=EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();
		in554r3 = new TextFieldInput(txt554r3);
		in554r3.setRequerido(false);
		f.agregar("P554R3",in554r3);
		
		txt554r4=EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();
		in554r4 = new TextFieldInput(txt554r4);
		in554r4.setRequerido(false);
		f.agregar("P554R4",in554r4);
		
		/*************************/
		btnP554_ = new ButtonComponent(getActivity());
		btnP554_.setSize(300, altoComponente);
		btnP554_.setText("Buscar Ocupación");
		btnP554_.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {

				if (txt554.getText().length()<3) {
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("P554");
					d.setMensaje("Tiene que ingresar la palabra clave");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}
						@Override
						public void onCancelar() throws Exception {
							in554.requestFocus();
						}
						@Override
						public boolean onAceptar() throws Exception {
							in554.requestFocus();
							return true;
						}
						});
					d.show();
				}else {
					try {
						P554Dialog2 d = new P554Dialog2(Cap500Fragment_012_P552.this);
						d.setTitulo("Ingrese palabra clave");
						FragmentManager fm = getFragmentManager();
						d.show(fm, "dialog");
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				
			}
		});
		/****************************/
		
		/**********************************/
		
		txt554 = new TextAreaField(getActivity()).size(altoComponente*3, 400).maxLength(250);
		in554 = new TextAreaFieldInput(txt554);		
		f.agregar("P554",in554);
		
		/*INICIO P555*/
//		rgP555 = new RadioGroupOtherField(getActivity(),
//				R.string.campoena01a_cap_500p555_1,
//				R.string.campoena01a_cap_500p555_2,
//				R.string.campoena01a_cap_500p555_3,
//				R.string.campoena01a_cap_500p555_4,
//				R.string.campoena01a_cap_500p555_5,
//				R.string.campoena01a_cap_500p555_6,
//				R.string.campoena01a_cap_500p555_7
//				).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.VERTICAL);		
//		in555 = new RadioGroupOtherFieldInput(rgP555)
//		.agregarOtro("7", new Input1Listener() {			
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P555", "1");
//			}
//			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P555", "1", valor);
//			}
//		})
		rgP555 = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT);
		in555 = new RadioGroupOtherFieldInput(rgP555)
		.agregar("1", "¿Empleador o patrono?")
		.agregar("2", "¿Trabajador independiente?")
		.agregar("3", "¿Empleado?")
		.agregar("4", "¿Obrero?")
		.agregar("6", "¿Trabajador del hogar?")
		.agregar("8", "¿Ayudante en un negocio de un familiar de su hogar?")
		.agregar("9", "¿Ayudante en un negocio de un familiar de otro hogar?")
		.agregar("10", "¿Aprendiz/practicante remunerado?")
		.agregar("11", "¿Practicante sin remuneración?")
		.agregar("12", "¿Ayudante en el empleo de un familiar de su hogar?")
		.agregar("13", "¿Ayudante en el empleo de un familiar de otro hogar?")
		;
		f.agregar("P555",in555);
		/*FIN P555*/		
		
		f.setRequeridoInicial(true);
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		//contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.datos_vivienda));
		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p552_tit));		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p552,Gravity.START, rgP552));
					
		LinearLayout ly554;		
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		params.gravity = Gravity.CENTER;
//		LinearLayout q1 = new LinearLayout(getActivity()) ;
//		q1.addView(createQuestionLabel(R.string.campoena01a_cap_500p506_cod));
//		q1.addView(txt554cod);
//		q1.setLayoutParams(params);
		
		LinearLayout q2 = new LinearLayout(getActivity()) ;
		q2.addView(createQuestionLabel(R.string.campoena01a_cap_500p506_cod));
		q2.addView(txt554r3);
		q2.setLayoutParams(params);
		
		LinearLayout q3 = new LinearLayout(getActivity()) ;
		q3.addView(createQuestionLabel(R.string.campoena01a_cap_500p506_cod));
		q3.addView(txt554r4);
		q3.setLayoutParams(params);
		
		if (Configuracion.FUNCIONALIDAD_CIIU_CAP500)
			contenedor.addView(ly554 = createQuestionSection(R.string.campoena01a_cap_500p554,txt554,q2,q3,btnP554_));
		else {
			//in554cod.setRequerido(false);
			contenedor.addView(ly554 = createQuestionSection(R.string.campoena01a_cap_500p554,txt554));
		}
		
		in554.setContenedor(new ContenedorGoneView(ly554));
		LinearLayout ly555;
		contenedor.addView(ly555 = createQuestionSection(R.string.campoena01a_cap_500p555, Gravity.START|Gravity.CENTER_VERTICAL, rgP555));
		in555.setContenedor(new ContenedorGoneView(ly555));
		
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
		cap = enaho01AService.findCap500BEntity(miembro);
		if(!adelantar) {//Al retroceder
			if(!cap.tieneP552_P555()) {
				getActivityParent().nextFragment(FragmentoEnaho.CAP500_11.ordinal());
				return false;
			}
		}
		return true;
	}
	

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
//		cap500 = enaho01AService.findCap500Entity(miembro);
		entityToFormulario(cap, f);
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			in554.setRelevanciaFija(false);
			in555.setRelevanciaFija(false);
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
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

//	@Override
//	public Integer getPaginaAnterior() throws Exception {
//		if(cap.saltoA545())
//			return FragmentoEnaho.CAP500_1.ordinal();
//		return super.getPaginaAnterior();
//	}
	
}
