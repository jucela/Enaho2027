package gob.inei.enaho.fragment.verificar;

import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.service.PersonalService;
import gob.inei.enaho2027.R;
import android.content.SharedPreferences;
import android.widget.LinearLayout;

public class CaratulaVerificacionFragment 
extends AbstractVerificacionFragment {
		
	private TableComponentEnaho1 tcCobertura;
	
	
	private PersonalService personalService = AppContext.getServices().getPersonalService();
	
	public CaratulaVerificacionFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	protected void construirListado() {
		getLblTitulo().text("VERIFICAR LITERALES");
		
		tcCobertura = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 1200)
				.dataColumHeight(65).headerHeight(65).headerTextSize(19));
		tcCobertura.addHeader(R.string.pr_id, 0.5f);
		//tcCobertura.addHeader(R.string.pr_usuario, 1.2f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_actividad, 1.2f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_conglome, 1.0f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_vivienda, 0.6f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_fecha, 1.0f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_hora, 0.6f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_fechafin, 1.0f, ALIGN.LEFT);
		tcCobertura.addHeader(R.string.pr_horafin, 0.6f, ALIGN.LEFT);
		//tcCobertura.addHeader(R.string.pr_resultado, 0.5f, ALIGN.CENTER);
		tcCobertura.addHeader(R.string.pr_observacion, 1.2f, ALIGN.LEFT);
		
	}	
	
	@Override
	protected void createUI(LinearLayout form) {		
		//LinearLayout qListado = createQuestionSection(tcCobertura.getTableView());
		//form.addView(qListado);
		
		form.addView(createQuestionSection(
				createQuestionLabel(R.string.vl_p1)
				,createQuestionLabel(R.string.vl_instrucciones)
				,createQuestionLabel(R.string.vl_instrucciones_1)
				,createQuestionLabel(R.string.vl_instrucciones_2)
				,createQuestionLabel(R.string.vl_instrucciones_3)
				));
	}
	

	@Override
	public void cargarDatos() {
		
	}
	
	@Override
	public boolean grabar() {
		SharedPreferences sp = Preferencias.leerPreferencias(this.getActivity());
		String cong = sp.getString(Preferencias.CONGLOMERADO, null);
		if(cong==null) {
			getCuestionarioContext().mostrarMensaje("Primero debe seleccionar un conglomerado en el Marco de viviendas");
			return false;
		}
		return true;
	}
	
	
	
}
