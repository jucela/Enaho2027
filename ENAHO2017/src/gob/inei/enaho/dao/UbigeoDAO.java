package gob.inei.enaho.dao;

import java.sql.SQLException;
import java.util.List;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import gob.inei.dnce.dao.SQLiteDAO;
import gob.inei.enaho.model.entity.DistEntity;
import gob.inei.enaho.model.entity.DptoEntity;
import gob.inei.enaho.model.entity.PaisEntity;
import gob.inei.enaho.model.entity.ProvEntity;
import gob.inei.enaho.model.entity.UbigeoEntity;
import util.android.sqlite.SQLiteUtil;
import util.form.respuesta.RegistroImpl;

public class UbigeoDAO extends SQLiteDAO {
	
	public static final String T_DPTO = "DPTO";
	public static final String T_PROV = "PROV";
	public static final String T_DIST = "DISTRITO";
	
	//public static final String T_UBIGEO = "T_UBIGEO"; 
	public static final String T_UBIGEO = "V_UBIGEO"; 
	public static final String T_PAISES = "PAIS"; 

	public UbigeoDAO(MyDatabaseHelper dbh) {
		super(dbh);
	}
		
	public boolean saveOrUpdate(UbigeoEntity bean) {
		return this.saveOrUpdate(bean, null);
	}
	
	public boolean saveOrUpdate(UbigeoEntity bean, SQLiteDatabase dbTX) {
		if (dbTX == null) {
			dbTX = dbh.getWritableDatabase();
		}
		String oper = existeRegistro(dbTX, "UBIGEO", T_UBIGEO, "UBIGEO = ?", bean.ubigeo) ? "edit":"add";
		ContentValues content = new ContentValues();	
		String[] campos = bean.getFieldsSaveNames();	
		content = bean.getContentValues(content, -1, -1, campos);		
		boolean result;
		if (oper.equals("add")) {
			result = dbTX.insertOrThrow(T_UBIGEO, null, content)!=-1;
		} else {
			result = dbTX.update(T_UBIGEO, content, "UBIGEO = ?", new String[]{bean.ubigeo})>0;
		}		
		SQLiteDatabase.releaseMemory();		
		return result;
	}
	
	public boolean saveOrUpdate(DptoEntity entity, SQLiteDatabase dbTX) {
		RegistroImpl reg = new RegistroImpl();
		reg.agregar("CCDD", entity.ccdd);
		reg.agregar("NOMBREDD", entity.nombredd);
		try {
			SQLiteUtil.saveOrUpdate(dbTX, T_DPTO, reg, null);
		} catch (SQLException e) {
			return false;
		}
		return true;
	}
	
	public boolean saveOrUpdate(ProvEntity entity, SQLiteDatabase dbTX) {
		RegistroImpl reg = new RegistroImpl();
		reg.agregar("CCDD", entity.ccdd);
		reg.agregar("CCPP", entity.ccpp);
		reg.agregar("NOMBREPV", entity.nombrepv);
		try {
			SQLiteUtil.saveOrUpdate(dbTX, T_PROV, reg, null);
		} catch (SQLException e) {
			return false;
		}
		return true;
	}
	
	public boolean saveOrUpdate(DistEntity entity, SQLiteDatabase dbTX) {
		RegistroImpl reg = new RegistroImpl();
		reg.agregar("CCDD", entity.ccdd);
		reg.agregar("CCPP", entity.ccpp);
		reg.agregar("CCDI", entity.ccdi);
		reg.agregar("NOMBRE_DIST", entity.nombre_dist);
		reg.agregar("NOMBRE_CA", entity.nombre_ca);
		reg.agregar("CODODEI", entity.cododei);
		reg.agregar("ETAPA", entity.etapa);
		try {
			SQLiteUtil.saveOrUpdate(dbTX, T_DIST, reg, null);
		} catch (SQLException e) {
			return false;
		}
		return true;
	}
	
	public List<UbigeoEntity> getDepartamentos() {
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT DISTINCT CCDD AS UBIGEO, CCDD, DEPARTAMENTO").append(" ")
			.append("FROM ").append(T_UBIGEO).append(" ")
			.append("ORDER BY CCDD").append(" ");
		Query query = new Query(sb.toString());
		return getBeans(query, UbigeoEntity.class, "UBIGEO", "CCDD","DEPARTAMENTO");
	}
	
