package util.android.widgets;

import com.androidutil.R;

import util.android.ViewUtil;
import util.android.form.respuesta.EditTextInput;
import util.form.respuesta.Friend;
import util.form.respuesta.listener.OnCambioValor1Listener;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

@Deprecated
public class StringBusquedaView 
extends StringView
{
	private final Button btnBuscar;
	private final EditText tvResultado;
	
	private OnBuscarListener onBuscarListener;

	public StringBusquedaView(Context context, AttributeSet attrs) throws Exception {
		super(context, attrs);
		
		tvResultado = (EditText) View.inflate(getContext(), R.layout.edit_text, null);
		btnBuscar = new Button(getContext());
		btnBuscar.setText(this.getResources().getString(R.string.buscar));
		this.getLayoutHorizontal().addView(btnBuscar);
		
		/*
		LinearLayout ly = (LinearLayout) View.inflate(getContext(), R.layout.view_busqueda, null);		
		btnBuscar = (Button) ly.findViewWithTag("buscar");	
		tvResultado = (EditText) ly.findViewWithTag("resultado");
		*/
		
		final EditTextInput in = new EditTextInput(tvResultado);
		in.setSoloLectura(true).setValor("");
		
		btnBuscar.setOnClickListener(new OnClickListener() {			
			@Override
			public void onClick(View v) {
				buscar();
			}
		});		
		
		this.getInput().getView().setOnKeyListener(new OnKeyListener() {			
			@Override
			public boolean onKey(View v, int keyCode, KeyEvent event) {
				tvResultado.setText("");
				
				EditTextInput in = getInput();				
				//busqueda automática
				if(in.isTieneLongitud()) {
					String valor = in.getValor();
					if(valor!=null && valor.length()==in.getLongitud())
						buscar();
				}				
				return false;
			}
		});
		
		/*
		this.getInput().setOnSetValorListener(new OnSetValorListener() {			
			@Override
			public void onSetValor() {
				buscar();
			}
		});
		*/
		
		Friend.stringBusquedaView(this, new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				buscar();
			}
		});
		
		//ViewUtil.addViewMatch_Wrap(getLayoutRespuesta(), tvResultado);
		ViewUtil.addViewMatch_Wrap(this.getLayoutHorizontal(),tvResultado);
	}
	
	
	@Override
	protected void procesarTextView(TextView tv) {
		LayoutParams p = new LayoutParams(
				300,
				LayoutParams.WRAP_CONTENT);
		tv.setLayoutParams(p);
	}
	
	
	/*
	public void setOrientacionHorizontal(boolean horizontal) {
		if(horizontal) {
			this.getLayoutRespuesta().removeView(tvResultado);
			//this.getLayoutHorizontal().addView(tvResultado);
			ViewUtil.addViewWrap_Wrap(getLayoutRespuesta(), tvResultado);
		}
			
	}*/

	public void setOnBuscarListener(OnBuscarListener onBuscarListener) {
		this.onBuscarListener = onBuscarListener;
	}
	
	private void buscar() {
		try {
			if(onBuscarListener!=null) {
				onBuscarListener.onBuscar(getInput().getValor(), tvResultado);
			}
		} catch (Exception e) {
//			AndroidUtil.mostrarExcepcionEnToast(getContext(), e);
			getInput().manejarExcepcion(e);
		}
	}
	
}
