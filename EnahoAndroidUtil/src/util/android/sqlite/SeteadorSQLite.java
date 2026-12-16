package util.android.sqlite;

import android.database.Cursor;

public interface SeteadorSQLite<T> {
	void ejecutar(Cursor cr, T obj);
}
