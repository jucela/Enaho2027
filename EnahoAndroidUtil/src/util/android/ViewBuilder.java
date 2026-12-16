package util.android;

import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;

public class ViewBuilder {
	
	private Context context;

	public ViewBuilder(Context context) {
		super();
		this.context = context;
	}
	
	public LinearLayout crearLinearLayout(int ancho, int alto) {		
		LinearLayout ly = new LinearLayout(context);
//		ly.setOrientation(LinearLayout.VERTICAL);
		ly.setLayoutParams(new LayoutParams(ancho,alto));
		return ly;
	}
	
	public LinearLayout crearLinearLayoutVerticalAnchoHijo(View hijo) {
		int ancho = hijo.getLayoutParams().width;
		//int ancho = LinearLayout.LayoutParams.WRAP_CONTENT;
		
		LinearLayout ly = new LinearLayout(context);
		ly.setOrientation(LinearLayout.VERTICAL);
		ly.setLayoutParams(new LayoutParams(ancho,LinearLayout.LayoutParams.WRAP_CONTENT));
		ly.setGravity(Gravity.CENTER_VERTICAL);
		ly.addView(hijo);
		return ly;
	}
}
