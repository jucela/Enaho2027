package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.enaho.model.domain.ubicacion.AbstractVivienda;
import gob.inei.enaho.model.domain.ubicacion.Vivienda;
import util.StringUtil;
import util.android.sqlite.SQLiteUtil;
import android.database.Cursor;
//import gob.inei.dnce.annotations.FieldEntity;

public class ViviendaEntity 
extends EntityWithoutID 
implements IDetailEntityComponent
{

	private static final long serialVersionUID = 1L;

//	public String anho;	
	public String conglome;	

	//Ubicacióm muestral
	public String vivienda;//Numero de seleccion de la vivienda en la muestra
	public String manzana;//Manzana muestral
	
	public String nrovivienda;//correlativo
	public String tipovivienda;//Tipo de seleccion de la vivienda
	
	//Numero correlativo de la vivienda	
	public String catvia;
	public String nombrevia;
	public String puerta;
	public String interior;
	public String piso;
	public String mz;
	public String lote;
	public String km;
	public String nroblock;
	public String codccpp;
	public String nomccpp;
	public String telefono;
	public String esreemplazo;
	public String nroreemplazo;
	public String apertura;
	public String nrohogares;
	public String p101;
	public String p102a;
	public String p103;
	public String p103a;
	public Integer p104;
	public Integer p104a;
	public String p104b1;
	public String p104b2;
	public String latorigen_gps;
	public String lonorigen_gps;
	public String latitud_gps;
	public String longitud_gps;
	public String distancia_gps;
	public String usuariodig; 
	public String fechadig; 
	public String usuariomod; 
	public String fechamod;
	public String movil;
	public String horainidig; 
	public String horafindig;
	public String completo;
	
	@FieldEntity(ignoreField=true, saveField=false)
	private Vivienda viviendaBean;
	
	public static void setear(Cursor cursor, Vivienda v, String prefijo) {
		v.setCodigo(SQLiteUtil.getString(cursor, prefijo+"VIVIENDA"));		
		v.setCorrelativo(StringUtil.StringtoInt(SQLiteUtil.getString(cursor, prefijo+"NROVIVIENDA")));
		v.setTipoVivienda(SQLiteUtil.getString(cursor, prefijo+"TIPOVIVIENDA"));
		v.setEsReemplazo(SQLiteUtil.getString(cursor, prefijo+"ESREEMPLAZO"));
		
		Vivienda viviendaReemplazada = new Vivienda();
		viviendaReemplazada.setCodigo(SQLiteUtil.getString(cursor, prefijo+"NROREEMPLAZO"));
		v.setViviendaReemplazada(viviendaReemplazada);
		
		setearDireccion(cursor,v,prefijo);
	}
	
	public static void setearDireccion(Cursor cursor, AbstractVivienda v, String prefijo) {
		v.setCategoriaVia(SQLiteUtil.getString(cursor, prefijo+"CATVIA"));
		
		v.setNombreVia(SQLiteUtil.getString(cursor, prefijo+"NOMBREVIA"));
		
		v.setPuerta(SQLiteUtil.getString(cursor, prefijo+"PUERTA"));//Nº
		
		v.setBlock(SQLiteUtil.getString(cursor, prefijo+"NROBLOCK"));//Nº
		
		v.setInterior(SQLiteUtil.getString(cursor, prefijo+"INTERIOR"));
		
		v.setPiso(SQLiteUtil.getString(cursor, prefijo+"PISO"));
		
		v.setManzana(SQLiteUtil.getString(cursor, prefijo+"MZ"));
		
		v.setLote(SQLiteUtil.getString(cursor, prefijo+"LOTE"));
		
		v.setKilometro(SQLiteUtil.getString(cursor, prefijo+"KM"));
	}
	
	public static void setearDireccion(ViviendaEntity ve, AbstractVivienda v) {
		v.setCategoriaVia(ve.catvia);
		
		v.setNombreVia(ve.nombrevia);
		
		v.setPuerta(ve.puerta);//Nº
		
		v.setBlock(ve.nroblock);//Nº
		
		v.setInterior(ve.interior);
		
		v.setPiso(ve.piso);
		
		v.setManzana(ve.mz);
		
		v.setLote(ve.lote);
		
		v.setKilometro(ve.km);
	}

	public Vivienda getViviendaBean() {
		return viviendaBean;
	}

	public void setViviendaBean(Vivienda viviendaBean) {
		this.viviendaBean = viviendaBean;
	}

	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub
		
	}

	public boolean tieneP101_P104B() {
		return !StringUtil.esVacioONulo(p101);
	}

	public String getVivienda() {
		return vivienda;
	}

	public void setVivienda(String vivienda) {
		this.vivienda = vivienda;
	}

	//NOMBRE que se muestra en el combo de Conglomerados del marco de viviendas
	@Override
	public String toString() {			
		return getVivienda();
	}
	
}
