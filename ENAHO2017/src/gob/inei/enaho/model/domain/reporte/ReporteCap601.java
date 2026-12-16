package gob.inei.enaho.model.domain.reporte;

import gob.inei.dnce.interfaces.Item;

public class ReporteCap601 
implements Item
{

	public String codigo;
	public int si;
	public int no;
	public int total;
	
	@Override
	public String getValor() {
		String res = null;
		if(si>0)
			res="1";
		else if(no>0) {
			res="2";
		}
		return res;
	}

	public int getPendientes() {
		return total - si - no;
	}

	@Override
	public String getCodigo() {
		return codigo;
	}
	
	@Override
	public String getNombre() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getSubCodigo() {
		// TODO Auto-generated method stub
		return null;
	}
}
