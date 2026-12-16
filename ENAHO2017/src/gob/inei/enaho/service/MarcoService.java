package gob.inei.enaho.service;

import gob.inei.enaho.dao.MarcoDAO;
import gob.inei.enaho.model.domain.reporte.CoberturaRecuperacionEntity;
import gob.inei.enaho.model.domain.reporte.ConsumoPerCapitaEntity;
import gob.inei.enaho.model.domain.reporte.IngresosHogarEntity;
import gob.inei.enaho.model.domain.reporte.PreciosExtremosHogarEntity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.MensajesEntity;
import gob.inei.enaho.model.entity.OcupacionVerificacionEntity;
import gob.inei.enaho.model.entity.UbicacionUsuario;
import gob.inei.enaho.model.entity.ViviendaMarcoEntity;

import java.sql.SQLException;
import java.util.List;

import org.json.JSONException;

import util.form.respuesta.RegistroImpl;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

public class MarcoService extends AbstractService<MarcoDAO> {

	
	public SQLiteDatabase startTX() {
		return getDao().startTX();
	}

	public void commitTX(SQLiteDatabase dbTX) {
		getDao().commitTX(dbTX);
	}

	public void endTX(SQLiteDatabase dbTX) {
//		if(dbTX.isOpen())
			getDao().endTX(dbTX);
	}
	
	public ViviendaMarcoEntity getViviendaMarco(String conglomerado, String vivienda) {
		return getDao().getViviendaMarco(conglomerado,vivienda);
	}
	
	public ViviendaMarcoEntity getViviendaMarcoByNroVivienda(String conglomerado, String vivienda) {
		return getDao().getViviendaMarcoByNroVivienda(conglomerado,vivienda);
	}
	
	public List<ViviendaMarcoEntity> getViviendasMarco(String conglomerado) {
		return getDao().getViviendasMarco(conglomerado);
	}
	
	public boolean saveOrUpdate(SQLiteDatabase dbtx, ViviendaMarcoEntity bean) throws java.sql.SQLException {
		return getDao().saveOrUpdate(dbtx, bean);
	}
		
	public void saveViviendaMarco(RegistroImpl reg) throws Exception {
		getDao().saveViviendaMarco(reg);
	}

	public void eliminarViviendaMarco(RegistroImpl r) throws Exception {
		getDao().eliminarViviendaMarco(r);
	}
	
	public void desactivarMarco(SQLiteDatabase dbTX, String odei, String mes) {
		getDao().desactivarMarco(dbTX, odei, mes);	
	}
	
	public void eliminarMarco(SQLiteDatabase dbtx) throws Exception {
		getDao().eliminarMarco(dbtx);
	}
	
	public List<Integer> ingresos02_10(Context context, String c, String v, String h) throws SQLException, JSONException{
		return getDao().ingresos02_10(context, c, v, h);
	}
	
	public Integer enaho04(String c, String v, String h) throws SQLException{
		return getDao().ingresos04(c, v, h);
	}
	
	public Integer enaho02(String c, String v, String h) throws SQLException{
		return getDao().ingresos02(c, v, h);
	}
	
	public Integer ingresos11(String c, String v, String h) throws SQLException{
		return getDao().ingresos11(c, v, h);
	}
	
	public Integer ingresos12(String c, String v, String h) throws SQLException{
		return getDao().ingresos12(c, v, h);
	}
	
	public Integer ingresos13(String c, String v, String h) throws SQLException{
		return getDao().ingresos13(c, v, h);
	}
	
	public List<Integer> gastos01_25(String c, String v, String h) throws SQLException{
		return getDao().gastos01_25(c, v, h);
	}
	
	public List<Cap200Entity> getMiembrosHogar(String conglomerado, String vivienda, String hogar) throws java.sql.SQLException {
		return getDao().getMiembrosHogar(conglomerado, vivienda, hogar);
	}
	
	public List<ConglomeradoEntity> getDepConglomerado(String conglomerado) throws java.sql.SQLException {
		return getDao().getDepConglomerado(conglomerado);
	}
	
	public List<ConsumoPerCapitaEntity> findConsumoPercapita(String conglomerado, String vivienda, String hogar) throws SQLException{
		return getDao().findConsumoPercapita(conglomerado, vivienda, hogar);
	}
	
	public List<Integer> getPersonas(String c, String v, String h) throws SQLException{
		return getDao().getPersonas(c, v, h);
	}
	
	public List<PreciosExtremosHogarEntity> findPreciosExtremosbyHogar(String conglomerado, String vivienda, String hogar, String odei) throws SQLException{
		return getDao().findPreciosExtremosbyHogar(conglomerado, vivienda, hogar, odei);
	}
	
	public List<PreciosExtremosHogarEntity> findPreciosExtremosbyConglome(String conglomerado, String odei) throws SQLException{
		return getDao().findPreciosExtremosbyConglome(conglomerado, odei);
	}
	
	public List<IngresosHogarEntity> findIngresosbyHogar(String c, String v, String h) throws SQLException{
		return getDao().findIngresosbyHogar(c, v, h);
	}
	
	public List<CoberturaRecuperacionEntity> findCoberturaRecuperacion(String c, String v) throws SQLException{
		return getDao().findCoberturaRecuperacion(c, v);
	}
	
	public String findEncuestadorRecuperacion(String c, String v) throws SQLException{
		return getDao().findEncuestadorRecuperacion(c, v);
	}

	public List<PreciosExtremosHogarEntity> findProductosCompradosbyConglome(String conglomerado) throws SQLException{
		return getDao().findProductosCompradosbyConglome(conglomerado);
	}
	
	public List<PreciosExtremosHogarEntity> findProductosNoCompradosbyConglome(String conglomerado) throws SQLException{
		return getDao().findProductosNoCompradosbyConglome(conglomerado);
	}
	
	public List<OcupacionVerificacionEntity> findOcupacionbyConglome(String conglomerado) throws SQLException{
		return getDao().findOcupacionbyConglome(conglomerado);
	}
	
	public Integer totalMensajes() throws Exception{
		return getDao().totalMensajes();
	}
	
	public List<MensajesEntity> getListaMensajes() throws java.sql.SQLException {
		return getDao().getListaMensajes();
	}
	
	public void saveorupdateMensajes(RegistroImpl registro) throws SQLException {
		getDao().saveorupdateMensajes(registro);
	}
	
	public List<UbicacionUsuario> getListPointNoEnviados(String usuario) throws java.sql.SQLException {
		return getDao().getListaPointsNoEnviados(usuario);
	}
	
	public void saveOrUpdateUbicacion(RegistroImpl reg) throws SQLException {
		getDao().saveOrUpdateUbicacion(reg);
	}
	
	public void updateUbicacionUsuario(String usuario,String fecha) throws SQLException {
		getDao().updateUbicacion(usuario,fecha);
	}
	
}
