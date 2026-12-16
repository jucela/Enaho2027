package gob.inei.dnce.components;

import gob.inei.dnce.interfaces.Item;
import android.content.Context;

/**
 * 
 * @author Rdelacruz
 *
 */
public class TextPickerItem<E extends Item> 
extends TextPicker<E>
{

	public TextPickerItem(Context context) {
		super(context);
		
		this.setListener(new TextPickerListener<E>() {
			public String onItemToString(E item) {
				String codigo = item.getCodigo();
				String etiqueta = item.getNombre();
				if(codigo.isEmpty())
					return etiqueta;
				return codigo+". "+etiqueta;
			}
		});
	}
		
}
