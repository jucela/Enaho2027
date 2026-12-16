package util.android.widgets;

import java.util.ArrayList;
import java.util.List;

import com.androidutil.R;

import util.android.ViewUtil;
import util.form.Contenedor;
import util.form.respuesta.Input;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

public class LayoutPregunta 
extends LinearLayout
implements Contenedor 
{
	private final int padding;
	//private boolean contieneLayoutPregunta;
	private final List<Input> inputs;
	private TextView tvEtiqueta;
			
	public LayoutPregunta(Context context, AttributeSet attrs) {
		super(context,attrs);
		
		inputs = new ArrayList<Input>();
		
		Resources r = this.getResources();
		
		TypedArray ta = context.obtainStyledAttributes(attrs, R.styleable.AbstractView, 0, 0);
	    try {
	        String etiqueta = ta.getString(R.styleable.AbstractView_etiqueta);
	        if(etiqueta!=null) {
	        	setEtiqueta(etiqueta);
	        }
	    } finally {
	        ta.recycle();
	    }
        
		if(!ViewUtil.existeAttributo("orientation", attrs))
			this.setOrientation(LinearLayout.VERTICAL);
		
		this.setBackgroundResource(R.drawable.layout_pregunta_border);
		int b = (int) r.getDimension(R.dimen.pregunta_border);
		padding = (int) r.getDimension(R.dimen.pregunta_padding);
		this.setPadding(b+padding, b+padding, b+padding, b+padding);		
		
	}
	
	public LayoutPregunta setEtiqueta(String etiqueta) {
		if(tvEtiqueta==null) {
			tvEtiqueta = (TextView) View.inflate(getContext(), R.layout.text_view, null);        	
        	this.addView(tvEtiqueta);
		}
		tvEtiqueta.setText(etiqueta);
		return this;
	}
	
	public String getEtiqueta() {
		return tvEtiqueta==null? null : tvEtiqueta.getText().toString();
	}

	/*
	@Override
	public void setLayoutParams(android.view.ViewGroup.LayoutParams params) {		
		super.setLayoutParams(params);
	}
	*/
	
	@Override
	public void addView(View child, android.view.ViewGroup.LayoutParams params) {
		
		if(child instanceof Input) {
			inputs.add((Input)child);
		}
		
		//Eliminando el borde de los LayoutPregunta internos
		if(child instanceof ViewGroup) {
			ViewGroup viewGroup = (ViewGroup) child;
			List<View> hijos = ViewUtil.getAllChildren(viewGroup);
			for(View v: hijos) {
				if(v instanceof LayoutPregunta) {
					LayoutPregunta lp = (LayoutPregunta) v;
					lp.setBackgroundResource(R.drawable.layout_pregunta);
					lp.setPadding(padding, padding, padding, padding);
				}
				
				if(v instanceof Input) {
					inputs.add((Input)v);
				}
			}
		}
		super.addView(child,params);
	}	
	
	public LayoutPregunta setRelevancia(boolean relevancia) {
		for(Input in : inputs) {
			in.setRelevancia(false);
		}
		
		if(relevancia)
			mostrar();
		else
			ocultar();
			
		return this;
	}
	
	@Override
	public void ocultar() {
		//GONE: oculta el control y éste no ocupa espacio
		setVisibility(View.GONE);
	}
	
	@Override
	public void mostrar() {
		//APARECE LA VISTA
		setVisibility(View.VISIBLE);
	}
}
