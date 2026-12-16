package gob.inei.enaho.common;

import gob.inei.enaho.context.Configuracion;

import java.text.ParseException;
import java.util.Date;

import util.StringUtil;
import util.date.DateUtil;

public class FechaCapituloUtil {
	
	public static Date getFecha(String fecha) throws ParseException {
		if(StringUtil.esVacioONulo(fecha))
			return null;
		return DateUtil.StringToDate(fecha, Configuracion.PATRON_FECHA_CAPITULO);
	}
	
	public static Date getFecha() {		
		return new Date();
	}
	
	public static String getFechaString(Date fecha) {		
		return DateUtil.DateToString(fecha, Configuracion.PATRON_FECHA_CAPITULO);
	}
	
	public static String getFechaString() {		
		return DateUtil.DateToString(getFecha(), Configuracion.PATRON_FECHA_CAPITULO);
	}
}
