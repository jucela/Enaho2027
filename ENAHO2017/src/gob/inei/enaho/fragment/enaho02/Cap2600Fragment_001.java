package gob.inei.enaho.fragment.enaho02;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.enaho02.dialog.Cap2600ADialog;
import gob.inei.enaho.fragment.enaho02.dialog.Cap2600BusqSubProdDialog;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2600;
import gob.inei.enaho.model.entity.CAMPOENA02_PRODUCTO;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.form.respuesta.RegistroImpl;

import java.sql.SQLException;
import java.util.List;

import android.view.Gravity;
import android.widget.LinearLayout;

public class Cap2600Fragment_001
extends AbstractCap2600Fragment<CAMPOENA02_CAP_2600>
{
	
	private static final String FRAGMENTO = "02_2600_1";
	private RegistroImpl rlt;

	public HogarService hogarService = AppContext.getServices().getHogarService();
	protected Cap2000Entity cap2000;

	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 2600";
	}

	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
	}

	@Override
	protected List<CAMPOENA02_CAP_2600> findCap2600ProductoEntity(Cap2000Entity cap2000) throws SQLException {
		return enaho02Service.findCap2600ProductoEntity(cap2000);
	}
	
	@Override
	protected void eliminarCapProducto(Cap2000Entity cap2000, String codigo) throws Exception {
		
		enaho02Service.eliminarCap2600Producto(cap2000, codigo);
		enaho02Service.deleteCalculos(hogar, miembro.p201, "2600", codigo);
		
		Integer maxCod = enaho02Service.findMaxNumeroPersonaCap2600(hogar, miembro.p201);
		Integer icambio = Integer.valueOf(codigo);
		
		for (int i = icambio+1; i <= maxCod; i++) {
			enaho02Service.updateOrdenarCap2600PersonaHogar(hogar, miembro.p201, i);
			enaho02Service.updateOrdenCalculos2(hogar, miembro.p201, "2600", i);
		}
	}
	
	@Override
	protected DialogFragmentComponentWithoutXML crearBusquedaDialog() {
		Cap2600BusqSubProdDialog dialogo = new Cap2600BusqSubProdDialog(this);
		
		return dialogo;
	}	
	
	@Override
	protected DialogFragmentComponentWithoutXML crearP2600SubproductoDialog(String codigoRenglon,CAMPOENA02_CAP_2600 cap2600) {
		Cap2600ADialog dialogo = new Cap2600ADialog();
		dialogo.setCap2600(cap2600);
		dialogo.setP2600A(codigoRenglon);
		dialogo.setFragmento(this);
		dialogo.setProdqueso(prodqueso);
		dialogo.setProdmantequilla(prodmantequilla);
		return dialogo;
	}
	
	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		super.cargarDatosOrThrow();
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		
		contenedor.addView(createQuestionSection(lblTitulo));
		
		ly2600_subtit = new LinearLayout(getActivity()) ;
		ly2600_subtit.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena02_cap_2600_subtit));
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2600p0, rgP2600));
		contenedor.addView(ly2600_subtit);
		LabelComponent lbl = new LabelComponent(getActivity()).size(altoComponente, 480).negrita().centrar().colorFondo(R.color.celesteclarito);
		lbl.setText("Total Suproductos Pecuarios S/.: ");
		
		LinearLayout ly = createLy(LinearLayout.HORIZONTAL,Gravity.CENTER, lbl,lblTotalSubproductos);		
		contenedor.addView(ly2600_tabla = createQuestionSection(0, gridsubproducto.component(), btnAgregarProducto, tabla.getTableView(),ly));
	}

	@Override
	protected void abrirP5BDialog(String codigo,String nombre,CAMPOENA02_CAP_2600 cap2600) {		
		super.abrirP5BDialog(codigo,nombre,cap2600);
	}
	
	public void cargarBusqueda(CAMPOENA02_PRODUCTO subpro) throws Exception {
		this.subpro = subpro;
		
		if (subpro.concatcod.equals("4299") || subpro.concatcod.equals("4199")) {
			inSubproducto.setValor("");
			getCuestionarioContext().mostrarMensaje("Escriba el subproducto Otro Pecuario");
			txtSubproducto.readOnly(false);
		} else inSubproducto.setValor(subpro.descripcion.toString());		

	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho02(miembro, "2600", "01", this);
	}

	@Override
	protected void onDespuesGuardar() throws SQLException {
		hogarService.guadarLogTiempo(rlt);
	}	
}