package gob.inei.dnce.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.LinearLayout;
import gob.inei.dnce.R;
import gob.inei.dnce.util.Util;

/**
 * 
 * @author Rdelacruz
 * @since 27/02/2015
 */
public class CheckGroupOtherField 
extends LinearLayout
implements OnCheckedChangeListener
{

	private final String valorPorDefecto;
	private int altoCheckBox;
	private int anchoCheckBox;
	private final Map<String,CheckBoxField> buttons;
	private LinearLayout lyUltimo;
	
	private OnCheckedChangeListener onCheckedChangeListenerAlterno;
	
	public CheckGroupOtherField(Context context, 
			String valorPorDefecto, 
			int altoCheckBox, int anchoCheckBox) {
		super(context);
		this.valorPorDefecto = valorPorDefecto;
		this.altoCheckBox = altoCheckBox;
//		this.altoCheckBox = (int) (((double)altoCheckBox)*0.8);
		this.anchoCheckBox = anchoCheckBox;
		this.setOrientation(LinearLayout.VERTICAL);
		this.buttons = new HashMap<String, CheckBoxField>();
	}
	
	public boolean isChecked(String key) {
		CheckBoxField cb = buttons.get(key);
		return cb!=null && cb.isChecked();
	}
	
	public List<String> getKeysSeleccionados() {
		List<String> lista = new ArrayList<String>();
		for(Entry<String,CheckBoxField> e : buttons.entrySet()) {
			CheckBoxField cb = e.getValue();
			if(cb.isChecked())
				lista.add(e.getKey());
		}
		return lista;
	}
	
	public CheckBoxField getCheckBoxField(String key) {
		return buttons.get(key);
	}

	public CheckBoxField agregar(String key, int etiquetaID, View ... views) {
		return agregar(key,getContext().getResources().getString(etiquetaID));
	}
	
	
	private void agregar(View ... views) {
		LinearLayout ly = new LinearLayout(getContext());
		ly.setOrientation(LinearLayout.HORIZONTAL);
		//ly.setLayoutParams(new LayoutParams(anchoCheckBox, altoCheckBox + 10));
		ly.setLayoutParams(new LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
		
		for(View v : views) {
			ly.addView(v);
		}
		
		addView(ly);		
		lyUltimo = ly;
	}
	
	public CheckBoxField agregar(String key, String etiqueta, View ... views) {
		CheckBoxField cb = agregarCheck(key,etiqueta);
		
		View[] vistas = new View[1+views.length];
		vistas[0]=cb;
		for (int i = 0; i < views.length; i++) {
			vistas[i+1]=views[i];
		}
		
		agregar(vistas);
		return cb;
	}
	
	private CheckBoxField agregarCheck(String key, String etiqueta) {
		String vpd = valorPorDefecto;
		
		//igualando la longitd del valor por defecto a la longitud del key
		if(vpd.length()==1) {
			int n = key.length() - vpd.length();  
			for(int i=0; i<n; i++) {
				vpd = vpd.concat(valorPorDefecto);
			}	
		}
		
		CheckBoxField cb = new CheckBoxField(getContext(),-1, key+":"+vpd)
		.size(altoCheckBox, anchoCheckBox);
		cb.setText(etiqueta);
		cb.setOnCheckedChangeListener(this);
		cb.setOnCheckedChangeListenerAlterno(this);
		buttons.put(key, cb);
		return cb;
	}
	
	public Data agregarEspecifique(String key, int etiquetaID, TextField txtOTRO, TextBoxField txtCODIGO_OTRO, View ... views) {
		return agregarEspecifique(key,getContext().getResources().getString(etiquetaID), txtOTRO, txtCODIGO_OTRO, views);
	}
	public Data agregarEspecifique(String key, String etiqueta, TextField txtOTRO, TextBoxField txtCODIGO_OTRO, View ... views) {
		Data d = new Data();
		d.checkBox = agregarCheck(key, etiqueta);
		d.checkBox.size(altoCheckBox, LinearLayout.LayoutParams.WRAP_CONTENT);
		
		if(txtOTRO!=null) {
			d.textField = txtOTRO;
		}
		else {
			d.textField = new TextField(getContext())
			.maxLength(TextField.LONGITUD_MAXIMA_OTRO)
			.size(altoCheckBox, LinearLayout.LayoutParams.MATCH_PARENT)
			.hint(R.string.especifique);
		}
		
		d.txtCodigoOtro = txtCODIGO_OTRO;	
		
		d.checkBox.setTag(R.id.textview, d);
		
		Util.lockView(getContext(), true, d.textField);
		
		LinearLayout ly = new LinearLayout(getContext());
		ly.setOrientation(LinearLayout.HORIZONTAL);
		//ly.setLayoutParams(new LayoutParams(anchoCheckBox, altoCheckBox + 10));		
		ly.addView(d.checkBox);
		if(txtCODIGO_OTRO!=null)
			ly.addView(txtCODIGO_OTRO);
		ly.addView(d.textField);
		
		for(View v : views) {
			ly.addView(v);
		}
		
		agregar(ly);		
		return d;
	}


	public class Data {
//		public static final int CODIGO = 1;
		public CheckBoxField checkBox;
		public TextField textField;
		public TextBoxField txtCodigoOtro;
		public Object radioButtonData;
	}

	@Override
	public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {		
		if(onCheckedChangeListenerAlterno!=null)
			onCheckedChangeListenerAlterno.onCheckedChanged(buttonView, isChecked);
		
		Data dt = (Data) buttonView.getTag(R.id.textview);
		
		if(dt!=null && dt.textField!=null) {
			//Util.lockView(getContext(), !isChecked, tf);
			Util.lockView(getContext(), !buttonView.isChecked(), dt.textField);
		}		
		
	}

	
	//public OnCheckedChangeListener getOnCheckedChangeListenerAlterno() {
	//	return onCheckedChangeListenerAlterno;
	//}

	public void setOnCheckedChangeListenerAlterno(
			OnCheckedChangeListener onCheckedChangeListenerAlterno) {
		this.onCheckedChangeListenerAlterno = onCheckedChangeListenerAlterno;
	}

	public int getAltoCheckBox() {
		return altoCheckBox;
	}

	public int getAnchoCheckBox() {
		return anchoCheckBox;
	}

	public LinearLayout getLyUltimo() {
		return lyUltimo;
	}

	public void setAltoCheckBox(int altoCheckBox) {
		this.altoCheckBox = altoCheckBox;
	}

	public void setAnchoCheckBox(int anchoCheckBox) {
		this.anchoCheckBox = anchoCheckBox;
	}
	
	
}
