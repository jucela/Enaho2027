package gob.inei.enaho.fragment.enaho01.dialog;

import java.util.List;

import android.support.v4.app.Fragment;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

public class P202ADialog
extends DialogFragmentComponentWithoutXML
{
	private final P202ADialogListener listener;
	
	TableComponentEnaho1 tcP202A;
	public SpinnerField spnP301B2_nivel;
	public SpinnerField spnP301B2_tipo;
	private Hogar hogar;		
	private HogarService hogarService = AppContext.getServices().getHogarService();
	
	public P202ADialog(P202ADialogListener listener, Fragment fragmento) {
		this.listener = listener;
		this.setParent(fragmento);
	}
			
	@Override
	protected void buildFields() throws Exception {				
		tcP202A = new TableComponentEnaho1(getActivity(), this, false);
		tcP202A.size(600, 750).dataColumHeight(85).headerHeight(65).headerTextSize(19);
		tcP202A.addHeaderProperty(R.string.p202a_codigo, 0.6f, "p201");
		tcP202A.addHeaderProperty(R.string.p202a_nombre, 2, "getNombre");
		tcP202A.addHeaderProperty(R.string.p202a_apellido, 2, "p202b");
		tcP202A.addHeaderProperty(R.string.p202a_edad, 1, "p208a");
		tcP202A.addHeaderProperty(R.string.p202a_sexo, 1.2f, "getSexo");
		tcP202A.addHeaderProperty(R.string.p202a_parentesco, 2, "getParentesco");
		tcP202A.addHeaderProperty(R.string.p202a_codigo_panel, 2, "codpanel");
		//tcP202A.filter("p201");
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(tcP202A.getTableView()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		List<PersonaPanelEntity> lista = hogarService.findPersonasPanel(hogar.getVivienda().getConglomerado().getCodigo(), hogar.getVivienda().getCodigo());		
		tcP202A.setData(lista);					
		registerForContextMenu(tcP202A.getListView());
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
			if (view.equals(tcP202A.getListView())) {
				PersonaPanelEntity p = (PersonaPanelEntity) info.targetView.getTag();
				listener.onSelectedPersonaPanel(p,null);
				dismiss();
			}
		} catch(Exception e) {
			listener.getCuestionarioContext().manejarExcepcion(e);
		}
		
	}

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		if (!getUserVisibleHint())
			return false;		
		return super.onContextItemSelected(item);
	}
}
