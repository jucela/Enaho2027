package gob.inei.enaho.fragment.verificar;

import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.VerificacionFragmentActivity;

import java.sql.SQLException;
import java.util.List;

import android.content.SharedPreferences;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class ViviendaVerificacionFragment 
extends AbstractVerificacionFragment {
		
	private TableComponentEnaho1 tcCobertura;
	
	public List<ViviendaEntity> lista;
	
	private ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	
	public ViviendaVerificacionFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	protected void construirListado() {
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		String cong = sp.getString(Preferencias.CONGLOMERADO, null);
		getLblTitulo().text("REPORTE DE CARATULA - VIVIENDA - "+cong);
		
		tcCobertura = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,true).size(540, 800)
				.dataColumHeight(65).headerHeight(65).headerTextSize(19));
		//tcCobertura.addHeader(R.string.en_id, 0.5f);		
		tcCobertura.addHeader(R.string.viv_conglome, 0.6f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.viv_vivienda, 0.5f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.viv_latitud, 1.6f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.viv_longitud, 1.6f, ALIGN.LEFT);
			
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
		lista = viviendaService.findViviendas(null, null, null, cong);
		tcCobertura.setData(lista, "conglome","vivienda","latitud_gps","longitud_gps");
		registerForContextMenu(tcCobertura.getListView());
	}

	@Override
	public void cargarDatos() {
	}
	
	protected void abrirDialog(ViviendaEntity v) throws SQLException {		
//		FragmentManager fm = getFragmentManager();				
//		DialogFragmentComponentWithoutXML dialogo = crearDialog(obs);
//		dialogo.setParent(this);
//		dialogo.setTitulo("Modificar Enfermedad");
//		dialogo.show(fm, "dialogTag");
		((VerificacionFragmentActivity)getActivity()).irAperturarVivienda(v);
	}
	
//	protected DialogFragmentComponentWithoutXML crearDialog(ViviendaEntity v) {
//		EnfermedadDialog d = new EnfermedadDialog(ViviendaVerificacionFragment.this);
//		d.setObs(obs);
//		return d;
//	}
	
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);			
		menu.add(0, 1, 1, "Editar");	
	}
	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();			
			if (item.getGroupId() == 0) {											
				final ViviendaEntity v = (ViviendaEntity) info.targetView.getTag();				
				switch (item.getItemId()) {
				case 1:					
					abrirDialog(v);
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
