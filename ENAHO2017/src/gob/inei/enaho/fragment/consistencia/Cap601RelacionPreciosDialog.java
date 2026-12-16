package gob.inei.enaho.fragment.consistencia;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho01.dialog.P601ADialog;
import gob.inei.enaho.model.domain.reporte.PreciosExtremosHogarEntity;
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
import android.content.SharedPreferences;
import android.support.v4.app.FragmentManager;
import android.util.Log;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class Cap601RelacionPreciosDialog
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
	private TableComponentEnaho1 tcPreciosExtremos;	
		
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public MarcoService marcoService = AppContext.getServices().getMarcoService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	public Cap601RelacionPreciosDialog() {
		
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
		
		tcPreciosExtremos = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(),this,true).size(500, 1250)
				.dataColumHeight(45).headerHeight(65).headerTextSize(16));
		
		tcPreciosExtremos.addHeader(R.string.r_codigo, 0.5f, ALIGN.LEFT);
		tcPreciosExtremos.addHeader(R.string.r_descripcion, 2.0f, ALIGN.LEFT);		
		tcPreciosExtremos.addHeader(R.string.r_frecuencia, 1.0f, ALIGN.LEFT);
		tcPreciosExtremos.addHeader(R.string.r_cantidad, 0.75f, ALIGN.RIGHT);
		tcPreciosExtremos.addHeader(R.string.r_unidad, 0.75f, ALIGN.CENTER);
		tcPreciosExtremos.addHeader(R.string.r_monto, 0.5f, ALIGN.RIGHT);
		tcPreciosExtremos.addHeader(R.string.r_precio, 0.5f, ALIGN.RIGHT);
		tcPreciosExtremos.addHeader(R.string.r_donde, 0.5f, ALIGN.RIGHT);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(0,tcPreciosExtremos.getTableView()));
	}
	
	public void cargarTabla(String conglomerado, String vivienda, String hogar) throws SQLException {
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		List<PreciosExtremosHogarEntity> listaPrecios = null;
		if (odei == null) {
			String odei2 = sp.getString(Preferencias.ODEI, null);
			listaPrecios = marcoService.findPreciosExtremosbyHogar(conglomerado, vivienda, hogar, odei2);
		} else {
			listaPrecios = marcoService.findPreciosExtremosbyHogar(conglomerado, vivienda, hogar, odei);
		}
		tcPreciosExtremos.setData(listaPrecios,"codigo", "descripcion","frecuencia", "cantidad","unidad","monto","precio","donde");
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		try {
			SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());			
			Log.d("conglome", "conglome: "+sp.getString(Preferencias.VIVIENDA,null));
			if (vivienda == null) cargarTabla(sp.getString(Preferencias.CONGLOMERADO, null), sp.getString(Preferencias.VIVIENDA, null), sp.getString(Preferencias.HOGAR, null));
				else  cargarTabla(conglomerado, vivienda, hogar);
			ButtonComponent btnAceptar = getBtnAceptar();
			btnAceptar.setVisibility(View.GONE);			
			ButtonComponent btnCancelar = getBtnCancelar();
			btnCancelar.setText("Salir");
			registerForContextMenu(tcPreciosExtremos.getListView());
		} catch (SQLException e) {	
			e.printStackTrace();
		}
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);				
		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;		
		PreciosExtremosHogarEntity producto = (PreciosExtremosHogarEntity) info.targetView.getTag();
		abrirDialog(producto.codigo, producto.descripcion);
	}
	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();			
			if (item.getGroupId() == 0) {											
				final PreciosExtremosHogarEntity e = (PreciosExtremosHogarEntity) info.targetView.getTag();				
				switch (item.getItemId()) {
				case 1:					
					abrirDialog(e.codigo, e.descripcion);					
					break;	
				case 2:	
					break;	
				}
			}			
		}
		catch(Exception e) {
			//this.getCuestionarioContext().manejarExcepcion(e);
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
		P601ADialog d = new P601ADialog(codigo, Cap601RelacionPreciosDialog.this);
		return d;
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