package util.android.sqlite;

import java.sql.SQLException;

import android.database.Cursor;

public interface CommandSQLite {
	Object execute(Cursor cr) throws SQLException;
}
