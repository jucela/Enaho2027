package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.enaho.fragment.enaho02.Cap2700Fragment_001;
import gob.inei.enaho.model.entity.CAMPOENA02_DETALLECALCULO;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.util.List;

import util.form.respuesta.Input1;
import android.widget.LinearLayout;

public class Cap2700BDialog
extends AbstractP2700BDialog
{	
	public Cap2700BDialog(Cap2700Fragment_001 fragmento,Input1 inex,String total_semillas) {
		super(fragmento,inex,total_semillas);		
	}
	
	
	@Override
	protected void buildFields() throws Exception {
		super.buildFields();			
				
		//f.setRequeridoInicial(true);
	}
	
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		miembro = ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();
		invalor2100.setValor(total_semillas);
		List<CAMPOENA02_DETALLECALCULO> lista = enaho02Service.findDetalleCalculo(miembro, "2700", "1", 1);
		if (lista.size()!=0) {
			invalor.setValor(lista.get(0).getiCantidad().toString());
		}
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		
		
		contenedor.addView(createQuestionSection(0, grid2700.component()));
		//contenedor.addView(createQuestionSection(0, ));		
		//contenedor.addView(createQuestionSection(0, gridResultado.component()));		
		//lyprincipal = contenedor;
	}
	
	
}
