package gob.inei.enaho.fragment;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;

import org.json.JSONException;

public class SeguridadAlimentariaFragment1 
extends SeguridadAlimentariaFragment {

	@Override
	protected int getUbicacionActual() {
		return 1;
	}
	
	@Override
	protected Date getFechaReferencia() throws ParseException, SQLException, JSONException {
		Date fecha = enaho01Service.findFecha100(getActivity(), hogar);	
		return fecha;
	}
}
