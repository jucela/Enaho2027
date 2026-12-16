package util.android.adapters;

import java.util.List;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.androidutil.R;


public abstract class MiTablaAdapter<T> 
extends SampleTableAdapter
{
	
	protected final int width;//ancho
	protected final int height;//alto
	protected final List<T> lista;
	
	private final int columnCountDefault;
	
	public MiTablaAdapter(Context context, List<T> lista) {
		super(context);
		Resources resources = context.getResources();

		width = resources.getDimensionPixelSize(R.dimen.table_width);
		height = resources.getDimensionPixelSize(R.dimen.table_height);
		
		this.lista = lista;		
		
		int count = -1;
		for(int c=-1;c<=20; c++) {
			if(getCellString(-1,c)==null) {
				count = c;
				break;
			}			
		}
		columnCountDefault = count;
	}
	
	//Es el número de columnas no fijas. "column" va desde -1 hasta getColumnCount()-1. 
	@Override
	public int getColumnCount() {
		return columnCountDefault;
	}
	
	protected String getMensajeNoData() {
		return "No hay datos disponibles";
	}
	
	@Override
	public final String getPiePagina() {
		if(lista.isEmpty())
			return getMensajeNoData();
		return super.getPiePagina();
	}
	
	@Override
	public final View getView(int row, int column, View converView, ViewGroup parent) {				
		View v = super.getView(row, column, converView, parent);		
		if(row>=0) {
			v.setTag(lista.get(row));
			procesarView(v);
		}
		return v;
	}
	
	protected void procesarView(View v) {
		
	}

	@Override
	public final int getRowCount() {
		return lista.size();
	}

	@Override
	public int getWidth(int column) {
		return width;
	}

	@Override
	public int getHeight(int row) {
		return height;
	}
	
	@Override
	public int getLayoutResource(int row, int column) {
		final int layoutResource;
		switch (getItemViewType(row, column)) {
			case 0:
				layoutResource = R.layout.item_table1_header;
			break;
			//case 1:
			//	layoutResource = R.layout.item_table1;
			//break;
			default:
				layoutResource = R.layout.item_table1;
				//throw new RuntimeException("wtf?");
		}
		return layoutResource;
	}
	
	@Override
	public int getItemViewType(int row, int column) {
		return (row < 0) ? 0 : 1;
	}

	@Override
	public int getViewTypeCount() {
		return 2;
	}

	@Override
	protected void setText(TextView tv, int row, int column, String texto) {
		tv.setTextSize(20);
		super.setText(tv, row, column, texto);
	}
	
	
}
