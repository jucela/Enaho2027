package gob.inei.enaho.fragment;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;

import org.json.JSONException;

public class SeguridadAlimentariaFragment4 
extends SeguridadAlimentariaFragment {
	@Override
	protected int getUbicacionActual() {
		return 4;
	}

	@Override
	protected Date getFechaReferencia() throws ParseException, SQLException, JSONException {
		//basado en 700A
		//CAMPOENA01_FECHAVISITA fv = enaho01Service.findFechaVisitaEntityByHogar(hogar);
		Date fecha = enaho01Service.findFecha800(getActivity(), hogar);	
		return fecha;
	}
	
}
