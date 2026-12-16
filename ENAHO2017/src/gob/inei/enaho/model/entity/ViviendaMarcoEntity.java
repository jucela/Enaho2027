package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.Entity;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.enaho.model.domain.ubicacion.ViviendaMarco;
import util.StringUtil;
import util.android.sqlite.SQLiteUtil;
import android.database.Cursor;

public class ViviendaMarcoEntity extends Entity implements IDetailEntityComponent {

	private static final long serialVersionUID = 1L;
	public String conglome;
	public String vivienda;
	public String manzana;//Manzana muestral
	public String catvia;
	public String nombrevia;
	public String puerta;
	public String interior;
	public String piso;
	public String mz;//Manzana de dirección
	public String lote;
	public String km;
	public String nroblock;
	public String codccpp;
	public String nomccpp;
	public String nrovivienda;
	public String tipovivienda;
	public String latorigen_gps;
	public String lonorigen_gps;
	public Integer activo;
	
	
	@Override
	public void cleanEntity() {
		// TODO Auto-generated method stub

	}
	
	public String getGPS() {
		return latorigen_gps + " " + lonorigen_gps; 
	}

	@Override
	public boolean isTitle() {
		// TODO Auto-generated method stub
		return false;
	}

	public static void setear(Cursor cursor, ViviendaMarco vm) {
		vm.setCodigo(SQLiteUtil.getString(cursor, "VIVIENDA"));
		String nroVivienda = SQLiteUtil.getString(cursor, "NROVIVIENDA");
		vm.setCorrelativo(StringUtil.StringtoInteger(nroVivienda));
		vm.setTipoVivienda(SQLiteUtil.getString(cursor, "TIPOVIVIENDA"));
		vm.setEsviviendamarco(SQLiteUtil.getString(cursor, "ESVIVIENDAMARCO"));
		vm.setActivo(SQLiteUtil.getBoolean(cursor, "VM_ACTIVO"));
		ViviendaEntity.setearDireccion(cursor, vm, "");
	}

}
