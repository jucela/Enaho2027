package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.persona.ResultadoEntrevistaHogar;

import java.sql.Date;

import util.NumberUtil;
import util.StringUtil;
import util.android.sqlite.SQLiteUtil;
import android.database.Cursor;
//import gob.inei.dnce.annotations.FieldEntity;

public class HogarEntity 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

	public String conglome;
	public String vivienda;
	public String hogar;
	public String hogar_orden;
	public String nombre_jefe;
	public String apellido_jefe;
	public String apellido2_jefe;
	public String fecresfin;
	public String resfin;
	public String codenc;
	public String codsuploc;
	public String codcoord;
	public String codsupnac;
	public String hogarentre;
	public String estadosup;
	public String p22;
	public String p23;
	public String p24a;
	public String p24b;
	public String p25_1;
	public String p25_2;
	public String p25_3;
	public String p25_4;
	public String p25_5;
	public String pda;
	public String usuariodig; 
	public Date fechadig; 
	public Date usuariomod; 
	public Date fechamod;
	public String movil;
	public Date horainidig; 
	public Date horafindig;
	public String completo; 
	
	@FieldEntity(ignoreField=true, saveField=false)
	private Hogar hogarBean;
	
	public boolean isResultadoRechazado() {
		return ResultadoEntrevistaHogar.RECHAZADA.getCodigoString().equals(resfin);
	}
	
	public static void setear(Cursor cursor, Hogar h) {
		h.setCodigo(SQLiteUtil.getString(cursor, "HOGAR"));
		h.setOrden(SQLiteUtil.getString(cursor, "HOGAR_ORDEN"));
		h.setResultadoFinal(SQLiteUtil.getInt(cursor,"RESFIN"));
	}

	public Hogar getHogarBean() {
		return hogarBean;
	}

	public void setHogarBean(Hogar hogarBean) {
		this.hogarBean = hogarBean;
	}

	@Override
	public void cleanEntity() {
		
	}
	
	public String getEsReemplazo() {
		return hogarBean.getVivienda().getEsReemplazo();
	}
	
	public Integer getActivo() {		
		return NumberUtil.BooleanToInteger(hogarBean.getVivienda().getViviendaMarco().getActivo());
	}
	
	public String getConglomerado() {
		return hogarBean.getVivienda().getConglomerado().getCodigo();
	}
	
	public String getNroVivienda() {
		String nro = getNroViviendaCampo();
		if(StringUtil.esVacioONulo(nro) || nro.equals("0")) {
			nro = getNroViviendaMarco();
		}
		return nro;
	}
	
	public String getNroViviendaCampo() {
		return hogarBean.getVivienda().getCorrelativoString();
	}
	
	public String getNroViviendaMarco() {
		return hogarBean.getVivienda().getViviendaMarco().getCorrelativoString();
	}
	
	public String getSeleccionVivienda() {
		return hogarBean.getVivienda().getViviendaMarco().getCodigo();
	}
	
	public String getOrdenHogar() {
		return hogarBean.getOrden();
	}
	
	public String getViviendaReemplazada() {
		return hogarBean.getVivienda().getViviendaReemplazada().getCodigo();
	}
	
	public String getHogar() {
		return hogarBean.getCodigoString();
	}
	
	public String getJefe() {
		return hogarBean.getJefe().getNombresApellidos();
	}
	
	public String getResultado() {
		if(hogarBean!=null)
			return hogarBean.getResultadoEncuesta();
		
		ResultadoEntrevistaHogar r = ResultadoEntrevistaHogar.getEnum(resfin);
		if(r!=null)
			r.getCodigoNombre();
		
		return "";
	}
	
	public String getDireccion() {
		return hogarBean.getViviendaOViviendaMarco().getNombreVia();
	}
	
	public String getPuerta() {
		return hogarBean.getViviendaOViviendaMarco().getPuerta();
	}
	
	public String getInterior() {
		return hogarBean.getViviendaOViviendaMarco().getInterior();
	}
	
	public String getPiso() {
		return hogarBean.getViviendaOViviendaMarco().getPiso();
	}
	
	public String getManzana() {
		return hogarBean.getViviendaOViviendaMarco().getManzana();
	}
	
	public String getLote() {
		return hogarBean.getViviendaOViviendaMarco().getLote();
	}

	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	public String getVivienda() {
		return vivienda;
	}

	public void setVivienda(String vivienda) {
		this.vivienda = vivienda;
	}
	
	public String getHogar_orden() {
		return hogar_orden;
	}

	public void setHogar_orden(String hogar_orden) {
		this.hogar_orden = hogar_orden;
	}

	//NOMBRE que se muestra en el combo de Conglomerados del marco de viviendas
	@Override
	public String toString() {			
		return getHogar_orden();
	}

	public String getNombreApellidosJefeHogar() {
		StringBuilder sb = new StringBuilder();
		if(!StringUtil.esVacioONulo(nombre_jefe))
			sb.append(nombre_jefe).append(", ");
		if(!StringUtil.esVacioONulo(apellido_jefe))
			sb.append(apellido_jefe).append(" ");
		if(!StringUtil.esVacioONulo(apellido2_jefe))
			sb.append(apellido2_jefe);
		return sb.toString();
	}
	
}
