package gob.inei.enaho.adapter;


import java.util.ArrayList;
import java.util.List;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

//Solo le quite el T extends Entity
public class ObjectSpinnerAdapter<T> extends ArrayAdapter<T> {
	
	private List<T> objetos;

	public ObjectSpinnerAdapter(Context context, int textViewResourceId,
			List<T> objects) {
		super(context, textViewResourceId, objects);
		objetos = new ArrayList<T>();
		//entities.add(null);
		objetos.addAll(objects);
	}

	@Override
	public View getView(int position, View convertView, ViewGroup parent) {
		TextView label = (TextView) super
				.getView(position, convertView, parent);
		label.setTextColor(Color.BLACK);
		label.setTextSize(18);
		if (this.getItem(position) == null) {
			label.setText("-- SELECCIONE --");
		} else {
			label.setText(this.getItem(position).toString());
		}
		return label;
	}

	@Override
	public View getDropDownView(int position, View convertView, ViewGroup parent) {
		TextView label = (TextView) super
				.getView(position, convertView, parent);
		label.setTextColor(Color.BLACK);
		label.setTextSize(20);
		label.setHeight(42);
		label.setGravity(Gravity.CENTER_VERTICAL);
		label.setTypeface(null, Typeface.BOLD);
		if (this.getItem(position) == null) {
			label.setText("-- SELECCIONE --");
		} else {
			label.setText(this.getItem(position).toString());
		}
		return label;
	}
	
	@Override
	public T getItem(int position) {
		return objetos.get(position);
	}
}
