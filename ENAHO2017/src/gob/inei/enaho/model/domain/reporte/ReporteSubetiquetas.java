package gob.inei.enaho.model.domain.reporte;

import java.util.ArrayList;
import java.util.List;

public class ReporteSubetiquetas {
	private final String etiqueta;
	private final List<String> subetiquetas;
	
	public ReporteSubetiquetas(String etiqueta) {
		this.etiqueta = etiqueta;
		this.subetiquetas = new ArrayList<String>();
	}

	public ReporteSubetiquetas agregar(String ... textos) {
		for(String t : textos)
			subetiquetas.add(t);
		return this;
	}

	public String getEtiqueta() {
		return etiqueta;
	}

	public Iterable<String> getSubetiquetas() {
		return subetiquetas;
	}
	
}
