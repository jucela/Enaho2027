package gob.inei.enaho.dao;

import android.content.Context;
import gob.inei.enaho.context.Configuracion;

public class MyDatabaseHelperSupervision extends MyDatabaseHelper {

	public static final String DATABASE_NAME = "enaho"+Configuracion.nANHO+"_supervision.db";

	
	public MyDatabaseHelperSupervision(Context ctx) {
		super(ctx,DATABASE_NAME);
	}
}
