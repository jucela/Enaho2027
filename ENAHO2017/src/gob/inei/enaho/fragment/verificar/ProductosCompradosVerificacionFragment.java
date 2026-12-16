package gob.inei.enaho.fragment.verificar;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.domain.reporte.PreciosExtremosHogarEntity;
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

public class ProductosCompradosVerificacionFragment 
extends AbstractVerificacionFragment {
		
	private TableComponentEnaho1 tcCobertura;
	
	public List<PreciosExtremosHogarEntity> lista;
	
	private MarcoService marcoService = AppContext.getServices().getMarcoService();
	
	public ProductosCompradosVerificacionFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	private static final int COLOR_CELDA = R.color.celeste_claro;
	private static final int COLOR_CELDA_WHITE = R.color.WhiteSmoke;
	private static final int COLOR_TEXTO = R.color.blue;
	private static final int COLOR_TEXTO_BLACK = R.color.black;
	
	protected void construirListado() {
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		String cong = sp.getString(Preferencias.CONGLOMERADO, null);
		getLblTitulo().text("REPORTE DE VERIFICACION DE OTROS PRODUCTOS COMPRADOS - "+cong);
		
		tcCobertura = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,true).size(540, 1350)
				.dataColumHeight(65).headerHeight(65).headerTextSize(16));		
		//tcCobertura.addHeader(R.string.pc_conglome, 0.8f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pc_vivienda, 0.3f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pc_hogar, 0.3f, ALIGN.LEFT);		
		tcCobertura.addHeader(R.string.ott_grupo, 0.35f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.r_descripcion, 2.0f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.r_frecuencia, 0.7f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.r_cantidad, 0.5f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.r_unidad, 0.5f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.r_monto, 0.5f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.r_precio, 0.5f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.r_donde, 0.5f, ALIGN.LEFT);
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
		lista = marcoService.findProductosCompradosbyConglome(cong);
		tcCobertura.setData(lista, "vivienda","hogar","getGrupo","descripcion","frecuencia", "cantidad","unidad","monto","precio","donde");		
		registerForContextMenu(tcCobertura.getListView());
		Integer ii=0;
		for (PreciosExtremosHogarEntity item:lista) {				
			if (item.codigo!=null && item.grupo!=null &&  !(item.grupo.isEmpty()) && (!item.grupo.equals(item.codigo.substring(0, 2)))) tcCobertura.setCellColor(ii, -1, COLOR_CELDA, true, 16, COLOR_TEXTO);
			else tcCobertura.setCellColor(ii, -1, COLOR_CELDA_WHITE, false, 16, COLOR_TEXTO_BLACK);
			ii++;
		}
		//tcCobertura.setData(lista, "vivienda","hogar","descripcion","frecuencia", "cantidad","unidad","monto","precio","donde");
		//registerForContextMenu(tcCobertura.getListView());
	}

	@Override
	public void cargarDatos() {
	}
	
	protected void abrirDialog(PreciosExtremosHogarEntity producto) {		
		FragmentManager fm = getFragmentManager();
		DialogFragmentComponentWithoutXML dialogo = crearDialog(producto);
		dialogo.setParent(this);
		dialogo.setTitulo("Modificar Producto Comprado");
		dialogo.show(fm, "dialogTag");
	}
	
	
	protected DialogFragmentComponentWithoutXML crearDialog(PreciosExtremosHogarEntity producto) {
		ProductosCompradosDialog d = new ProductosCompradosDialog(ProductosCompradosVerificacionFragment.this);
		d.setProducto(producto);
		return d;
	}
	
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);			
		menu.add(0, 1, 1, "Editar Descripción del Producto Comprado");	
	}	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();			
			if (item.getGroupId() == 0) {											
				final PreciosExtremosHogarEntity e = (PreciosExtremosHogarEntity) info.targetView.getTag();				
				if (e.tabla.equals("Otros")) {
				switch (item.getItemId()) {
				case 1:					
					abrirDialog(e);
					break;	
				case 2:	
					break;	
				}
				}
			}			
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	
}
