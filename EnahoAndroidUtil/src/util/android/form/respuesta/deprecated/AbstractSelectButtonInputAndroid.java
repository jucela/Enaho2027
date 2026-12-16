package util.android.form.respuesta.deprecated;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.androidutil.R;

import util.android.ViewUtil;
import util.android.form.respuesta.AbstractInputAndroid1;
import util.android.form.respuesta.EditTextInputCommand;
import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;

/*
 
 setValor(v)
   setearValor(v)
     procesarButtonSeleccionado()
   onCambioValor(v)
 
 onClick_Button
   procesarButtonSeleccionado()
   onCambioValor(v)
   
 onClick_Layout
   procesarButtonSeleccionado()
   onCambioValor(v)
   
 */

@Deprecated
public abstract class AbstractSelectButtonInputAndroid<C extends AbstractInputAndroid1<LinearLayout,C>, B extends CompoundButton> 
extends AbstractInputAndroid1<LinearLayout,C>
implements View.OnClickListener, View.OnLongClickListener
{
	private final EditTextInputGroup editTextInputGroup;
	
	private final Class<B> claseButton;
	protected final Map<String,String> etiquetas = new HashMap<String, String>();
	protected final Map<String,B> bMap;
	private boolean horizontal;
	
	public AbstractSelectButtonInputAndroid(LinearLayout viewGroup, Class<B> claseButton) {
		super(viewGroup);
		this.bMap = new HashMap<String, B>();	
		this.claseButton = claseButton;
		this.horizontal = viewGroup.getOrientation()==LinearLayout.HORIZONTAL;
		this.editTextInputGroup = new EditTextInputGroup(this);
	}
	
	//si se pone despues de agregar() no funciona
	@SuppressWarnings("unchecked")
	public C setHorizontal(boolean horizontal) {
		//LinearLayout.LayoutParams p = new LayoutParams(LinearLayout.LayoutParams.);
		if(horizontal) {
			//rg.setOrientation(RadioGroup.HORIZONTAL);
			view.setOrientation(LinearLayout.HORIZONTAL);
		}
		else {
			view.setOrientation(LinearLayout.VERTICAL);
		}
		
		this.horizontal = horizontal;
		return (C)this;
	}
	
	/*
	@Override
	protected void setearValor(String valor) {
		B rb = bMap.get(valor);
		if(rb!=null) {
			rb.setChecked(true);
			procesarButtonSeleccionado(rb,false);
		}
	}
	*/
	
	protected abstract B newButton(Context context);
	
	public final C agregar(String key, String etiqueta) throws Exception {		
		return agregar(key,etiqueta,(EditTextInputGroup.Params)null,null);
	}
	
	
	public final C agregarOtro(String key, String etiqueta, EditTextInputCommand comando) throws Exception {
		EditTextInputGroup.Params p = new EditTextInputGroup.Params();
		p.tipoOtro = EditTextInputGroup.TipoOtro.EDIT_TEXT;
		//p.onGuardarInput1Listener = onGuardarInput1Listener;		
		return agregar(key,etiqueta,p,comando);
	}
	
	
	@SuppressWarnings("unchecked")
	public final C agregar(String key, String etiqueta, EditTextInputGroup.Params editTextParams, EditTextInputCommand comando) throws Exception {
		agregarButton(key,etiqueta,editTextParams,comando);
		return (C)this;
	}
		
	protected final B agregarButton(
			String key, 
			String etiqueta, 
			EditTextInputGroup.Params editTextParams,
			EditTextInputCommand editTextCommand) throws Exception {
		
		B b = crearButton(key,etiqueta);

		//null: porque la etiqueta está en en un TextView. Entonces no irá en el radio button
		return agregarButton(b,key,null,editTextParams,editTextCommand);		
	}
	
	/**
	 * 
	 * @param b
	 * @param key
	 * @param etiqueta
	 * @param buttonParams Parametros para el Checkbox,RadioButton o Spinner
	 * @param editTextParams
	 * @param editTextCommand
	 * @return
	 * @throws Exception
	 */
	protected final B agregarButton(
			B b, 
			String key, 
			String etiqueta, 
			EditTextInputGroup.Params editTextParams,
			EditTextInputCommand editTextCommand) throws Exception {
		
		//b.setId(bMap.size());//NO USAR!! PORQUE EL ID DEBE SER UNICO EN TODO EL PROGRAMA
		//b.setId(View.NO_ID);
		
		b.setTag(key);
		if(etiqueta!=null)
			b.setText(etiqueta);		
		if(getPregunta().isSoloLectura()) {
			b.setEnabled(false);
		}
		
		b.setOnClickListener(this);
		b.setOnLongClickListener(this);
		
		bMap.put(key,b);		
		editTextInputGroup.agregar(view, key, editTextParams, editTextCommand);		
		//procesarButton(b,buttonCommand);		
		return b;
	}
	
	//protected abstract void procesarButtonParams(B b, InputParams buttonCommand);
	
	protected final B crearButton(String key, String etiqueta) {
		/*
		//NOTA: No inflar RadioButtons ya que se genera un comportamiento anómalo
		View v = View.inflate(this.getContext(), R.layout.view_radio, null);
		RadioButton rb = (RadioButton)v.findViewById(R.id.rb1);
		rb.setText(et);
		rbMap.put(key,rb);
		
		//removiendo hijo del padre inflado
		LinearLayout ly = (LinearLayout) rb.getParent();
		ly.removeView(rb); 
		*/
		
		B b = newButton(view.getContext());
		//b.setId(bMap.size());
		//descartado porque no se puede cambiar el estilo con código fuente
		//rb.setText(key+" "+etiqueta);
		
		LinearLayout ly = (LinearLayout) View.inflate(view.getContext(), R.layout.radio_layout, null);
		TextView tv = (TextView) ly.findViewWithTag("tv");
		etiquetas.put(key, etiqueta);
		tv.setText(key+" "+etiqueta);
		ly.addView(b, 0);//agregarlo antes del TextView
		ly.setTag(b);
				
		if(horizontal) {
			view.addView(ly);
		}
		else {//si es vertical
			ViewUtil.addViewMatch_Wrap(view, ly);//que ocupe todo lo ancho, para poder presionar
		}
		
		ly.setOnClickListener(new OnClickListener() {
			//CLICK EN LA ETIQUETA DEL BUTTON
			@Override
			public void onClick(View v) {//v: es el LinearLayout
				//Toast.makeText(rg.getContext(), "OnClickListener", Toast.LENGTH_LONG).show();
				if(!getPregunta().isSoloLectura()) {
					@SuppressWarnings("unchecked")
					B b = (B) v.getTag();					
					try {
						hacerCheck(b);
						AbstractSelectButtonInputAndroid.this.onClick(b);
					} catch (Exception e) {
						manejarExcepcion(e);
					}
				}
			}
		});
		
		ly.setOnLongClickListener(new View.OnLongClickListener() {			
			@Override
			public boolean onLongClick(View v) {
				@SuppressWarnings("unchecked")
				B b = (B) v.getTag();
				AbstractSelectButtonInputAndroid.this.onLongClick(b);
				return false;
			}
		});
		
		return b;
	}
	
	protected abstract void hacerCheck(B b);
	
	//CLICK EN EL BUTTON
	@SuppressWarnings("unchecked")
	@Override
	public void onClick(View v) {
		//Toast.makeText(getContext(), "onClick", Toast.LENGTH_LONG).show();
		try {
			procesarButtonSeleccionado((B) v);
			//onCambioValor(getValor());
			onCambioValor();
		} catch (Exception e) {
			manejarExcepcion(e);
		}
	}
	
	@Override
	public boolean onLongClick(View v) {
		return false;
	}
	
	private boolean isButton(View v) {
		return claseButton.isInstance(v);
	}
	
	@SuppressWarnings("unchecked")
	public final void agregarButtonsFromViewGroup(int enumerarDesde) throws Exception {
		List<View> hijos = ViewUtil.getAllChildren(this.view);		
		int i = enumerarDesde;
		for(View v : hijos) {
			if(isButton(v)) {
				String key = i+"";
				i++;
				agregarButton((B)v,key,key,null,null);
			}
		}
	}
	
	@SuppressWarnings("unchecked")
	public final void agregarButtonsFromViewGroup() throws Exception {
		List<View> hijos = ViewUtil.getAllChildren(this.view);
		
		for(View v : hijos) {
			if(isButton(v)) {
				String key = (String)v.getTag();
				agregarButton((B)v,key,key,null,null);
			}
		}
	}
	
	protected abstract void procesarButtonSeleccionado(B rbSeleccionado) throws Exception;
	
	protected final void setRelevanciaInputOtro(Button b, boolean relevancia) {
		if(b!=null)
			editTextInputGroup.setRelevanciaInputOtro((String) b.getTag(), relevancia);
	}
	
	public Collection<B> getButtons() {
		return bMap.values();
	}
	
	
	
	@Override
	public void soloLectura(boolean soloLectura) {
		for(B b : bMap.values()) {
			b.setEnabled(!soloLectura);
		}
	}
}
