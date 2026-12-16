package util.android.form.respuesta;

import java.math.BigDecimal;

import util.StringUtil;
import android.widget.TextView;

public class DecimalTextInput 
extends EditTextInput
{

	private int decimales;
	private double alfa;
	
	public DecimalTextInput(TextView textView) {
		super(textView);
		decimales = 0;
	}
	
	@Override
	protected void soloSetValor(String valor) throws Exception {
		String v = valor;
		int d = getDecimales();
		if(d>0 && !StringUtil.esVacioONulo(v)) {
			
			//Para Omitible: corrigiendo el error del double
			if(isOmitible()) {
				double d1 = Double.parseDouble(v);
				double d2 = Double.parseDouble(getMissing());
				if(d2-d1<alfa)
					v = getMissing();
			}
			
			v = new BigDecimal(v).setScale(decimales,BigDecimal.ROUND_HALF_UP).toString();
		}
					
		super.soloSetValor(v);
	}

	public int getDecimales() {
		return decimales;
	}

	public DecimalTextInput setDecimales(int decimales) {
		this.decimales = decimales;
		if(decimales>0)
			alfa = Math.pow(10, -decimales);
		else
			alfa = 0;
		return this;
	}

	
}
