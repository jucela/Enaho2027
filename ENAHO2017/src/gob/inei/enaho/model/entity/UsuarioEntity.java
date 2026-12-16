package gob.inei.enaho.model.entity;

import gob.inei.dnce.annotations.FieldEntity;
import gob.inei.dnce.components.Entity;

public class UsuarioEntity extends Entity {
	
	private static final long serialVersionUID = 1L;
	public String usuario; 
	public String clave;
	public Integer cargo_id; 
	public String telefono; 	
	public String email; 
	public String estado; 
	public String nombres; 
	public String apellidos; 
	public String correo; 
	public String dni;
	public String cod_sede_operativa; 
	public String ccdd; 
	public String ccpp; 
	public String ccdi;
	public String jefe_equipo; 
	public String equipo; 
	public String ruta;
	
	@FieldEntity(ignoreField=true)
	public UsuarioEntity jefeEquipo;
	@FieldEntity(ignoreField=true)
	public UsuarioEntity supervisor;
	@FieldEntity(ignoreField=true)
	public UsuarioEntity coordinador;
	@FieldEntity(ignoreField=true)
	public UsuarioEntity supervisor_nacional;
	
	@Override
	public String toString() {
		return "UsuarioBE [_id=" + id + ", usuario=" + usuario + "]";
	}
	
}
