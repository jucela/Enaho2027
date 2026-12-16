package gob.inei.enaho.fragment.enaho04.dialog;

import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.model.entity.CAMPOENA04_DETALLECALCULO;
import gob.inei.enaho2027.R;

import java.util.ArrayList;
import java.util.List;

import util.form.respuesta.Input1;
import android.view.Gravity;
import android.widget.LinearLayout;

public class P20_001BDialog
extends AbstractP20Bialog
{	
	public P20_001BDialog(AbstractP20Aialog fragmento,Input1 inex,Input1 inex2) {
		super(fragmento,inex,inex2);		
	}
	
	
	@Override
	protected void buildFields() throws Exception {
		super.buildFields();					
		//f.setRequeridoInicial(true);
	}
	
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {		
		totales = new ArrayList<Integer>();
		
		totcantidad = new ArrayList<Double>();
		totvalor = new ArrayList<Double>();
		totFrecuencia = new ArrayList<String>();
		

		List<CAMPOENA04_DETALLECALCULO> lista = enaho04Service.findDetalleCalculo(miembro, miembro.activ, modulo, norden);
		String sCant;
		String sValUni;
		Double dCant;
		Double dValUni;
		double valorTotalCalculo=0;
		String frecuencia;
		
		for (CAMPOENA04_DETALLECALCULO detalleCalculo : lista) {
			
			sCant = detalleCalculo.getCantidad()==null?"":detalleCalculo.getCantidad().toString();
			sValUni = detalleCalculo.getValoruni()==null?"":detalleCalculo.getValoruni().toString();
			frecuencia = detalleCalculo.getFrecuencia()==null?"":detalleCalculo.getFrecuencia();
			
			dCant = sCant.equals("")?Double.parseDouble("0.0"):Double.parseDouble(sCant);
			dValUni = sValUni.equals("")?Double.parseDouble("0.0"):Double.parseDouble(sValUni);
			
			int ofre = Integer.parseInt(frecuencia.substring(0,1));
		    
			
		    double subtotal = dValUni*dCant;
		    if(ofre == 2) {
		    	valorTotalCalculo = Math.round(subtotal * obtenerFactorFrecuencia(ofre)); 				    	
		 
		    }				    
		    else if(ofre == 1 || ofre == 3 || ofre == 4) {
		    	valorTotalCalculo =  subtotal * obtenerFactorFrecuencia(ofre); 
		    
		    }				    
		    				 
		    String val = String.valueOf((double)valorTotalCalculo);
			
			
			if (dCant>0 && dValUni>0) {
				valorTotalCalculo = (int) ( Math.round(valorTotalCalculo) );
				agregarCalculo(sCant,ofre+"", sValUni,valorTotalCalculo+"");
			}
		}
		
		if (lista.size()==0) { /*
			String sExterno1 = inExterno==null?"0.0":inExterno.getValor();
			String sExterno2 = inExterno2==null?"0":inExterno2.getValor();
			
			Double dExterno1 = sExterno1.equals("")?Double.parseDouble("0.0"):Double.parseDouble(sExterno1);
			int   iExterno3 = ((sExterno2.equals(""))?0:Integer.parseInt(sExterno2));

			if (dExterno1>0 && iExterno3>0) {
				Double dExterno2 = iExterno3/ (Double) dExterno1;
				dExterno2 = ((int) Math.round(dExterno2*100))/ (double) 100;
				agregarCalculo(inExterno.getValor(),dExterno2.toString() ,inExterno2.getValor());
			} */
		}
		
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
		
		contenedor.addView(createQuestionSection(0, createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, cantidad,valor,frecuencia,total,boton),lydetalle,lytotal));
		//contenedor.addView(createQuestionSection(0, ));		
		//contenedor.addView(createQuestionSection(0, gridResultado.component()));		
		//lyprincipal = contenedor;
	}
	
	
}
