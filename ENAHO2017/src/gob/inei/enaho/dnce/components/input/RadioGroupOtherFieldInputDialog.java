package gob.inei.enaho.dnce.components.input;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho2027.R;

import java.util.ArrayList;
import java.util.List;

import util.android.beans.ItemImpl;
import util.android.form.RadioButtonData;
import util.form.pregunta.ItemsOtro;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.Toast;

public class RadioGroupOtherFieldInputDialog
extends DialogFragmentComponentWithoutXML
{

	TableComponentEnaho1 tc;
	
	private final ItemsOtro itemsOtro;	
	private final RadioButtonData rbd;
	
	public static final String LITERAL_OTRO = "(OTRO)"; 
	
	public RadioGroupOtherFieldInputDialog(ItemsOtro itemsOtro, RadioButtonData rbd) {
//		this.fragmento = fragmento;
		this.setParent(itemsOtro.getFragmento());
		this.itemsOtro = itemsOtro;
		this.rbd = rbd;
	}
			
	@Override
	protected void buildFields() throws Exception {
		
		tc = new TableComponentEnaho1(getActivity(), this, false);
		tc.size(300, 590).dataColumHeight(55).headerHeight(55).headerTextSize(16);
		tc.addHeaderProperty(R.string.codigo, 1, "key");
		tc.addHeaderProperty(R.string.descripcion, 2, "label");
		//tc.filter("nomcarrera");
		
		List<ItemOtroEntity> lista = new ArrayList<ItemOtroEntity>();
		for(ItemImpl it : itemsOtro.getItems()) {
			ItemOtroEntity i = new ItemOtroEntity();
			i.key=it.getKey();
			
			if(it.getLabel().equals(""))
				i.label = LITERAL_OTRO;
			else
				i.label=it.getLabel();
			
			lista.add(i);
		}
		tc.setData(lista);
		registerForContextMenu(tc.getListView());
		
		getBtnAceptar().setVisibility(View.GONE);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(tc.getTableView()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
				
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return true;
	}
		
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		
		try {
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;			
			if(view.equals(tc.getListView())) {
				ItemOtroEntity it = (ItemOtroEntity) info.targetView.getTag();
				if(LITERAL_OTRO.equals(it.label))
					rbd.inOtro.setValor("") ;
				else
					rbd.inOtro.setValor(it.label);					
				
				if(rbd.inCodigoOtro!=null)
					rbd.inCodigoOtro.setValor(it.key);
				rbd.inOtro.requestFocus();
				dismiss();
			}
		} catch(Exception e) {
			String mensaje = "ERROR: "+e.toString();
			
			Toast toast = Toast.makeText(this.getActivity(),mensaje,Toast.LENGTH_LONG);
			toast.setGravity(Gravity.CENTER|Gravity.CENTER, 0, 0);
			toast.show();
			
			e.printStackTrace();
		}
	}

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		if (!getUserVisibleHint())
			return false;		
		return super.onContextItemSelected(item);
	}
}
