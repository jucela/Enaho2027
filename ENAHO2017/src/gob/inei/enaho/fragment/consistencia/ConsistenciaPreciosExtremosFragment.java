package gob.inei.enaho.fragment.consistencia;

import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.domain.reporte.PreciosExtremosHogarEntity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho2027.R;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.List;

import android.content.SharedPreferences;
import android.widget.LinearLayout;

public class ConsistenciaPreciosExtremosFragment 
extends AbstractConsistenciaFragment {
	
	private LabelComponent lbTotPersonas;
	private LabelComponent lbTotMiembros;
	private LabelComponent lbTotNoMiembros;
	
	private TableComponentEnaho1 tcPreciosExtremos;
	private UbigeoService ubigeoService;
	private MarcoService service;

	private MarcoService marcoService = AppContext.getServices().getMarcoService();
	
	public ConsistenciaPreciosExtremosFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	@Override
	protected void buildFields() {
		super.buildFields();		
		lbTotPersonas = new LabelComponent(this.getActivity())
		.negrita().textSize(16);
		
		lbTotMiembros = new LabelComponent(this.getActivity())
		.negrita().textSize(16);
		
		lbTotNoMiembros = new LabelComponent(this.getActivity())
		.negrita().textSize(16);
		
		tcPreciosExtremos = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 1250)
				.dataColumHeight(45).headerHeight(65).headerTextSize(16));
		
		tcPreciosExtremos.addHeader(R.string.r_codigo, 0.1f, ALIGN.LEFT);
		tcPreciosExtremos.addHeader(R.string.r_descripcion, 0.4f, ALIGN.LEFT);		
		tcPreciosExtremos.addHeader(R.string.r_frecuencia, 0.2f, ALIGN.LEFT);
		tcPreciosExtremos.addHeader(R.string.r_cantidad, 0.15f, ALIGN.RIGHT);
		tcPreciosExtremos.addHeader(R.string.r_unidad, 0.15f, ALIGN.CENTER);
		tcPreciosExtremos.addHeader(R.string.r_monto, 0.1f, ALIGN.RIGHT);
		tcPreciosExtremos.addHeader(R.string.r_precio, 0.1f, ALIGN.RIGHT);
		tcPreciosExtremos.addHeader(R.string.r_donde, 0.1f, ALIGN.RIGHT);
	}

	public void onConglomeradoChangeValue(FieldComponent component) throws SQLException {
		super.onConglomeradoChangeValue(component);
	}
	
	public void onViviendaChangeValue(FieldComponent component) throws SQLException {
		super.onViviendaChangeValue(component);
	}
	
	public void onHogarChangeValue(FieldComponent component) throws SQLException {
		super.onHogarChangeValue(component);
	}
	
	public void onComboChangeValue(FieldComponent component) throws SQLException {
		super.onComboChangeValue(component);
		try {
			llenarTabla("000000", "00", "00");
		} catch (SQLException e) {	
			e.printStackTrace();
		}
	}
	
	@Override
	protected void limpiarListado() throws SQLException {
		try {
			llenarTabla("000000", "00", "00");
		} catch (SQLException e) {	
			e.printStackTrace();
		}
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		LinearLayout qTitulo = createQuestionSection(lblTitulo);
		lblTitulo.text("Relación de precios extremos");
		LinearLayout combos = createQuestionSection(0,grid1.component());
		contenedor.addView(qTitulo);
		contenedor.addView(combos);
		LinearLayout lyLeyenda = new LinearLayout(getActivity());
		lyLeyenda.addView(lbTotPersonas);
		lyLeyenda.addView(lbTotMiembros);
		lyLeyenda.addView(lbTotNoMiembros);				
		LinearLayout qListado = createQuestionSection(tcPreciosExtremos.getTableView());
		contenedor.addView(qListado);
	}
	
	@Override
	public String getTitulo() {
		return "Relación de precios extremos";
	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
		PeriodoEntity periodo, ConglomeradoEntity conglomerado, ViviendaEntity vivienda, HogarEntity hogar) throws SQLException {
		llenarTabla(conglomerado.conglome, vivienda.vivienda, hogar.hogar_orden);
	}
	
	public void llenarTabla(String conglomerado, String vivienda, String hogar) throws SQLException {
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		String odei = sp.getString(Preferencias.ODEI, null);
		if (!conglomerado.equals("000000")) {
			List<PreciosExtremosHogarEntity> listaPrecios = marcoService.findPreciosExtremosbyHogar(conglomerado, vivienda, hogar, odei);
			tcPreciosExtremos.setData(listaPrecios,"codigo", "descripcion","frecuencia", "cantidad","unidad","monto","precio","donde");
		}
		
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		try {
			SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
			sVivienda.setSelectionKey(sp.getString(Preferencias.VIVIENDA, null));			
			llenarTabla(sp.getString(Preferencias.CONGLOMERADO, null), sp.getString(Preferencias.VIVIENDA, null), "1");
			//registerForContextMenu(tcPreciosExtremos.getListView());
		} catch (SQLException e) {	
			e.printStackTrace();
		}
	}
/*	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);				
		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;		
		ConsumoPerCapitaEntity producto = (ConsumoPerCapitaEntity) info.targetView.getTag();
		abrirDialog(producto.p601a, producto.descripcion);
	}
	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();			
			if (item.getGroupId() == 0) {											
				final ConsumoPerCapitaEntity e = (ConsumoPerCapitaEntity) info.targetView.getTag();				
				switch (item.getItemId()) {
				case 1:					
					abrirDialog(e.p601a, e.descripcion);					
					break;	
				case 2:	
					break;	
				}
			}			
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	
	protected void abrirDialog(String codigo, String descripcion) {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentItem dialogo = crearDialog(codigo);
		dialogo.setParent(this);
		dialogo.setTitulo(codigo+". "+descripcion);
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentItem crearDialog(String codigo) {
		P601ADialog d = new P601ADialog(codigo, ConsistenciaPreciosExtremosFragment.this);
		return d;
	}
*/	
	public MarcoService getService() {
		if (service == null) {
			service = AppContext.getServices().getMarcoService();
		}
		return service;
	}

	public UbigeoService getUbigeoService() {
		if (ubigeoService == null) {
			ubigeoService = AppContext.getServices().getUbigeoService();
		}
		return ubigeoService;
	}
	
	public static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException();
	    BigDecimal bd = new BigDecimal(value);
	    bd = bd.setScale(places, RoundingMode.HALF_UP);
	    return bd.doubleValue();
	}	
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return true;
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {
		return true;
	}
		
}
