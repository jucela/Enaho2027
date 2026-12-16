package util.android.form.respuesta;

import android.widget.TextView;

public class TextViewInput2 
extends AbstractInputAndroid2<TextViewInput,TextViewInput,TextViewInput2>
{
	final TextViewInput inTextView1;
	final TextViewInput inTextView2;
	
	public TextViewInput2(TextView textView1, TextView textView2) {
		inTextView1 = new TextViewInput(textView1);
		inTextView2 = new TextViewInput(textView2);
	}
	
	/*
	@Override
	public void setValor(String valor1, String valor2) {
		inTextView1.getTextView().setText(valor1);
		inTextView2.getTextView().setText(valor2);
	}*/


	@Override
	public TextViewInput getInput1() {
		return inTextView1;
	}


	@Override
	public TextViewInput getInput2() {
		return inTextView2;
	}

	@Override
	protected void soloLimpiar() throws Exception {
		
	}
}
