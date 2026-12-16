package util.android.widgets.deprecated;

import util.android.ViewUtil;
import util.android.form.respuesta.ListViewInput;
import util.android.widgets.AbstractView;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TableLayout;

@Deprecated
public class ListFormView 
extends AbstractView<ListViewInput,ListFormView>
{
	
	public ListFormView(Context context, AttributeSet attrs) {
		super(context, attrs);		
	}
		
	@Override
	protected ListViewInput crearInput_agregarVistas() {		
		TableLayout tl = new TableLayout(getContext());
		ListViewInput in = new ListViewInput(tl);
		ViewUtil.addViewMatch_Wrap(this.getLayoutRespuesta(), tl);
		return in;	
	}
	
}
