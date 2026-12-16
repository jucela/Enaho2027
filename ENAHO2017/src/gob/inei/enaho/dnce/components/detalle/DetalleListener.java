package gob.inei.enaho.dnce.components.detalle;

import java.sql.SQLException;
import java.util.List;

public interface DetalleListener<D> {

	DetalleDialog<D> crearInstanciaDialog();
	
	D crearInstanciaDetalle() throws SQLException;

	List<D> findItems();

	void onEliminar(D entity);

	String getNombreCorto(D entity);

	

}
