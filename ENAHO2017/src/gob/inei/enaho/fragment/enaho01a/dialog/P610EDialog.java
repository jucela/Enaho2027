package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.enaho01a.Cap300Fragment_003_P310A;
import gob.inei.enaho.model.entity.NivelMedioBasico;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho2027.R;

import java.util.List;
import java.util.Locale;

import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class P610EDialog
extends DialogFragmentComponentWithoutXML
{
	private final Cap300Fragment_003_P310A fragmento;
	
	private RadioGroupOtherField rgTipo;
	private TableComponentEnaho1 tcCarreras;
	
	GridComponentEnaho tblBuscar;
	ButtonComponent btnBuscar;
	public TextField txtNombre;	
	
	private Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	
	public P610EDialog(Cap300Fragment_003_P310A fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
			
	@Override
	protected void buildFields() throws Exception {
		
		rgTipo = new RadioGroupOtherField(this.getActivity()).size(WRAP_CONTENT,WRAP_CONTENT);
		
		tblBuscar = new GridComponentEnaho(this.getActivity(), 2);		
		txtNombre = tblBuscar.agregarTextField(altoComponente,250).soloTexto();
		
		btnBuscar = new ButtonComponent(getActivity());
		btnBuscar.setSize(300, altoComponente+20);
		btnBuscar.setText("Buscar Centro de Estudios");
		btnBuscar.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				List<NivelMedioBasico> lista = enaho01AService.findNivelMedioBasicoByCadena(txtNombre.getText().toString());		
				tcCarreras.setData(lista);
			}
		});
		
		tcCarreras = new TableComponentEnaho1(getActivity(), this, false);
		tcCarreras.size(400, 1000).dataColumHeight(80).headerHeight(85).headerTextSize(18);
		tcCarreras.addHeaderProperty(R.string.campoena01a_p301b_c1, 2, "entidad");
		tcCarreras.addHeaderProperty(R.string.campoena01a_p301b_c2, 1, "getLocalidad");
		tcCarreras.addHeaderProperty(R.string.campoena01a_p301b_c3, 1, "codi");
		//tcCarreras.filter("entidad");
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(txtNombre, btnBuscar));
		contenedor.addView(createQuestionSection(rgTipo,tcCarreras.getTableView()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		List<NivelMedioBasico> lista = enaho01AService.findNivelMedioBasicoByCadena("san m");
		tcCarreras.setData(lista);					
		registerForContextMenu(tcCarreras.getListView());	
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
				NivelMedioBasico c = (NivelMedioBasico) info.targetView.getTag();
				fragmento.in310E2.setValor(c.codi);
				fragmento.in310E1.setValor(c.getNombre().toUpperCase(Locale.getDefault()));				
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
