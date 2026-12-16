package gob.inei.dnce.util;

import android.database.SQLException;

public class MensajeException 
extends SQLException
{
	public MensajeException(String mensaje) {
		super(mensaje);
	}
}
