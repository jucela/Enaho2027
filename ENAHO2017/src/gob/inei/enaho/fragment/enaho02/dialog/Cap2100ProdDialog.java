package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.fragment.enaho02.AbstractCap2100Fragment;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2100;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import android.view.View;
import android.widget.LinearLayout;

public class Cap2100ProdDialog extends AbstractCap2100ProdDialog
{
	public Cap2100ProdDialog(AbstractCap2100Fragment fragmento) {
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
		
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2100p1, grid1.component()));
		grid1.getFila(3).setVisibility(View.GONE);
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2100p2, grid2.component()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro =  ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();

		CAMPOENA02_CAP_2100 e = enaho02Service.findCap2100PersonaEntityById(hogar,miembro.p201,p2100a);
		/*if(e!=null) {
			inOtro.setValor(enaho02Service.findDescripcionOtrosProductoById(miembro, "2100", p2100a));
		}*/
		UtilDNCE.entityToFormulario(e, f);
		
		String s21001b = e.p21001b == null ? "" : e.p21001b;
		if(!s21001b.isEmpty() && !enArray(s21001b) && !s21001b.equalsIgnoreCase("Otro") ) {		
			inP1B.setValor("Otro");
			inOtroUnidad.setValor(s21001b);
		}	
		
	}
	
	
}