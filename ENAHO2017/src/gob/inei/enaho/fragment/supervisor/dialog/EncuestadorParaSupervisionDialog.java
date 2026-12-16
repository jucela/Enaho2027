package gob.inei.enaho.fragment.supervisor.dialog;

import java.util.List;

import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.ModelContext;
import gob.inei.enaho.controller.VisitasSupervisorController;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.supervisor.Hogar0aFragment;
import gob.inei.enaho.model.domain.persona.Encuestador;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.service.PersonalService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.form.respuesta.listener.OnCambioValor1Listener;

public class EncuestadorParaSupervisionDialog
extends DialogFragmentComponentWithoutXML
{
	private final Hogar0aFragment fragmento;
		
	public SpinnerField spnOdei;	
	private SpinnerFieldInput inOdei;
	TableComponentEnaho1 tcPersonalSupervisado;
	private final VisitasSupervisorController padre;
	
	private PersonalService personalService = AppContext.getServices().getPersonalService();
	private SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	public EncuestadorParaSupervisionDialog(Hogar0aFragment fragmento, VisitasSupervisorController padre) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
		this.padre = padre;
	}
			
	@Override
	protected void buildFields() throws Exception {				
		spnOdei=EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		inOdei = new SpinnerFieldInput(spnOdei);
		inOdei.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				List<Encuestador> lista = personalService.findPosiblesEncuestadoresActivosByOdei(valor);							
				tcPersonalSupervisado.setData(lista);
				registerForContextMenu(tcPersonalSupervisado.getListView());				
			}
		});
		
		tcPersonalSupervisado = new TableComponentEnaho1(getActivity(), this, false);
		tcPersonalSupervisado.size(600, 750).dataColumHeight(85).headerHeight(65).headerTextSize(19);
		tcPersonalSupervisado.addHeaderProperty(R.string.P_sup_dni, 0.4f, "getDni");
		tcPersonalSupervisado.addHeaderProperty(R.string.P_sup_nombre, 1, "getNombresYApellidos");
		tcPersonalSupervisado.addHeaderProperty(R.string.P_sup_cargo, 0.3f, "getAbreviaturaCargo");
		//tcPersonalSupervisado.filter("entidad");		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(spnOdei,tcPersonalSupervisado.getTableView()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		if(padre.isTareaVerificacion()) {
			inOdei.setRelevancia(false);
			Hogar hogar = padre.getHogar();
			String c = hogar.getVivienda().getConglomerado().getCodigo();
			String v = hogar.getVivienda().getCodigo();
			String h = hogar.getCodigoString();
			
			ModelContext modelContextCampo = new ModelContext();		
			modelContextCampo.inicializar(SubsistemaSistemaEntrevistas.CAMPO);
			
			List<Encuestador> lista = modelContextCampo.getPersonalService().findEncuestadoresTrabajaronVivienda(c, v, h);						
			tcPersonalSupervisado.setData(lista);
			registerForContextMenu(tcPersonalSupervisado.getListView());
		}
		else {
			List<OdeiEntity> odeis = segmentacionService.getOdeis();
			for(OdeiEntity od : odeis) {
				inOdei.agregar(od.cododei, od.nomodei);
			}
			
			String conglome = fragmento.hogar.getVivienda().getConglomerado().getCodigo();
			ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(conglome);
			//String dni = AppContext.getDniUsuarioLogueado();
			//Personal p = personalService.findPersonalByDni(dni);
			inOdei.setValor(c.odei);
		}
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return true;
	}
		
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		
		try {
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;			
			if (view.equals(tcPersonalSupervisado.getListView())) {
				Encuestador e = (Encuestador) info.targetView.getTag();				
				padre.inCodEnc.setValor(e.getDni());
				dismiss();
			}
		} catch(Exception e) {
			fragmento.getCuestionarioContext().manejarExcepcion(e);
		}
	}

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		if (!getUserVisibleHint())
			return false;		
		return super.onContextItemSelected(item);
	}
}
