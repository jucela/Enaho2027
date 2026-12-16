package gob.inei.enaho.model.domain.persona;

public class MiembroHogar {
	private String nroOrden;
	private String nombres;
	private String apellidos;
	
	public String getNombresApellidos() {
		StringBuilder sb = new StringBuilder();
		if(nombres!=null) {
			sb.append(nombres);
			sb.append(" ");
		}
		if(apellidos!=null)
			sb.append(apellidos);
		return sb.toString();		
	}
	
	public String getNombres() {
		return nombres;
	}
	public void setNombres(String nombres) {
		this.nombres = nombres;
	}
	public String getApellidos() {
		return apellidos;
	}
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getNroOrden() {
		return nroOrden;
	}

	public void setNroOrden(String nroOrden) {
		this.nroOrden = nroOrden;
	}
	
	
}
