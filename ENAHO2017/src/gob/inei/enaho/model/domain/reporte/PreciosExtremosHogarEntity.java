package gob.inei.enaho.model.domain.reporte;

import gob.inei.dnce.interfaces.IDetailEntityComponent;

public class PreciosExtremosHogarEntity implements IDetailEntityComponent
{	
	public Integer numero;
	public String codigo;	
	public String descripcion;
	public String equivalencia;
	public String minimo;
	public String maximo;
	public String unidad;	
	public String frecuencia;
	public String producto;
	public String conglomerado;
	public String vivienda;
	public String hogar;
	public String cantidad;	
	public String donde;
	public String monto;
	public String precio;	
	public String tabla;
	public String como;
	public String grupo;
	
	public PreciosExtremosHogarEntity() {		
	}
	
	public Integer getNumero() {
		if (numero == null) return 0;
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}
	
	public String getCodigo() {
		return codigo;
	}
	
	public String getGrupo() {
		return codigo.substring(0, 2);
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getEquivalencia() {
		return equivalencia;
	}

	public void setEquivalencia(String equivalencia) {
		this.equivalencia = equivalencia;
	}

	public String getMinimo() {
		return minimo;
	}

	public void setMinimo(String minimo) {
		this.minimo = minimo;
	}

	public String getMaximo() {
		return maximo;
	}

	public void setMaximo(String maximo) {
		this.maximo = maximo;
	}

	public String getUnidad() {
		return unidad;
	}

	public void setUnidad(String unidad) {
		this.unidad = unidad;
	}

	public String getFrecuencia() {
		return frecuencia;
	}

	public void setFrecuencia(String frecuencia) {
		this.frecuencia = frecuencia;
	}

	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public String getConglomerado() {
		return conglomerado;
	}

	public void setConglomerado(String conglomerado) {
		this.conglomerado = conglomerado;
	}

	public String getVivienda() {
		return vivienda;
	}

	public void setVivienda(String vivienda) {
		this.vivienda = vivienda;
	}

	public String getHogar() {
		return hogar;
	}

	public void setHogar(String hogar) {
		this.hogar = hogar;
	}

	public String getCantidad() {
		return cantidad;
	}

	public void setCantidad(String cantidad) {
		this.cantidad = cantidad;
	}

	public String getDonde() {
		return donde;
	}

	public void setDonde(String donde) {
		this.donde = donde;
	}

	public String getMonto() {
		return monto;
	}

	public void setMonto(String monto) {
		this.monto = monto;
	}

	public String getPrecio() {
		return precio;
	}

	public void setPrecio(String precio) {
		this.precio = precio;
	}

	public String getTabla() {
		return tabla;
	}

	public void setTabla(String tabla) {
		this.tabla = tabla;
	}
	

	public String getComo() {
		return como;
	}

	public void setComo(String como) {
		this.como = como;
	}

	public void setGrupo(String grupo) {
		this.grupo = grupo;
	}

	@Override
	public boolean isTitle() {	
		return false;
	}
	@Override
	public void cleanEntity() {
	}
}
