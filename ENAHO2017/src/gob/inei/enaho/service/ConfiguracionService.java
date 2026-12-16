package gob.inei.enaho.service;

import gob.inei.enaho.dao.ConfiguracionDao;

import java.sql.SQLException;

import util.form.respuesta.RegistroImpl;

public class ConfiguracionService 
extends AbstractService<ConfiguracionDao> {
	
	public void saveOrUpdate(RegistroImpl reg) throws SQLException {
		((ConfiguracionDao)getDao()).saveOrUpdate(reg);
	}

	public String findValor(String codigo) throws SQLException {		
		return ((ConfiguracionDao) getDao()).findValor(codigo);
	}

	public void guardarValor(String codigo, String valor) throws SQLException {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CODIGO", codigo);
		r.agregar("VALOR", valor);
		((ConfiguracionDao) getDao()).saveOrUpdate(r);
	}

}
