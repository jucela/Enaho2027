package gob.inei.enaho.fragment.consistencia;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho01.dialog.P601ADialog;
import gob.inei.enaho.model.domain.reporte.ConsumoPerCapitaEntity;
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
import java.util.ArrayList;
import java.util.List;

import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class ConsistenciaConsumoPerCapitaFragment 
extends AbstractConsistenciaBalance {
	
	private LabelComponent lbTotPersonas;
	private LabelComponent lbTotMiembros;
	private LabelComponent lbTotNoMiembros;

	private TableComponentEnaho1 tcReporte;
	private UbigeoService ubigeoService;
	private MarcoService service;
	
	@FieldAnnotation(orderIndex = 1)
	public SpinnerField spnODEI;
	@FieldAnnotation(orderIndex = 2)
	public SpinnerField spnMES;
	@FieldAnnotation(orderIndex = 3)
	public SpinnerField spnPERIODO;
	@FieldAnnotation(orderIndex = 4)	
	public SpinnerField spnCONGLOMERADO;
	@FieldAnnotation(orderIndex = 5)
	public SpinnerField spnVIVIENDA;
	@FieldAnnotation(orderIndex = 6)	
	public SpinnerField spnHOGAR;
	
	private LabelComponent lblTitulo;

	private MarcoService marcoService = AppContext.getServices().getMarcoService();
	
	public ConsistenciaConsumoPerCapitaFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	@Override
	protected void construirListado() {
		spnODEI = this.getSpnODEI();
		spnMES = this.getSpnMES();
		spnPERIODO = this.getSpnPERIODO();
		spnCONGLOMERADO = this.getSpnCONGLOMERADO();
		spnVIVIENDA = this.getSpnVIVIENDA();
		spnHOGAR = this.getSpnHOGAR();
		titulo = this.getTitulo();
		lblTitulo = this.getLblTitulo();
		lbTotPersonas = new LabelComponent(this.getActivity())
		.negrita().textSize(16);
		
		lbTotMiembros = new LabelComponent(this.getActivity())
		.negrita().textSize(16);
		
		lbTotNoMiembros = new LabelComponent(this.getActivity())
		.negrita().textSize(16);
		
		tcReporte = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(370, 1250)
				.dataColumHeight(45).headerHeight(65).headerTextSize(16));
		
		tcReporte.addHeader(R.string.r_nro, 0.05f);
		tcReporte.addHeader(R.string.r_codigo, 0.1f, ALIGN.LEFT);
		tcReporte.addHeader(R.string.r_producto, 0.55f, ALIGN.LEFT);
		tcReporte.addHeader(R.string.r_obtuvieron, 0.2f, ALIGN.CENTER);
		tcReporte.addHeader(R.string.r_consumo_comprado, 0.2f, ALIGN.RIGHT);
		tcReporte.addHeader(R.string.r_consumo_obtenido, 0.2f, ALIGN.RIGHT);
		
		lblTitulo.text("Productos que exceden el Consumo Percápita del Hogar");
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
	protected void createUI(LinearLayout form) {		
		LinearLayout lyLeyenda = new LinearLayout(getActivity());
		lyLeyenda.addView(lbTotPersonas);	
		lyLeyenda.addView(lbTotMiembros);
		lyLeyenda.addView(lbTotNoMiembros);
		LinearLayout qListado = createQuestionSection(lyLeyenda, tcReporte.getTableView());		
		form.addView(qListado);
	}
	
	@Override
	public String getTitulo() {
		return "Productos que exceden el Consumo Percápita del Hogar";
	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
		PeriodoEntity periodo, ConglomeradoEntity conglomerado, ViviendaEntity vivienda, HogarEntity hogar) throws SQLException {
		llenarTabla(conglomerado.conglome, vivienda.vivienda, hogar.hogar_orden);
		registerForContextMenu(tcReporte.getListView());
	}
	
	public void llenarTabla(String conglomerado, String vivienda, String hogar) throws SQLException {		
		List<Integer> personas = marcoService.getPersonas(conglomerado, vivienda, hogar);
		lbTotPersonas.text("Total Personas: "+personas.get(0));
		lbTotMiembros.text("( Total Miembros: "+personas.get(1)+"  ,   Total No Miembros: "+personas.get(2)+" )");
		List<ConsumoPerCapitaEntity> lista = marcoService.findConsumoPercapita(conglomerado, vivienda, hogar);
		List<ConsumoPerCapitaEntity> listaFinal = new ArrayList<ConsumoPerCapitaEntity>();
		Integer i = 1;
		Double cantidadCom = 0.0;
		Double cantidadObt = 0.0;
		Double consumoPercapitaCom = 0.0;
		Double consumoPercapitaObt = 0.0;
		for (ConsumoPerCapitaEntity item: lista){
			cantidadCom = cantidad(item.getP601b1(), item.getP601b2().doubleValue())*item.getEquiB();
			cantidadObt = cantidad(item.getP601d1(), item.getP601d2().doubleValue())*item.getEquiD();
			if (personas.get(0) > 0) {
				consumoPercapitaCom = cantidadCom/personas.get(0);
				consumoPercapitaObt = cantidadObt/personas.get(0);
			}
			if (perCapita(item.getProducto(), consumoPercapitaCom) || perCapita(item.getProducto(), consumoPercapitaObt) ) {
				item.setNumero(i);
				item.setConsumoPercapita(round(consumoPercapitaCom,2));
				item.setObtenidoPercapita(round(consumoPercapitaObt,2));
				String temp = "";
				if (item.getP601a1()!=null && !item.getP601a1().equals("0")) temp = temp + item.getP601a1() +" ";
				if (item.getP601a2()!=null && !item.getP601a2().equals("0")) temp = temp + item.getP601a2() +" "; 
				if (item.getP601a3()!=null && !item.getP601a3().equals("0")) temp = temp + item.getP601a3() +" ";
				if (item.getP601a4()!=null && !item.getP601a4().equals("0")) temp = temp + item.getP601a4() +" ";
				if (item.getP601a5()!=null && !item.getP601a5().equals("0")) temp = temp + item.getP601a5() +" ";
				if (item.getP601a6()!=null && !item.getP601a6().equals("0")) temp = temp + item.getP601a6() +" ";
				if (item.getP601a7()!=null && !item.getP601a7().equals("0")) temp = temp + item.getP601a7();
				item.setP601a1(temp);
				++i;
				listaFinal.add(item);
			}
		}
		tcReporte.setData(listaFinal, "numero","p601a", "descripcion","p601a1","consumoPercapita","obtenidoPercapita");
	}
	
	public Double cantidad(Integer frecuencia, Double cantidad) {
		Double resultado = 0.0;
		switch (frecuencia) {
			case 1: resultado = cantidad; break;
			case 2: resultado = cantidad/2.0; break;
			case 3: resultado = cantidad/7.0; break;
			case 4: resultado = cantidad/15.0; break;
			case 5: resultado = cantidad/30.0; break;
			case 6: resultado = cantidad/60.0; break;
			case 7: resultado = cantidad/90.0; break;
			case 8: resultado = cantidad/180.0; break;
			case 9: resultado = cantidad*0.29; break;
			case 10: resultado = cantidad*0.43; break;
			case 11: resultado = cantidad*0.57; break;
			case 12: resultado = cantidad/360.0; break;
			default: break;
		}	
		return resultado; 
	}
	
	public Boolean perCapita(Integer codigo, Double cantidad) {
		Boolean resultado = false;
		switch (codigo) {
			case 1: resultado = (cantidad > 151.0); break;
			case 2: resultado = (cantidad > 247.0); break;
			case 3: resultado = (cantidad > 347.0); break;
			case 4: resultado = (cantidad > 351.0); break;
			case 5: resultado = (cantidad > 633.0); break;
			case 6: resultado = (cantidad > 219.0); break;
			case 7: resultado = (cantidad > 97.0); break;
			case 8: resultado = (cantidad > 165.0); break;
			case 9: resultado = (cantidad > 182.0); break;
			case 10: resultado = (cantidad > 89.0); break;
			
			case 11: resultado = (cantidad > 66.0); break;
			case 12: resultado = (cantidad > 43.0); break;
			case 13: resultado = (cantidad > 49.0); break;
			case 14: resultado = (cantidad > 68.0); break;
			case 15: resultado = (cantidad > 384.0); break;
			case 16: resultado = (cantidad > 154.0); break;
			case 17: resultado = (cantidad > 91.0); break;
			case 18: resultado = (cantidad > 79.0); break;
			case 19: resultado = (cantidad > 122.0); break;
			case 20: resultado = (cantidad > 224.0); break;
			
			case 21: resultado = (cantidad > 33.0); break;
			case 22: resultado = (cantidad > 72.0); break;
			case 23: resultado = (cantidad > 64.0); break;
			case 24: resultado = (cantidad > 57.0); break;
			case 25: resultado = (cantidad > 35.0); break;
			case 26: resultado = (cantidad > 25.0); break;
			case 27: resultado = (cantidad > 139.0); break;
			case 28: resultado = (cantidad > 64.0); break;
			case 29: resultado = (cantidad > 63.0); break;
			case 30: resultado = (cantidad > 65.0); break;			
			
			case 31: resultado = (cantidad > 168.0); break;
			case 32: resultado = (cantidad > 143.0); break;
			case 33: resultado = (cantidad > 111.0); break;
			case 34: resultado = (cantidad > 159.0); break;
			case 35: resultado = (cantidad > 226.0); break;
			case 36: resultado = (cantidad > 452.0); break;
			case 37: resultado = (cantidad > 208.0); break;
			case 38: resultado = (cantidad > 83.0); break;
			case 39: resultado = (cantidad > 302.0); break;
			case 40: resultado = (cantidad > 527.0); break;
			
			case 41: resultado = (cantidad > 282.0); break;
			case 42: resultado = (cantidad > 54.0); break;
			case 43: resultado = (cantidad > 88.0); break;
			case 44: resultado = (cantidad > 293.0); break;
			case 45: resultado = (cantidad > 261.0); break;
			case 46: resultado = (cantidad > 628.0); break;
			case 47: resultado = (cantidad > 945.0); break;
			case 48: resultado = (cantidad > 529.0); break;
			case 49: resultado = (cantidad > 686.0); break;
			case 50: resultado = (cantidad > 529.0); break;
			
			default: break;
		}	
		return resultado; 
	}

	/*
	@Override	
	public void cargarDatosOrThrow() throws Exception {
		try {
			SharedPreferences sp = Preferencias.leerPreferencias(getActivity());			
			sVivienda.setSelectionKey(sp.getString(Preferencias.VIVIENDA, null));
			llenarTabla(sp.getString(Preferencias.CONGLOMERADO, null), sp.getString(Preferencias.VIVIENDA, null), (String)sHogar.getSelectedItemKey());
			registerForContextMenu(tcReporte.getListView());
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	*/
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
		P601ADialog d = new P601ADialog(codigo, ConsistenciaConsumoPerCapitaFragment.this);
		return d;
	}
	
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
	public Integer getPaginaAnterior() throws Exception {
		return null;
	}	

	@Override
	public void cargarDatos() {
		// TODO Auto-generated method stub
		
	}
		
}
