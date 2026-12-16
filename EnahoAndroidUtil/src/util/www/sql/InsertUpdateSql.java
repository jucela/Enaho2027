package util.www.sql;

import java.sql.SQLException;

public interface InsertUpdateSql {
	public void agregar(String columna, String valor) throws SQLException;
}
