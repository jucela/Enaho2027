package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho01a.Cap300Fragment_003_P310A;
import gob.inei.enaho.model.entity.CarreraMedioBasico;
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

public class P610C1Dialog
extends DialogFragmentComponentWithoutXML
{
	private final Cap300Fragment_003_P310A fragmento;
	
	private RadioGroupOtherField rgTipo;
	private TableComponentEnaho1 tcCarreras;
	
	private Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	public P610C1Dialog(Cap300Fragment_003_P310A fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
			
	@Override
	protected void buildFields() throws Exception {
		
		rgTipo = new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT);
		/*Input1 inTipo =*/ new RadioGroupOtherFieldInput(rgTipo)
		.setEtiquetarSinValor(true)
		.agregar("4", "De 1 a 2 años")
		.agregar("3", "Menor a 1 año")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {	
				if(!valor.isEmpty()) {
					List<CarreraMedioBasico> lista = enaho01AService.findCarreraMedioBasicoByNivel(valor);
					tcCarreras.setData(lista);					
					registerForContextMenu(tcCarreras.getListView());									
				}
			}
		})
		;
		
		
		tcCarreras = new TableComponentEnaho1(getActivity(), this, false);
		tcCarreras.size(400, 650).dataColumHeight(65).headerHeight(65).headerTextSize(19);
		tcCarreras.addHeaderProperty(R.string.campoena01a_p310c1_c1, 2, "nomcarrera");
		tcCarreras.addHeaderProperty(R.string.campoena01a_p310c1_c2, 1, "codcarrera");
		tcCarreras.filter("nomcarrera");
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(rgTipo,tcCarreras.getTableView()));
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
			if(view.equals(tcCarreras.getListView())) {
				CarreraMedioBasico c = (CarreraMedioBasico) info.targetView.getTag();
				fragmento.in310C12.setValor(c.codcarrera);
				fragmento.in310C11.setValor(c.getNombre().toUpperCase(Locale.getDefault()));				
				//fragmento.in310C11.requestFocus();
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
