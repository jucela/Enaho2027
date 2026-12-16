package gob.inei.enaho.dao.mapping;

import java.sql.SQLException;
import java.util.List;

import gob.inei.dnce.components.Entity;
import gob.inei.enaho.background.Exportacion;
import gob.inei.enaho.dao.Enaho01BDao;
import gob.inei.enaho.model.entity.CAMPOENA01B_A;
import gob.inei.enaho.model.entity.CAMPOENA01B_A_221;
import gob.inei.enaho.model.entity.CAMPOENA01B_B;
import gob.inei.enaho.model.entity.CAMPOENA01B_C;
import gob.inei.enaho.model.entity.CAMPOENA01B_PERSONA;
import gob.inei.enaho.model.entity.Enaho01BObservacionesEntity;
import gob.inei.enaho.model.entity.Enaho01BOtrosEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;

public enum EnahoHogar01B 
{

	B_A(new TablaEnaho<CAMPOENA01B_A>(CAMPOENA01B_A.class,  Enaho01BDao.T_01B_A) {
		@Override
		public List<CAMPOENA01B_A> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01BService().findCap01B_AEntityByVivienda(v);
		}})
	,B_A_221(new TablaEnaho<CAMPOENA01B_A_221>(CAMPOENA01B_A_221.class,  Enaho01BDao.T_01B_A_221) {
		@Override
		public List<CAMPOENA01B_A_221> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01BService().findCap01B_A_221EntityByVivienda(v);
		}})
	,B_B(new TablaEnaho<CAMPOENA01B_B>(CAMPOENA01B_B.class,  Enaho01BDao.T_01B_B) {
		@Override
		public List<CAMPOENA01B_B> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01BService().findCap01B_BEntityByVivienda(v);
		}})
	,B_C(new TablaEnaho<CAMPOENA01B_C>(CAMPOENA01B_C.class,  Enaho01BDao.T_01B_C) {
		@Override
		public List<CAMPOENA01B_C> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01BService().findCap01B_CEntityByVivienda(v);
		}})		
	,PERSONA(new TablaEnaho<CAMPOENA01B_PERSONA>(CAMPOENA01B_PERSONA.class, Enaho01BDao.T_PERSONA) {
		@Override
		public List<CAMPOENA01B_PERSONA> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01BService().findPersonaEntityByVivienda(v);
		}})
	,OBSERVACIONES(new TablaEnaho<Enaho01BObservacionesEntity>(Enaho01BObservacionesEntity.class, Enaho01BDao.T_OBSERVACIONES) {
		@Override
		public List<Enaho01BObservacionesEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01BService().findObservacionesEntityByVivienda(v);
		}})
	,OTROS(new TablaEnaho<Enaho01BOtrosEntity>(Enaho01BOtrosEntity.class, Enaho01BDao.T_OTROS) {
		@Override
		public List<Enaho01BOtrosEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01BService().findOtrosEntityByVivienda(v);
		}})		
	;
	
	private final TablaEnaho<? extends Entity> tabla;
	        
    private EnahoHogar01B(TablaEnaho<?> tabla){
        this.tabla = tabla;
    }    
 
	public TablaEnaho<? extends Entity> getTabla() {
		return tabla;
	}	    
    
}
