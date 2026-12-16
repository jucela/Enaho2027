package gob.inei.enaho.dnce.components.widgets;

import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho2027.R;
import android.content.Context;

public class GridComponentEnaho 
extends GridComponent2
{

	//private boolean build = false;
	
	public GridComponentEnaho(Context context, int columnas) {
		super(context, columnas);	
	}
		
	/*
	//Este metodo se ejecuta una sola vez, cuando la presente clase se agrega a su padre
	@Override
	public void setLayoutParams(android.view.ViewGroup.LayoutParams params) {
		if(!build)
			buildTable();
		super.setLayoutParams(params);
	}
	*/

	/*
	@Override
	@Deprecated
	public final void buildTable() {
		build = true;
		super.buildTable();		
	}*/
	public LabelComponent agregarLabelComponent(String stringID, int alto, int ancho) {
		return agregarLabelComponent(stringID,alto,ancho,-1);
	}
	
	public LabelComponent agregarLabelComponent(int stringID, int alto, int ancho) {
		return agregarLabelComponent(stringID,alto,ancho,-1);
	}
	
	public LabelComponent agregarLabelComponent(int stringID, int alto, int ancho, int colSpan) {
		return agregarLabelComponent(stringID,alto,ancho,colSpan,R.color.WhiteSmoke, false);
	}
	
	public LabelComponent agregarLabelComponent(String stringID, int alto, int ancho, int colSpan) {
		return agregarLabelComponent(stringID,alto,ancho,colSpan,R.color.WhiteSmoke, false);
	}
	
	public LabelComponent agregarLabelComponent(int stringID, int alto, int ancho, int colSpan, int color, boolean centrar) {
		LabelComponent lbl = new LabelComponent(this.getContext())
		.size(alto, ancho)
		.textSize(20)
		//.centrar()
		.negrita().colorFondo(color);
		
		if(centrar)
			lbl.centrar();
		
		if(stringID>0)
			lbl.text(stringID);
		
		if(colSpan>0)
			addComponent(lbl,colSpan);
		else
			addComponent(lbl);
		
		return lbl;
	}
	
	public LabelComponent agregarLabelComponent(String stringID, int alto, int ancho, int colSpan, int color, boolean centrar) {
		LabelComponent lbl = new LabelComponent(this.getContext())
		.size(alto, ancho)
		.textSize(14)
		//.centrar()
		.negrita().colorFondo(color);
		
		if(centrar)
			lbl.centrar();		
		
			lbl.text(stringID);
		
		if(colSpan>0)
			addComponent(lbl,colSpan);
		else
			addComponent(lbl);
		
		return lbl;
	}
	
	public TextField agregarTextField(int alto, int ancho) {
		return agregarTextField(alto,ancho,-1);
	}
	
	public TextField agregarTextField(int alto, int ancho, int colSpan) {
		
		TextField tf = new TextField(this.getContext())
				.size(alto, ancho).alfanumerico();
		
		if(colSpan>0)
			addComponent(tf,colSpan);
		else
			addComponent(tf);
		
		return tf;
	}
	
	public IntegerField agregarIntegerField(int alto, int ancho) {
		return agregarIntegerField(alto, ancho, -1);
	}
	
	public IntegerField agregarIntegerField(int alto, int ancho, int colSpan) {
		IntegerField tf = new IntegerField(this.getContext())
		.size(alto, ancho);

		if(colSpan>0)
			addComponent(tf,colSpan);
		else
			addComponent(tf);
		
		return tf;
	}


	public DateTimeField agregarDateField(int altoComponente, FragmentForm fragmento) {
		int anho = Configuracion.nANHO;
		
		DateTimeField txtFecha = new DateTimeField(this.getContext(), gob.inei.dnce.components.DateTimeField.TIPO_DIALOGO.FECHA)
		.showObject(DateTimeField.SHOW_HIDE.ALL, false).parent(fragmento)
		.setRangoYear(anho, anho).buttons("Aceptar", "Cancelar").size(altoComponente+15, 160);
		//.callback("onFechaChangeValue");
		this.addComponent(txtFecha);
		return txtFecha;
	}

	public DateTimeField agregarDateField(int altoComponente, FragmentForm fragmento, boolean isCurDate) {
		int anho = Configuracion.nANHO;
		
		DateTimeField txtFecha = new DateTimeField(this.getContext(), gob.inei.dnce.components.DateTimeField.TIPO_DIALOGO.FECHA, isCurDate)
		.showObject(DateTimeField.SHOW_HIDE.ALL, false).parent(fragmento)
		.setRangoYear(anho, anho+1).buttons("Aceptar", "Cancelar").size(altoComponente+15, 160);
		//.callback("onFechaChangeValue");
		this.addComponent(txtFecha);
		return txtFecha;
	}

	
	public DateTimeField agregarTimeField(int altoComponente, FragmentForm fragmento) {
		int anho = Configuracion.nANHO;
		
		DateTimeField txtHora = new DateTimeField(this.getContext(), gob.inei.dnce.components.DateTimeField.TIPO_DIALOGO.HORA)
		.showObject(DateTimeField.SHOW_HIDE.ALL, false).parent(fragmento)
		.setRangoYear(anho, anho).buttons("Aceptar", "Cancelar").size(altoComponente+15, 120);
		//.callback("onFechaChangeValue");
		this.addComponent(txtHora);
		return txtHora;
	}
	
	public DateTimeField agregarTimeField(int altoComponente, FragmentForm fragmento, boolean isCurDate) {
		int anho = Configuracion.nANHO;
		
		DateTimeField txtHora = new DateTimeField(this.getContext(), gob.inei.dnce.components.DateTimeField.TIPO_DIALOGO.HORA, isCurDate)
		.showObject(DateTimeField.SHOW_HIDE.ALL, false).parent(fragmento)
		.setRangoYear(anho, anho).buttons("Aceptar", "Cancelar").size(altoComponente+15, 120);
		//.callback("onFechaChangeValue");
		this.addComponent(txtHora);
		return txtHora;
	}


	/*
	public SpinnerField agregarSpinnerField(int alto, int ancho) {
		SpinnerField spn = new SpinnerField(this.getContext()).size(alto, ancho);
		addComponent(spn);
		return spn;
	}
	*/
}
