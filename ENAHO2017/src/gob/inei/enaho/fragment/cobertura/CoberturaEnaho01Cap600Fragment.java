package gob.inei.enaho.fragment.cobertura;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.entity.CoberturaEna01AProductosEntity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.List;

import android.widget.LinearLayout;

public class CoberturaEnaho01Cap600Fragment 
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
//	private TableComponentEnaho tcMarco;	

//	private HogarService hogarService = AppContext.getServices().getHogarService();
//	private ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	
	
	public CoberturaEnaho01Cap600Fragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	protected void construirListado() {
		getLblTitulo().text("Cobertura de ENAHO.01 - CAPITULO 600");
		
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
		
		tcMarco = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 1100)
				.dataColumHeight(65).headerHeight(65).headerTextSize(16));
		
		tcMarco.addHeader(R.string.m_nro_vivienda, 0.8f);
		tcMarco.addHeader(R.string.m_seleccion_vivienda, 0.8f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_hogar, 0.8f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_resultado, 1.0f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_reemplazo, 1.0f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_601_1, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_601_2, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_601ok, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_estado, 1.0f, ALIGN.LEFT);
		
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
		
		/*LinearLayout ly = new LinearLayout(getActivity());
		ly.addView(tcMarco.getTableView());
		LayoutParams params = new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT);
		params.gravity= Gravity.CENTER;
		
		ly.setLayoutParams(params);*/
		
		LinearLayout qListado = createQuestionSection(lyLeyenda, tcMarco.getTableView());
		form.addView(qListado);
	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
			PeriodoEntity periodo, ConglomeradoEntity conglomerado) throws SQLException {
					
		
		if(conglomerado!=null) {			
			lbEstrato.text("ESTRATO: "+ (conglomerado.estrato==null?"":conglomerado.estrato) );
			lbTipoSeleccion.text("TIPO SELECCION: "+ (conglomerado.tiposeleccion!=null?conglomerado.tiposeleccion:""));
		
		List<CoberturaEna01AProductosEntity> lista = hogarService.findCoberturaEnaho01AProductos(odei.cododei, mes.codigo, periodo.periodo,conglomerado.conglome);
		tcMarco.setData(lista, "nrovivienda","vivienda", "hogar","resfin","nroreemplazo","p601_1","p601_2",
					"p601ok","estado"); //,"tot");
		}
		
		//SETEANDO DATA
		
		registerForContextMenu(tcMarco.getListView());
	}
		


	@Override
	public void cargarDatos() {
		
	}

	
	
}
