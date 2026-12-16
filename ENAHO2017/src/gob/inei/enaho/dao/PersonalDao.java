package gob.inei.enaho.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import android.database.Cursor;
import gob.inei.dnce.dao.DatabaseHelper;
import gob.inei.dnce.dao.SQLiteDAO;
import gob.inei.enaho.model.domain.persona.Cargo;
import gob.inei.enaho.model.domain.persona.Encuestador;
import gob.inei.enaho.model.domain.persona.Personal;
import gob.inei.enaho.model.entity.CargoEntity;
import gob.inei.enaho.model.entity.PersonalEntity;
import util.android.sqlite.CommandSQLite;
import util.android.sqlite.SQLiteUtil;
import util.android.sqlite.SelectSQLite;
import util.android.sqlite.SeteadorSQLite;
import util.patron.command.Command1;
import util.www.sql.WhereSqlDinamico;

public class PersonalDao
extends SQLiteDAO
{
	
	public static final String T_PERSONAL = "PERSONAL";
	public static final String T_CARGO = "CARGO";

	public PersonalDao(DatabaseHelper dbh) {
		super(dbh);
	}

	public Personal findPosibleEncuestadorActivoByDni(String dni) throws SQLException {
		if(dni==null || dni.trim().isEmpty())
			return null;
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and("dni=",dni);
		return getSelectPosiblesEncuestadoresActivos(w).getUnique(dbh);
	}
	
	public List<Encuestador> findPosiblesEncuestadoresActivosByOdei(String odei) throws SQLException {
		if(odei==null || odei.trim().isEmpty())
			return null;
		WhereSqlDinamico w = new WhereSqlDinamico();
		w.and("odei=",odei);
		return getSelectPosiblesEncuestadoresActivos(w).getLista(dbh);
	}

	private SelectSQLite<Encuestador> getSelectPosiblesEncuestadoresActivos(WhereSqlDinamico w) throws SQLException {
		SelectSQLite<Encuestador> s = new SelectSQLite<Encuestador>(Encuestador.class);
		s.setSelect("select *");
        s.setFrom("from Personal P");   
        //w.and("activo=1 and cargo in ('01','02','03','04','09')");
        w.and("activo=1 and cargo in ('01','02','03','04','08')");
        s.setWhereHaving(w.getSql());
        s.setOrderby("order by CARGO desc, P.APEPATERNO");
		
		s.setSeteador(new SeteadorSQLite<Encuestador>() {			
			@Override
			public void ejecutar(Cursor cr, Encuestador obj) {
				PersonalEntity.setear(cr,obj);
				
				try {
					CargoEntity c = findCargoByDni(obj.getDni());
					Cargo c1 = new Cargo();
					c1.setCodigo(c.cargo);
					c1.setNombre(c.nomcargo);
					c1.setAbreviatura(c.abrcargo);
					obj.setCargo(c1);
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		});		
		return s;
	}
	
	public Personal findSupervisorLocalActivoByDni(String dni) throws SQLException {
		return findPersonalActivoByDniCargos(dni,"03");
	}	

	public Personal findPosibleSupervisorNacionalActivoByDni(String dni) throws SQLException {
		return findPersonalActivoByDniCargos(dni,"01","19","20","10","09");
	}

	public Personal findCoordinadorDepartamentalActivoByDni(String dni) throws SQLException {
		return findPersonalActivoByDniCargos(dni,"02");
	}
	
	private Personal findPersonalActivoByDniCargos(String dni, String ... cargos) throws SQLException {
		StringBuilder sb = new StringBuilder();
		for(String c:cargos) {
			sb.append("'").append(c).append("',");			
		}
		sb.deleteCharAt(sb.length()-1);
		String sql = "select * from Personal where dni='"+dni+"' and cargo in ("+sb.toString()+")";
		return (Personal) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				Personal p = new Personal();
				PersonalEntity.setear(cr, p);
				return p;
			}
		});
	}
	
	public Personal findPersonalByDni(String dni) throws SQLException {
		String sql = "select * from Personal where dni='"+dni+"'";
		return (Personal) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				Personal p = new Personal();
				PersonalEntity.setear(cr, p);
				return p;
			}
		});
	}
	
	public List<Encuestador> findEncuestadoresTrabajaronVivienda(String conglome, String vivienda, String hogar) throws SQLException {
		String sql = "select p.* from ( select distinct conglome,vivienda,hogar,DNI_ENC \r\n" + 
				"from Campo_Visita_Encuestador\r\n" + 
				"where Conglome='"+conglome+"' and Vivienda='"+vivienda+"' and Hogar='"+hogar+"'\r\n" + 
				") v left join Personal p\r\n" +
				"on v.DNI_ENC=p.dni";
		final List<Encuestador> lista = new ArrayList<Encuestador>();
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor cr) throws Exception {
				Encuestador p = new Encuestador();
				PersonalEntity.setear(cr, p);
				lista.add(p);
			}
		});
		return lista;
		//Query query = new Query(sql);		
		//return getBeans(query,DiccionarioItem.class,getCamposDiccionarioItem());
	}

	public PersonalEntity findByUsuarioClave(String usuario, String clave) {		
		return (PersonalEntity) getBean(T_PERSONAL
				,"trim(USUARIO)=? AND trim(CLAVE)=? AND ACTIVO=1"
				,PersonalEntity.class
				,usuario, clave
				);
	}
	
	public PersonalEntity findByUsuario(String usuario) {		
		return (PersonalEntity) getBean(T_PERSONAL
				,"trim(USUARIO)=? AND ACTIVO=1"
				,PersonalEntity.class
				,usuario
				);
	}
	
	public CargoEntity findCargoByDni(String dni) throws SQLException {
		String sql = "select c.* from Personal p"
				+ " left join Cargo c on p.cargo=c.cargo"
				+ " where p.dni='"+dni+"'"
				;
		return (CargoEntity) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				CargoEntity c = new CargoEntity();
				c.cargo = SQLiteUtil.getString(cr, "CARGO");
				c.nomcargo = SQLiteUtil.getString(cr, "NOMCARGO");
				c.abrcargo = SQLiteUtil.getString(cr, "ABRCARGO");
				return c;
			}
		});
	}


	public CargoEntity findCargo(String codigo) throws SQLException {		
		String sql = "select * from Cargo where cargo='"+codigo+"'";
		return (CargoEntity) SQLiteUtil.executeQueryUnaVez(dbh, sql, new CommandSQLite() {			
			@Override
			public Object execute(Cursor cr) throws SQLException {
				CargoEntity c = new CargoEntity();
				c.cargo = SQLiteUtil.getString(cr, "CARGO");
				c.nomcargo = SQLiteUtil.getString(cr, "NOMCARGO");
				c.abrcargo = SQLiteUtil.getString(cr, "ABRCARGO");
				return c;
			}
		});
	}

	public void guardar(PersonalEntity p) throws SQLException {
		saveOrUpdate(T_PERSONAL, null,p,null);
	}
	
}
