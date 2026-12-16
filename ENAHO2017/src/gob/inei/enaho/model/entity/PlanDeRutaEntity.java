package gob.inei.enaho.model.entity;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class PlanDeRutaEntity extends EntityWithoutID 
implements IDetailEntityComponent {
	
	private static final long serialVersionUID = 1L;
	
	public String idRuta;
	public String odei;
	public String fechacreacion;
	public String obv;
	public String horade;
	public String fecha;
	public String fechafin;
	public String usuario;	
	public String conglome;
	public String vivienda;
	public String actividad; 	
	public String horahasta;	
	public String dni;
	public String result;	
	
	@Override
	public boolean isTitle() {
		return false;
	}
	
	@Override
	public void cleanEntity() {
	}

	public String getIdRuta() {
		return idRuta;
	}

	public void setId(String idRuta) {
		this.idRuta = idRuta;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getOdei() {
		return odei;
	}

	public void setOdei(String odei) {
		this.odei = odei;
	}

	public String getFecha() {		
		return fecha.replace("-", "/");
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getFechafin() {
		return fechafin.replace("-", "/");
	}

	public void setFechafin(String fechafin) {
		this.fechafin = fechafin;
	}

	public String getHorade() {
		return horade;
	}

	public void setHorade(String horade) {
		this.horade = horade;
	}

	public String getHorahasta() {
		return horahasta;
	}

	public void setHorahasta(String horahasta) {
		this.horahasta = horahasta;
	}

	public String getActividad() {
		return actividad;
	}

	public void setActividad(String actividad) {
		this.actividad = actividad;
	}

	public String getObv() {
		return obv;
	}

	public void setObv(String obv) {
		this.obv = obv;
	}

	public String getFechacreacion() {
		return fechacreacion;
	}

	public void setFechacreacion(String fechacreacion) {
		this.fechacreacion = fechacreacion;
	}

	public String getConglome() {
		return conglome;
	}

	public void setConglome(String conglome) {
		this.conglome = conglome;
	}

	public String getVivienda() {
		return vivienda;
	}

	public void setVivienda(String vivienda) {
		this.vivienda = vivienda;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

		

}
