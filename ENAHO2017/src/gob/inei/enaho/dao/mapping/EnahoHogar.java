package gob.inei.enaho.dao.mapping;

import java.sql.SQLException;
import java.util.List;

import gob.inei.dnce.components.Entity;
import gob.inei.enaho.background.Exportacion;
import gob.inei.enaho.dao.Enaho01Dao;
import gob.inei.enaho.dao.HogarDao;
import gob.inei.enaho.dao.SupervisionDao;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.LOG_HOGAR_CAMBIOS;
import gob.inei.enaho.model.entity.LOG_HOGAR_DIGITADOR;
import gob.inei.enaho.model.entity.LOG_TIEMPOS;
import gob.inei.enaho.model.entity.VisitaEncuestadorEntity;
import gob.inei.enaho.model.entity.VisitaSupervisorEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.model.entity.SupervisionItemHogar;
import gob.inei.enaho.model.entity.SupervisionCap200;
import gob.inei.enaho.model.entity.SupervisionHogarAnexo601;
import gob.inei.enaho.model.entity.SupervisionHogarProducto;
import gob.inei.enaho.model.entity.SupervisionItemPersona;
import gob.inei.enaho.model.entity.Cap130Entity; 

public enum EnahoHogar 
{
	
	HOGAR(new TablaEnaho<HogarEntity>(HogarEntity.class,HogarDao.T_HOGAR){

		@Override
		public List<HogarEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getHogarService().findByVivienda(v);
		}})
	,VISITA_ENCUESTADOR(new TablaEnaho<VisitaEncuestadorEntity>(VisitaEncuestadorEntity.class, HogarDao.T_VISITA_ENC){

		@Override
		public List<VisitaEncuestadorEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getHogarService().findVisitaEncuestadorEntityByVivienda(v);
		}})
	,VISITA_SUPERVISOR(new TablaEnaho<VisitaSupervisorEntity>(VisitaSupervisorEntity.class, HogarDao.T_VISITA_SUP){

		@Override
		public List<VisitaSupervisorEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getHogarService().findVisitaSupervisorEntityByVivienda(v);
		}})
	,LOG_HOGAR(new TablaEnaho<LOG_HOGAR_DIGITADOR>(LOG_HOGAR_DIGITADOR.class, HogarDao.T_LOG_HOGAR_DIGITADOR){

		@Override
		public List<LOG_HOGAR_DIGITADOR> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getHogarService().findLogHogarDigitador(v);
		}})
	,LOG_HOGAR_CAMBIOS(new TablaEnaho<LOG_HOGAR_CAMBIOS>(LOG_HOGAR_CAMBIOS.class, HogarDao.T_LOG_HOGAR_CAMBIOS){

		@Override
		public List<LOG_HOGAR_CAMBIOS> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getHogarService().findLogHogarCambios(v);
		}})	
	,LOG_TIEMPOS(new TablaEnaho<LOG_TIEMPOS>(LOG_TIEMPOS.class, HogarDao.T_LOG_TIEMPOS){

		@Override
		public List<LOG_TIEMPOS> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getHogarService().findLogTiempos(v);
		}})
	,SUP_ITEM_HOGAR(new TablaEnaho<SupervisionItemHogar>(SupervisionItemHogar.class, SupervisionDao.T_ITEM_HOGAR){

		@Override
		public List<SupervisionItemHogar> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getHogarService().findSupervisionItemsHogar(v);
		}})
	,SUP_PERSONA(new TablaEnaho<SupervisionCap200>(SupervisionCap200.class, SupervisionDao.T_PERSONA){

		@Override
		public List<SupervisionCap200> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getHogarService().findSupervisionCap200(v);
		}})
	,SUP_ITEM_PERSONA(new TablaEnaho<SupervisionItemPersona>(SupervisionItemPersona.class, SupervisionDao.T_ITEM_PERSONA){

		@Override
		public List<SupervisionItemPersona> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getHogarService().findSupervisionItemsPersona(v);
		}})
//	,SUP_SECCION_PERSONA(new TablaEnaho<SupervisionSeccionPersona>(SupervisionItemPersona.class, SupervisionDao.T_ITEM_PERSONA){
//
//		@Override
//		public List<SupervisionItemPersona> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
//			return exportacion.getHogarService().findSupervisionItemsPersona(v);
//		}})
	,SUP_HOGAR_PRODUCTO(new TablaEnaho<SupervisionHogarProducto>(SupervisionHogarProducto.class, SupervisionDao.T_HOGAR_PRODUCTO){

		@Override
		public List<SupervisionHogarProducto> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getHogarService().findSupervisionProductosHogar(v);
		}})
	,SUP_HOGAR_ANEXO601(new TablaEnaho<SupervisionHogarAnexo601>(SupervisionHogarAnexo601.class, SupervisionDao.T_HOGAR_ANEXO601){

		@Override
		public List<SupervisionHogarAnexo601> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getHogarService().findSupervisionAnexos601Hogar(v);
		}})		
	,CAP_130(new TablaEnaho<Cap130Entity>(Cap130Entity.class, Enaho01Dao.T_CAP130){

		@Override
		public List<Cap130Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getHogarService().findCap130Entity(v);
		}})
	;
	
	
	private final TablaEnaho<? extends Entity> tabla;
	        
    private EnahoHogar(TablaEnaho<?> tabla){
        this.tabla = tabla;
    }    
 
	public TablaEnaho<? extends Entity> getTabla() {
		return tabla;
	}	    
    
}
