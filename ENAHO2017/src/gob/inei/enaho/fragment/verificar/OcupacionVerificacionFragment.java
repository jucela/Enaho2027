package gob.inei.enaho.fragment.verificar;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.entity.OcupacionVerificacionEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.List;

import android.content.SharedPreferences;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class OcupacionVerificacionFragment 
extends AbstractVerificacionFragment {
		
	private TableComponentEnaho1 tcCobertura;
	
	public List<OcupacionVerificacionEntity> lista;
	
	private Enaho01AService enaho01aService = AppContext.getServices().getEnaho01AService();
	private MarcoService marcoService = AppContext.getServices().getMarcoService();
	
	public OcupacionVerificacionFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	protected void construirListado() {
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		String cong = sp.getString(Preferencias.CONGLOMERADO, null);
		getLblTitulo().text("REPORTE DE LOS LITERALES DE LA OCUPACION Y RAMA DE ACTIVIDAD - "+cong);
		
		tcCobertura = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,true).size(540, 1200)
				.dataColumHeight(65).headerHeight(65).headerTextSize(19));
		//tcCobertura.addHeader(R.string.en_id, 0.5f);		
		//tcCobertura.addHeader(R.string.en_conglome, 1.0f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.en_vivienda, 0.6f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pc_hogar, 0.4f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.en_persona, 0.4f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.en_edad, 0.4f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.en_p301, 0.4f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.en_pregunta, 0.4f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.ott_ocupacion, 3.0f, ALIGN.LEFT);
	}	
	
	@Override
	protected void createUI(LinearLayout form) {		
		LinearLayout qListado = createQuestionSection(tcCobertura.getTableView());
		form.addView(qListado);
	}	
	
	@Override
	protected void llenarListado() throws SQLException {
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		String cong = sp.getString(Preferencias.CONGLOMERADO, null);
		lista = marcoService.findOcupacionbyConglome(cong);
		tcCobertura.setData(lista, "vivienda","hogar","codperso","p208a","p301a","pregunta","descripcion");
		registerForContextMenu(tcCobertura.getListView());
	}

	@Override
	public void cargarDatos() {
	}
	
	protected void abrirDialog(OcupacionVerificacionEntity ocupacion) {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentWithoutXML dialogo = crearDialog(ocupacion);
		dialogo.setParent(this);
		dialogo.setTitulo("Modificar Ocupación");
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentWithoutXML crearDialog(OcupacionVerificacionEntity ocupacion) {
		OcupacionDialog d = new OcupacionDialog(OcupacionVerificacionFragment.this);
		d.setOcupacion(ocupacion);
		return d;
	}
	
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;		
		OcupacionVerificacionEntity ocu = (OcupacionVerificacionEntity) info.targetView.getTag();
		if (ocu.pregunta.equals("P505")) menu.add(0, 1, 1, "Editar Ocupación");
		if (ocu.pregunta.equals("P505B")) menu.add(0, 1, 1, "Editar Tareas de la Ocupación");
		if (ocu.pregunta.equals("P506")) menu.add(0, 1, 1, "Editar Rama de Actividad");
		if (ocu.pregunta.equals("P516")) menu.add(0, 1, 1, "Editar Rama de Actividad");
		if (ocu.pregunta.equals("P554")) menu.add(0, 1, 1, "Editar Rama de Actividad");
			
	}
	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();			
			if (item.getGroupId() == 0) {											
				final OcupacionVerificacionEntity e = (OcupacionVerificacionEntity) info.targetView.getTag();				
				switch (item.getItemId()) {
				case 1:					
					abrirDialog(e);
					break;	
				case 2:	
					break;	
				}
			}			
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	
}
