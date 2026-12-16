package gob.inei.enaho.dao.mapping;

import gob.inei.dnce.components.Entity;
import gob.inei.enaho.background.Exportacion;
import gob.inei.enaho.model.entity.ViviendaEntity;

import java.sql.SQLException;
import java.util.List;

public abstract class TablaEnaho<T extends Entity> {
	
	private final Class<T> entityClass;
	private final String nombreTabla;
	
	protected TablaEnaho(Class<T> entityClass, String nombreTabla) {
		this.entityClass = entityClass;
		this.nombreTabla = nombreTabla;
	}
	
	public abstract List<T> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException;

	public final Class<T> getEntityClass() {
		return entityClass;
	}

	public final String getNombreTabla() {
		return nombreTabla;
	}
	
	
}
