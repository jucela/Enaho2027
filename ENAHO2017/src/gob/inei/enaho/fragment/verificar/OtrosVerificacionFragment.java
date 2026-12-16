package gob.inei.enaho.fragment.verificar;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.entity.OtrosVerificacionEntity;
import gob.inei.enaho.service.Enaho01Service;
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

public class OtrosVerificacionFragment 
extends AbstractVerificacionFragment {
		
	private TableComponentEnaho1 tcCobertura;
	
	public List<OtrosVerificacionEntity> lista;
	
	private Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	public OtrosVerificacionFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	protected void construirListado() {
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		String cong = sp.getString(Preferencias.CONGLOMERADO, null);
		getLblTitulo().text("REPORTE DE LAS PREGUNTAS CON ALTERNATIVAS OTROS - "+cong);
		
		tcCobertura = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,true).size(540, 1200)
				.dataColumHeight(65).headerHeight(65).headerTextSize(19));		
		tcCobertura.addHeader(R.string.ot_conglome, 0.8f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.ot_vivienda, 0.4f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.ot_hogar, 0.4f, ALIGN.LEFT);		
		tcCobertura.addHeader(R.string.ot_persona, 0.4f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.ot_cuestionario, 0.4f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.ot_pregunta, 0.5f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.ot_ocurrencia, 0.5f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.ot_otros, 3.0f, ALIGN.LEFT);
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
		lista = enaho01Service.findOtrosEntityByConglome(cong);
		tcCobertura.setData(lista, "conglome","vivienda","hogar","codperso","cuestionario","pregunta","ocurrencia","descripcion");
		registerForContextMenu(tcCobertura.getListView());
	}

	@Override
	public void cargarDatos() {
	}
	
	protected void abrirDialog(OtrosVerificacionEntity otros) {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentWithoutXML dialogo = crearDialog(otros);
		dialogo.setParent(this);
		dialogo.setTitulo("Modificar Otros");
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentWithoutXML crearDialog(OtrosVerificacionEntity otros) {
		OtrosDialog d = new OtrosDialog(OtrosVerificacionFragment.this);
		d.setOtros(otros);
		return d;
	}
	
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);			
		menu.add(0, 1, 1, "Editar Otros");	
	}
	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();			
			if (item.getGroupId() == 0) {											
				final OtrosVerificacionEntity e = (OtrosVerificacionEntity) info.targetView.getTag();				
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
