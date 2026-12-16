package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;

import util.StringUtil;
import util.date.DateUtil;

public class AbstractVisitaEntity 
extends EntityWithoutID
implements IDetailEntityComponent
{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4337944342481711572L;
	public String conglome;
	public String vivienda;
	public String hogar;
	public BigDecimal visita;
	public String fecha_entre;
	public String horaini_entre;
	public String horafin_entre;
	public Integer diafin_entre;
	public String recuperacion;
	public String resultado;
	public Integer subresultado;
	
	public String otro_especifique;
	public String latitud_gps;
	public String longitud_gps;
	public String usuariodig; 
	public String fechadig; 
	public String usuariomod;
	public String fechamod;
	public String movil;
	public String horainidig; 
	public String horafindig;
	public String completo;
	public String modo;

	public Integer lugar;
	public String lugar_otro;
	public Integer activo;
	public BigDecimal visita_orden;
	public String dni_enc;
	public Integer cierre_automatico;
	public Integer inicio_automatico;
	public String a_fecfin_entre;
	
	@FieldEntity(ignoreField=true, saveField=false)
	public String tipo_visita;
//	public String usucre;
//	public String feccre;
//	public String usureg;
//	public String fecreg;
//	public String fecenv;
	

	public boolean esRecuperacion() {
		return recuperacion!=null && recuperacion.equals("1");
	}
	
	public boolean isCerrada() {
		return !StringUtil.esVacioONulo(resultado);
	}
	
	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}
	
	public Date getFechaLimite() throws ParseException {
		Date fecha = DateUtil.dateFormatFecha.parse(fecha_entre);
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(fecha);
	    calendar.add(Calendar.DAY_OF_YEAR, 1);
	    calendar.add(Calendar.HOUR, 1);
	    return calendar.getTime();
	}
	
	/*
	public boolean isHoyFechaEntrevista() throws ParseException {
		Date fecha = DateUtil.StringToDate(fecha_entre, DateUtil.dateFormatFecha);
		if(fecha==null)
			return false;
		
		Date fecha_hoy = DateUtil.getHoy(DateUtil.dateFormatFecha);
		return fecha_hoy.compareTo(fecha)==0;
	}
	
	public boolean isHoyMañanaDeFechaEntrevista() throws ParseException {
		Date fecha = DateUtil.StringToDate(fecha_entre, DateUtil.dateFormatFecha);
		if(fecha==null)
			return false;
		
		Calendar calendar = Calendar.getInstance();	 
	    calendar.add(Calendar.DAY_OF_YEAR, -1);
	    Date manhana = calendar.getTime();
		Date fecha_manhana = DateUtil.dateFormatFecha.parse(DateUtil.dateFormatFecha.format(manhana));	
		return fecha_manhana.compareTo(fecha)==0;
	}
	
	
	*/
}
