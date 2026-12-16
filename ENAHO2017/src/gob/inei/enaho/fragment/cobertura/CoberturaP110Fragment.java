package gob.inei.enaho.fragment.cobertura;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.entity.CoberturaP110;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.List;

import android.widget.LinearLayout;

public class CoberturaP110Fragment 
extends AbstractCoberturaFragment {
		
private TableComponentEnaho1 tcCobertura;
	
	@FieldAnnotation(orderIndex = 1)
	public SpinnerField spnODEI;
	@FieldAnnotation(orderIndex = 2)
	public SpinnerField spnMES;
	@FieldAnnotation(orderIndex = 3)
	public SpinnerField spnPERIODO;
	@FieldAnnotation(orderIndex = 4)	
	public SpinnerField spnCONGLOMERADO;

	private HogarService hogarService = AppContext.getServices().getHogarService();	
	
	public CoberturaP110Fragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	protected void construirListado() {
		getLblTitulo().text("Cobertura de P110");
		
		spnODEI = this.getSpnODEI();
		spnMES = this.getSpnMES();
		spnPERIODO = this.getSpnPERIODO();
		spnCONGLOMERADO = this.getSpnCONGLOMERADO();
		
		tcCobertura = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 900)
				.dataColumHeight(65).headerHeight(65).headerTextSize(16));
		tcCobertura.addHeader(R.string.m_conglo, 1.5f);
		tcCobertura.addHeader(R.string.m_p110, 1.0f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.m_totalp110, 1.0f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.m_porcentp110, 1.0f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.m_total, 1.0f, ALIGN.RIGHT);			
		
	}

	public void onConglomeradoChangeValue(FieldComponent component) {
		super.onConglomeradoChangeValue(component);
	}
	
	public void onComboChangeValue(FieldComponent component) throws SQLException {
		super.onComboChangeValue(component);		
	}
	
	@Override
	protected void createUI(LinearLayout form) {		
		LinearLayout qListado = createQuestionSection(tcCobertura.getTableView());
		form.addView(qListado);
	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
			PeriodoEntity periodo, ConglomeradoEntity conglomerado) throws SQLException {		
		List<CoberturaP110> lista = hogarService.findCoberturaP110(conglomerado.conglome);
		tcCobertura.setData(lista, "conglome","p110", "totalp110","porcentp110","total");
		registerForContextMenu(tcCobertura.getListView());	
	}

	@Override
	public void cargarDatos() {
	}
	
}
