package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.TableComponentEnaho2;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_012_P552;
import gob.inei.enaho.fragment.enaho01a.Spelling;
import gob.inei.enaho.model.entity.ActividadEconomica;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;

import java.util.List;

import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class P554Dialog2
extends DialogFragmentComponentWithoutXML{
	private final Cap500Fragment_012_P552 fragmento;
	TableComponentEnaho2 tcP554;
	
	private Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	
	
	public P554Dialog2(Cap500Fragment_012_P552 fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
			
	@Override
	protected void buildFields() throws Exception {
			
		tcP554 = new TableComponentEnaho2(getActivity(), this, false);
		tcP554.size(600, 590).dataColumHeight(65).headerHeight(65).headerTextSize(19);
		tcP554.addHeaderProperty(R.string.campoena01a_cap_500p505a_c1, 2, "descripcion");
		
		tcP554.addHeaderProperty(R.string.campoena01a_cap_500p505a_c2, 1, "codigor3");
		tcP554.addHeaderProperty(R.string.campoena01a_cap_500p505a_c2, 1, "codigor4");
		tcP554.filter("descripcion");
		
		String strtxt554 = fragmento.txt554.getText() == null ? "" : fragmento.txt554.getText().toString();
		
		if (strtxt554.split(" ").length<3) {
			Spelling spelling = new Spelling();
			strtxt554 = spelling.correct(strtxt554.toString().toLowerCase()).toUpperCase();
		}
		
		List<ActividadEconomica> lista = enaho01AService.findActividadEconomica(strtxt554);
		tcP554.setData(lista);					
		registerForContextMenu(tcP554.getListView());
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(tcP554.getTableView()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
				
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
			if(view.equals(tcP554.getListView())) {
				ActividadEconomica cs = (ActividadEconomica) info.targetView.getTag();				
				fragmento.in554.setValor(cs.descripcion);
				fragmento.in554r3.setValor(cs.codigor3);
				fragmento.in554r4.setValor(cs.codigor4);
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
