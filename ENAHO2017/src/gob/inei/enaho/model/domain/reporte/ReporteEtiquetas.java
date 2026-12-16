package gob.inei.enaho.model.domain.reporte;

import java.util.ArrayList;
import java.util.List;

public class ReporteEtiquetas {
	
	private final List<ReporteSubetiquetas> items;
	
	public ReporteEtiquetas() {
		this.items = new ArrayList<ReporteSubetiquetas>();
	}
	
	public ReporteSubetiquetas agregar(String etiqueta) {
		ReporteSubetiquetas r = new ReporteSubetiquetas(etiqueta);
		items.add(r);
		return r;
	}

	public Iterable<ReporteSubetiquetas> getItems() {
		return items;
	}
	
}
