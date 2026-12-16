package gob.inei.enaho.dao.mapping;

import java.sql.SQLException;
import java.util.List;

import gob.inei.dnce.components.Entity;
import gob.inei.enaho.background.Exportacion;
import gob.inei.enaho.dao.Enaho01Dao;
import gob.inei.enaho.model.entity.CAMPOENA01_FECHAVISITA;
import gob.inei.enaho.model.entity.CAMPOMIGRACION;
import gob.inei.enaho.model.entity.Cap100AEntity;
import gob.inei.enaho.model.entity.Cap100BAguaSeguraEntity;
import gob.inei.enaho.model.entity.Cap100Entity;
import gob.inei.enaho.model.entity.Cap118Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap600Entity;
import gob.inei.enaho.model.entity.Cap601Entity;
import gob.inei.enaho.model.entity.Cap602AEntity;
import gob.inei.enaho.model.entity.Cap602Entity;
import gob.inei.enaho.model.entity.Cap613Entity;
import gob.inei.enaho.model.entity.Cap613HEntity;
import gob.inei.enaho.model.entity.Cap603Entity;
import gob.inei.enaho.model.entity.Cap604Entity;
import gob.inei.enaho.model.entity.Cap605Entity;
import gob.inei.enaho.model.entity.Cap606DEntity;
import gob.inei.enaho.model.entity.Cap606Entity;
import gob.inei.enaho.model.entity.Cap607Entity;
import gob.inei.enaho.model.entity.Cap609Entity;
import gob.inei.enaho.model.entity.Cap610Entity;
import gob.inei.enaho.model.entity.Cap611Entity;
import gob.inei.enaho.model.entity.Cap612AEntity;
import gob.inei.enaho.model.entity.Cap612Entity;
import gob.inei.enaho.model.entity.Cap700AEntity;
import gob.inei.enaho.model.entity.Cap700BEntity;
import gob.inei.enaho.model.entity.Cap700CEntity;
import gob.inei.enaho.model.entity.Cap700DEntity;
import gob.inei.enaho.model.entity.Cap800AEntity;
import gob.inei.enaho.model.entity.Cap800BEntity;
import gob.inei.enaho.model.entity.CapMigracion200BEntity;
import gob.inei.enaho.model.entity.CapMigracion200CEntity;
import gob.inei.enaho.model.entity.Enaho01ObservacionesEntity;
import gob.inei.enaho.model.entity.Enaho01OtrosHogarEntity;
import gob.inei.enaho.model.entity.OtroProductoEntity;
import gob.inei.enaho.model.entity.OtroMascotaEntity;
import gob.inei.enaho.model.entity.TelefonoEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;

public enum EnahoHogar01 
{
	
	CAP_100(new TablaEnaho<Cap100Entity>(Cap100Entity.class, Enaho01Dao.T_CAP100) {
		@Override
		public List<Cap100Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap100EntityByVivienda(v);
		}})
	,CAP_100A(new TablaEnaho<Cap100AEntity>(Cap100AEntity.class, Enaho01Dao.T_CAP100A) {
		@Override
		public List<Cap100AEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap100AEntityByVivienda(v);
		}})
	,CAP_100B(new TablaEnaho<Cap100BAguaSeguraEntity>(Cap100BAguaSeguraEntity.class, Enaho01Dao.T_CAP100B_AGUA_SEGURA) {
		@Override
		public List<Cap100BAguaSeguraEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap100BEntityByVivienda(v);
		}})
	,CAP_118(new TablaEnaho<Cap118Entity>(Cap118Entity.class, Enaho01Dao.T_CAP118) {
		@Override
		public List<Cap118Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap118EntityByVivienda(v);
		}})
