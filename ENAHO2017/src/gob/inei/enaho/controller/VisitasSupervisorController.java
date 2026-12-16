package gob.inei.enaho.controller;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;

import android.support.v4.app.FragmentManager;
import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.QuestionSection;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.FragmentFormEnaho;
import gob.inei.enaho.fragment.supervisor.Hogar0aFragment;
import gob.inei.enaho.fragment.supervisor.dialog.EncuestadorParaSupervisionDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CargoEntity;
import gob.inei.enaho.model.entity.PersonalEntity;
import gob.inei.enaho.model.entity.VisitaSupervisorEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.PersonalService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.EditTextInput;
import util.form.pregunta.Restriccion1;
import util.form.pregunta.TipoDato;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;


public class VisitasSupervisorController
extends AbstractVisitaController<VisitaSupervisorEntity>
{
	
	//private TextField txtDniSupervisor;
	private EditTextInput inCodSup;
	public EditTextInput inCodEnc;
	public ButtonComponent btnEnc;
	SpinnerFieldInput inTarea;
	SpinnerFieldInput inSubtarea;
//	SpinnerFieldInput inSubtarea2;
	RadioGroupOtherFieldInput inPermanencia;
//	private SpinnerFieldInput inLugar;
	
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final PersonalService personalService = AppContext.getServices().getPersonalService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	//private final Hogar0aFragment frag;
	private Hogar hogar;
	public VisitasSupervisorController(FragmentFormEnaho fragmento) {
		super(fragmento);
		esSupervisor = true;
		//this.frag = (Hogar0aFragment)fragmento;
	}	

	@Override
	protected void guardar(RegistroImpl reg) throws Exception {
		hogarService.actualizarVisitaSupervisor(getFragmento().getActivity(),reg);		
	}	

	@Override
	protected List<VisitaSupervisorEntity> findVisitasByHogar(Hogar h) throws SQLException {
		boolean existeVisitaSinOrden = hogarService.existeVisitaSupervisorSinOrden(h);
		if(existeVisitaSinOrden) {
			hogarService.actualizaVisitaSupervisorSinOrden(h);
		}
		return hogarService.findVisitasSupervisorOrdenDescendiente(h);
	}

	@Override
	protected void crearColumnasAdicionales(TableComponentEnaho1 tabla) {
		tabla.addHeaderProperty(R.string.vs_tarea, 1f, "tarea");
		tabla.addHeaderProperty(R.string.vs_subtarea, 1f, "subtarea");
		tabla.addHeaderProperty(R.string.vs_usuario, 1f, "getUsuarioSupervision");
		tabla.addHeaderProperty(R.string.vs_enc, 1f, "getUsuarioEncuestador");
	}
	
	@Override
	protected VisitaSupervisorEntity findUltimaVisitaActivaByHogar(Hogar hogar)
			throws SQLException {
		return hogarService.findUltimaSupervisionByHogar(hogar);
	}

	@Override
	protected VisitaSupervisorEntity newBean() {
		return new VisitaSupervisorEntity();
	}

	@Override
	protected void eliminar(VisitaSupervisorEntity v) throws SQLException, ParseException {
		hogarService.eliminar(getFragmento().getActivity(),v);
		//frag.actualizarGridObservacionesPorCambioDeVisitas();
	}

	@Override
	protected int getEtiqueta() {
		return R.string.P13b;
	}

	@Override
	protected void agregarComponentesAlInicio(
			TIPO tipo,
			AceptarCancelarDialogEnaho d,
			Formulario form,
			VisitaSupervisorEntity vis) throws Exception {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)getFragmento().getActivity());		
		this.hogar = a.getHogar();
		
		if(tipo==TIPO.INICIAR || tipo==TIPO.MODIFICAR || tipo==TIPO.TERMINAR) {
			
			int altoComponente = getFragmento().getAltoComponente();
			
			String usuario = AppContext.getNombreUsuarioLogueado();
			PersonalEntity persona = personalService.findByUsuario(usuario);
			TextField txtCodSup = new TextField(getFragmento().getActivity())
					.size(altoComponente+20, 170).alfanumerico();
			inCodSup = new EditTextInput(txtCodSup);
			inCodSup.setTipo(TipoDato.ENTERO).setPositivo().setLongitud(8).setRequerido(true);						
			inCodSup.addRestriccion(new Restriccion1() {			
				@Override
				public String validar(String valor) throws Exception {
					CargoEntity c = personalService.findCargoByDni(valor);
					if(!valor.isEmpty() && (c==null || !EnahoUtil.esCargoParaSupervision(c.cargo)))
						return "DNI '"+valor+"' inválido";				
					return null;
				}
			});
			form.agregar("DNI_SUP", inCodSup);
			if (StringUtil.esVacioONulo(vis.dni_sup))
				inCodSup.setValor(persona.dni.trim());
			d.getLayout().addView(new QuestionSection(getFragmento().getActivity(), R.string.cod_sup, txtCodSup));	
								
			SpinnerField spnTarea = EnahoUtil.getSpinnerField(d.getContext(),(int)(altoComponente*1.8),600);
			inTarea = new SpinnerFieldInput(spnTarea)
			.agregar("", "")
			.agregar("1", "Observación Entrevistas")
			.agregar("2", "Revisión de Información en Campo")
			.agregar("3", "Revisión de Información en Gabinete")
			.agregar("4", "Verificación de datos");		
			inTarea.setOnCambioValorListener(new OnCambioValor1Listener() {			
				@Override
				public void onCambioValor(String valor) throws Exception {
					//boolean r = valor.equals("4");
					//setRelevanciaGPS(r);
					if("1".equals(valor)) {
						inSubtarea.setRelevancia(true);
						inSubtarea.limpiarItems();
						inSubtarea.agregar("1", "Observación Presencial");
						inSubtarea.agregar("2", "Observación Virtual");
						
//						inTema.setRelevancia(true);
//						inTema.limpiarItems();
//						inTema.agregar("1", "Presentación del encuestador");
//						inTema.agregar("2", "Ubicación de la muestra");
//						inTema.agregar("3", "Permanencia en el conglomerado durante la supervisión");
						
//						inSubtarea2.setRelevancia(true);
//						inSubtarea2.limpiarItems();
//						inSubtarea2.agregar("1", "Observación de entrevista Completa");
//						inSubtarea2.agregar("2", "Observación de entrevista Incompleta");
					}
					else if("2".equals(valor) || "3".equals(valor)) {
//						inSubtarea2.setRelevancia(true);
//						inSubtarea2.limpiarItems();
//						inSubtarea2.agregar("1", "Revisión de cuestionario Completo");
//						inSubtarea2.agregar("2", "Revisión de cuestionario Incompleto");
					}
					else if("4".equals(valor)) {
						inSubtarea.setRelevancia(true);
						inSubtarea.limpiarItems();
						inSubtarea.agregar("1", "Verificación Presencial");
						inSubtarea.agregar("2", "Verificación Telefónica");
						
//						inTema.setRelevancia(true);
//						inTema.limpiarItems();
//						inTema.agregar("1", "Verificación de visitas realizadas");
//						inTema.agregar("2", "Verificación de la muestra y reemplazos");
						
//						inSubtarea2.setRelevancia(true);
//						inSubtarea2.limpiarItems();
//						inSubtarea2.agregar("1", "Verificación de información Completa");
//						inSubtarea2.agregar("2", "Verificación de información incompleta");
					}
					else {
						inSubtarea.setRelevancia(false);
//						inTema.setRelevancia(false);
//						inSubtarea2.setRelevancia(false);
					}					
				}
			})
			;
			form.agregar("TAREA", inTarea);			
						
			d.getLayout().addView(new QuestionSection(d.getContext(), R.string.P13b_tarea, spnTarea ));
			
			/////////////////////////////////////
			SpinnerField spn1 = EnahoUtil.getSpinnerField(d.getContext(),altoComponente);
			inSubtarea = new SpinnerFieldInput(spn1);			
			form.agregar("SUBTAREA", inSubtarea);
						
			LinearLayout ly;
			d.getLayout().addView(ly = new QuestionSection(d.getContext(), R.string.P13b_subtarea, spn1 ));
			inSubtarea.setContenedor(new ContenedorGoneView(ly));		
			inSubtarea.setRelevancia(false);
			//setRelevanciaGPS(false);
			/////////////////////////////////////
			
//			SpinnerField spn2 = EnahoUtil.getSpinnerField(d.getContext(),altoComponente);
//			inSubtarea2 = new SpinnerFieldInput(spn2);
//			form.agregar("SUBTAREA2", inSubtarea2);
//						
//			d.getLayout().addView(ly = new QuestionSection(d.getContext(), R.string.P13b_subtarea2, spn2 ));
//			inSubtarea2.setContenedor(new ContenedorGoneView(ly));		
//			inSubtarea2.setRelevancia(false);
			
			///////////////////////////////////////
						
			TextField txtCodEnc = new TextField(getFragmento().getActivity())
					.size(altoComponente+20, 170).alfanumerico();
			inCodEnc = new EditTextInput(txtCodEnc);
			inCodEnc.setTipo(TipoDato.ENTERO).setPositivo().setLongitud(8).setRequerido(true);			
			inCodEnc.addRestriccion(new Restriccion1() {			
				@Override
				public String validar(String valor) throws Exception {
					if(!valor.isEmpty() && personalService.findPosibleEncuestadorActivoByDni(valor)==null)
						return "DNI '"+valor+"' inválido";
					return null;
				}
			});
			form.agregar("DNI_ENC", inCodEnc);
			
			btnEnc = new ButtonComponent(getFragmento().getActivity());
			btnEnc.setSize(150, altoComponente);
			btnEnc.setText("Buscar");
			btnEnc.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {					
					try {
						EncuestadorParaSupervisionDialog d = new EncuestadorParaSupervisionDialog((Hogar0aFragment)getFragmento(),VisitasSupervisorController.this);
						d.setTitulo("Seleccione el DNI a supervisar");
						FragmentManager fm = getFragmento().getFragmentManager();
						d.show(fm, "dialog");
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}					
				}
			});
			
			d.getLayout().addView(new QuestionSection(getFragmento().getActivity(), R.string.cod_enc, txtCodEnc, btnEnc));
			
			if(tipo!=TIPO.INICIAR) {			
				RadioGroupOtherField rg = EnahoUtil.getRadioGroupOtherField(getFragmento().getActivity(), altoComponente);	
				//rg.size(2*altoComponente, 600);
				rg.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
				inPermanencia = new RadioGroupOtherFieldInput(rg);
				inPermanencia.agregar("1", "Dentro del conglomerado");
				inPermanencia.agregarOtro("2", "Fuera del conglomerado", new Input1Listener() {					
					@Override
					public String onSetValor() throws Exception {
						return enaho01Service.findDescripcionOtrosHogarById(hogar, "PER_ENC", "1");
					}
					
					@Override
					public void onGuardar(String valor) throws Exception {
						enaho01Service.guardarOtrosHogar(hogar, "PER_ENC", "1", valor);
					}
				});
				((TextField)inPermanencia.getByKey("2").inOtro.getView()).size(altoComponente+60, 250);//Con 300 se ve mal en vertical
				
				form.agregar("PERMANENCIA_ENC", inPermanencia);
				d.getLayout().addView(new QuestionSection(getFragmento().getActivity(), R.string.P13b_permanencia, rg));				

			}
			
		}
	}
	
	@Override
	protected void postVerEditar(TIPO tipo) throws Exception {
		if(tipo==TIPO.TERMINAR) {
			inTarea.setSoloLectura(!inTarea.isVacio());
			inSubtarea.setSoloLectura(!inSubtarea.isVacio());
//			inSubtarea2.setSoloLectura(!inSubtarea2.isVacio());
			inCodEnc.setSoloLectura(!inCodEnc.isVacio());			
			inCodSup.setSoloLectura(!inCodSup.isVacio());
			
			btnEnc.setEnabled(!inCodEnc.getPregunta().isSoloLectura());
		}
	}
	
	@Override
	public void onGuardar(RegistroImpl reg) throws Exception {				
		/*
		//Guardando el dni del supervisor en tabla hogar
		if(txtDniSupervisor!=null) {		
			RegistroImpl r = new RegistroImpl();
			r.agregar("CONGLOME", reg.getValorString("CONGLOME"));
			r.agregar("VIVIENDA", reg.getValorString("VIVIENDA"));
			r.agregar("HOGAR", reg.getValorString("HOGAR"));
			
			r.agregar("CODSUPLOC", (String)txtDniSupervisor.getText().toString());
			hogarService.actualizarHogar(r);
		}
		*/
		
		super.onGuardar(reg);
		
		//frag.actualizarGridObservacionesPorCambioDeVisitas();
	}
	
	@Override
	protected String getTitulo(int nVisita) {
		return "13-B. Supervisiones - Visita N° "+nVisita;
	}


	@Override
	protected String getSustantivo() {
		return "supervisión";
	}


	@Override
	protected void inicializarBotones() {
	}


	@Override
	protected VisitaSupervisorEntity findUltimaVisitaActivasInactivasByHogar(Hogar hogar)
			throws SQLException {
		// TODO Auto-generated method stub
		return hogarService.findUltimaSupervisionTodosByHogar(hogar);
	}
	
	public boolean isTareaVerificacion() throws Exception {
		return "4".equals(inTarea.getValor());
	}
}
