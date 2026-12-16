package gob.inei.enaho.dao.mapping;

import gob.inei.dnce.components.Entity;
import gob.inei.enaho.background.Exportacion;
import gob.inei.enaho.dao.Enaho01ADao;
import gob.inei.enaho.dao.Enaho01Dao;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300A;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300_A;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400A;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500B;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500C;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500D;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500E;
import gob.inei.enaho.model.entity.CAMPOENA01A_OBSERVACIONES_PERSONA;
import gob.inei.enaho.model.entity.CAMPOENA01A_OTROS_PERSONA;
import gob.inei.enaho.model.entity.Cap200AdicionalEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;

import java.sql.SQLException;
import java.util.List;

public enum EnahoHogar01A 
{

	CAP_300(new TablaEnaho<CAMPOENA01A_CAP_300>(CAMPOENA01A_CAP_300.class, Enaho01ADao.T_CAP300) {
		@Override
		public List<CAMPOENA01A_CAP_300> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01AService().findCap300EntityByVivienda(v);
		}})
	,CAP_300A(new TablaEnaho<CAMPOENA01A_CAP_300A>(CAMPOENA01A_CAP_300A.class, Enaho01ADao.T_CAP311) {
		@Override
		public List<CAMPOENA01A_CAP_300A> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01AService().findCap300AEntityByVivienda(v);
		}})
	,CAP_300_A(new TablaEnaho<CAMPOENA01A_CAP_300_A>(CAMPOENA01A_CAP_300_A.class, Enaho01ADao.T_CAP300A) {
		@Override
		public List<CAMPOENA01A_CAP_300_A> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01AService().findCap300_AEntityByVivienda(v);
		}})
	,CAP_400(new TablaEnaho<CAMPOENA01A_CAP_400>(CAMPOENA01A_CAP_400.class, Enaho01ADao.T_CAP400) {
		@Override
		public List<CAMPOENA01A_CAP_400> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01AService().findCap400EntityByVivienda(v);
		}})
	,CAP_400A(new TablaEnaho<CAMPOENA01A_CAP_400A>(CAMPOENA01A_CAP_400A.class, Enaho01ADao.T_CAP414) {
		@Override
		public List<CAMPOENA01A_CAP_400A> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01AService().findCap400AEntityByVivienda(v);
		}})
	//Al final de cap 400		
	,CAP_200_ADICIONAL(new TablaEnaho<Cap200AdicionalEntity>(Cap200AdicionalEntity.class, Enaho01Dao.T_CAP200_ADICIONAL) {
		@Override
		public List<Cap200AdicionalEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap200AdicionalEntityByVivienda(v);
		}})		
	,CAP_500(new TablaEnaho<CAMPOENA01A_CAP_500>(CAMPOENA01A_CAP_500.class, Enaho01ADao.T_CAP500) {
		@Override
		public List<CAMPOENA01A_CAP_500> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01AService().findCap500EntityByVivienda(v);
		}})		
	,CAP_500A(new TablaEnaho<CAMPOENA01A_CAP_500A>(CAMPOENA01A_CAP_500A.class, Enaho01ADao.T_CAP500A) {
		@Override
		public List<CAMPOENA01A_CAP_500A> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01AService().findCap500AEntityByVivienda(v);
		}})
	//,CAP556
	//,CAP557
	//,CAP558
	,CAP_500B(new TablaEnaho<CAMPOENA01A_CAP_500B>(CAMPOENA01A_CAP_500B.class, Enaho01ADao.T_CAP500B) {
		@Override
		public List<CAMPOENA01A_CAP_500B> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01AService().findCap500BEntityByVivienda(v);
		}})		
	,CAP_500C(new TablaEnaho<CAMPOENA01A_CAP_500C>(CAMPOENA01A_CAP_500C.class, Enaho01ADao.T_CAP500C) {
		@Override
		public List<CAMPOENA01A_CAP_500C> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01AService().findCap500CEntityByVivienda(v);
		}})	
	,CAP_500D(new TablaEnaho<CAMPOENA01A_CAP_500D>(CAMPOENA01A_CAP_500D.class, Enaho01ADao.T_CAP500D) {
		@Override
		public List<CAMPOENA01A_CAP_500D> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01AService().findCap500DEntityByVivienda(v);
		}})	
	,CAP_500E(new TablaEnaho<CAMPOENA01A_CAP_500E>(CAMPOENA01A_CAP_500E.class, Enaho01ADao.T_CAP500E) {
		@Override
		public List<CAMPOENA01A_CAP_500E> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01AService().findCap500EEntityByVivienda(v);
		}})
	,OBSERVACIONES_PERSONA(new TablaEnaho<CAMPOENA01A_OBSERVACIONES_PERSONA>(CAMPOENA01A_OBSERVACIONES_PERSONA.class,  Enaho01ADao.T_OBSERVACIONES) {
		@Override
		public List<CAMPOENA01A_OBSERVACIONES_PERSONA> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01AService().findObservacionesPersonaEntityByVivienda(v);
		}})
	,OTROS_PERSONA(new TablaEnaho<CAMPOENA01A_OTROS_PERSONA>(CAMPOENA01A_OTROS_PERSONA.class, Enaho01ADao.T_OTROS_PERSONA) {
		@Override
		public List<CAMPOENA01A_OTROS_PERSONA> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01AService().findOtrosPersonaEntityByVivienda(v);
		}})		
	;
	
	private final TablaEnaho<? extends Entity> tabla;
	        
    private EnahoHogar01A(TablaEnaho<?> tabla){
        this.tabla = tabla;
    }    
 
	public TablaEnaho<? extends Entity> getTabla() {
		return tabla;
	}	    
    
}
