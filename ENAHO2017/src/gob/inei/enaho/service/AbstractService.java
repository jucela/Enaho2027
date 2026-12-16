package gob.inei.enaho.service;

import gob.inei.dnce.dao.SQLiteDAO;
import android.database.sqlite.SQLiteDatabase;

public abstract class AbstractService<D extends SQLiteDAO> {

	private D sqliteDAO;
	//private Context context;
	//protected MyDatabaseHelper dbh;
		
	public AbstractService() {
		//this.context=ctx;
		//this.dbh = new MyDatabaseHelper(ctx, DATABASE_NAME, DATABASE_VERSION);
	}
	
	public SQLiteDatabase startTX() {
		return null;
	}
		
	public void commitTX(SQLiteDatabase dbTX) {
		
	}
	
	public void endTX(SQLiteDatabase dbTX) {
		
	}

	public final D getDao() {
		return sqliteDAO;
	}

	public void setDao(D sqliteDAO) {
		this.sqliteDAO = sqliteDAO;
	}
	
	
}
