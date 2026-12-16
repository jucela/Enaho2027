package gob.inei.dnce.components;

import gob.inei.dnce.R;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.dnce.util.Util;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout.LayoutParams;

public class ButtonComponent extends Button implements FieldComponent {
	
	private Context context;
	private String fieldName;
	
	public ButtonComponent(Context context, int style) {
		this(new ContextThemeWrapper(context, style), null, android.R.attr.textViewStyle);		
	}
	
	public ButtonComponent(Context context) {
		super(context);
		this.context = context;
		this.setSize(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT);
		this.setPadding(5, 0, 5, 0);
		this.setTypeface(this.getTypeface(), Typeface.BOLD);
		this.setFocusable(true);
		this.setFocusableInTouchMode(true);
		//this.setBackgroundColor(getResources().getColor(R.color.griscabece));
		
		this.setOnTouchListener(new View.OnTouchListener() {
			@Override
			public boolean onTouch(View v, MotionEvent event) {
				v.setFocusableInTouchMode(false);
				return false;
			}
		});
	}
	
	public ButtonComponent(Context context, AttributeSet attrs) {
		super(context, attrs);
		this.context = context;
		this.setSize(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
		this.setPadding(5, 0, 5, 0);
		this.setTypeface(this.getTypeface(), Typeface.BOLD);
		this.setFocusableInTouchMode(true);
		this.setBackgroundColor(getResources().getColor(R.color.griscabece));
	}
	
	public ButtonComponent(Context context, AttributeSet attrs, int defStyle) {
		super(context, attrs, defStyle);
		this.context = context;
		this.setFocusable(true);
		this.setFocusableInTouchMode(true);
		this.setOnTouchListener(new View.OnTouchListener() {
			@Override
			public boolean onTouch(View v, MotionEvent event) {
				v.setFocusableInTouchMode(false);
				return false;
			}
		});
	}
	
	public ButtonComponent(Context context, int question, String tags) {
		super(context);
		this.context = context;
		this.setText(getResources().getString(question));
		this.setTag(tags);
		this.setPadding(5, 0, 5, 0);
		this.setTypeface(this.getTypeface(), Typeface.BOLD);
		this.setFocusableInTouchMode(true);
		this.setSize(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
	}
	
	public void setSize(int ancho, int alto) {		
		LayoutParams lp = new LayoutParams(Util.getTamañoEscalado(this.context, ancho), Util.getTamañoEscalado(this.context, alto, 0.3f));
		lp.leftMargin = 20;		
		lp.rightMargin = 20;
		lp.topMargin = 10;
		lp.bottomMargin = 10;
		lp.gravity = Gravity.CENTER;
		this.setLayoutParams(lp);
	}
	
	public void setDrawableTop(int leftImage, int topImage, int rightImage, int bottomImage) {
		this.setGravity(Gravity.CENTER_HORIZONTAL|Gravity.TOP);
		this.setPadding(40, 25, 40, 25);
		this.setCompoundDrawablesWithIntrinsicBounds(getDrawable(leftImage), getDrawable(topImage), getDrawable(rightImage), getDrawable(bottomImage));		
	}
	
	private Drawable getDrawable(int image) {
		if(image == 0) return null;
		return getResources().getDrawable(image);
	}
	
	@Override
	public boolean performClick() {
		this.requestFocus();
		return super.performClick();
	}
	
	public ButtonComponent padding(int left, int top, int right, int bottom) { this.setPadding(left, top, right, bottom); return this;}
	public ButtonComponent drawableLeft(int leftImage) { this.setDrawableTop(leftImage, 0, 0, 0); return this;}
	public ButtonComponent drawableTop(int topImage) { this.setDrawableTop(0, topImage, 0, 0); return this;}
	public ButtonComponent size(int ancho, int alto) { this.setSize(ancho, alto); return this;}
	public ButtonComponent text(int text) { this.setText(getResources().getString(text)); return this;}
	public ButtonComponent centrar() { this.setGravity(Gravity.CENTER); return this;}
	public ButtonComponent image(int source) {
		this.setBackgroundColor( getResources().getColor(R.color.transparente));
		this.setBackgroundDrawable(getResources().getDrawable(source)); 
	return this;}	

	@Override
	public void setValue(Object aValue) { 
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object getValue() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Class<?> getValueClass() {
		return ButtonComponent.class;
	}
	
	@Override
	public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
		this.setFocusableInTouchMode(true);
		return super.requestFocus(direction, previouslyFocusedRect);
	}

	@Override
	public void setFieldName(String name) {
		this.fieldName = name;
	}

	@Override
	public String getFieldName() {
		return this.fieldName;
	}
}
