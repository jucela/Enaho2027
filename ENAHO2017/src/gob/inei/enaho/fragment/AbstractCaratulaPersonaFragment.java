package gob.inei.enaho.fragment;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.sql.SQLException;

import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public abstract class AbstractCaratulaPersonaFragment 
extends FragmentFormEnaho {
	
	private TableComponentEnaho1 tcMiembros;
	public ButtonComponent btnExportar01a;
	
	@Override
	protected void buildFields() throws Exception {
		tcMiembros = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 1000)
				.dataColumHeight(65).headerHeight(65).headerTextSize(19));
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(tcMiembros.getTableView()));
		try {
			contenedor.addView(createQuestionSection(0, Gravity.CENTER, LinearLayout.HORIZONTAL,
					btnExportar01a));	
		} catch (Exception e) {

		}
		
	}
	
	@Override
	public void cargarDatosOrThrow() throws Exception {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		Hogar hogar = a.getHogar();
				 				
		cargarTablaMiembros(hogar,tcMiembros);
		
		//Activa el menu que sale al mantener un click prolongado una fila
		registerForContextMenu(tcMiembros.getListView());
	}
	
	protected abstract void cargarTablaMiembros(Hogar hogar, TableComponentEnaho1 tcMiembros) throws SQLException;
	
	@Override
	public boolean grabarOrThrow() throws Exception {		
		return false;
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return false;
	}
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
				
		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;		
		Cap200Entity miembro = (Cap200Entity) info.targetView.getTag();	
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		a.setMiembro(miembro);		
		
		//menu.add(0, 0, 1, "Seleccionar miembro "+miembro.p201);
		abrirMenu(menu,a);		
	}
	
	protected abstract void abrirMenu(ContextMenu menu, CuestionarioFragmentActivity a);

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())//para evitar que se ejecute  al seleccionar otro MenuItem de otro menu contextual
				return false;
					
			if (item.getGroupId() == 0) {
				
				//AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item
				//		.getMenuInfo();
				//Cap200Entity miembro = (Cap200Entity) info.targetView.getTag();
//				CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
				
//				switch (item.getItemId()) {
//				case 0:
//					a.irMenuEnaho01A();
//					break;			
//				}
			}
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	
//	@Override
//	public String getSubtitulo() {
//		return getSubtituloHogar();
//	}
	
	@Override
	public void abrirObservaciones() {
		//getActivityParent().abrirObservacionesEnaho01(getActivityParent().getHogar(), "000", "1", this);
	}

	public TableComponentEnaho1 getTcMiembros() {
		return tcMiembros;
	}
	
	@Override
	public final Integer getPaginaAnterior() throws Exception {
		return null;
	}
}
