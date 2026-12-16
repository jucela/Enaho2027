package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.fragment.enaho02.AbstractCap2200Fragment;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2200;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import android.view.View;
import android.widget.LinearLayout;

public class Cap2200ProdDialog extends AbstractCap2200ProdDialog
{
	public Cap2200ProdDialog(AbstractCap2200Fragment fragmento) {
		super(fragmento);
		// TODO Auto-generated constructor stub
	}

	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	@Override
	protected void buildFields() throws Exception {

		super.buildFields();
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2200p1, grid1.component()));
		grid1.getFila(3).setVisibility(View.GONE);
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2200p2, grid2.component()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro =  ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();
		CAMPOENA02_CAP_2200 e = enaho02Service.findCap2200PersonaEntityById(hogar,miembro.p201,p2200a);
		if(e!=null) {
			inOtro.setValor(enaho02Service.findDescripcionOtrosProductoById(miembro, "2200", p2200a));
		}
		UtilDNCE.entityToFormulario(e, f);
		
		String s22001b = e.p22001b == null ? "" : e.p22001b;
		if(!s22001b.isEmpty() && !enArray(s22001b) && !s22001b.equalsIgnoreCase("Otro") ) {		
			inP1B.setValor("Otro");
			inOtroUnidad.setValor(s22001b);
		}	
	}
	
	
}