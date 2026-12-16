package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.TableComponentEnaho2;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_003A_P516;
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

public class P516Dialog2 
extends DialogFragmentComponentWithoutXML{

	private final Cap500Fragment_003A_P516 fragmento;
	TableComponentEnaho2 tcP516;
	
	private Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	
	
	public P516Dialog2(Cap500Fragment_003A_P516 fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
			
	@Override
	protected void buildFields() throws Exception {
			
		tcP516 = new TableComponentEnaho2(getActivity(), this, false);
		tcP516.size(600, 590).dataColumHeight(65).headerHeight(65).headerTextSize(19);
		tcP516.addHeaderProperty(R.string.campoena01a_cap_500p505a_c1, 2, "descripcion");
		
		tcP516.addHeaderProperty(R.string.campoena01a_cap_500p505a_c2, 1, "codigor3");
		tcP516.addHeaderProperty(R.string.campoena01a_cap_500p505a_c2, 1, "codigor4");
		tcP516.filter("descripcion");
		
		String strtxt516 = fragmento.txtP516.getText() == null ? "" : fragmento.txtP516.getText().toString();
		
		if (strtxt516.split(" ").length<3) {
			Spelling spelling = new Spelling();
			strtxt516 = spelling.correct(strtxt516.toString().toLowerCase()).toUpperCase();
		}
		
		List<ActividadEconomica> lista = enaho01AService.findActividadEconomica(strtxt516);
		tcP516.setData(lista);					
		registerForContextMenu(tcP516.getListView());
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(tcP516.getTableView()));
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
			if(view.equals(tcP516.getListView())) {
				ActividadEconomica cs = (ActividadEconomica) info.targetView.getTag();				
				fragmento.in516.setValor(cs.descripcion);
				fragmento.in516r3.setValor(cs.codigor3);
				fragmento.in516r4.setValor(cs.codigor4);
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
