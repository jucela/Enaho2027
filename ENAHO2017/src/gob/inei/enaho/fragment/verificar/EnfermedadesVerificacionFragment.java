package gob.inei.enaho.fragment.verificar;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.entity.CAMPOENA01A_OBSERVACIONES_PERSONA;
import gob.inei.enaho.service.Enaho01AService;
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

public class EnfermedadesVerificacionFragment 
extends AbstractVerificacionFragment {
		
	private TableComponentEnaho1 tcCobertura;
	
	public List<CAMPOENA01A_OBSERVACIONES_PERSONA> lista;
	
	private Enaho01AService enaho01aService = AppContext.getServices().getEnaho01AService();
	
	public EnfermedadesVerificacionFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	protected void construirListado() {
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		String cong = sp.getString(Preferencias.CONGLOMERADO, null);
		getLblTitulo().text("REPORTE DE ENFERMEDADES CRONICAS - "+cong);
		
		tcCobertura = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,true).size(540, 1200)
				.dataColumHeight(65).headerHeight(65).headerTextSize(19));
		//tcCobertura.addHeader(R.string.en_id, 0.5f);		
		tcCobertura.addHeader(R.string.en_conglome, 1.0f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.en_vivienda, 0.6f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.en_hogar, 0.4f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.en_persona, 0.4f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.en_descripcion, 3.0f, ALIGN.LEFT);				
			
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
		lista = enaho01aService.findObservacionesPersonaEntityByConglome(cong);
		tcCobertura.setData(lista, "conglome","vivienda","hogar","persona","descripcion");
		registerForContextMenu(tcCobertura.getListView());
	}

	@Override
	public void cargarDatos() {
	}
	
	protected void abrirDialog(CAMPOENA01A_OBSERVACIONES_PERSONA obs) {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentWithoutXML dialogo = crearDialog(obs);
		dialogo.setParent(this);
		dialogo.setTitulo("Modificar Enfermedad");
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentWithoutXML crearDialog(CAMPOENA01A_OBSERVACIONES_PERSONA obs) {
		EnfermedadDialog d = new EnfermedadDialog(EnfermedadesVerificacionFragment.this);
		d.setObs(obs);
		return d;
	}
	
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);			
		menu.add(0, 1, 1, "Editar Enfermedad");	
	}
	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();			
			if (item.getGroupId() == 0) {											
				final CAMPOENA01A_OBSERVACIONES_PERSONA e = (CAMPOENA01A_OBSERVACIONES_PERSONA) info.targetView.getTag();				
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
