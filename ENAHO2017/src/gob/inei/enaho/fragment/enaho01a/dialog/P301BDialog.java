package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho01a.Cap300Fragment_001_P300A;
import gob.inei.enaho.model.entity.NivelSuperior;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;

import java.util.List;
import java.util.Locale;

import util.form.respuesta.listener.OnCambioValor1Listener;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class P301BDialog
extends DialogFragmentComponentWithoutXML
{
	private final Cap300Fragment_001_P300A fragmento;
	
	TableComponentEnaho1 tcP301B;
	public SpinnerField spnP301B2_nivel;	
	private SpinnerFieldInput inP301B2_nivel;
	public SpinnerField spnP301B2_tipo;
	private SpinnerFieldInput inP301B2_tipo;
	
	private Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	public P301BDialog(Cap300Fragment_001_P300A fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
			
	@Override
	protected void buildFields() throws Exception {
		
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				
				String spnP301A_nivel = fragmento.spnP301A.getValue().toString().substring(0,2);
				String sTipo = spnP301B2_tipo.getValue().toString().substring(0,1);
				String sNivel = spnP301B2_nivel.getValue().toString().substring(0,1);
				if (!sNivel.equals("6")) {
					sNivel = inP301B2_nivel.getValor();
				}
				if (spnP301A_nivel.equals("06")) {
					sTipo = inP301B2_tipo.getValor();
				}
				//String sTipo = inP301B2_tipo.getValor();
				
				if(!sNivel.isEmpty() && !sTipo.isEmpty()) {								
					List<NivelSuperior> lista = enaho01AService.findNivelSuperiorByNivelTipo(sNivel,sTipo);
					tcP301B.setData(lista);					
					registerForContextMenu(tcP301B.getListView());
				}
			}
		};
		
		spnP301B2_nivel=EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		inP301B2_nivel = new SpinnerFieldInput(spnP301B2_nivel);
		
		String spnP301A_nivel = fragmento.spnP301A.getValue().toString().substring(0,2);
		
		spnP301B2_tipo=EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		inP301B2_tipo = new SpinnerFieldInput(spnP301B2_tipo);
		
		tcP301B = new TableComponentEnaho1(getActivity(), this, false);
		tcP301B.size(600, 750).dataColumHeight(85).headerHeight(65).headerTextSize(19);
		tcP301B.addHeaderProperty(R.string.campoena01a_p301b_c1, 2, "entidad");
		tcP301B.addHeaderProperty(R.string.campoena01a_p301b_c2, 1, "getLocalidad");
		tcP301B.addHeaderProperty(R.string.campoena01a_p301b_c3, 1, "codi");
		tcP301B.filter("entidad");
		
		String spnP301D_nivel = fragmento.spnP301D.getValue().toString().substring(0,1);
		
		if (spnP301A_nivel.equals("06")) {
			inP301B2_nivel.agregar("", "--NIVEL--")
			.agregar("4", "Inst. Sup. Tecnológico")
			.agregar("5", "Inst. Sup. Pedagógico")
			.agregar("6", "Universidad")
			.agregar("7", "Inst. Sup. Formación Artística")
			.setOnCambioValorListener(listener)
			;
			
			inP301B2_tipo.agregar("", "--TIPO--")
			.agregar("1", "Estatal")
			.agregar("2", "No estatal")
			.setOnCambioValorListener(listener)
			;
			
		}
		
		if (spnP301A_nivel.equals("07") || spnP301A_nivel.equals("08") ) {
			inP301B2_nivel.agregar("", "--NIVEL--")
			.agregar("4", "Inst. Sup. Tecnológico")
			.agregar("5", "Inst. Sup. Pedagógico")
			.agregar("7", "Inst. Sup. Formación Artística")
			.setOnCambioValorListener(listener)
			;
			
			if (spnP301D_nivel.equals("1")) {
				inP301B2_tipo.agregar("", "1. Estatal")
				.setOnCambioValorListener(listener)
				;
			}
			if (spnP301D_nivel.equals("2")) {
				inP301B2_tipo.agregar("", "2. No estatal")
				.setOnCambioValorListener(listener)
				;
			}
			
		}
		
		if ((spnP301A_nivel.equals("09") || spnP301A_nivel.equals("10")) && spnP301D_nivel.equals("1")) {
			inP301B2_nivel
			.agregar("", "6. Universidad");
			inP301B2_tipo.agregar("", "1. Estatal");
										
			List<NivelSuperior> lista = enaho01AService.findNivelSuperiorByNivelTipo("6","1");
			tcP301B.setData(lista);					
			registerForContextMenu(tcP301B.getListView());
		}
		if ((spnP301A_nivel.equals("09") || spnP301A_nivel.equals("10")) && spnP301D_nivel.equals("2")) {
			inP301B2_nivel
			.agregar("", "6. Universidad");
			inP301B2_tipo.agregar("", "2. No estatal");
											
			List<NivelSuperior> lista = enaho01AService.findNivelSuperiorByNivelTipo("6","2");
			tcP301B.setData(lista);					
			registerForContextMenu(tcP301B.getListView());
		}
		//if (spnP301A_nivel.equals("11")) {
		if (spnP301A_nivel.equals("13") || spnP301A_nivel.equals("14")) {
			if (spnP301D_nivel.equals("1")) {
				inP301B2_nivel
				.agregar("", "6. Universidad");
				inP301B2_tipo.agregar("", "1. Estatal");
				
				List<NivelSuperior> lista = enaho01AService.findNivelSuperiorByNivelTipo("6","1");
				tcP301B.setData(lista);					
				registerForContextMenu(tcP301B.getListView());
			}
			if (spnP301D_nivel.equals("2")) {
				inP301B2_nivel
				.agregar("", "6. Universidad");
				inP301B2_tipo.agregar("", "--TIPO--")
				.agregar("1", "Estatal")
				.agregar("2", "No estatal")
				.setOnCambioValorListener(listener)
				;
			}
			
		}
		
		
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(spnP301B2_nivel,spnP301B2_tipo,tcP301B.getTableView()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
				
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return true;
	}
		
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		
		try {
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;			
			if (view.equals(tcP301B.getListView())) {
				NivelSuperior cs = (NivelSuperior) info.targetView.getTag();				
				fragmento.inP301B2.setValor(cs.codi);
				fragmento.inP301B1.setValor(cs.getNombre().toUpperCase(Locale.getDefault()));				
				//fragmento.inP301B1.requestFocus();
				dismiss();
			}
		} catch(Exception e) {
			fragmento.getCuestionarioContext().manejarExcepcion(e);
		}
	}

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		if (!getUserVisibleHint())
			return false;		
		return super.onContextItemSelected(item);
	}
}
