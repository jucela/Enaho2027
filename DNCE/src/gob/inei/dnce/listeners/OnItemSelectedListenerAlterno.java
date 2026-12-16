package gob.inei.dnce.listeners;

import android.view.View;
import android.widget.AdapterView;

public interface OnItemSelectedListenerAlterno {
	//retorna si debe continuar o no con el OnItemSelectedListener principal 
	boolean onItemSelectedAlterno(AdapterView<?> parent, View view, int position, long id);
}
