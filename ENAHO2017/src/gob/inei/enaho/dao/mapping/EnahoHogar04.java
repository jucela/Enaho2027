package gob.inei.enaho.dao.mapping;

import gob.inei.dnce.components.Entity;
import gob.inei.enaho.background.Exportacion;
import gob.inei.enaho.dao.Enaho04Dao;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_2;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_3;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_4;
import gob.inei.enaho.model.entity.CAMPOENA04_DETALLECALCULO;
import gob.inei.enaho.model.entity.CAMPOENA04_FECHAVISITA;
import gob.inei.enaho.model.entity.CAMPOENA04_OBSERVACION;
import gob.inei.enaho.model.entity.CAMPOENA04_OTROS;
import gob.inei.enaho.model.entity.ViviendaEntity;

import java.sql.SQLException;
import java.util.List;

public enum EnahoHogar04 
{
	CAP_1(new TablaEnaho<CAMPOENA04_CAP_1>(CAMPOENA04_CAP_1.class,  Enaho04Dao.T_CAP1) {
		@Override
		public List<CAMPOENA04_CAP_1> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho04Service().findCap1EntityByVivienda(v);
		}})
	,CAP_2(new TablaEnaho<CAMPOENA04_CAP_2>(CAMPOENA04_CAP_2.class,  Enaho04Dao.T_CAP2) {
		@Override
		public List<CAMPOENA04_CAP_2> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho04Service().findCap2EntityByVivienda(v);
		}})
	,CAP_3(new TablaEnaho<CAMPOENA04_CAP_3>(CAMPOENA04_CAP_3.class,  Enaho04Dao.T_CAP3) {
		@Override
		public List<CAMPOENA04_CAP_3> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho04Service().findCap3EntityByVivienda(v);
		}})		
	,CAP_4(new TablaEnaho<CAMPOENA04_CAP_4>(CAMPOENA04_CAP_4.class,  Enaho04Dao.T_CAP4) {
		@Override
		public List<CAMPOENA04_CAP_4> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho04Service().findCap4EntityByVivienda(v);
		}})		
	,FECHA_VISITA(new TablaEnaho<CAMPOENA04_FECHAVISITA>(CAMPOENA04_FECHAVISITA.class,  Enaho04Dao.T_FECHAVISITA) {
		@Override
		public List<CAMPOENA04_FECHAVISITA> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho04Service().findFechaVisitaEntityByVivienda(v);
		}})		
	,OBSERVACION(new TablaEnaho<CAMPOENA04_OBSERVACION>(CAMPOENA04_OBSERVACION.class,  Enaho04Dao.T_OBSERVACIONES) {
		@Override
		public List<CAMPOENA04_OBSERVACION> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho04Service().findObservacionesEntityByVivienda(v);
		}})		
	,OTROS(new TablaEnaho<CAMPOENA04_OTROS>(CAMPOENA04_OTROS.class,  Enaho04Dao.T_OTROS_INGRESOS) {
		@Override
		public List<CAMPOENA04_OTROS> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho04Service().findOtrosIngresosEntityByVivienda(v);
		}})		
	,CALCULO(new TablaEnaho<CAMPOENA04_DETALLECALCULO>(CAMPOENA04_DETALLECALCULO.class,  Enaho04Dao.T_CALCULO) {
		@Override
		public List<CAMPOENA04_DETALLECALCULO> getListaParaExportar(ViviendaEntity v, Exportacion exportacion) throws SQLException {
			return exportacion.getEnaho04Service().findDetalleCalculoEntityByVivienda(v);
		}})		
	;
	
	private final TablaEnaho<? extends Entity> tabla;
	        
    private EnahoHogar04(TablaEnaho<?> tabla){
        this.tabla = tabla;
    }    
 
	public TablaEnaho<? extends Entity> getTabla() {
		return tabla;
	}	    
    
}
