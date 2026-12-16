package gob.inei.enaho.fragment.cobertura;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.entity.CoberturaEna04Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.sql.SQLException;
import java.util.List;

import util.android.AndroidUtil;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;

public class CoberturaEnaho04Fragment 
extends AbstractCoberturaFragment {
	
	@FieldAnnotation(orderIndex = 1)
	public SpinnerField spnODEI;
	@FieldAnnotation(orderIndex = 2)
	public SpinnerField spnMES;
	@FieldAnnotation(orderIndex = 3)
	public SpinnerField spnPERIODO;
	@FieldAnnotation(orderIndex = 4)	
	public SpinnerField spnCONGLOMERADO;
	
	private LabelComponent lbEstrato;
	private LabelComponent lbTipoSeleccion;
	private LabelComponent lbSeleccionadasReemplazo;

	private TableComponentEnaho1 tcMarco;	
	private UbigeoService ubigeoService;
	private MarcoService service;	
	private HogarService hogarService = AppContext.getServices().getHogarService();
	private ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	
	//private HogarEntity hogarSeleccionado;
	
	private static final int COLOR_VIVIENDA_AGRUPADA1 = R.color.blanco;
	private static final int COLOR_VIVIENDA_AGRUPADA2 = R.color.celeste_claro;
	
	//private static final String NOMBRE_COLOR_VIVIENDA_SELECCIONADA = "Azul";
	private static final int COLOR_VIVIENDA_SELECCIONADA = R.color.blue;
	
	//private static final String NOMBRE_COLOR_VIVIENDA_REEMPLAZO = "Rojo";
	private static final int COLOR_VIVIENDA_REEMPLAZO = R.color.red;
	
	public CoberturaEnaho04Fragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	protected void construirListado() {
		getLblTitulo().text("Cobertura de ENAHO.04");
		
		spnODEI = this.getSpnODEI();
		spnMES = this.getSpnMES();
		spnPERIODO = this.getSpnPERIODO();
		spnCONGLOMERADO = this.getSpnCONGLOMERADO();
		
		lbEstrato = new LabelComponent(this.getActivity())
		.negrita().textSize(20);
		
		lbTipoSeleccion = new LabelComponent(this.getActivity())
		.negrita().textSize(20);
		
		lbSeleccionadasReemplazo = new LabelComponent(this.getActivity())
		.negrita().textSize(20);
		
		tcMarco = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 2500)
				.dataColumHeight(65).headerHeight(65).headerTextSize(16));
		
		tcMarco.addHeader(R.string.m_nro_vivienda, 0.8f);
		tcMarco.addHeader(R.string.m_seleccion_vivienda, 0.8f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_hogar, 0.8f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_p201, 1.0f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_actividad, 1.5f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_p202a, 1.5f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_p202b, 1.5f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_p507, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_p510a, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_p510b, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_p5117, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_p517, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_p517b, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_p517c, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_e13a, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_e13b, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_e13c, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_e20, 1.8f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_e30, 1.8f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_e40, 1.8f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_e50, 1.8f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_estado, 1.4f, ALIGN.LEFT);
		//tcMarco.addHeader(R.string.c_tot, 0.7f, ALIGN.LEFT);
		
	}

	public void onConglomeradoChangeValue(FieldComponent component) {
		super.onConglomeradoChangeValue(component);
	}
	
	public void onComboChangeValue(FieldComponent component) throws SQLException {
		super.onComboChangeValue(component);		
	}
	
	@Override
	protected void createUI(LinearLayout form) {
		
		LinearLayout lyLeyenda = new LinearLayout(getActivity());
		lyLeyenda.addView(lbEstrato);
		lyLeyenda.addView(new LabelComponent(this.getActivity()).text("  "));
		lyLeyenda.addView(lbTipoSeleccion);
		lyLeyenda.addView(new LabelComponent(this.getActivity()).text("  "));
		lyLeyenda.addView(lbSeleccionadasReemplazo);
		
		LinearLayout ly = new LinearLayout(getActivity());
		ly.addView(tcMarco.getTableView());
		LayoutParams params = new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT);
		ly.setLayoutParams(params);
		LinearLayout qListado = createQuestionSection(lyLeyenda, ly);
		form.addView(qListado);
	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
			PeriodoEntity periodo, ConglomeradoEntity conglomerado) throws SQLException {
		
		if(conglomerado!=null) {			
			lbEstrato.text("ESTRATO: "+ (conglomerado.estrato!=null?conglomerado.estrato:"") );
			lbTipoSeleccion.text("TIPO SELECCION: "+ (conglomerado.tiposeleccion!=null?conglomerado.tiposeleccion:""));
		
		List<CoberturaEna04Entity> lista = hogarService.findCoberturaEna04(odei.cododei,mes.codigo, periodo.periodo,conglomerado.conglome);
		tcMarco.setData(lista, "nrovivienda","vivienda", "hogar","p201","actividad","p202a","p202b",
					"p507","p510a","p510b","p5117","p517","p517b","p517c","e13a","e13b",	
					"e13c","e20","e30","e40","e50","estado"); //,"tot");
		}
		
		//SETEANDO DATA
		
		registerForContextMenu(tcMarco.getListView());
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {
			} catch(Exception e) {
			AndroidUtil.mostrarExcepcionEnToast(getActivity(), e);
		}
	}

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;
			
			CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
			
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item
					.getMenuInfo();
			HogarEntity h = (HogarEntity) info.targetView.getTag();

			a.setHogar(h.getHogarBean());
			
			if (item.getGroupId() == 0) {				
				switch (item.getItemId()) {
				case 0:
					irAperturarVivienda(h);
					a.cerrarActionMode();
					break;
				case 1:
					a.irAperturarHogar(h);
					a.cerrarActionMode();
					break;												
				case 99:
					a.nextFragment(FragmentoEnaho.CAP700.ordinal());
					break;			
				}
			}
			else if (item.getGroupId() == 1) {
				
				switch (item.getItemId()) {
					case 1:
						a.irMenuEnaho01();
						break;			
					case 2:
						a.nextFragment(FragmentoEnaho.C01A_CARATULA.ordinal());
						break;			
					case 3:
						a.nextFragment(FragmentoEnaho.GOBERNABILIDAD_1.ordinal());
						break;			
				}
			}
		}
		catch(Exception e) {
			AndroidUtil.mostrarExcepcionEnToast(getActivity(), e);
		}
		return super.onContextItemSelected(item);
	}



	@Override
	public void cargarDatos() {		
		((MasterActivity)getActivity()).setTitulo("Cobertura ENAHO04");
		
		//((CuestionarioFragmentActivity) parent).setTitulo(null);
		//AndroidUtil.mostrarToast(getActivity().getBaseContext(), "CARGAR DATOS");
		
		/*
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		a.setHogar(null);//Para que no recuerde el ultimo cuestionario seleccionado
		*/
//		List<CoberturaEntity> lista = null;
//		try {
//			lista = hogarService.findCobertura("1","007561");
//		} catch (SQLException e) {			
//			e.printStackTrace();
//		}
//		tcMarco.setData(lista, "conglome", "nrovivienda","vivienda", "hogar","resfin","nroreemplazo","cap100","cap200",
//				"cap602","cap602a","cap603","cap604","cap605","cap606","cap606d","cap607","cap609",	
//				"cap610","cap611","cap612","cap612a","cap700","cap710","cap800","estado");
				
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

	private void irAperturarVivienda(HogarEntity h) throws SQLException {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity()); 
		a.setHogar(h.getHogarBean());		
		
		String conglomerado = h.getHogarBean().getVivienda().getConglomerado().getCodigo();
		String vivienda = h.getHogarBean().getVivienda().getViviendaMarco().getCodigo();
		
		viviendaService.aperturarVivienda(getActivity(),conglomerado, vivienda);
		
		h.getHogarBean().getVivienda().setCodigo(vivienda);
		
		parent.nextFragment(FragmentoEnaho.APERTURA_VIVIENDA1.ordinal());
	}
/*
	@Override
	public Integer getPaginaSiguiente() throws Exception {		
		return null;
	}
*/	
	//private void irVisitas() {
	//	parent.nextFragment(CuestionarioFragmentActivity.VISITA);
	//}
	
	
	
}
