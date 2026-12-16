package gob.inei.enaho.dnce.components.widgets;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.model.entity.UbigeoEntity;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.util.List;

import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class BuscarDistritoDialog
extends DialogFragmentComponentWithoutXML
{
	GridComponentEnaho tblDistrito;
	TableComponentEnaho1 tcDistritos;
	ButtonComponent btnBuscar;
	private UbigeoService ubigeoService = AppContext.getServices().getUbigeoService();
	
	public TextField txtDistrito;	
	
	private final UbigeoComponent ubigeoComponent;
	
	public BuscarDistritoDialog(UbigeoComponent ubigeoComponent) {
		this.ubigeoComponent = ubigeoComponent;
		this.setParent(ubigeoComponent.getFragment());
	}
			
	@Override
	protected void buildFields() throws Exception {
		
		tblDistrito = new GridComponentEnaho(this.getActivity(), 2);		
		txtDistrito = tblDistrito.agregarTextField(altoComponente,250).soloTexto();
		
		btnBuscar = new ButtonComponent(getActivity());
		btnBuscar.setSize(300, altoComponente);
		btnBuscar.setText("Buscar Distrito");
		btnBuscar.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				String texto = txtDistrito.getText().toString();
				List<UbigeoEntity> lista = ubigeoService.findByDistrito(texto);		
				tcDistritos.setData(lista);
			}
		});
		tblDistrito.addComponent(btnBuscar);
		
		tcDistritos = new TableComponentEnaho1(getActivity(), this, false);
		tcDistritos.size(600, 750).dataColumHeight(85).headerHeight(65).headerTextSize(19);
		
		tcDistritos.addHeaderProperty(R.string.p22_ubigeo, 1, "ubigeo");
		tcDistritos.addHeaderProperty(R.string.p22_departamento, 2, "departamento");
		tcDistritos.addHeaderProperty(R.string.p22_provincia, 2, "provincia");		
		tcDistritos.addHeaderProperty(R.string.p22_distrito, 2, "distrito");
		//tcP202A.filter("distrito");
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(txtDistrito, btnBuscar));
		contenedor.addView(createQuestionSection(tcDistritos.getTableView()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		List<UbigeoEntity> lista = ubigeoService.findByDistrito("Lima");		
		tcDistritos.setData(lista);					
		registerForContextMenu(tcDistritos.getListView());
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
			if (view.equals(tcDistritos.getListView())) {
				UbigeoEntity u = (UbigeoEntity) info.targetView.getTag();
				ubigeoComponent.onSelectedUbigeo(u);
				dismiss();
			}
		} catch(Exception e) {
			manejarExcepcion(e);
		}
		
	}

}
