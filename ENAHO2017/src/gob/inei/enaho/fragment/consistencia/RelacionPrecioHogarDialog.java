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
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.RelacionPrecioEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.util.List;

import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.View;
import android.widget.LinearLayout;

public class RelacionPrecioHogarDialog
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
	private Hogar hogar;
	
	public String conglomerado;
	public String vivienda;
	public String odei;
	public String mes;
	public String periodo;

	public LabelComponent lblConglomerado;
	public LabelComponent lblVivienda;
	
	private TableComponentEnaho1 tcMarco;	
	private static final int COLOR_COMPLETO = R.color.blue;
	private static final int COLOR_INCOMPLETO = R.color.red;
	private static final int COLOR_FONDO = R.color.blanco;
	
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public MarcoService marcoService = AppContext.getServices().getMarcoService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	public RelacionPrecioHogarDialog() {
		
	}
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				
				//reg.agregar("P201", cActual.p201);
				//reg.agregar("P201_ORDEN", inNuevo.getValor());
						
			}
		});
		
		tcMarco = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(500, 1400)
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
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		
		contenedor.addView(createQuestionSection(0,tcMarco.getTableView()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
			

		ButtonComponent btnAceptar = getBtnAceptar();
		btnAceptar.setVisibility(View.GONE);
		
		ButtonComponent btnCancelar = getBtnCancelar();
		btnCancelar.setText("Salir");
		
		
		List<RelacionPrecioEntity> lista = hogarService.findPreciosHogar(odei,conglomerado, vivienda,hogar.getCodigoString());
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
}