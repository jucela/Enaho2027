package gob.inei.enaho.dao;

import java.sql.SQLException;

import android.database.Cursor;
import gob.inei.enaho.dnce.dao.SQLiteWithoutIdDao;
import util.android.sqlite.SQLiteUtil;
import util.form.respuesta.RegistroImpl;
import util.patron.command.Command1;

public class ConfiguracionDao extends SQLiteWithoutIdDao {
	
	public static final String T_CONFIGURACION = "CONFIGURACION"; 
	
	public ConfiguracionDao(MyDatabaseHelper dbh) {
		super(dbh);
	}
	
	public void saveOrUpdate(RegistroImpl reg) throws SQLException {
		saveOrUpdate(T_CONFIGURACION,reg,null);
	}
	
	public String findValor(String codigo) throws SQLException {
		String sql = "select * from configuracion where codigo='"+codigo+"'";
		
		final String a[] = new String[1];
		
		SQLiteUtil.executeQuery(dbh, sql, new Command1<Cursor>() {			
			@Override
			public void execute(Cursor cursor) {				
				a[0] = SQLiteUtil.getString(cursor,"VALOR");								
			}
		});		
		return a[0];
	}

}
