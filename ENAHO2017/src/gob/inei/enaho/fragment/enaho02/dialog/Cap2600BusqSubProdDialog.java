package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho02.Cap2600Fragment_001;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_PRODUCTO;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.sql.SQLException;
import java.util.List;

import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class Cap2600BusqSubProdDialog extends DialogFragmentComponentWithoutXML
{
	private String p2600a;

	public TableComponentEnaho1 tabla;
	
	Formulario f;
	private Hogar hogar;
	protected Cap200Entity miembro;
	//private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	Cap2600Fragment_001 fragmento;
	
	
	
	public Cap2600BusqSubProdDialog(Cap2600Fragment_001 fragmento) {
		super();
		this.fragmento=fragmento;
	}

	@Override
	protected void buildFields() throws Exception {
		
        CuestionarioContext cc = (CuestionarioContext) getActivity();
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
			/*	reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("P2600A", p2600a);
				enaho02Service.guardarCap2000A(reg); */
			}
		});
		//B
		
		
		tabla = new TableComponentEnaho1(getActivity(), this, true)		
		//.addHeaderProperty(R.string.NRO, 1, "getCodigo")		
		.addHeaderProperty(R.string.campoena02_cap_2600p1_producto, 1, "getDescripcion")
		;
		tabla.filter("getDescripcion");
		
		
		tabla.size(400,750);
		//////////////////////////
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(0,tabla.getTableView()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro =  ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();
		/*
		CAMPOENA02_CAP_2600 e = enaho02Service.findCap2600PersonaEntityById(hogar,miembro.p201,p2600a);
		UtilDNCE.entityToFormulario(e, f);*/
		cargarTabla();
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;			
			if (view.equals(tabla.getListView())) {
			/*	UbigeoEntity u = (UbigeoEntity) info.targetView.getTag();
				ubigeoComponent.onSelectedUbigeo(u); */
				CAMPOENA02_PRODUCTO p = (CAMPOENA02_PRODUCTO) info.targetView.getTag();
				fragmento.cargarBusqueda(p);
				
				dismiss();
			}
		} catch(Exception e) {
			manejarExcepcion(e);
		}
		
	}
	
	public final void cargarTabla() throws SQLException {
		List<CAMPOENA02_PRODUCTO> productos = enaho02Service.listasubProductosPecuarios();
				   
		//Collections.sort(personas, decending(getComparator(NAME_SORT, ID_SORT)));		
		tabla.setData(productos);
		registerForContextMenu(tabla.getListView());
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();		
	}
	
	@Override
	protected void onCerrar() throws Exception {
		
		super.onCerrar();
	}
	
}