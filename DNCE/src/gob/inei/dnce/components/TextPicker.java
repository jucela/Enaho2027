package gob.inei.dnce.components;

import gob.inei.dnce.R;

import java.util.ArrayList;
import java.util.List;

import android.content.Context;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Spinner;

/**
 * 
 * @author Rdelacruz
 *
 */
public class TextPicker<E> 
extends LinearLayout
{
	private LinearLayout lyComponente;
	
	private final TextField txtField;
	private final Spinner spinner;
	private final ArrayAdapter<String> spinnerAdapter;
	
	private final ImageButton imgBtnArriba;
	private final ImageButton imgBtnAbajo;
	
	private final List<E> lista;
	private int pos=-1;
	
	private TextPickerListener<E> listener;

	public TextPicker(Context context) {
		super(context);
		
		lyComponente = (LinearLayout) View.inflate(getContext(), R.layout.text_picker , null);
		
		txtField = (TextField) lyComponente.findViewById(R.id.textview);
		txtField.readOnly().setMaxLength(70);
		
		spinner = (Spinner) lyComponente.findViewById(R.id.spinner);
		spinnerAdapter = new ArrayAdapter<String>(context, android.R.layout.simple_spinner_item);
		spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
		spinner.setAdapter(spinnerAdapter);
		spinner.setVisibility(View.GONE);
		
		imgBtnArriba = (ImageButton) lyComponente.findViewById(R.id.arriba);
		imgBtnArriba.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				mover(1);
			}
		});
		
		imgBtnAbajo = (ImageButton) lyComponente.findViewById(R.id.abajo); 
		imgBtnAbajo.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				mover(-1);
			}
		});
		
		this.addView(lyComponente);
		
		lista = new ArrayList<E>();
		
		/*
		LinearLayout ly = (LinearLayout) View.inflate(getContext(), R.layout.view_busqueda, null);		
		btnBuscar = (Button) ly.findViewWithTag("buscar");	
		tvResultado = (EditText) ly.findViewWithTag("resultado");
		*/
		
		this.listener = new TextPickerListener<E>() {			
			@Override
			public String onItemToString(E item) {
				return item.toString();
			}
		};
	}
	
	private void mover(int n) {
		int p = pos + n;
		if(p>=0 && p<lista.size()) {
			txtField.setValue(listener.onItemToString(lista.get(p)));
			pos = p;
		}
	}
	
	public TextPicker<E> agregar(E item) {
		lista.add(item);
		spinnerAdapter.add(listener.onItemToString(item));
		return this;
	}

	public TextField getTxtField() {
		return txtField;
	}
	
	public static interface TextPickerListener<E> {
		String onItemToString(E item);
	}

	/*
	public static class ItemImpl implements Item {
		private String codigo;
		private String etiqueta;
		@Override
		public String toString() {
			if(codigo.isEmpty())
				return etiqueta;
			return codigo+". "+etiqueta;
		}
		
		public String getCodigo() {
			return codigo;
		}
		
		public String getEtiqueta() {
			return codigo;
		}
	}
	*/

	public E getItemSeleccionado() {
		if(pos<0)
			return null;
		return lista.get(pos);
	}

	public void setListener(TextPickerListener<E> listener) {
		this.listener = listener;
	}
	
	public void setItembyIndex(int n) {
		int p = pos + n;
		if(p>=0 && p<lista.size()) {
			txtField.setValue(listener.onItemToString(lista.get(p)));
			pos = p;
		}
	}

	public int getPos() {
		return pos;
	}	
	
}
