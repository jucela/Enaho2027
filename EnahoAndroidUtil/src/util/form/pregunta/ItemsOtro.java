package util.form.pregunta;

import java.util.ArrayList;
import java.util.List;

import android.support.v4.app.Fragment;
import util.android.beans.ItemImpl;
import util.form.respuesta.listener.Input1Listener;

public class ItemsOtro 
{
	private final List<ItemImpl> items = new ArrayList<ItemImpl>();
	private final Fragment fragmento;
	private final Input1Listener listenerCodigo;
	
	public ItemsOtro(Fragment fragmento, Input1Listener listenerCodigo) {
		this.fragmento = fragmento;
		this.listenerCodigo = listenerCodigo;
	}
	
	public ItemsOtro agregar(String codigo, String etiqueta) {
		ItemImpl it = new ItemImpl();
		it.setKey(codigo.toUpperCase());
		it.setLabel(etiqueta.toUpperCase());
		items.add(it);
		return this;
	}

	public Fragment getFragmento() {
		return fragmento;
	}
	
	public List<ItemImpl> getItems() {
		return items;
	}

	public Input1Listener getListenerCodigo() {
		return listenerCodigo;
	}
	
}
