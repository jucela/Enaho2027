package gob.inei.dnce.util;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentItem;

public class OpcionesGridForm {
//	private Integer etiquetaID;
//	private String etiqueta;
	
	private int alto;
	private ButtonComponent boton;
	private boolean agregarEspecifiqueLectura;
	//private boolean agregarVarios;
	
	private Class<? extends DialogFragmentComponentItem> claseDialogo;
	private boolean mostrarDialogo;
	
	public OpcionesGridForm() {
		this.alto = 0;
		this.boton = null;
//		this.agregarVarios = false;
		this.mostrarDialogo = true;
	}
	/*
	public OpcionesGridForm(String etiqueta) {
		this();
		this.etiqueta = etiqueta;
	}
	
	public OpcionesGridForm(int etiqueta) {
		this();
		this.etiquetaID = etiqueta;
	}*/
		
	public int getAlto() {
		return alto;
	}
	
	public OpcionesGridForm setAlto(int alto) {
		this.alto = alto;
		return this;
	}

	public ButtonComponent getBoton() {
		return boton;
	}
	
	public OpcionesGridForm setBoton(ButtonComponent boton) {
		this.boton = boton;
		return this;
	}

	public boolean isAgregarEspecifiqueLectura() {
		return agregarEspecifiqueLectura;
	}

	public OpcionesGridForm setAgregarEspecifiqueLectura(boolean agregarEspecifiqueLectura) {
		this.agregarEspecifiqueLectura = agregarEspecifiqueLectura;
		return this;
	}

	public Class<? extends DialogFragmentComponentItem> getClaseDialogo() {
		return claseDialogo;
	}

	public OpcionesGridForm setClaseDialogo(
			Class<? extends DialogFragmentComponentItem> claseDialogo) {
		this.claseDialogo = claseDialogo;
		return this;
	}

	public boolean isMostrarDialogo() {
		return mostrarDialogo;
	}

	public OpcionesGridForm setMostrarDialogo(boolean mostrarDialogo) {
		this.mostrarDialogo = mostrarDialogo;
		return this;
	}

//	public OpcionesGridForm setAgregarVarios(boolean agregarVarios) {
//		this.agregarVarios = agregarVarios;
//		return this;
//	}
//
//	public boolean isAgregarVarios() {
//		return agregarVarios;
//	}
//		
	
//	public String getEtiqueta() {
//		return etiqueta;
//	}
	
	
}
