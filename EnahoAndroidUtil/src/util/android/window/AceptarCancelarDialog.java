package util.android.window;

import util.exception.ManejarExcepcion;

import com.androidutil.R;

import android.content.Context;
import android.content.DialogInterface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

public class AceptarCancelarDialog 
extends ScrollDialog
implements OnAceptarCancelarListener
{

	private final ManejarExcepcion mManejarExcepcion;
	
	private OnAceptarCancelarListener onAceptarCancelarListener;
	
	private final LinearLayout contenedor;
	
	//private OnAceptarCancelarListener onAceptarCancelarListenerAlternativo;
	
	/*
	public AceptarCancelarDialog(Context context) {	
		this(context,null);
	}
	*/
	
	protected Button btnAceptar;
	
	protected Button btnCancelar;
	
	public void setBotonesSiNo() {
		btnAceptar.setText("ACEPTAR...");
		btnCancelar.setText("CANCELAR...");
	}

	public AceptarCancelarDialog(Context context, ManejarExcepcion manejarExcepcion) {		
		super(context);
		//setCanceledOnTouchOutside(false);
		setCancelable(false);//Para evitar que se cierre al tocar fuera del Dialog
		
		this.mManejarExcepcion = manejarExcepcion;
		
		contenedor = new LinearLayout(context);
		contenedor.setOrientation(LinearLayout.VERTICAL);
		super.getLayout().addView(contenedor);
		
		crearBotonesAceptarCancelar(super.getLayout());
		
		btnAceptar.setOnClickListener(new View.OnClickListener() {					
			@Override
			public void onClick(View v) {			
				try {
					if(onAceptar())
						cancel();
				} catch (Exception e) {
					mManejarExcepcion.manejarExcepcion(e);
				}												
			}
		});
		
		btnCancelar.setOnClickListener(new View.OnClickListener() {					
			@Override
			public void onClick(View v) {			
				try {
					onCancelar();
					cancel();
				} catch (Exception e) {
					mManejarExcepcion.manejarExcepcion(e);
				}
			}
		});
		
		this.setOnDismissListener(new OnDismissListener() {
			@Override
			public void onDismiss(DialogInterface dialog) {
				try {
					onCerrar();
				}
				catch(Exception e) {
					mManejarExcepcion.manejarExcepcion(e);
				}
			}
		});
		
		
	}
	
	protected void crearBotonesAceptarCancelar(LinearLayout ly) {
		LinearLayout.LayoutParams p = 
				new LinearLayout.LayoutParams(
						LinearLayout.LayoutParams.WRAP_CONTENT,
						LinearLayout.LayoutParams.WRAP_CONTENT);
		p.gravity = Gravity.CENTER;
		
		LinearLayout lyAceptarCancelar = (LinearLayout) View.inflate(getContext(), R.layout.dialog_aceptar_cancelar, null);		
		ly.addView(lyAceptarCancelar,p);
		
		btnAceptar = (Button) findViewById(R.id.btnAceptar);
		btnCancelar = (Button) findViewById(R.id.btnCancelar);
	}
		
		
	public void setOnAceptarCancelarListener(
			OnAceptarCancelarListener onAceptarCancelarListener) {
		this.onAceptarCancelarListener = onAceptarCancelarListener;
	}

	
	@Override
	public boolean onAceptar() throws Exception {
		if(onAceptarCancelarListener!=null)
			return onAceptarCancelarListener.onAceptar();
		//if(onAceptarCancelarListenerAlternativo!=null)
		//	onAceptarCancelarListenerAlternativo.onAceptar();
		return true;
	}


	@Override
	public void onCancelar() throws Exception {
		if(onAceptarCancelarListener!=null)
			onAceptarCancelarListener.onCancelar();
		//if(onAceptarCancelarListenerAlternativo!=null)
		//	onAceptarCancelarListenerAlternativo.onCancelar();				
	}


	@Override
	public void onCerrar() throws Exception {
		if(onAceptarCancelarListener!=null)
			onAceptarCancelarListener.onCerrar();
		//if(onAceptarCancelarListenerAlternativo!=null)
		//	onAceptarCancelarListenerAlternativo.onCerrar();
	}


	@Override
	public LinearLayout getLayout() {
		return contenedor;
	}
		
}
