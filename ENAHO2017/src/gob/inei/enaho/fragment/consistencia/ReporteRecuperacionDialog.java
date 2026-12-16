package gob.inei.enaho.fragment.consistencia;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.domain.reporte.CoberturaRecuperacionEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.List;

import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.View;
import android.widget.LinearLayout;

public class ReporteRecuperacionDialog
extends DialogFragmentComponentWithoutXML
{
		
	GrupoInputImpl grid01;
	GridComponentEnaho gridIntercambio;
	
	public SpinnerField spnTraslado; 
	SpinnerFieldInput inTraslado;
	
	public LabelComponent txtActual;
	
	public TextField txtPersona;
	Input1 inPersona;
			
	Formulario f;
	
	public String conglomerado;
	public String vivienda;
	public String hogar;
	public String odei;
	public String mes;
	public String periodo;

	public LabelComponent lblConglomerado;
	public LabelComponent lblVivienda;	
	private TableComponentEnaho1 tcCobertura;	
		
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public MarcoService marcoService = AppContext.getServices().getMarcoService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	public ReporteRecuperacionDialog() {
		
	}
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
			}
		});
		
		tcCobertura = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(),this,false).size(480, 3200)
				.dataColumHeight(45).headerHeight(55).headerTextSize(16));
		
		tcCobertura.addHeader(R.string.r_hogar, 1f, ALIGN.CENTER);
		tcCobertura.addHeader(R.string.r_res_ini, 1f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_res_fin, 1f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap200, 1.8f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap300, 1.6f, ALIGN.RIGHT);		
		tcCobertura.addHeader(R.string.r_cap400, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap500, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap601No, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap601Omi, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap602No, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap602Omi, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap602aNo, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap602aOmi, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap603No, 1.6f, ALIGN.CENTER);
		tcCobertura.addHeader(R.string.r_cap603Omi, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap604No, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap604Omi, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap605No, 1.6f, ALIGN.CENTER);
		tcCobertura.addHeader(R.string.r_cap605Omi, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap606No, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap606Omi, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap606dNo, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap606dOmi, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap607No, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap607Omi, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap609No, 1.6f, ALIGN.CENTER);
		tcCobertura.addHeader(R.string.r_cap609Omi, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap610No, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap610Omi, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap611No, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap611Omi, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap612No, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap612Omi, 1.6f, ALIGN.RIGHT);
		tcCobertura.addHeader(R.string.r_cap559, 1.5f, ALIGN.RIGHT);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(0,tcCobertura.getTableView()));
	}
	
	public void cargarTabla(String conglomerado, String vivienda, String hogar) throws SQLException {		
		List<CoberturaRecuperacionEntity> cobertura = null;
		cobertura = marcoService.findCoberturaRecuperacion(conglomerado, vivienda);		
		tcCobertura.setData(cobertura,"hogar", "resini", "resfin", "cap200", "cap300", "cap400", "cap500", "no601", "omisos601", "no602", 
				"omisos602", "no602a", "omisos602a", "no603", "omisos603", "no604", "omisos604", "no605", "omisos605", "no606", "omisos606",
				"no606d", "omisos606d", "no607", "omisos607", "no609", "omisos609", "no610", "omisos610", "no611", "omisos611", "no612", 
				"omisos612", "c559");
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		try {			
			cargarTabla(conglomerado, vivienda, hogar);
			ButtonComponent btnAceptar = getBtnAceptar();
			btnAceptar.setVisibility(View.GONE);			
			ButtonComponent btnCancelar = getBtnCancelar();
			btnCancelar.setText("Salir");			
		} catch (SQLException e) {	
			e.printStackTrace();
		}
	}	
	
	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		super.onCerrar();
	}

	public String getConglomerado() {
		return conglomerado;
	}

	public void setConglomerado(String conglomerado) {
		this.conglomerado = conglomerado;
	}

	public String getVivienda() {
		return vivienda;
	}

	public void setVivienda(String vivienda) {
		this.vivienda = vivienda;
	}

	public String getOdei() {
		return odei;
	}

	public void setOdei(String odei) {
		this.odei = odei;
	}

	public String getMes() {
		return mes;
	}

	public void setMes(String mes) {
		this.mes = mes;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public String getHogar() {
		return hogar;
	}

	public void setHogar(String hogar) {
		this.hogar = hogar;
	}	
	
}