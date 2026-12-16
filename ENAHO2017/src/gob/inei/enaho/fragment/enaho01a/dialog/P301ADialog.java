package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho01a.Cap300Fragment_001_P300A;
import gob.inei.enaho.model.entity.CarreraSuperior;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;

import java.util.List;
import java.util.Locale;

import util.form.respuesta.Input1;
import util.form.respuesta.listener.OnCambioValor1Listener;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class P301ADialog
extends DialogFragmentComponentWithoutXML
{
	private final Cap300Fragment_001_P300A fragmento;
	
	public SpinnerField spnP301A2_nivel;
	Input1 inP301A2_nivel;
	TableComponentEnaho1 tcP301A;
	
	private Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	
	
	public P301ADialog(Cap300Fragment_001_P300A fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
			
	@Override
	protected void buildFields() throws Exception {
		
		spnP301A2_nivel=EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		String spnP301A_nivel = fragmento.spnP301A.getValue().toString().substring(0,2);
		
		
		tcP301A = new TableComponentEnaho1(getActivity(), this, false);
		tcP301A.size(600, 590).dataColumHeight(65).headerHeight(65).headerTextSize(19);
		tcP301A.addHeaderProperty(R.string.campoena01a_p301a_c1, 2, "nomcarrera");
		tcP301A.addHeaderProperty(R.string.campoena01a_p301a_c2, 1, "codcarrera");
		tcP301A.filter("nomcarrera");
		
		
		if (spnP301A_nivel.equals("06")) {
			inP301A2_nivel = new SpinnerFieldInput(spnP301A2_nivel)
			.agregar("", "--SELECCIONE NIVEL--")
			.agregar("1", "Sup. No Universitario")
			.agregar("2", "Sup. Universitario")
			.setOnCambioValorListener(new OnCambioValor1Listener() {
				@Override
				public void onCambioValor(String valor) throws Exception {
					String sNivel = inP301A2_nivel.getValor();
					CarreraSuperior.NivelEducativo nivel = null;
					if(sNivel.equals("1"))
						nivel = CarreraSuperior.NivelEducativo.SUPERIOR_NO_UNIVERSITARIO;
					else if(sNivel.equals("2"))
						nivel = CarreraSuperior.NivelEducativo.SUPERIOR_UNIVERSITARIO;
					if(nivel!=null) {
						List<CarreraSuperior> lista = enaho01AService.findCarreraSuperiorByNivel(nivel);
						tcP301A.setData(lista);
						registerForContextMenu(tcP301A.getListView());
					}
				}
			})
			;
		}
		
		
		if (spnP301A_nivel.equals("07") || spnP301A_nivel.equals("08") ) {
			inP301A2_nivel = new SpinnerFieldInput(spnP301A2_nivel)
			.agregar("", "1. Sup. No Universitario");

			CarreraSuperior.NivelEducativo nivel = null;
			nivel = CarreraSuperior.NivelEducativo.SUPERIOR_NO_UNIVERSITARIO;
			if(nivel!=null) {
				List<CarreraSuperior> lista = enaho01AService.findCarreraSuperiorByNivel(nivel);
				tcP301A.setData(lista);					
				registerForContextMenu(tcP301A.getListView());
			}
			
		}
		//if (spnP301A_nivel.equals("09") || spnP301A_nivel.equals("10")|| spnP301A_nivel.equals("11") ) {
		if (spnP301A_nivel.equals("09") || spnP301A_nivel.equals("10") || spnP301A_nivel.equals("13") || spnP301A_nivel.equals("14") ) {
			inP301A2_nivel = new SpinnerFieldInput(spnP301A2_nivel)
			.agregar("", "2. Sup. Universitario");
			CarreraSuperior.NivelEducativo nivel = null;
			nivel = CarreraSuperior.NivelEducativo.SUPERIOR_UNIVERSITARIO;	
			if(nivel!=null) {
				List<CarreraSuperior> lista = enaho01AService.findCarreraSuperiorByNivel(nivel);
				tcP301A.setData(lista);					
				registerForContextMenu(tcP301A.getListView());
			}
		}
		
		

		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(spnP301A2_nivel,tcP301A.getTableView()));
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
			if(view.equals(tcP301A.getListView())) {
				CarreraSuperior cs = (CarreraSuperior) info.targetView.getTag();				
				fragmento.inP301A2.setValor(cs.codcarrera);
				fragmento.inP301A1.setValor(cs.getNombre().toUpperCase(Locale.getDefault()));				
				//fragmento.inP301A1.requestFocus();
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
