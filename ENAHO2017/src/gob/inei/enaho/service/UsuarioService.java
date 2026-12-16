package gob.inei.enaho.service;
import gob.inei.enaho.dao.UsuarioDAO;
import gob.inei.enaho.model.entity.UsuarioEntity;
import android.database.sqlite.SQLiteDatabase;

public class UsuarioService extends AbstractService<UsuarioDAO> {
	
	public UsuarioEntity getUsuario(String login, String clave) {
		return getDao().getUsuario(login, clave);
	}
	
	public boolean saveOrUpdate(UsuarioEntity bean) {
		return getDao().saveOrUpdate(bean);
	}
	
	public boolean saveOrUpdate(UsuarioEntity bean, SQLiteDatabase dbTX) {
		return getDao().saveOrUpdate(bean, dbTX);
	}
}
