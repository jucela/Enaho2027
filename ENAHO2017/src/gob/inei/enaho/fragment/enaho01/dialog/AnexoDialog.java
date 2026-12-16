package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import android.graphics.Typeface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

public abstract class AnexoDialog extends DialogFragmentComponentWithoutXML	{
private TextView txt1;

	@Override
	protected void buildFields() throws Exception {		
		txt1 = new TextView(getActivity());
		formatoTextView(txt1);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(0,txt1));
		getBtnAceptar().setVisibility(View.GONE);
		getBtnCancelar().setText("Salir");
	}
		

	@Override
	protected void onCancelar() throws Exception {
		
	}

	public TextView getTxt1() {
		return txt1;
	}	
	
	public void formatoTextView(TextView tv) {
		tv.setPadding(14, 10, 7, 0);
		tv.setTextSize(getTextQuestionSize());
        tv.setTypeface(Typeface.DEFAULT_BOLD);		
	}

}

