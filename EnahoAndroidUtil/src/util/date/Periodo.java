package util.date;

import java.util.Date;

/**
 * 
 * @author rdelacruz
 *
 */
public class Periodo {//Intervalo de tiempo
	private Date inicio;
	private Date fin;
	
	public Date getInicio() {
		return inicio;
	}

	public void setInicio(Date inicio) {
		this.inicio = inicio;
	}

	public Date getFin() {
		return fin;
	}

	public void setFin(Date fin) {
		this.fin = fin;
	}
	
	public String getInicioFinString() {
		return getInicioString()+" al "+getFinString();
	}
	
	public String getInicioFinStringNombreMes_Anho() {
		return DateUtil.DateToNombreMes_Anho(inicio)+" a "+DateUtil.DateToNombreMes_Anho(fin);
	}
	
	public String getInicioString() {
		return DateUtil.dateFormatFecha.format(inicio);
	}
		
	public String getFinString() {
		return DateUtil.dateFormatFecha.format(fin);
	}
	
}
