package gob.inei.enaho.service;
import gob.inei.enaho.dao.SegmentacionDAO;
import gob.inei.enaho.model.domain.tiempo.MesEnum;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import android.database.sqlite.SQLiteDatabase;

public class SegmentacionService extends AbstractService<SegmentacionDAO> {

	public SQLiteDatabase startTX() {
		return getDao().startTX();
	}
		
	public void commitTX(SQLiteDatabase dbTX) {
		getDao().commitTX(dbTX);
	}
	
	public void endTX(SQLiteDatabase dbTX) {
		getDao().endTX(dbTX);
	}

		public List<PeriodoEntity> getPeriodos() {
		return getDao().getPeriodos();
	}
	
	public ConglomeradoEntity findConglomeradoEntity(String conglomerado) throws SQLException {
		return getDao().getConglomerado(conglomerado);
	}
	
	public List<ConglomeradoEntity> getConglomerados(String codOdei, String mes, String periodo) throws SQLException {
		return getDao().getConglomerados(codOdei,mes,periodo);
	}
	
	public List<ViviendaEntity> getViviendas(String conglomerado) throws SQLException {
		return getDao().getViviendas(conglomerado);
	}
	
	public List<HogarEntity> getHogares(String conglomerado, String vivienda) throws SQLException {
		return getDao().getHogares(conglomerado, vivienda);
	}

	
	public boolean saveOrUpdate(SQLiteDatabase dbtx, ConglomeradoEntity bean) throws java.sql.SQLException {
		return getDao().saveOrUpdate(dbtx, bean);
	}
	
	/*
	public boolean saveOrUpdate(SegmentacionEntity bean, SQLiteDatabase dbTX) {
		return getDao().saveOrUpdate(bean, dbTX);
	}	
	
	public List<CentroPobladoEntity> getCentrosPoblados(Integer periodo, String ccdd, String ccpp, String ccdi) {
		return getDao().getCentrosPoblados(periodo, ccdd, ccpp, ccdi);
	}
	*/
	
	public List<OdeiEntity> getOdeis() {
		return getDao().getOdeis();
	}
	
	public List<MesEnum> getMeses() {
		return Arrays.asList(MesEnum.values());
	}

	public Conglomerado findConglomeradoById(String codigo) throws SQLException {
		return getDao().findConglomeradoById(codigo);
	}

	public String getAnhoConglomerado(String conglome) throws SQLException {
		ConglomeradoEntity c = findConglomeradoEntity(conglome);
		if(c!=null)
			return c.anho;
		return null;
	}
	
	public OdeiEntity getOdei(String codigo) {
		return getDao().getOdei(codigo);
	}
}
