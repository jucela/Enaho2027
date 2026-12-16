package gob.inei.enaho.dnce.components;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.dnce.components.widgets.ButtonSection;
import gob.inei.enaho2027.R;
import util.android.window.AceptarCancelarDialog;
import util.exception.ManejarExcepcion;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;

public class CancelarDialogEnaho 
extends AceptarCancelarDialog
{
	
	public CancelarDialogEnaho(Context context,ManejarExcepcion manejarExcepcion) {
		super(context, manejarExcepcion);
	}

	@Override
	protected void crearBotonesAceptarCancelar(LinearLayout ly) {
		btnAceptar = new ButtonComponent(ly.getContext(), gob.inei.dnce.R.style.btnStyleButtonGreen)
		.text(R.string.aceptar).size(200, 60);
				
		btnCancelar = new ButtonComponent(ly.getContext(), gob.inei.dnce.R.style.btnStyleButtonGreen)
		.text(R.string.fecha).size(200, 60);
		btnCancelar.setVisibility(View.GONE);
		ly.addView(new ButtonSection(ly.getContext(),(ButtonComponent)btnAceptar,(ButtonComponent)btnCancelar));
	}
	
	public void setMensaje(String texto) {
		LabelComponent lb = new LabelComponent(this.getContext()).textSize(20)
				.centrar().text(texto)
				.size(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.MATCH_PARENT)
				;
		getLayout().addView(lb);
	}
	
	
}
