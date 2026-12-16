package util.android.form.respuesta;

import android.view.View;
import util.android.AndroidUtil;
import util.android.CuestionarioContextImpl;
import util.android.ViewUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.DialogOmision;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.respuesta.AbstractInput1;

public abstract class AbstractInputAndroid1<V extends View,C extends AbstractInputAndroid1<V,C>> 
extends AbstractInput1<C>
implements Input1Android
{
	protected final V view;
	
	public AbstractInputAndroid1(V view) {
		super();
		this.view = view;
	}
	
	protected final void eliminarDobleToque() {
		view.setFocusableInTouchMode(false);
	}
	
	@Override
	public void requestFocus() {		
		//getView().clearFocus();
		//getView().requestFocus();
		ViewUtil.requestFocus(getView());
	}
	
	@Override
	public V getView() {
		return view;
	}
	
	@Override
	public boolean soloPreguntarPorOmisiones(
			OnAceptarCancelarListener dialogAceptarCancelarListener) throws Exception {		
		DialogOmision d = new DialogOmision(getView().getContext(), this);
		d.setOnAceptarCancelarListener(dialogAceptarCancelarListener);
		return d.mostrar();		
	}
	
	
	public void manejarExcepcion(Exception e) {
		AndroidUtil.mostrarExcepcionEnToast(getView().getContext(), e);
	}

	@Override
	public String getValor() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected void soloSetValor(String valor) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void soloLimpiar() throws Exception {
		// TODO Auto-generated method stub
		
	}

	public C setContenedor(View view) {
		return super.setContenedor(new ContenedorGoneView(view));
	}
	
	protected final CuestionarioContext getCuestionarioContextDefault() {
		return CuestionarioContextImpl.getInstance(getView().getContext());
	}
}
