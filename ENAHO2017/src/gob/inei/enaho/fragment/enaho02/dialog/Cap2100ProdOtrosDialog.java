package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2100;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.form.respuesta.Input1;
import android.widget.LinearLayout;

public class Cap2100ProdOtrosDialog
extends AbstractCap2100ProdOtrosDialog
{
	public Cap2100ProdOtrosDialog(AbstractCap2100ProdDialog fragmento,Input1 inex1, Input1 inex2) {
		super(fragmento, inex1, inex2);
		// TODO Auto-generated constructor stub
	}

	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	@Override
	protected void buildFields() throws Exception {

		super.buildFields();
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2100p2_otros, grid1.component()));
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
	}
}