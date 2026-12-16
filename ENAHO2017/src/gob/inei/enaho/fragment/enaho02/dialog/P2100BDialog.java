package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho02.AbstractCap2100Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2100;
import gob.inei.enaho.model.entity.CAMPOENA02_PRODUCTO;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.util.List;

import util.form.CuestionarioContext;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class P2100BDialog
extends DialogFragmentComponentWithoutXML
{
	private final AbstractCap2100Fragment fragmento;
	
	TableComponentEnaho1 tcP2003B;
	public SpinnerField spnP301B2_nivel;
	public SpinnerField spnP301B2_tipo;
	protected Cap200Entity miembro;
	public Hogar hogar;
	
	
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	public P2100BDialog(AbstractCap2100Fragment fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
			
	@Override
	protected void buildFields() throws Exception {			
		tcP2003B = new TableComponentEnaho1(getActivity(), this, false);
		tcP2003B.size(500, 750).dataColumHeight(50).headerHeight(60).headerTextSize(19);
		tcP2003B.addHeaderProperty(R.string.campoena02_cap_2300b_codigo, 0.6f, "concatcod");
		tcP2003B.addHeaderProperty(R.string.campoena02_cap_2300b_descripcion, 2, "descripcion");
		tcP2003B.filter("descripcion");
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(tcP2003B.getTableView()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		hogar = a.getHogar();
		miembro = a.getMiembro();
		List<CAMPOENA02_PRODUCTO> lista = enaho02Service.listaProductosAgricola();		
		tcP2003B.setData(lista);
		registerForContextMenu(tcP2003B.getListView());
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return true;
	}
		
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		try {
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;			
			if (view.equals(tcP2003B.getListView())) {
				CAMPOENA02_PRODUCTO p = (CAMPOENA02_PRODUCTO) info.targetView.getTag();
				List<CAMPOENA02_CAP_2100> lista =enaho02Service.findValorCap2100Producto(hogar, miembro.p201,p.concatcod);
				if (!lista.isEmpty() && !p.concatcod.equals("1399") && !p.concatcod.equals("1299") && !p.concatcod.equals("1199") && !p.concatcod.equals("1699"))
					  cc.mostrarMensaje("Este producto ya fue elegido");
				else {
					fragmento.onSelectedArbolPanel(p.concatcod, p.descripcion.trim());
					dismiss();
				}				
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