package gob.inei.enaho.model.domain.reporte;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class Archivo extends EntityWithoutID 
implements IDetailEntityComponent {
	
	private static final long serialVersionUID = 1L;
	private String idArchivo;
    private String nombre;
    private String usuario;
    private String fechatexto;
    
    private String size;
    
	public String getIdArchivo() {
		return idArchivo;
	}
	public void setIdArchivo(String idArchivo) {
		this.idArchivo = idArchivo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}	
	public String getFechatexto() {
		return fechatexto;
	}
	public void setFechatexto(String fechatexto) {
		this.fechatexto = fechatexto;
	}
	
	
	public String getFecha() {
		return fechatexto.substring(0,10);
	}
	
	public String getHora() {
		return fechatexto.substring(11,19);
	}
	
	
	public String getSize() {
		return size;
	}
	public void setSize(String size) {
		this.size = size;
	}
	@Override
	public boolean isTitle() {
		return false;
	}
	@Override
	public void cleanEntity() {
	}

    
}