	public UbigeoEntity getDepartamento(String ccdd) {
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT DISTINCT CCDD AS UBIGEO, CCDD, DEPARTAMENTO").append(" ")
			.append("FROM ").append(T_UBIGEO).append(" ")
			.append("WHERE CCDD =?").append(" ")
			.append("ORDER BY CCDD").append(" ");
		Query query = new Query(sb.toString(), ccdd);
		return (UbigeoEntity) getBean(query, UbigeoEntity.class, "UBIGEO", "CCDD","DEPARTAMENTO");
	}
	
	public List<UbigeoEntity> getProvincias(String ccdd) {
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT DISTINCT CCDD||CCPP AS UBIGEO, CCDD, DEPARTAMENTO, CCPP, PROVINCIA").append(" ")
			.append("FROM ").append(T_UBIGEO).append(" ")
			.append("WHERE CCDD = ?").append(" ")
			.append("ORDER BY CCDD, CCPP").append(" ");
		Query query = new Query(sb.toString(), ccdd);
		return getBeans(query, UbigeoEntity.class, "UBIGEO", "CCDD","DEPARTAMENTO", "CCPP", "PROVINCIA");
	}
	
	public UbigeoEntity getProvincia(String ccdd, String ccpp) {
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT DISTINCT CCDD||CCPP AS UBIGEO, CCDD, DEPARTAMENTO, CCPP, PROVINCIA").append(" ")
			.append("FROM ").append(T_UBIGEO).append(" ")
			.append("WHERE CCDD=? AND CCPP=?").append(" ")
			.append("ORDER BY CCDD").append(" ");
		Query query = new Query(sb.toString(), ccdd, ccpp);
		return (UbigeoEntity) getBean(query, UbigeoEntity.class, "UBIGEO", "CCDD", "DEPARTAMENTO", "CCPP", "PROVINCIA");
	}
	
	public List<UbigeoEntity> getDistritos(String ccdd, String ccpp) {
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT DISTINCT UBIGEO, CCDD, DEPARTAMENTO, CCPP, PROVINCIA, CCDI, DISTRITO").append(" ")
			.append("FROM ").append(T_UBIGEO).append(" ")
			.append("WHERE CCDD = ? AND CCPP = ?").append(" ")
			.append("ORDER BY CCDD, CCPP, CCDI").append(" ");
		Query query = new Query(sb.toString(), ccdd, ccpp);
		return getBeans(query, UbigeoEntity.class, "UBIGEO", "CCDD", "DEPARTAMENTO", "CCPP", "PROVINCIA", "CCDI", "DISTRITO");
	}
	
	public UbigeoEntity getDistrito(String ccdd, String ccpp, String ccdi) {
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT DISTINCT UBIGEO, CCDD, DEPARTAMENTO, CCPP, PROVINCIA, CCDI, DISTRITO").append(" ")
			.append("FROM ").append(T_UBIGEO).append(" ")
			.append("WHERE CCDD=? AND CCPP=? AND CCDI=?").append(" ")
			.append("ORDER BY CCDD").append(" ");
		Query query = new Query(sb.toString(), ccdd, ccpp, ccdi);
		return (UbigeoEntity) getBean(query, UbigeoEntity.class, "UBIGEO", "CCDD", "DEPARTAMENTO", "CCPP", "PROVINCIA", "CCDI", "DISTRITO");
	}

	public List<PaisEntity> findPaisesByContinente(String codContinente) {
		return getBeans(T_PAISES,"CODCONTINENTE=?",PaisEntity.class,codContinente);
	}
	
	public List<UbigeoEntity> findByDistrito(String distrito) {
		StringBuilder sb = new StringBuilder();
		sb.append("SELECT UBIGEO, CCDD, DEPARTAMENTO, CCPP, PROVINCIA, CCDI, DISTRITO").append(" ")
			.append("FROM ").append(T_UBIGEO).append(" ");
			if(distrito!=null) {
				//distrito = EnahoUtil.setearAcentos(distrito);
				sb.append("WHERE DISTRITO LIKE '%" + distrito + "%' ");
			}
		sb.append("ORDER BY CCDD, CCPP, CCDI LIMIT 50").append(" ");
		Query query = new Query(sb.toString());
		return getBeans(query, UbigeoEntity.class, "UBIGEO", "CCDD", "DEPARTAMENTO", "CCPP", "PROVINCIA", "CCDI", "DISTRITO");
	}

	
}
