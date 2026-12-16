package gob.inei.enaho.fragment.enaho04.dialog;


import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho04.AbstractCap20FragmentA;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_2;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import android.widget.LinearLayout;

public class P40_001Dialog
extends AbstractP20Aialog
{
	public P40_001Dialog(AbstractCap20FragmentA fragmento) {
		super(fragmento);
		// TODO Auto-generated constructor stub
	}
	
	
	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
		grid14A = new GridComponentEnaho(this.getActivity(),3);		
		grid14A.agregarLabelComponent(R.string.campoena04_cap_10e20A_producto, altoComponente, ancho_label+10);
		grid14A.addComponent(2, txtE14B);
		grid14A.agregarLabelComponent(R.string.campoena04_cap_10e20A_valor, altoComponente, ancho_label+10);
		grid14A.addComponent(txtE14G);
		grid14A.addComponent(boton);
		grid14A.agregarLabelComponent(R.string.campoena04_cap_10e20A_frecuencia, altoComponente, ancho_label+10);
		grid14A.addComponent(2, spE14C);
		grid14A.agregarLabelComponent(R.string.campoena04_cap_10e20A_mensual, altoComponente, ancho_label+20);
		grid14A.addComponent(2, txtE14GG);
		
		//f.setRequeridoInicial(true);
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro =  ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();
		
		CAMPOENA04_CAP_2 e = enaho04Service.findCap2Entity(hogar,activid,codperso,modulo,norden);	
		
		//UtilDNCE.entityToFormulario(e, f);
		
		if(e == null) 
		{
			int nproducto = ((AbstractCap20FragmentA)this.getParent()).findCantidadProductosCap20(getCap1(), modulo);
			if(nproducto+1>=4) {
				inE14B.setValor("OTROS SERVICIOS");
				inE14B.setSoloLectura(true);
				inE14G.requestFocus();
				}
		}
		else {
			UtilDNCE.entityToFormulario(e, f);			
		}
	}
		
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(0, grid14A.component()));			
	}

}

	