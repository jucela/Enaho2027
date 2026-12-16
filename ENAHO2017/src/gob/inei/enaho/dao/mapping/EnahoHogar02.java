package gob.inei.enaho.dao.mapping;

import java.sql.SQLException;
import java.util.List;

import gob.inei.dnce.components.Entity;
import gob.inei.enaho.background.Exportacion;
import gob.inei.enaho.dao.Enaho02Dao;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2000;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2000A;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2100;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2200;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2300;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2400;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2500;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2600;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2700;
import gob.inei.enaho.model.entity.CAMPOENA02_DETALLECALCULO;
import gob.inei.enaho.model.entity.CAMPOENA02_FECHAVISITA;
import gob.inei.enaho.model.entity.CAMPOENA02_OBSERVACION;
import gob.inei.enaho.model.entity.CAMPOENA02_OTROS;
import gob.inei.enaho.model.entity.CAMPOENA02_PRODSUBPRO;
import gob.inei.enaho.model.entity.ViviendaEntity;

public enum EnahoHogar02 
{

	CAP_2000(new TablaEnaho<CAMPOENA02_CAP_2000>(CAMPOENA02_CAP_2000.class,  Enaho02Dao.T_CAP2000) {
		@Override
		public List<CAMPOENA02_CAP_2000> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findCap2000EntityByVivienda(v);
		}})
	,CAP_2000A(new TablaEnaho<CAMPOENA02_CAP_2000A>(CAMPOENA02_CAP_2000A.class,  Enaho02Dao.T_CAP2000A) {
		@Override
		public List<CAMPOENA02_CAP_2000A> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findCap2000AEntityByVivienda(v);
		}})
	,CAP_2100(new TablaEnaho<CAMPOENA02_CAP_2100>(CAMPOENA02_CAP_2100.class,  Enaho02Dao.T_CAP2100) {
		@Override
		public List<CAMPOENA02_CAP_2100> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findCap2100EntityByVivienda(v);
		}})
	,CAP_2200(new TablaEnaho<CAMPOENA02_CAP_2200>(CAMPOENA02_CAP_2200.class,  Enaho02Dao.T_CAP2200) {
		@Override
		public List<CAMPOENA02_CAP_2200> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findCap2200EntityByVivienda(v);
		}})
	,CAP_2300(new TablaEnaho<CAMPOENA02_CAP_2300>(CAMPOENA02_CAP_2300.class,  Enaho02Dao.T_CAP2300) {
		@Override
		public List<CAMPOENA02_CAP_2300> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findCap2300EntityByVivienda(v);
		}})
	,CAP_2400(new TablaEnaho<CAMPOENA02_CAP_2400>(CAMPOENA02_CAP_2400.class,  Enaho02Dao.T_CAP2400) {
		@Override
		public List<CAMPOENA02_CAP_2400> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findCap2400EntityByVivienda(v);
		}})
	,CAP_2500(new TablaEnaho<CAMPOENA02_CAP_2500>(CAMPOENA02_CAP_2500.class,  Enaho02Dao.T_CAP2500) {
		@Override
		public List<CAMPOENA02_CAP_2500> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findCap2500EntityByVivienda(v);
		}})
	,CAP_2600(new TablaEnaho<CAMPOENA02_CAP_2600>(CAMPOENA02_CAP_2600.class,  Enaho02Dao.T_CAP2600) {
		@Override
		public List<CAMPOENA02_CAP_2600> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findCap2600EntityByVivienda(v);
		}})
	,CAP_2600_SUBPROD(new TablaEnaho<CAMPOENA02_PRODSUBPRO>(CAMPOENA02_PRODSUBPRO.class,  Enaho02Dao.T_CAP2600_SUBPROD) {
		@Override
		public List<CAMPOENA02_PRODSUBPRO> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findCap2600SubProductoEntityByVivienda(v);
		}})
	,CAP_2700(new TablaEnaho<CAMPOENA02_CAP_2700>(CAMPOENA02_CAP_2700.class,  Enaho02Dao.T_CAP2700) {
		@Override
		public List<CAMPOENA02_CAP_2700> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findCap2700EntityByVivienda(v);
		}})
	,FECHA_VISITA(new TablaEnaho<CAMPOENA02_FECHAVISITA>(CAMPOENA02_FECHAVISITA.class,  Enaho02Dao.T_FECHAVISITA) {
		@Override
		public List<CAMPOENA02_FECHAVISITA> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findFechaVisitaEntityByVivienda(v);
		}})
//	,NOTA(new TablaEnaho<CAMPOENA02_NOTA>(CAMPOENA02_NOTA.class,  Enaho02Dao.T_NOTA) {
//		@Override
//		public List<CAMPOENA02_NOTA> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
//			return exportacion.getEnaho02Service().findNotaEntityByVivienda(v);
//		}})		
	,CALCULO(new TablaEnaho<CAMPOENA02_DETALLECALCULO>(CAMPOENA02_DETALLECALCULO.class,  Enaho02Dao.T_CALCULO) {
		@Override
		public List<CAMPOENA02_DETALLECALCULO> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findDetalleCalculoEntityByVivienda(v);
		}})
	,OBSERVACION(new TablaEnaho<CAMPOENA02_OBSERVACION>(CAMPOENA02_OBSERVACION.class,  Enaho02Dao.T_OBSERVACION) {
		@Override
		public List<CAMPOENA02_OBSERVACION> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findObservacionEntityByVivienda(v);
		}})
	,OTROS(new TablaEnaho<CAMPOENA02_OTROS>(CAMPOENA02_OTROS.class,  Enaho02Dao.T_OTROS) {
		@Override
		public List<CAMPOENA02_OTROS> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho02Service().findOtrosEntityByVivienda(v);
		}})	
	;
	
	private final TablaEnaho<? extends Entity> tabla;
	        
    private EnahoHogar02(TablaEnaho<?> tabla){
        this.tabla = tabla;
    }    
 
	public TablaEnaho<? extends Entity> getTabla() {
		return tabla;
	}	    
    
}
