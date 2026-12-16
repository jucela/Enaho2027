package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.enaho.model.domain.persona.Personal;
import gob.inei.enaho.model.domain.ubicacion.Odei;
import util.android.sqlite.SQLiteUtil;
import android.database.Cursor;

public class PersonalEntity 
extends EntityWithoutID
{

	/**
	 * 
	 */
	private static final long serialVersionUID = -2695652003508149223L;

    public String dni;
    public String perfil;
    public String nombre;
    public String apepaterno;
    public String apematerno;
    public String odei;
    public String dpto;
    public String prov;
    public String dist;
    public String clave;
    public String usuario;
    public String activo;//bit
    public String fechaalta;
    public String fechabaja;
    public String movil;//bit
    public String reentrevista;//bit
    public String pbasico;//bit
    public String pfinal;//bit
    public String cargo;
    public String fechanac;
    public String telefono;
    public String estadocivil;
    public String sexo;
    public String direccion;
    public String profesion;
    public String email;
    public String fechaingreso;
    public String usuariodig; 
    public String fechadig;
    public String usuariomod; 
    public String fechamod;
	
	public static void setear(Cursor cr, Personal obj) {
		obj.setDni(SQLiteUtil.getString(cr, "DNI"));
        
        obj.setNombres(SQLiteUtil.getString(cr, "NOMBRE"));
       
        obj.setApellidoPaterno(SQLiteUtil.getString(cr, "APEPATERNO"));
        
        obj.setApellidoMaterno(SQLiteUtil.getString(cr, "APEMATERNO"));               
        
        Odei od = new Odei();
        od.setCodigo(SQLiteUtil.getString(cr, "ODEI"));
        obj.setOdei(od);
	}
	
}
