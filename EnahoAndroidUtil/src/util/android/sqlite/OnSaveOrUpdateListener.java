package util.android.sqlite;

import java.sql.SQLException;

import util.form.respuesta.Registro;
import android.database.sqlite.SQLiteDatabase;

public interface OnSaveOrUpdateListener 
{
	void onAntesInsert(SQLiteDatabase db, Registro reg) throws SQLException;
	void onAntesUpdate(SQLiteDatabase db, Registro reg) throws SQLException;
}
