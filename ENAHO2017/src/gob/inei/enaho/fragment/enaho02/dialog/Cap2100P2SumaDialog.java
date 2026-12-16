package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.model.entity.CAMPOENA02_DETALLECALCULO;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;

import java.util.ArrayList;
import java.util.List;

import util.form.respuesta.Input1;
import android.view.Gravity;
import android.widget.LinearLayout;

public class Cap2100P2SumaDialog extends AbstractCap2100P2SumaDialog
{
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	public Cap2100P2SumaDialog(AbstractCap2100ProdDialog fragmento, Cap200Entity miembro, String codProd, Integer pregunta, Input1 inex1, Input1 inex2, Input1 inex3) {
		super(fragmento, miembro, codProd, pregunta, inex1, inex2, inex3);
	}

	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
	}

	@Override
	protected void cargarDatosOrThrow() throws Exception {
		
		totalesCantidad = new ArrayList<Double>();
		totalesValor = new ArrayList<Double>();
		
		List<CAMPOENA02_DETALLECALCULO> lista = enaho02Service.findDetalleCalculo(miembro, "2100", codProd, pregunta);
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
		if (lista.size()==0) {
			String sExterno1 = inExterno1==null?"0.0":inExterno1.getValor();
			String sExterno2 = inExterno2==null?"0.0":inExterno2.getValor();
			String sExterno3 = inExterno3==null?"0":inExterno3.getValor();
			Double dExterno1 = sExterno1.equals("")?
					Double.parseDouble("0.0"):
					Double.parseDouble(sExterno1);
			Double dExterno2 = sExterno2.equals("")?
							Double.parseDouble("0.0"):
							Double.parseDouble(sExterno2);
			int   iExterno3 = ((sExterno3.equals(""))?0:Integer.parseInt(sExterno3));

			if (dExterno1>0 && dExterno2>0 && iExterno3 >0) {
				agregarCalculo(inExterno1.getValor(),inExterno2.getValor(),inExterno3.getValor());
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