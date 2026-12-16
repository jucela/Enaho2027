package gob.inei.enaho.dnce.components.widgets;

import gob.inei.dnce.components.ButtonComponent;
import android.content.Context;
import android.view.Gravity;
import android.widget.LinearLayout;

public class ButtonSection 
extends QuestionSection
{
	public ButtonSection(Context context, ButtonComponent... components) {
		super(context, 0, Gravity.CENTER, LinearLayout.HORIZONTAL, components);
	}
}
