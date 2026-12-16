package gob.inei.enaho.dao;

import android.content.Context;
import gob.inei.enaho.context.Configuracion;

public class MyDatabaseHelperReentrevista extends MyDatabaseHelper {

	public static final String DATABASE_NAME = "enaho"+Configuracion.nANHO+"_reentrevista.db";

	
	public MyDatabaseHelperReentrevista(Context ctx) {
		super(ctx,DATABASE_NAME);
	}
}
