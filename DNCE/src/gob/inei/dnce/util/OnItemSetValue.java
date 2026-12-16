package gob.inei.dnce.util;

import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnSetValue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class OnItemSetValue 
implements OnSetValue
{
	
	private final Map<String,Item> mapItems;
	
	public OnItemSetValue(List<? extends Item> items) {
		mapItems = new HashMap<String, Item>();
		for(Item it : items) {
			mapItems.put(getKey(it.getCodigo(),it.getSubCodigo()), it);
		}		
	}	

	@Override
	public final String getValue(Pregunta item) throws Exception {
		Item it = mapItems.get(getKey(item.getCodigo(),item.getSubCodigo()));
		return it!=null ? it.getValor() : null;
	}
		
	public static String getKey(String codigo,String subcodigo) {
		if(subcodigo==null)
			return codigo;
		else
			return codigo+subcodigo;
	}
}
