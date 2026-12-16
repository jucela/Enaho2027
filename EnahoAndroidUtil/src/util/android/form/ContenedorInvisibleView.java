package util.android.form;

import android.view.View;
import util.form.Contenedor;

public class ContenedorInvisibleView 
implements Contenedor
{
	
	private final View view; 
	
	public ContenedorInvisibleView(View view) {
		this.view = view;
	}

	@Override
	public void ocultar() {
		view.setVisibility(View.INVISIBLE);
	}

	@Override
	public void mostrar() {
		view.setVisibility(View.VISIBLE);
	}

}
