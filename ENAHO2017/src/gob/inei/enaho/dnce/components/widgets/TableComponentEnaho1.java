package gob.inei.enaho.dnce.components.widgets;

import gob.inei.dnce.components.Entity;
import gob.inei.dnce.components.TableComponent;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.dnce.interfaces.IFormComponent;
import gob.inei.enaho2027.R;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import android.content.Context;
import android.view.View;

/*
.filter("tiket");//Filtra por nombre columna
 */

public class TableComponentEnaho1 
extends TableComponent
{
	//private TableComponentEnahoAdapter adapter;
	private View tableView;
	private List<String> mProperties;
	
	public TableComponentEnaho1(Context context, IFormComponent parent, boolean hasOrder) {
		super(context, parent, R.style.styleHeaderAzul_degradado, hasOrder);
		this.dataColumHeight(65).headerHeight(65).headerTextSize(19);
		mProperties = new ArrayList<String>();
		
		//addColorHeader(R.color.light_azul_acero);
	}
	
	public TableComponentEnaho1 addHeaderProperty(int stringId, float colSpan, String property) {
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
	
	/*
	public void setAdapter(TableComponentEnahoAdapter adapter) {
		getTableView();//Para crear el ListView
		
		//this.adapter = adapter;		
		//if(getListView()!=null) {
			super.setData(adapter.data, adapter.properties);
			adapter.inicializar(getListView());
		//}
	}
	*/
}
