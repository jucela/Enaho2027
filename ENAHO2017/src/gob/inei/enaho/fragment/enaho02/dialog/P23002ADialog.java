package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.fragment.enaho02.Cap2300Fragment_002;
import gob.inei.enaho.model.entity.CAMPOENA02_DETALLECALCULO;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho2027.R;

import java.util.ArrayList;
import java.util.List;

import util.form.respuesta.Input1;
import android.view.Gravity;
import android.widget.LinearLayout;

public class P23002ADialog
extends AbstractP23002Adialog
{	
	public P23002ADialog(Cap2300Fragment_002 fragmento, Cap200Entity miembro, String codProd, Input1 inex1) {
		super(fragmento, miembro, codProd, inex1);
	}
	
	
	@Override
	protected void buildFields() throws Exception {
		super.buildFields();			
				
		//f.setRequeridoInicial(true);
	}
	
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		totalesCantidad = new ArrayList<Double>();
		totalesValor = new ArrayList<Double>();
		
		List<CAMPOENA02_DETALLECALCULO> lista = enaho02Service.findDetalleCalculo(miembro, "2300", codProd, 1);
		String sCant;
		String sValUni;
		Double dCant;
		Double dValUni;
		Integer valorTotalCalculo;
		
		for (CAMPOENA02_DETALLECALCULO detalleCalculo : lista) {
			
			sCant = detalleCalculo.getCantidad()==null?"":detalleCalculo.getCantidad().toString();
			sValUni = detalleCalculo.getValoruni()==null?"":detalleCalculo.getValoruni().toString();
			
			dCant = sCant.equals("")?Double.parseDouble("0.0"):Double.parseDouble(sCant);
			dValUni = sValUni.equals("")?Double.parseDouble("0.0"):Double.parseDouble(sValUni);
			
			if (dCant>0 && dValUni>0) {
				valorTotalCalculo = (int) ( Math.round(dCant*dValUni) );
				agregarCalculo(sCant, sValUni, valorTotalCalculo.toString());
			}
		}
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		lydetalle1 = new LinearLayout(getActivity());
		lydetalle1.setOrientation(LinearLayout.VERTICAL);
		lydetalle1.setGravity(Gravity.CENTER);

		lydetalle2 = new LinearLayout(getActivity());
		lydetalle2.setOrientation(LinearLayout.VERTICAL);
		lydetalle2.setGravity(Gravity.CENTER);
		
		lytotal1 = new LinearLayout(getActivity());
		lytotal1.setOrientation(LinearLayout.VERTICAL);
		lytotal1.setGravity(Gravity.CENTER);
		
		lytotal2 = new LinearLayout(getActivity());
		lytotal2.setOrientation(LinearLayout.VERTICAL);
		lytotal2.setGravity(Gravity.CENTER);

		lbltotal1 = new LabelComponent(getActivity()).size(altoComponente-20, 150).centrar();
		lbltotal2 = new LabelComponent(getActivity()).size(altoComponente-20, 150).centrar();
		
		LabelComponent ldesctotal1 = new LabelComponent(getActivity()).size(altoComponente-20, 200).alinearDerecha();
		ldesctotal1.setText("Cantidad Total :");
		
		LabelComponent ldesctotal2 = new LabelComponent(getActivity()).size(altoComponente-20, 200).alinearDerecha();
		ldesctotal2.setText("Valor Total :");
		
		lytotal1.setBackgroundColor(getResources().getColor(R.color.WhiteSmoke));
		lytotal1.addView(createLy(LinearLayout.HORIZONTAL, Gravity.CENTER,ldesctotal1,lbltotal1));

		lytotal2.setBackgroundColor(getResources().getColor(R.color.WhiteSmoke));
		lytotal2.addView(createLy(LinearLayout.HORIZONTAL, Gravity.CENTER,ldesctotal2,lbltotal2));

		contenedor.addView(createQuestionSection(0, createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, cantidad, valor, total, boton),lydetalle1,lytotal1,lydetalle2, lytotal2));

	}
	
	
}
