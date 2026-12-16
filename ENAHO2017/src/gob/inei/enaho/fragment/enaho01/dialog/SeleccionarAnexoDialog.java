package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.GridFormComponent.Data;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import android.graphics.Typeface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

public abstract class SeleccionarAnexoDialog extends DialogFragmentComponentWithoutXML	{

	private LinearLayout contenedor;
	private final Data data;
	
	private final Map<String,String> textos;

	public SeleccionarAnexoDialog(Data data) {
		this.data = data;
		this.textos = new HashMap<String, String>();
	}

	@Override
	protected void buildFields() throws Exception {		
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		this.contenedor = contenedor;
		
		getBtnAceptar().setVisibility(View.GONE);
		getBtnCancelar().setText("Salir");
	}
	
	public void agregar(final String codigo, final String texto) {
		TextView txt1 = new TextView(getActivity());
		formatoTextView(txt1);
		LinearLayout ly = createQuestionSection(0,txt1);
		
		String cod;
		if(codigo!=null) {
			//data.setSubcodigo(codigo);
			cod = codigo;
		}
		else {
			cod = "";
		}
		
		
		ly.setTag(cod);
		ly.setOnLongClickListener(new View.OnLongClickListener() {			
			@Override
			public boolean onLongClick(View arg0) {
				String codigo = (String) arg0.getTag();
				String texto = textos.get(codigo);
				
				data.textFieldLectura.setText(codigo);
				data.textField.setText(texto.toUpperCase(Locale.getDefault()));				
				try {
					onCancelar();
					dismiss();
				} catch (Exception e) {
					e.printStackTrace();
				}
				return false;
			}
		});
		contenedor.addView(ly);
		txt1.setText(cod+". "+texto);
		
		textos.put(cod, texto);
	}
		

	@Override
	protected void onCancelar() throws Exception {
		
	}
	
	public void formatoTextView(TextView tv) {
		tv.setPadding(14, 10, 7, 0);
		tv.setTextSize(getTextQuestionSize());
        tv.setTypeface(Typeface.DEFAULT_BOLD);		
	}

}

