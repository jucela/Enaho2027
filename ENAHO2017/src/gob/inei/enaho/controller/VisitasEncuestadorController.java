package gob.inei.enaho.controller;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;
import java.util.List;

import android.widget.LinearLayout;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.QuestionSection;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho01.Hogar1Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.AbstractVisitaEntity;
import gob.inei.enaho.model.entity.VisitaEncuestadorEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;

public class VisitasEncuestadorController 
extends AbstractVisitaController<VisitaEncuestadorEntity>
{
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Input1 inFechaPV;
	private Input1 inHoraPV;
	
	private Hogar1Fragment hogarFragment;
	
	public VisitasEncuestadorController(Hogar1Fragment fragmento) {
		super(fragmento);	
		this.hogarFragment = fragmento;
	}
	

	@Override
	protected void guardar(RegistroImpl reg) throws Exception {
		hogarService.actualizarVisitaEncuestador(getFragmento().getActivity(),reg);
		hogarFragment.inicializarP16_P22_P23();
		inicializarBotones();
	}

	@Override
	protected List<VisitaEncuestadorEntity> findVisitasByHogar(Hogar h) {
		boolean existeVisitaSinOrden = hogarService.existeVisitaEncuestadorSinOrden(h);
		if(existeVisitaSinOrden) {
			hogarService.actualizaVisitaEncuestadorSinOrden(h);
		}
		return hogarService.findVisitasEncuestador(h);
	}

	@Override
	protected void crearColumnasAdicionales(TableComponentEnaho1 tabla) {
		tabla.addHeaderProperty(R.string.ve_proxVisita, 1f, "getProximaVisita");		
	}

	@Override
	protected VisitaEncuestadorEntity findUltimaVisitaActivaByHogar(Hogar hogar) throws SQLException {
		return hogarService.findUltimaVisitaEncuestadorByHogar(hogar);
	}

	@Override
	protected VisitaEncuestadorEntity newBean() {
		return new VisitaEncuestadorEntity();
	}

	@Override
	protected void eliminar(VisitaEncuestadorEntity v) throws SQLException, ParseException {
		
		hogarService.eliminar(getFragmento().getActivity(),v);
		try {
			hogarFragment.inicializarP16_P22_P23();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	@Override
	protected int getEtiqueta() {
		if(EnahoUtil.aplicarSubsistemaReentrevista(getFragmento().getActivity()))
			return R.string.P13ar;
		else
			return R.string.P13a;
	}

	@Override
	protected final void agregarComponentesAlFinal(
			TIPO tipo,
			AceptarCancelarDialogEnaho d,
			Formulario form) throws Exception {
		
		if(tipo==TIPO.MODIFICAR ||tipo==TIPO.TERMINAR) {
		
			int altoComponente = getFragmento().getAltoComponente();					
			
			GridComponentEnaho gridProxVis = new GridComponentEnaho(d.getContext(),2);		
			
			gridProxVis.agregarLabelComponent(R.string.fecha, altoComponente, 200);			
			DateTimeField txtFechaPV = gridProxVis.agregarDateField(altoComponente,getFragmento());	
			int anho = Configuracion.nANHO;
			txtFechaPV.setRangoYear(anho, anho+1);//para que puedan hacer recuperación a inicios del proximos año
			inFechaPV = new DateTimeFieldInput(txtFechaPV).setRequerido(false);
			form.agregar("FECHAPROX_VISITA", inFechaPV);
					
			gridProxVis.agregarLabelComponent(R.string.hora, altoComponente, 200);
			DateTimeField txtHoraPV = gridProxVis.agregarTimeField(altoComponente, getFragmento());
			
			inHoraPV = new DateTimeFieldInput(txtHoraPV).setRequerido(false)
			.addRestriccion(new Restriccion1() {			
				@Override
				public String validar(String valor) throws Exception {
					if(!inFechaPV.isVacio()) {
						String fecha = inFechaPV.getValor();
						String hora = valor;
						
						if(hora.isEmpty())
							hora = "00:00";
						
						Date date_ProxVisita = DateUtil.StringToDate(fecha+" "+hora, "dd/MM/yyyy HH:mm");
						Date date_Entrevista = getFechaFinalEntrevista();
						if(date_ProxVisita.compareTo(date_Entrevista)<=0)
							return "La hora de la proxima visita debe ser mayor a la hora final de la última entrevista";
					}
					return null;
				}
			})		
			;
			form.agregar("HORAPROX_VISITA", inHoraPV);
			
			gridProxVis.component();
			LinearLayout ly;
			d.getLayout().addView(ly = new QuestionSection(d.getContext(), R.string.proxVisita, gridProxVis));
			inHoraPV.setContenedor(new ContenedorGoneView(ly));
		}
	}
	
	@Override
	protected void procesarResultado(RadioGroupOtherFieldInput inResultado) {
			
		inResultado.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(inFechaPV!=null && inHoraPV!=null) {	
					int r = StringUtil.StringtoInt(valor);
					if(r==6) {
						
						inFechaPV.setRelevancia(true);
						inHoraPV.setRelevancia(true);
						
						inFechaPV.setRequerido(true);
						inHoraPV.setRequerido(true);
					}
					else if(r==2) {
						inFechaPV.setRelevancia(true);
						inHoraPV.setRelevancia(true);
						
						inFechaPV.setRequerido(false);
						inHoraPV.setRequerido(false);
					}
					else {
						inFechaPV.setRelevancia(false);
						inHoraPV.setRelevancia(false);
					}
				}
				
			}
		});
				
	}

	@Override
	protected String getTitulo(int nVisita) {
		return "13-A. Entrevistas - Visita N° "+nVisita;
	}

	@Override
	protected String getSustantivo() {
		return "entrevista";
	}
		
	@Override
	public void inicializarBotones() {
		try {
			CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)hogarFragment.getActivity());
			Hogar hogar = a.getHogar();
			//AbstractVisitaEntity vis = findUltimaVisitaActivasInactivasByHogar(hogar);
			AbstractVisitaEntity vis = findUltimaVisitaActivaByHogar(hogar);
			if(btnIniciarVisita!=null) {
				if(vis!=null && (vis.resultado!=null && !StringUtil.esVacioONulo(vis.horafin_entre))) {
					if (vis.resultado.equals("1")) {
						btnIniciarVisita.setEnabled(false);
						btnTerminarVisita.setEnabled(false);
					} else {
						btnIniciarVisita.setEnabled(true);
						btnTerminarVisita.setEnabled(true);
					}
				} else {
					btnIniciarVisita.setEnabled(true);
					btnTerminarVisita.setEnabled(true);
				}
			}			
		} catch (SQLException e1) {		
			e1.printStackTrace();
		}
		
	}


	@Override
	protected VisitaEncuestadorEntity findUltimaVisitaActivasInactivasByHogar(Hogar hogar)
			throws SQLException {
		return hogarService.findUltimaVisitaActivasInactivasEncuestadorByHogar(hogar);
	}
	
}
