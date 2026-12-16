package util.android.form;

import android.view.View;
import util.form.Contenedor;

public class ContenedorGoneView 
implements Contenedor
{
	
	private final View[] views; 
	
	public ContenedorGoneView(View ... views) {
		this.views = views;
	}

	@Override
	public void ocultar() {
		for(View v:views) {
			v.setVisibility(View.GONE);	
		}		
	}

	@Override
	public void mostrar() {
		for(View v:views) {
			v.setVisibility(View.VISIBLE);	
		}
	}

}
