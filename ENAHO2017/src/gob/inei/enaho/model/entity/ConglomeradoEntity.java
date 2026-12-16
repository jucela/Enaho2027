package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.Entity;
import gob.inei.enaho.model.domain.ubicacion.AreaGeografica;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import util.android.sqlite.SQLiteUtil;
import android.database.Cursor;

public class ConglomeradoEntity 
extends Entity
//implements Spinneable
{
	
	private static final long serialVersionUID = 1L;
	public String conglome;
	public String dpto;
	public String prov;
	public String dist;
	public String estrato;
	public String dominio;	
	public String zona;
	public String aerini;
	public String aerfin;
	public String muestra;
	public String anho;
	public String mes;
	public String periodo;
	public String odei;
	public String sede;//Area geografica
	public String tiposeleccion;
	public String covid19;
	public String prueba;
	
	//NOMBRE que se muestra en el combo de Conglomerados del marco de viviendas
	@Override
	public String toString() {
		Conglomerado c = new Conglomerado();
		if(conglome!=null) {
			c.setCodigo(conglome);
			c.setTipoSeleccion(tiposeleccion);
			c.setAreaGeografica(AreaGeografica.findByCodigo(sede));
			c.setEstrato(estrato);
		}
		return conglome==null ? "--Conglomerado--" : c.getEtiquetaAreaPanel();
	}

	public static void setear(Cursor cursor, Conglomerado c) {
		c.setCodigo(SQLiteUtil.getString(cursor, "CONGLOME"));
	}

	/*
	@Override
	public String getSpinnerLabel() {
		return toString();
	}

	@Override
	public boolean isTitle() {
		if("15".equals(dpto))
			return true;
		return false;
	}
	*/
}