//	,CAP_AGUA(new TablaEnaho<CapAguaEntity>(CapAguaEntity.class, Enaho01Dao.T_CAP_AGUA) {
//		@Override
//		public List<CapAguaEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
//			return exportacion.getEnaho01Service().findCapAguaEntityByVivienda(v);
//		}})	
	,CAP_200(new TablaEnaho<Cap200Entity>(Cap200Entity.class, Enaho01Dao.T_CAP200) {
		@Override
		public List<Cap200Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap200EntityByVivienda(v);
		}})
	,CAP_600(new TablaEnaho<Cap600Entity>(Cap600Entity.class, Enaho01Dao.T_CAP600) {
		@Override
		public List<Cap600Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap600EntityByVivienda(v);
		}})	
	,CAP_601(new TablaEnaho<Cap601Entity>(Cap601Entity.class, Enaho01Dao.T_CAP601) {
		@Override
		public List<Cap601Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap601EntityByVivienda(v);
		}})
	,CAP_602(new TablaEnaho<Cap602Entity>(Cap602Entity.class, Enaho01Dao.T_CAP602) {
		@Override
		public List<Cap602Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap602EntityByVivienda(v);
		}})	
	,CAP_602A(new TablaEnaho<Cap602AEntity>(Cap602AEntity.class, Enaho01Dao.T_CAP602A) {
		@Override
		public List<Cap602AEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap602AEntityByVivienda(v);
		}})	
	,CAP_603(new TablaEnaho<Cap603Entity>(Cap603Entity.class, Enaho01Dao.T_CAP603) {
		@Override
		public List<Cap603Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap603EntityByVivienda(v);
		}})
	,CAP_604(new TablaEnaho<Cap604Entity>(Cap604Entity.class, Enaho01Dao.T_CAP604) {
		@Override
		public List<Cap604Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap604EntityByVivienda(v);
		}})	
	,CAP_605(new TablaEnaho<Cap605Entity>(Cap605Entity.class, Enaho01Dao.T_CAP605) {
		@Override
		public List<Cap605Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap605EntityByVivienda(v);
		}})	
	,CAP_606(new TablaEnaho<Cap606Entity>(Cap606Entity.class, Enaho01Dao.T_CAP606) {
		@Override
		public List<Cap606Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap606EntityByVivienda(v);
		}})			
	,CAP_606D(new TablaEnaho<Cap606DEntity>(Cap606DEntity.class, Enaho01Dao.T_CAP606D) {
		@Override
		public List<Cap606DEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap606DEntityByVivienda(v);
		}})
	,CAP_607(new TablaEnaho<Cap607Entity>(Cap607Entity.class, Enaho01Dao.T_CAP607) {
		@Override
		public List<Cap607Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap607EntityByVivienda(v);
		}})
	,CAP_609(new TablaEnaho<Cap609Entity>(Cap609Entity.class, Enaho01Dao.T_CAP609) {
		@Override
		public List<Cap609Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap609EntityByVivienda(v);
		}})
	,CAP_610(new TablaEnaho<Cap610Entity>(Cap610Entity.class, Enaho01Dao.T_CAP610) {
		@Override
		public List<Cap610Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap610EntityByVivienda(v);
		}})
	,CAP_611(new TablaEnaho<Cap611Entity>(Cap611Entity.class, Enaho01Dao.T_CAP611) {
		@Override
		public List<Cap611Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap611EntityByVivienda(v);
		}})
	,CAP_612(new TablaEnaho<Cap612Entity>(Cap612Entity.class, Enaho01Dao.T_CAP612) {
		@Override
		public List<Cap612Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap612EntityByVivienda(v);
		}})
	,CAP_612A(new TablaEnaho<Cap612AEntity>(Cap612AEntity.class, Enaho01Dao.T_CAP612A) {
		@Override
		public List<Cap612AEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap612AEntityByVivienda(v);
		}})
	,CAP_613(new TablaEnaho<Cap613Entity>(Cap613Entity.class, Enaho01Dao.T_CAP613) {
		@Override
		public List<Cap613Entity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap613EntityByVivienda(v);
		}})
	,CAP_613H(new TablaEnaho<Cap613HEntity>(Cap613HEntity.class, Enaho01Dao.T_CAP613H) {
		@Override
		public List<Cap613HEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap613HEntityByVivienda(v);
		}})
	,CAP_700A(new TablaEnaho<Cap700AEntity>(Cap700AEntity.class, Enaho01Dao.T_CAP700A) {
		@Override
		public List<Cap700AEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap700AEntityByVivienda(v);
		}})
	,CAP_700B(new TablaEnaho<Cap700BEntity>(Cap700BEntity.class, Enaho01Dao.T_CAP700B) {
		@Override
		public List<Cap700BEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap700BEntityByVivienda(v);
		}})
	,CAP_700C(new TablaEnaho<Cap700CEntity>(Cap700CEntity.class, Enaho01Dao.T_CAP700C) {
		@Override
		public List<Cap700CEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap700CEntityByVivienda(v);
		}})
	,CAP_700D(new TablaEnaho<Cap700DEntity>(Cap700DEntity.class, Enaho01Dao.T_CAP700D) {
		@Override
		public List<Cap700DEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap700DEntityByVivienda(v);
		}})
	,CAP_800A(new TablaEnaho<Cap800AEntity>(Cap800AEntity.class, Enaho01Dao.T_CAP800A) {
		@Override
		public List<Cap800AEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap800AEntityByVivienda(v);
		}})
	,CAP_800B(new TablaEnaho<Cap800BEntity>(Cap800BEntity.class, Enaho01Dao.T_CAP800B) {
		@Override
		public List<Cap800BEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCap800BEntityByVivienda(v);
		}})
	//CAPITULO 900	
