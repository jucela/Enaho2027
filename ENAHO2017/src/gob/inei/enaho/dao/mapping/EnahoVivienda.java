package gob.inei.enaho.dao.mapping;

import gob.inei.dnce.components.Entity;
import gob.inei.enaho.background.Exportacion;
import gob.inei.enaho.dao.ViviendaDao;
import gob.inei.enaho.model.entity.IncentivoEntity;
import gob.inei.enaho.model.entity.IntercambioViviendasEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public enum EnahoVivienda {
	
	VIVIENDA(new TablaEnaho<ViviendaEntity>(ViviendaEntity.class, ViviendaDao.T_VIVIENDA) {
			@Override
			public List<ViviendaEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
				List<ViviendaEntity> listaViviendaActual = new ArrayList<ViviendaEntity>();
				ViviendaEntity tempViv = exportacion.getViviendaService().findVivienda(v.conglome, v.vivienda);
				listaViviendaActual.add(tempViv);
				tempViv.fecenv = v.fecenv;
				return listaViviendaActual;
			}})
	,LOG_INTERCAMBIO_VIVIENDAS(new TablaEnaho<IntercambioViviendasEntity>(IntercambioViviendasEntity.class, ViviendaDao.T_LOG_INTERCAMBIO_VIVIENDAS){
			@Override
			public List<IntercambioViviendasEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
				return exportacion.getViviendaService().findIntercambioViviendas(v.conglome, v.vivienda);
			}})
	,INCENTIVO(new TablaEnaho<IncentivoEntity>(IncentivoEntity.class, ViviendaDao.T_INCENTIVO){
			@Override
			public List<IncentivoEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
				return exportacion.getViviendaService().findIncentivos(v.conglome, v.vivienda);
			}})
	;
		
	private final TablaEnaho<? extends Entity> tabla;
    
    private EnahoVivienda(TablaEnaho<?> tabla){
        this.tabla = tabla;
    }    
 
	public TablaEnaho<? extends Entity> getTabla() {
		return tabla;
	}
}
