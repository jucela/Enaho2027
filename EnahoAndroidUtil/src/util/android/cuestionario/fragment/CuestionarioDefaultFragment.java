package util.android.cuestionario.fragment;

import util.form.respuesta.RegistroImpl;

import com.androidutil.R;

import android.widget.TextView;

//FRAGMENT: Minimo API 11
//http://developer.android.com/training/animation/screen-slide.html
public class CuestionarioDefaultFragment 
extends CuestionarioFragment {

	
	@Override
	public int getLayoutId() {
		return R.layout.pagina_no_encontrada;
	}

	@Override
	protected void procesarOnCreateView(PageView pv) {
		int pagina = pv.getPosition() + 1;        
        TextView tv = (TextView) pv.getRootView().findViewById(R.id.tvMensaje);
        tv.setText(getString(R.string.pagina_no_encontrada, pagina));//usando R.String dinamico
	}

	@Override
	protected void guardar(RegistroImpl reg) {
		
	}

	
	
}