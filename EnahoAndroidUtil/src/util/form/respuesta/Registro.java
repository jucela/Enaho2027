package util.form.respuesta;

import java.sql.SQLException;

import util.www.sql.InsertUpdateSql;

public interface Registro {
	//String getNombre();
	void agregarValoresSQL(InsertUpdateSql iuSql) throws SQLException;
	ValorObject getValor(String columna);
	String getValorString(String columna);
	void agregar(String columna, String valor);
	void iterar(ValorListener listener) throws Exception;
}
