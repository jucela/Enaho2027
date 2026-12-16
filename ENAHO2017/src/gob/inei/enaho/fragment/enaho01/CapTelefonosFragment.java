package gob.inei.enaho.fragment.enaho01;

import java.sql.SQLException;
import java.util.List;

import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.View;
import android.widget.AdapterView;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.AbstractCaratulaPersonaFragment;
import gob.inei.enaho.fragment.enaho01.dialog.TelefonosDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.CopiaBDService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

public class CapTelefonosFragment 
extends AbstractCaratulaPersonaFragment {	
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private CopiaBDService copiaBDService = AppContext.getServices().getCopiaBDService();
	
		
	@Override
	public String getTitulo() {
		return "ENAHO - Número de celulares";
	}
	
	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
		
		TableComponentEnaho1 tcMiembros = getTcMiembros();
		tcMiembros.addHeader(R.string.m_nro, 1f);
		tcMiembros.addHeader(R.string.m_nombres, 1f);
		tcMiembros.addHeader(R.string.m_apellidos, 1f);
		tcMiembros.addHeader(R.string.m_sexo, 1f);
		tcMiembros.addHeader(R.string.m_Edad_anhos, 1f);
		tcMiembros.addHeader(R.string.m_celular, 1f);
		tcMiembros.addHeader(R.string.m_fijo, 1f);
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		
		try {
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;			
			Cap200Entity c = (Cap200Entity) info.targetView.getTag();				
			FragmentManager fm = getFragmentManager();
			TelefonosDialog d = new TelefonosDialog();	
			d.setMiembro(c);
			d.setParent(this);
			d.setTitulo("Datos del miembro "+c.p201_orden);
			d.show(fm, "dialogTag");
		} catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
	}
	
	@Override
	protected void cargarTablaMiembros(Hogar hogar,	TableComponentEnaho1 tcMiembros) throws SQLException {
		List<Cap200Entity> lista = enaho01Service.findCap200EntityParaRecabarTelefonos(hogar); 		
		tcMiembros.setData(lista, "p201_orden","getNombres","getApellidos","getSexo","p208a","getTelefono1","getTelefono2");
		
		copiaBDService.generarEnSDExterna(getActivity());
	}	

	@Override
	protected void abrirMenu(ContextMenu menu, CuestionarioFragmentActivity a) {
//		a.irMenuEnaho01();
		a.fragmento=this;		
	}

	@Override
	public Integer getPaginaSiguiente() throws Exception {
		return null;
	}
	
}
