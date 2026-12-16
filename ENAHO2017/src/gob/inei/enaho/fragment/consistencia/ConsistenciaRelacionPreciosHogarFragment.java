package gob.inei.enaho.fragment.consistencia;

import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.model.entity.RelacionPrecioEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.sql.SQLException;
import java.util.List;

import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;

public class ConsistenciaRelacionPreciosHogarFragment 
extends AbstractConsistenciaPreciosFragment {
	
	private LabelComponent lbConglomerado;
	private LabelComponent lbVivienda;
	private LabelComponent lbHogar;

	private TableComponentEnaho1 tcMarco;	
	private UbigeoService ubigeoService;
	private MarcoService service;	
	private HogarService hogarService = AppContext.getServices().getHogarService();
	private Hogar hogar;
	
	private static final int COLOR_COMPLETO = R.color.blue;
	private static final int COLOR_INCOMPLETO = R.color.red;
	private static final int COLOR_FONDO = R.color.blanco;
	
	public ConsistenciaRelacionPreciosHogarFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	protected void construirListado() {

		lbConglomerado = new LabelComponent(this.getActivity())
		.negrita().textSize(20);
		
		lbVivienda = new LabelComponent(this.getActivity())
		.negrita().textSize(20);
		
		lbHogar = new LabelComponent(this.getActivity())
		.negrita().textSize(20);
		
		tcMarco = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 1400)
				.dataColumHeight(65).headerHeight(65).headerTextSize(19));
		
		tcMarco.addHeader(R.string.rp601a, 2.8f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.rp601b, 2.1f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.rp601b1, 1.2f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.rp601b2, 1.4f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.rp601b3, 1.2f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.rp601c, 1.3f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.precio, 1.1f, ALIGN.LEFT);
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
		lyLeyenda.addView(lbConglomerado);
		lyLeyenda.addView(new LabelComponent(this.getActivity()).text("  "));
		lyLeyenda.addView(lbVivienda);
		lyLeyenda.addView(new LabelComponent(this.getActivity()).text("  "));
		lyLeyenda.addView(lbHogar);

		LinearLayout qListado = createQuestionSection(lyLeyenda, tcMarco.getTableView());
		form.addView(qListado);

		titulo="Relación de Precios (Valores extremos)";
		qCombos.setVisibility(View.GONE);
		lblTitulo.text(titulo);

	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
			PeriodoEntity periodo, ConglomeradoEntity conglomerado) throws SQLException {
		
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());		
		this.hogar = a.getHogar();
		
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		
//		String cong = hogar.getVivienda().getConglomerado().getCodigo();
//		String viv = hogar.getVivienda().getCodigo();
//		String hog = hogar.getCodigoString();
		
		String cong = sp.getString(Preferencias.CONGLOMERADO, null);
		String viv = sp.getString(Preferencias.VIVIENDA, null);
		String hog = hogar.getCodigoString();
		

		lbConglomerado.text("CONGLOMERADO: "+ cong );
		lbVivienda.text("VIVIENDA: "+ viv);
		lbHogar.text("HOGAR: "+ hog);
		
		List<RelacionPrecioEntity> lista = hogarService.findPreciosHogar(odei.cododei,cong, viv,hog);
		tcMarco.setData(lista,"getProducto",
				"p601b1","p601b2","p601b3","p601b4","p601c","precio","estado");

		int i=0;
		for(RelacionPrecioEntity rpe : lista) {
			int color =0;
			if(rpe.estado.equals("Ok.")) {
				color = COLOR_COMPLETO;
			}
			else {
				color = COLOR_INCOMPLETO;
			}			
					
			tcMarco.setCellColor(i++, -1, COLOR_FONDO , true, 16, color);
		
		}
		
		
	}

	@Override
	public void cargarDatos() {
				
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
	public Integer getPaginaAnterior() throws Exception {
		return null;
	}	
	
}
