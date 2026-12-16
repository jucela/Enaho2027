package gob.inei.enaho.dnce.components;

import gob.inei.dnce.components.Entity;
import gob.inei.dnce.components.TableComponent;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.dnce.interfaces.IFormComponent;
import gob.inei.enaho.fragment.enaho01a.Spelling;
import gob.inei.enaho2027.R;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;

public class TableComponentEnaho2 
extends TableComponent
{
	private View tableView;
	private List<String> mProperties;
	
	public TableComponentEnaho2(Context context, IFormComponent parent, boolean hasOrder) {
		super(context, parent, R.style.styleHeaderAzul_degradado, hasOrder);
		this.dataColumHeight(65).headerHeight(65).headerTextSize(19);
		mProperties = new ArrayList<String>();

	}
	
	public TableComponentEnaho2 addHeaderProperty(int stringId, float colSpan, String property) {
		this.addHeader(stringId, colSpan);
		mProperties.add(property);
		return this;
	}
	
	@Override
	protected Field[] getFieldsToView(Object item) {
		if(item instanceof Entity)
			return ((Entity)item).getFieldsEntities();
		return super.getFieldsToView(item);
	}
	
	@Override
	public View getTableView() {
		if(tableView==null)
			tableView = super.getTableView();
		return tableView;
	}
	
	@Override
	public void setData(List<? extends IDetailEntityComponent> data, String... properties) {
		getTableView();//Para crear el ListView
		
		String props[];
		if(properties.length==0) {
			props = new String[mProperties.size()];
			mProperties.toArray(props);
		}
		else {
			props = properties;
		}
		
		super.setData(data, props);
		
	}
	
	@Override
	public TextField setFilter() {
		TextField txtFilter = null;
		
		if(statusFilter){
			txtFilter = new TextField(context).size(50, 200).alfanumerico().hint(R.string.lblBusqueda);
			listView.setTextFilterEnabled(true);
			txtFilter.addTextChangedListener(new TextWatcher() {
				@Override
				public void onTextChanged(CharSequence s, int start, int before, int count) {

					if(adapter == null) return;
					
					String palabra = s.toString().toLowerCase();
					String palabraCorregida = palabra;
					if(palabra.length()>2) {
						Spelling spelling = new Spelling();						
						palabraCorregida = spelling.correct(palabra);
					}
					
					adapter.getFilter().filter(palabraCorregida.toUpperCase());		
					
				}
				@Override
				public void beforeTextChanged(CharSequence s, int start, int count,	int after) {}
				@Override
				public void afterTextChanged(Editable s) {}
			});
		}
		return txtFilter;
	}
}