package gob.inei.enaho.fragment.cobertura;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.consistencia.AbstractConsistenciaPreciosExt;
import gob.inei.enaho.model.domain.reporte.PreciosExtremosHogarEntity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.List;

import android.content.SharedPreferences;
import android.widget.LinearLayout;

public class ReporteExtremosFragment 
extends AbstractConsistenciaPreciosExt {
	
	@FieldAnnotation(orderIndex = 1)
	public SpinnerField spnODEI;
	@FieldAnnotation(orderIndex = 2)
	public SpinnerField spnMES;
	@FieldAnnotation(orderIndex = 3)
	public SpinnerField spnPERIODO;
	@FieldAnnotation(orderIndex = 4)	
	public SpinnerField spnCONGLOMERADO;	
	
	private TableComponentEnaho1 tcPreciosExtremos;	
	private UbigeoService ubigeoService;
	private MarcoService marcoService = AppContext.getServices().getMarcoService();	
	
	public ReporteExtremosFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	protected void construirListado() {
		
		spnODEI = this.getSpnODEI();
		spnMES = this.getSpnMES();
		spnPERIODO = this.getSpnPERIODO();
		spnCONGLOMERADO = this.getSpnCONGLOMERADO();		
		
		tcPreciosExtremos = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 1250)
				.dataColumHeight(45).headerHeight(55).headerTextSize(16));
		
		tcPreciosExtremos.addHeader(R.string.r_codigo, 0.1f, ALIGN.LEFT);
		tcPreciosExtremos.addHeader(R.string.r_vivienda, 0.1f, ALIGN.LEFT);
		tcPreciosExtremos.addHeader(R.string.r_hogar, 0.1f, ALIGN.LEFT);		
		tcPreciosExtremos.addHeader(R.string.r_descripcion, 0.35f, ALIGN.LEFT);		
		tcPreciosExtremos.addHeader(R.string.r_frecuencia, 0.15f, ALIGN.LEFT);
		tcPreciosExtremos.addHeader(R.string.r_cantidad, 0.15f, ALIGN.RIGHT);
		tcPreciosExtremos.addHeader(R.string.r_unidad, 0.15f, ALIGN.CENTER);
		tcPreciosExtremos.addHeader(R.string.r_monto, 0.1f, ALIGN.RIGHT);
		tcPreciosExtremos.addHeader(R.string.r_precio, 0.1f, ALIGN.RIGHT);
		tcPreciosExtremos.addHeader(R.string.r_donde, 0.1f, ALIGN.RIGHT);		
	}

	public void onConglomeradoChangeValue(FieldComponent component) {
		super.onConglomeradoChangeValue(component);
	}
	
	public void onComboChangeValue(FieldComponent component) throws SQLException {
		super.onComboChangeValue(component);		
	}
	
	@Override
	protected void createUI(LinearLayout form) {		

		LinearLayout qListado = createQuestionSection(tcPreciosExtremos.getTableView());
		form.addView(qListado);
	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
			PeriodoEntity periodo, ConglomeradoEntity conglomerado) throws SQLException {		
		
		//SETEANDO DATA
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		String od = sp.getString(Preferencias.ODEI, null);
		List<PreciosExtremosHogarEntity> listaPrecios = marcoService.findPreciosExtremosbyConglome(conglomerado.conglome, od);
		tcPreciosExtremos.setData(listaPrecios,"codigo","vivienda","hogar", "descripcion","frecuencia", "cantidad","unidad","monto","precio","donde");		
		
	}

	@Override
	public void cargarDatos() {
				
	}

	public UbigeoService getUbigeoService() {
		if (ubigeoService == null) {
			ubigeoService = AppContext.getServices().getUbigeoService();
		}
		return ubigeoService;
	}
	
}
