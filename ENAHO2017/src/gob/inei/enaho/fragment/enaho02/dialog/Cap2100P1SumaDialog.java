package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho2027.R;

import java.util.ArrayList;

import util.form.respuesta.Input1;
import android.view.Gravity;
import android.widget.LinearLayout;

public class Cap2100P1SumaDialog
extends AbstractCap2100P1SumaDialog
{
	public Cap2100P1SumaDialog(AbstractCap2100ProdDialog fragmento,Input1 inex) {
		super(fragmento,inex);
	}

	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
	}

	@Override
	protected void cargarDatosOrThrow() throws Exception {
		totales = new ArrayList<Integer>();
	}

	@Override
	protected void addComponents(LinearLayout contenedor) {
		lydetalle = new LinearLayout(getActivity());
		lydetalle.setOrientation(LinearLayout.VERTICAL);
		lydetalle.setGravity(Gravity.CENTER);

		lytotal = new LinearLayout(getActivity());
		lytotal.setOrientation(LinearLayout.VERTICAL);
		lytotal.setGravity(Gravity.CENTER);

		lbltotal = new LabelComponent(getActivity()).size(altoComponente, 150).centrar();
		LabelComponent ldesctotal = new LabelComponent(getActivity()).size(altoComponente, 200).alinearDerecha();
		ldesctotal.setText("Total :");
		lytotal.setBackgroundColor(getResources().getColor(R.color.WhiteSmoke));
		lytotal.addView(createLy(LinearLayout.HORIZONTAL, Gravity.CENTER,ldesctotal,lbltotal));

		contenedor.addView(createQuestionSection(0, createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, cantidad,boton),lydetalle,lytotal));//valor,total,
	}
}