package gob.inei.enaho.dnce.components;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.enaho2027.R;
import android.content.res.Configuration;
import android.widget.LinearLayout;

public abstract class ObservacionesDialog 
extends DialogFragmentComponentWithoutXML
{
	private TextAreaField txtDescripcion;
	
	@Override
	protected void buildFields() throws Exception {
		Integer alto = 0;
		Configuration config = getActivity().getResources().getConfiguration();
		if(config.orientation == Configuration.ORIENTATION_LANDSCAPE) alto = 8;
			else alto = 10;
		txtDescripcion = new TextAreaField(getActivity())
		.maxLength(4000).size(alto*altoComponente, 500).soloTextoNumeroPunto();	
		txtDescripcion.setVerticalScrollBarEnabled(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.observaciones,txtDescripcion));
	}


	@Override
	protected void onCancelar() throws Exception {
		
	}

	public TextAreaField getTxtDescripcion() {
		return txtDescripcion;
	}

	
	
}
