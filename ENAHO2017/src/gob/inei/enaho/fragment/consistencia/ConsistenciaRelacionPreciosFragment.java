package gob.inei.enaho.fragment.consistencia;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.model.entity.RelacionPrecioEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.sql.SQLException;
import java.util.List;

import android.widget.LinearLayout;

public class ConsistenciaRelacionPreciosFragment 
extends AbstractConsistenciaFragment {
	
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
	private Hogar hogar;
	
	public ConsistenciaRelacionPreciosFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	@Override
	protected void buildFields() {
		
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
		
		tcMarco = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 1800)
				.dataColumHeight(65).headerHeight(65).headerTextSize(19));

		tcMarco.addHeader(R.string.m_conglomerado,1.1f,ALIGN.CENTER);
		tcMarco.addHeader(R.string.m_vivienda, 0.8f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_hogar, 0.8f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601a, 1.0f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601b, 1.0f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601a1t, 0.9f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601a2t, 0.9f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601a3t, 0.9f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601a4t, 0.9f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601a5t, 0.9f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601a6t, 0.9f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601a7t, 0.9f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601b1, 3.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601b2, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601b3, 2.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601b4, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601c, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601d1t, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601d2t, 0.7f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.p601d3t, 0.7f, ALIGN.LEFT);		
		tcMarco.addHeader(R.string.precio, 1.0f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.c_estado, 1.1f, ALIGN.LEFT);
				
	}

	public void onConglomeradoChangeValue(FieldComponent component) throws SQLException {
		super.onConglomeradoChangeValue(component);
	}
	
	public void onComboChangeValue(FieldComponent component) throws SQLException {
		super.onComboChangeValue(component);		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		LinearLayout lyLeyenda = new LinearLayout(getActivity());
		lyLeyenda.addView(lbEstrato);
		lyLeyenda.addView(new LabelComponent(this.getActivity()).text("  "));
		lyLeyenda.addView(lbTipoSeleccion);
		lyLeyenda.addView(new LabelComponent(this.getActivity()).text("  "));
		lyLeyenda.addView(lbSeleccionadasReemplazo);

		LinearLayout qListado = createQuestionSection(lyLeyenda, tcMarco.getTableView());
		contenedor.addView(qListado);
	}
	
//	@Override
//	public String getTitulo() {
//		return "Relación de precios extremos";
//	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
			PeriodoEntity periodo, ConglomeradoEntity conglomerado, ViviendaEntity vivienda, HogarEntity hogar2) throws SQLException {
				
		if(conglomerado!=null) {			
			lbEstrato.text("ESTRATO: "+ (conglomerado.estrato!=null?conglomerado.estrato:"") );
			lbTipoSeleccion.text("TIPO SELECCION: "+ (conglomerado.tiposeleccion!=null?conglomerado.tiposeleccion:""));
		}

		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());		
		this.hogar = a.getHogar();
		
		String cong = hogar.getVivienda().getConglomerado().getCodigo();
		String viv = hogar.getVivienda().getCodigo();
		String hog = hogar.getCodigoString();

		List<RelacionPrecioEntity> lista = hogarService.findPreciosHogar(odei.cododei,cong, viv,hog);
		tcMarco.setData(lista, "conglome","vivienda", "hogar","p601a","p601b","p601a1","p601a2",
				"p601a3","p601a4","p601a5","p601a6","p601a7","p601b1","p601b2","p601b3","p601b4","p601c","p601d1","p601d2","p601d3","precio","estado");

		//SETEANDO DATA
/*		List<RelacionPrecioEntity> lista = hogarService.findPrecios(odei.cododei,mes.codigo, periodo.periodo,conglomerado.conglome);
		tcMarco.setData(lista, "conglome","vivienda", "hogar","p601a","p601b","p601a1","p601a2",
				"p601a3","p601a4","p601a5","p601a6","p601a7","p601b1","p601b2","p601b3","p601b4","p601c","p601d1","p601d2","p601d3","precio","estado");
				*/
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {				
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

	@Override
	public boolean grabarSinValidar() throws Exception {
		return false;
	}
	
	
}
