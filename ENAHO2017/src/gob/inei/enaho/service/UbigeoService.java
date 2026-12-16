package gob.inei.enaho.service;

import gob.inei.enaho.dao.UbigeoDAO;
import gob.inei.enaho.model.entity.DistEntity;
import gob.inei.enaho.model.entity.DptoEntity;
import gob.inei.enaho.model.entity.PaisEntity;
import gob.inei.enaho.model.entity.ProvEntity;
import gob.inei.enaho.model.entity.UbigeoEntity;

import java.util.List;

import android.database.sqlite.SQLiteDatabase;

public class UbigeoService extends AbstractService<UbigeoDAO> {
	
	
	public boolean saveOrUpdate(UbigeoEntity bean) {
		return getDao().saveOrUpdate(bean);
	}
	
	public boolean saveOrUpdate(UbigeoEntity bean, SQLiteDatabase dbTX) {
		return getDao().saveOrUpdate(bean, dbTX);
	}
	
	public List<UbigeoEntity> getDepartamentos() {
		return getDao().getDepartamentos();
	}
	
	public UbigeoEntity getDepartamento(String ccdd) {
		return getDao().getDepartamento(ccdd);
	}
	
	public List<UbigeoEntity> getProvincias(String ccdd) {
		return getDao().getProvincias(ccdd);
	}
	
	public UbigeoEntity getProvincia(String ccdd, String ccpp) {
		return getDao().getProvincia(ccdd, ccpp);
	}
	
	public List<UbigeoEntity> getDistritos(String ccdd, String ccpp) {
		return getDao().getDistritos(ccdd, ccpp);		
	}
	
	public UbigeoEntity getDistrito(String ccdd, String ccpp, String ccdi) {
		return getDao().getDistrito(ccdd, ccpp, ccdi);
	}

	public List<PaisEntity> findPaisesByContinente(String codContinente) {
		return getDao().findPaisesByContinente(codContinente);
	}
	
	public List<UbigeoEntity> findByDistrito(String distrito) {
		return getDao().findByDistrito(distrito);		
	}

	public boolean saveOrUpdate(DptoEntity entity, SQLiteDatabase dbTX) {
		return getDao().saveOrUpdate(entity, dbTX);
	}
	public boolean saveOrUpdate(ProvEntity entity, SQLiteDatabase dbTX) {
		return getDao().saveOrUpdate(entity, dbTX);
	}
	public boolean saveOrUpdate(DistEntity entity, SQLiteDatabase dbTX) {
		return getDao().saveOrUpdate(entity, dbTX);
	}
	
}
