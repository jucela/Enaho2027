package gob.inei.enaho.fragment.enaho01.dialog;

import java.util.List;

import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho01.Cap601RecuperacionFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CategoriaProductoEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

public class P601_R2Dialog
extends DialogFragmentComponentWithoutXML
{
	private final Cap601RecuperacionFragment fragmento;
	
	TableComponentEnaho1 tabla;
	public Hogar hogar;
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	
	public P601_R2Dialog(Cap601RecuperacionFragment fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
			
	@Override
	protected void buildFields() throws Exception {			
		tabla = new TableComponentEnaho1(getActivity(), this, false);
		tabla.size(500, 750).dataColumHeight(50).headerHeight(60).headerTextSize(19);
		tabla.addHeaderProperty(R.string.campoena02_cap_2300b_codigo, 0.6f, "codigo");
		tabla.addHeaderProperty(R.string.campoena02_cap_2300b_descripcion, 2, "descripcion");
		tabla.filter("descripcion");
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(tabla.getTableView()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		hogar = a.getHogar();
				
		List<CategoriaProductoEntity> lista = hogarService.findProductosP601_R2ParaSeleccionar(hogar);		
		tabla.setData(lista);
		registerForContextMenu(tabla.getListView());
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return true;
	}
		
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
//		CuestionarioContext cc = (CuestionarioContext) getActivity();
		try {
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;			
			if (view.equals(tabla.getListView())) {
				CategoriaProductoEntity c = (CategoriaProductoEntity) info.targetView.getTag();
//				List<CAMPOENA02_CAP_2100> lista =enaho02Service.findValorCap2100Producto(hogar, miembro.p201,p.concatcod);
//				if (!lista.isEmpty() && !p.concatcod.equals("1399") && !p.concatcod.equals("1299") && !p.concatcod.equals("1199") && !p.concatcod.equals("1699"))
//					  cc.mostrarMensaje("Este producto ya fue elegido");
//				else {
//					fragmento.onSelectedArbolPanel(p.concatcod, p.descripcion.trim());
//					dismiss();
//				}
				
				fragmento.onP601_R2DialogSeleccionado(c);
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