package gob.inei.enaho.model.entity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class VisitaEncuestadorEntity 
extends AbstractVisitaEntity
{

	/**
	 * 
	 */
	private static final long serialVersionUID = -236316416527645709L;

	
	public String ultimavisita;
	public String fechaprox_visita;
	public String horaprox_visita;
		
	public String getProximaVisita() {
		return (fechaprox_visita==null?"":fechaprox_visita) +" "+ (horaprox_visita==null?"":horaprox_visita);
	}
	
		
	public static int calcularDiaFinEntre(String horaIniEntre, String horaFinEntre) throws ParseException {
		SimpleDateFormat f = new SimpleDateFormat("HH:mm");
		Date dIni = f.parse(horaIniEntre);
		int dias = 0;
		
		Date dFin = null;
		if(horaFinEntre!=null) {
			dFin = f.parse(horaFinEntre);
		}
		else {
			dFin = new Date();
		}
		
		if(dIni.compareTo(dFin)>0)
			dias = 1;
		return dias;
	}

}
