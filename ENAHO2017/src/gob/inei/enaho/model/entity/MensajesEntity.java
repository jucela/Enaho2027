package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class MensajesEntity extends EntityWithoutID 
implements IDetailEntityComponent {
	
	private static final long serialVersionUID = 1L;
	
	public String idMensaje;
	public String mensaje;
	public String fecha;
	public String usuario;		
	public String odei01;
	public Integer resultado;
	
	@Override
	public boolean isTitle() {
		return false;
	}
	
	@Override
	public void cleanEntity() {
	}

	public String getIdMensaje() {
		return idMensaje;
	}

	public void setIdMensaje(String idMensaje) {
		this.idMensaje = idMensaje;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getOdei01() {
		return odei01;
	}

	public void setOdei01(String odei01) {
		this.odei01 = odei01;
	}

	public Integer getResultado() {
		return resultado;
	}

	public void setResultado(Integer resultado) {
		this.resultado = resultado;
	}
	
	
}
