package gob.inei.enaho.service;

import gob.inei.enaho.dao.ParameterDAO;
import gob.inei.enaho.model.entity.ParameterEntity;

import java.util.Map;

import android.database.sqlite.SQLiteDatabase;

public class ParameterService extends AbstractService<ParameterDAO> {

	public Map<Integer,ParameterEntity> getParameters() {
		return getDao().getParameters();
	}
	
	public boolean saveOrUpdate(ParameterEntity bean) {
		return getDao().saveOrUpdate(bean);
	}
	
	public boolean saveOrUpdate(ParameterEntity bean, SQLiteDatabase dbTX) {
		return getDao().saveOrUpdate(bean, dbTX);
	}
	
	public boolean executeQuery(String query) {	
		return getDao().executeQuery(query);
	}
}
