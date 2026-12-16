package gob.inei.enaho.service;

import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dao.PersonalDao;
import gob.inei.enaho.model.domain.persona.Encuestador;
import gob.inei.enaho.model.domain.persona.Personal;
import gob.inei.enaho.model.entity.CargoEntity;
import gob.inei.enaho.model.entity.PersonalEntity;

import java.sql.SQLException;
import java.util.List;

public class PersonalService
extends AbstractService<PersonalDao>
{
	
	public Personal findPosibleCodEncByDni(String dni) throws SQLException {
		Personal p = getDao().findPosibleEncuestadorActivoByDni(dni);
		if(p==null) {
			p = findPosibleSupervisorNacionalActivoByDni(dni);
		}
		return p;
	}

	public Personal findPosibleEncuestadorActivoByDni(String dni) throws SQLException {
		return getDao().findPosibleEncuestadorActivoByDni(dni);
	}
	
	public List<Encuestador> findPosiblesEncuestadoresActivosByOdei(String odei) throws SQLException {
		return getDao().findPosiblesEncuestadoresActivosByOdei(odei);
	}
	
	public List<Encuestador> findEncuestadoresTrabajaronVivienda(String conglome, String vivienda, String hogar) throws SQLException {
		return getDao().findEncuestadoresTrabajaronVivienda(conglome,vivienda, hogar);
	}

	public Personal findSupervisorLocalActivoByDni(String dni) throws SQLException {
		return getDao().findSupervisorLocalActivoByDni(dni);
	}	

	public Personal findPosibleSupervisorNacionalActivoByDni(String dni) throws SQLException {
		return getDao().findPosibleSupervisorNacionalActivoByDni(dni);
	}

	public Personal findCoordinadorDepartamentalActivoByDni(String dni) throws SQLException {
		return getDao().findCoordinadorDepartamentalActivoByDni(dni);
	}
	
	public Personal findPersonalByDni(String dni) throws SQLException {
		return getDao().findPersonalByDni(dni);
	}

	public PersonalEntity findByUsuarioClave(String usuario, String clave) {
		if (Configuracion.USUARIO_SIS.equals(usuario) && Configuracion.CLAVE_SIS.equals(clave)) {
			PersonalEntity p = new PersonalEntity();
			p.usuario = usuario;
			p.clave = clave;
			p.dni = "";
			p.movil = "1";
			p.reentrevista = "1";//Reentrevista
			return p;
		}
		return getDao().findByUsuarioClave(usuario,clave);
	}
	
	public PersonalEntity findByUsuario(String usuario) {		
		return getDao().findByUsuario(usuario);
	}
	
	public CargoEntity findCargoByDni(String dni) throws SQLException {
		return getDao().findCargoByDni(dni);
	}
	
	public CargoEntity findCargo(String codigo) throws SQLException {		
		return getDao().findCargo(codigo);
	}

	public void guardar(PersonalEntity p) throws SQLException {
		getDao().guardar(p);
	}


}
