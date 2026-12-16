package gob.inei.enaho.fragment;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;

import org.json.JSONException;

public class SeguridadAlimentariaFragment3 
extends SeguridadAlimentariaFragment {
	@Override
	protected int getUbicacionActual() {
		return 3;
	}
	
	@Override
	protected Date getFechaReferencia() throws ParseException, SQLException, JSONException {
		Date fecha = enaho01Service.findFecha602_612(getActivity(), hogar);	
		return fecha;
	}
}