//	,CAP_900(new TablaEnaho<CAMPOENA01A_CAP_900>(CAMPOENA01A_CAP_900.class, Enaho01Dao.T_CAP900) {
//		@Override
//		public List<CAMPOENA01A_CAP_900> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
//			return exportacion.getEnaho01Service().findCap900EntityByVivienda(v);
//		}})
//	,CAP_900A(new TablaEnaho<CAMPOENA01A_CAP_900A>(CAMPOENA01A_CAP_900A.class, Enaho01Dao.T_CAP900A) {
//		@Override
//		public List<CAMPOENA01A_CAP_900A> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
//			return exportacion.getEnaho01Service().findCap900AEntityByVivienda(v);
//		}})
	,FECHA_VISITA(new TablaEnaho<CAMPOENA01_FECHAVISITA>(CAMPOENA01_FECHAVISITA.class, Enaho01Dao.T_FECHAVISITA) {
		@Override
		public List<CAMPOENA01_FECHAVISITA> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findFechaVisitaEntityByVivienda(v);
		}})
	,OBSERVACIONES(new TablaEnaho<Enaho01ObservacionesEntity>(Enaho01ObservacionesEntity.class, Enaho01Dao.T_OBSERVACIONES) {
		@Override
		public List<Enaho01ObservacionesEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findObservacionesEntityByVivienda(v);
		}})
	,OTROS_HOGAR(new TablaEnaho<Enaho01OtrosHogarEntity>(Enaho01OtrosHogarEntity.class, Enaho01Dao.T_OTROS_HOGAR) {
		@Override
		public List<Enaho01OtrosHogarEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findOtrosHogarEntityByVivienda(v);
		}})
	,OTROS_PRODUCTO(new TablaEnaho<OtroProductoEntity>(OtroProductoEntity.class, Enaho01Dao.T_OTRO_PRODUCTO) {
		@Override
		public List<OtroProductoEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findOtroProductoEntityByVivienda(v);
		}})	
	,OTROS_MASCOTA(new TablaEnaho<OtroMascotaEntity>(OtroMascotaEntity.class, Enaho01Dao.T_OTRO_MASCOTA) {
		@Override
		public List<OtroMascotaEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findOtroMascotaEntityByVivienda(v);
		}})
	,TELEFONOS(new TablaEnaho<TelefonoEntity>(TelefonoEntity.class, Enaho01Dao.T_TELEFONOS){

		@Override
		public List<TelefonoEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findTelefonos(v);
		}})
	,CAPMIGRACION(new TablaEnaho<CAMPOMIGRACION>(CAMPOMIGRACION.class, Enaho01Dao.T_MIGRACION){

		@Override
		public List<CAMPOMIGRACION> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCampoMigracion(v);
		}})	
	,CAPMIGRACION200B(new TablaEnaho<CapMigracion200BEntity>(CapMigracion200BEntity.class, Enaho01Dao.T_MIGRACION200B){

		@Override
		public List<CapMigracion200BEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCampoMigracion200B(v);
		}})
	,CAPMIGRACION200C(new TablaEnaho<CapMigracion200CEntity>(CapMigracion200CEntity.class, Enaho01Dao.T_MIGRACION200C){

		@Override
		public List<CapMigracion200CEntity> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho01Service().findCampoMigracion200C(v);
		}})	
	;
	
	private final TablaEnaho<? extends Entity> tabla;
	        
    private EnahoHogar01(TablaEnaho<?> tabla){
        this.tabla = tabla;
    }    
 
	public TablaEnaho<? extends Entity> getTabla() {
		return tabla;
	}	    
    
}
