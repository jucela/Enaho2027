package util.android;

import android.content.Context;
import util.android.window.AceptarCancelarDialog;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;

public class CuestionarioContextImpl 
implements CuestionarioContext
{
	private static CuestionarioContextImpl instancia; 
	private final Context context;
	
	public static CuestionarioContext getInstance(Context context) {
		if(instancia==null) {
			instancia = new CuestionarioContextImpl(context);
		}
		return instancia;
	}
	
	private CuestionarioContextImpl(Context context) {
		this.context = context;
	}
	

	@Override
	public final void manejarExcepcion(Exception e) {
		AndroidUtil.mostrarExcepcionEnToast(context, e);
	}

	@Override
	public final void mostrarMensaje(String mensaje) {
		AndroidUtil.mostrarToast(context, mensaje);
	}
	
	@Override
	public final void mostrarDialogo(String mensaje, OnAceptarCancelarListener listener) {
		AceptarCancelarDialog d = new AceptarCancelarDialog(context, this);
		d.setTitle(mensaje);
		d.setOnAceptarCancelarListener(listener);
		d.show();
	}

}
