package gob.inei.enaho2027.activity;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.Resources.NotFoundException;
import android.graphics.Point;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.CellIdentityGsm;
import android.telephony.CellInfo;
import android.telephony.CellInfoGsm;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.background.Inicializacion;
import gob.inei.enaho.common.App;
import gob.inei.enaho.context.Aplicacion;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.service.CopiaBDService;
import gob.inei.enaho2027.R;
import util.android.AndroidUtil;
import util.exception.ManejarExcepcion;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.LinearLayout;
import android.widget.ImageView;

public class LoginActivity<YourActivity> 
extends Activity 
implements ManejarExcepcion
{
	private LinearLayout lyContainerPin; 
	private EditText txtUSUARIO, txtCLAVE, txtPIN;
	private TextView tvVERSION;
	private RadioButton rbModoEncuestador;
	private ModoLogueoSistemaEntrevistas mModo;
	private SubsistemaSistemaEntrevistas mTipo;
	//private RadioButton tbModoDigitador;
	private Button btnAdmin;
	private boolean isConnected;
	private boolean isGps;
	private boolean isSim;
	private boolean isRed;
	private boolean isDatosOn;
	
	private LinearLayout containerUsuario;
	private LinearLayout containerClave;
	private LinearLayout containerPin;

	private TextView labelUsuario;
	private TextView labelClave;
	private TextView labelPin;
	private ImageView btnMostrarClave;

	private boolean claveVisible = false;
	
	//private UsuarioService service = AppContext.getServices().getUsuarioService();
	private CopiaBDService copiaBDService = AppContext.getServices().getCopiaBDService();
	
	private void setModoLogueo(ModoLogueoSistemaEntrevistas modo) {
		mModo = modo;
		if(modo==ModoLogueoSistemaEntrevistas.DIGITADOR) {
			lyContainerPin.setVisibility(View.VISIBLE);
			txtPIN.setVisibility(View.VISIBLE);}
		else {
			lyContainerPin.setVisibility(View.GONE);
			txtPIN.setVisibility(View.GONE);
		}
	}
	
	private void setTipoBaseDatos(SubsistemaSistemaEntrevistas tipo) {
		mTipo = tipo;		
		Aplicacion.getAplicacion().inicializar(tipo);
	}

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.login_layout);
		
//		testCerrarVisitas();
		
		findViewById(R.id.imgTituloEncuesta).setOnLongClickListener(new View.OnLongClickListener() {			
			@Override
			public boolean onLongClick(View v) {
				Intent i = new Intent(getApplicationContext(), AboutActivity.class);
				startActivity(i);
				return false;
			}
		});
		
		txtUSUARIO = (EditText) findViewById(R.id.txtUSUARIO);
		txtUSUARIO.setOnLongClickListener(new View.OnLongClickListener() {			
			@Override
			public boolean onLongClick(View v) {
				txtUSUARIO.setText("ENC1");
				txtCLAVE.setText("123456");
				return false;
			}
		});
			
		txtCLAVE = (EditText) findViewById(R.id.txtCLAVE);			
		txtPIN   = (EditText) findViewById(R.id.txtPIN);
		lyContainerPin = (LinearLayout) findViewById(R.id.containerPin);
		lyContainerPin.setVisibility(View.GONE);
		txtPIN.setVisibility(View.GONE);
		
		containerUsuario = (LinearLayout) findViewById(R.id.containerUsuario);
		containerClave = (LinearLayout) findViewById(R.id.containerClave);
		containerPin = (LinearLayout) findViewById(R.id.containerPin);

		labelUsuario = (TextView) findViewById(R.id.labelUsuario);
		labelClave = (TextView) findViewById(R.id.labelClave);
		labelPin = (TextView) findViewById(R.id.labelPin);

		btnMostrarClave = (ImageView) findViewById(R.id.btnMostrarClave);

		inicializarCamposLogin();
		
		
		//txtUSUARIO.setText("JLAVADO");
		//txtCLAVE.setText("080488");	
		//System.out.println("JUCE: INICIO LOGIN");
		
		
		String gps   = "GPS";
		String conex = "CONEX";
		String sim   = "CHIP";
		String redes = "REDES";
		String datos = "DATOS";
		String operador="";
		if (Configuracion.FUNCIONALIDAD_GPSDATOS) {
			isGps = activoGps();		
			if ( !isGps ) {
				gps = "GPS OFF";
			}
			isConnected = activoDatos();		
			
			if (!isConnected ) {
				conex = "CONEX OFF";
			}
			isSim = tieneSim();
			
			if (!isSim ) {
				sim = "CHIP OFF";
			}
			isRed = isRedesEnabled();
			
			if (!isRed ) {
				redes = "REDES OFF";
			}		
			isDatosOn = isMobileDataEnabled2();
			
			if (!isRed ) {
				datos = "DATOS OFF";
			}
			operador= getCellularInfo();
		}
		
		/*
		List<Integer> operadoras = operadoresDisponibles();
		for (Integer item: operadoras) {
			operadores = operadores +" "+ item; 
		}
		*/
		tvVERSION = (TextView) findViewById(R.id.tvVERSION);
		String version = getResources().getString(R.string.app_version);
		try {
			version +=  " " + App.getInstance().getVersion(this);
		} catch (NotFoundException e) {
			Log.e(this.getClass().toString(), e.toString(),e);
		} catch (NameNotFoundException e) {
			Log.e(this.getClass().toString(), e.toString(),e);
		}
		
		if (Configuracion.FUNCIONALIDAD_GPSDATOS) {
			tvVERSION.setText(version+" - "+sim+ " - "+operador+" - "+gps);
		} else {
			tvVERSION.setText(version);
		}
		
		btnAdmin = (Button) findViewById(R.id.btnAdmin);
		btnAdmin.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				Intent i = new Intent(getApplicationContext(), AdminActivity.class);
				startActivity(i);
			}
		});
		
		
		
//		String PACKAGE_NAME = getApplicationContext().getPackageName();		
		//if(!PACKAGE_NAME.equals("gob.inei.enaho2017_admin")) {
		//	btnAdmin.setVisibility(View.GONE);
		//}
		btnAdmin.setVisibility(View.GONE);
				
		AndroidUtil.ocultarTeclado(this);
						
		//CREANDO CARPETAS
		AppContext.crearCarpeta("config");
		AppContext.crearCarpeta("backups");
		
		//txtUSUARIO.setText("SIS");
		//txtCLAVE.setText("123");		
		
		inicializarRBModo();
		inicializarRBBase();
	}
	
	private void inicializarRBModo() {		
		rbModoEncuestador = (RadioButton) findViewById(R.id.radio_encuestador);
		rbModoEncuestador.setChecked(true);		
		setModoLogueo(ModoLogueoSistemaEntrevistas.ENCUESTADOR);
	}
	
	private void inicializarRBBase() {
		RadioButton rbSupervisor = (RadioButton) findViewById(R.id.rbSupervision);
		if(!Configuracion.FUNCIONALIDAD_MODO_SUPERVISION) {
			rbSupervisor.setVisibility(View.GONE);
		}
		
		SubsistemaSistemaEntrevistas tipo = Preferencias.getSubsistema(this);
		
		switch(tipo) {
		case CAMPO:
			((RadioButton) findViewById(R.id.rbCampo)).setChecked(true);
			break;
		case REENTREVISTA:
			((RadioButton) findViewById(R.id.rbReentrevista)).setChecked(true);
			break;
		case SUPERVISION:
			((RadioButton) findViewById(R.id.rbSupervision)).setChecked(true);
			break;
		}
		
		setTipoBaseDatos(tipo);
	}
		

	@Override
	public void manejarExcepcion(Exception e) {
		ToastMessage.msgBox(this, "ERROR: "+e.getMessage(),
				ToastMessage.MESSAGE_ERROR,
				ToastMessage.DURATION_LONG);	
		Log.e("CuestionarioActivity", "ERROR: ", e);
		//e.printStackTrace();
	}
	

	@SuppressWarnings("unused")
	private void test() {
		Display display = this.getWindowManager().getDefaultDisplay();
		FragmentForm.SIZE_DISPLAY = new Point();
		display.getSize(FragmentForm.SIZE_DISPLAY);
		
		
		GridLayout grid = (GridLayout) findViewById(R.id.grid);		
		GridComponent2 gc = new GridComponent2(this,2);
		TextField tf = new TextField(this).size(100, 300);
		tf.setText("PRUEBA");
		gc.addComponent(tf);
		
		grid.addView(gc.component());
	}

	@Override
	public void onBackPressed() {
		super.onDestroy();
		finish();
		return;
	}
	
	public Boolean activoGps() {
		final LocationManager manager = (LocationManager) getSystemService( Context.LOCATION_SERVICE );		
		return manager.isProviderEnabled( LocationManager.GPS_PROVIDER); 
	}
	
	public Boolean activoDatos() {
		ConnectivityManager cm = (ConnectivityManager)getApplicationContext().getSystemService(Context.CONNECTIVITY_SERVICE);

		NetworkInfo activeNetwork = cm.getActiveNetworkInfo();		 
		return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
	}
	
	public Boolean tieneSim() {
		Boolean estado = true;
		TelephonyManager telMgr = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
	    int simState = telMgr.getSimState();
	            switch (simState) {
	                case TelephonyManager.SIM_STATE_ABSENT:
	                    estado = false;
	                    break;
	            }		 
		return estado;
	}
	public boolean isMobileDataEnabled(){
	    boolean mobileDataEnabled = false;
	    ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
	    try {
	        Class cmClass = Class.forName(cm.getClass().getName());
	        Method method = cmClass.getDeclaredMethod("getMobileDataEnabled");
	        method.setAccessible(true);

	        mobileDataEnabled = (Boolean)method.invoke(cm);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return mobileDataEnabled;
	}
	
	private static boolean isMobileDataEnabledFromLollipop(Context context) {
	    boolean state = false;
	    
	        state = Settings.Global.getInt(context.getContentResolver(), "mobile_data", 0) == 1;
	    
	    return state;
	}
	
	private boolean isMobileDataEnabled2() {
		ConnectivityManager cm = (ConnectivityManager)getApplicationContext().getSystemService(Context.CONNECTIVITY_SERVICE); 
		NetworkInfo activeNetwork = cm.getActiveNetworkInfo(); 
		boolean isConnected = activeNetwork != null && activeNetwork.isConnectedOrConnecting(); 
		if(isConnected) {
			if(activeNetwork.getType()==ConnectivityManager.TYPE_MOBILE) return true; else return false; 
			} else return false; 
	}

	public boolean isRedesEnabled() {
		ConnectivityManager cm = (ConnectivityManager)getSystemService(Context.CONNECTIVITY_SERVICE);
		NetworkInfo ni = cm.getNetworkInfo(ConnectivityManager.TYPE_MOBILE);	
		if (ni == null) {
		    // Device does not have mobile data capability
			return false;
		}
		return true;
	}
	
	public List<Integer> operadoresDisponibles() {
		TelephonyManager tm = (TelephonyManager)getSystemService(TELEPHONY_SERVICE);
		List<CellInfo> cellinoflist= tm.getAllCellInfo();
		List<Integer> operadoras = new ArrayList<Integer>();
		for(CellInfo cellinfo : cellinoflist)
		{	
			CellInfoGsm GSMinfo = (CellInfoGsm) cellinfo;
			CellIdentityGsm gsmCellIdentity= GSMinfo.getCellIdentity();
			if(gsmCellIdentity!= null) {
			        operadoras.add(gsmCellIdentity.getMnc());	     
			    }	 
		}
		return operadoras;
	}
	
	public String getCellularInfo()
    {
		TelephonyManager telephonyManager = (TelephonyManager)getSystemService(TELEPHONY_SERVICE);
        String cellularInfo = "";
        if(telephonyManager.getCellLocation()==null) {
        	cellularInfo = "SIN RED";
        }
        else {
        	int primaryCellId = Integer.parseInt(telephonyManager.getCellLocation().toString().split(",")[1]);
            int trackingAreaCode = Integer.parseInt(telephonyManager.getCellLocation().toString().split(",")[0].replace("[", ""));        	        	
            String networkOperator = telephonyManager.getNetworkOperator();
            //String MCC =networkOperator.substring(0,3);
            String MNC =networkOperator.substring(3);
            int mnc = 0;
            try {
            	mnc = Integer.parseInt(MNC);
            }
            catch(Exception e) {
            	
            }
            switch (mnc) {
			case 6:
				cellularInfo="MOVISTAR"+" "+primaryCellId+" "+trackingAreaCode;
				break;
			case 10:
				cellularInfo="CLARO"+" "+primaryCellId+" "+trackingAreaCode;
				break;
			case 15:
				cellularInfo="BITEL"+" "+primaryCellId+" "+trackingAreaCode;
				break;
			case 17:
				cellularInfo="BITEL"+" "+primaryCellId+" "+trackingAreaCode;
			break;
			default:
				break;
			}            
        }
        //cellularInfo = log;
        return cellularInfo;
    }

	public void cerrar(View v) {
		try {
			copiaBDService.generarEnMemoriaInterna(getApplicationContext());
		} catch (IOException e) {
			Log.e(this.getClass().toString(), e.getMessage(), e);
		} 
		android.os.Process.killProcess(android.os.Process.myPid());
		finish();
	}

	public void validarLogin(View v) {
		System.out.println("PRUEBA");
		v.setEnabled(false);
		if (valida()) {
			String usuario = txtUSUARIO.getText().toString().trim(); 
			String clave = txtCLAVE.getText().toString().trim();
			
			if(usuario.equals("ADMIN") && clave.equals("270314")) {
				btnAdmin.setVisibility(View.VISIBLE);
			}
			else {	
			
				Inicializacion i = new Inicializacion(LoginActivity.this);
				i.setUsuario(usuario);
				i.setClave(clave);
				i.setModoLogueo(mModo);
				i.setTipoBaseDatos(mTipo);
				i.setPin(txtPIN.getText().toString());
				i.execute();
			}
		}
		v.setEnabled(true);
	}
		
	public void onRadioButtonClicked(View view) {
		System.out.println("LOGIN");
	    boolean checked = ((RadioButton) view).isChecked();
	    switch(view.getId()) {
	        case R.id.radio_encuestador:
	            if (checked) {
	            	setModoLogueo(ModoLogueoSistemaEntrevistas.ENCUESTADOR);	                              
	            }
	            break;
	        case R.id.radio_digitador:
	            if (checked) {
	            	
	            	new AlertDialog.Builder(LoginActivity.this)
		              .setTitle("Modo de Acceso")
		              .setMessage("Estás seguro de iniciar en MODO DIGITADOR")
		              .setCancelable(false) //modal
		              .setNegativeButton("Cancelar", new OnClickListener() {
						@Override
						public void onClick(DialogInterface dialog, int which) {
							rbModoEncuestador.setChecked(true);
							setModoLogueo(ModoLogueoSistemaEntrevistas.ENCUESTADOR);
						}
					})
		              .setPositiveButton("Aceptar", new OnClickListener() {
		                  @Override
		                  public void onClick(DialogInterface dialog, int which) {
		                	  setModoLogueo(ModoLogueoSistemaEntrevistas.DIGITADOR);  
		                  }
		              }).create().show();
	            }
	            break;	        	            
	    }
	    
	    switch(view.getId()) {
		    case R.id.rbCampo:
	    		setTipoBaseDatos(SubsistemaSistemaEntrevistas.CAMPO);
	        break;
		    case R.id.rbReentrevista:
	    		setTipoBaseDatos(SubsistemaSistemaEntrevistas.REENTREVISTA);
	        break;
	    	case R.id.rbSupervision:
	    		setTipoBaseDatos(SubsistemaSistemaEntrevistas.SUPERVISION);
            break;
	    }
	}

	public boolean valida() {
		
//		if(mModo == ModoLogueoSistemaEntrevistas.DIGITADOR && (Util.esVacio(txtPIN) || txtPIN.getText().toString().length()!=4 )) {
//			if(!Preferencias.getCuestionarioReducido(getBaseContext())) {
//				ToastMessage.msgBox(this, "El PIN debe tener 4 digitos",
//						ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_SHORT);
//				return false;
//			}
//		}
		
		if (Util.esVacio(txtUSUARIO)) {
			ToastMessage.msgBox(this, "El usuario no puede estar vacio",
					ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_SHORT);
			return false;
		}
		if (Util.esVacio(txtUSUARIO)) {
			ToastMessage.msgBox(this, "La clave no puede estar vacia",
					ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_SHORT);
			return false;
		}
		if (Configuracion.FUNCIONALIDAD_GPSDATOS) { 
		isGps = activoGps();
		if (!isGps && mModo == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
			ToastMessage.msgBox(this, "Debe tener activo el GPS",
					ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_SHORT);
			return false;
		}
		
		isSim = tieneSim();
		if (!isSim && mModo == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
			ToastMessage.msgBox(this, "Debe tener Chip en el tablet",
					ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_SHORT);
			return false;
		}
		
		isRed = isRedesEnabled();
		
		isConnected = activoDatos();
		if (isRed && !isConnected && mModo == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
			ToastMessage.msgBox(this, "Debe tener activo el Plan de Datos",
					ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_SHORT);
			return false;
		}
		}
		return true;
	}
	


private void inicializarCamposLogin() {

    configurarCampo(txtUSUARIO, labelUsuario, containerUsuario);
    configurarCampo(txtCLAVE, labelClave, containerClave);
    configurarCampo(txtPIN, labelPin, containerPin);

    btnMostrarClave.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            alternarVisibilidadClave();
        }
    });
}

private void configurarCampo(
        final EditText editText,
        final TextView label,
        final LinearLayout container) {

    actualizarCampo(editText, label, container);

    editText.setOnFocusChangeListener(new View.OnFocusChangeListener() {
        @Override
        public void onFocusChange(View v, boolean hasFocus) {
            actualizarCampo(editText, label, container);
        }
    });

    editText.addTextChangedListener(new TextWatcher() {

        @Override
        public void beforeTextChanged(
                CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(
                CharSequence s, int start, int before, int count) {

            actualizarCampo(editText, label, container);
        }

        @Override
        public void afterTextChanged(Editable s) {
        }
    });
}

	private void actualizarCampox(
	        EditText editText,
	        TextView label,
	        LinearLayout container) {
	
	    boolean tieneTexto = editText.getText().length() > 0;
	    boolean tieneFoco = editText.hasFocus();
	
	    label.setVisibility(
	            (tieneTexto || tieneFoco) ? View.VISIBLE : View.GONE);
	
	    if (tieneTexto || tieneFoco) {
	        container.setBackgroundResource(
	                R.drawable.bg_input_focused);
	    } else {
	        container.setBackgroundResource(
	                R.drawable.bg_input_normal);
	    }
	}
	

	private void actualizarCampo(
	        EditText editText,
	        TextView label,
	        LinearLayout container) {
	
	    boolean tieneTexto = editText.getText().length() > 0;
	    boolean tieneFoco = editText.hasFocus();
	
	    // Mostrar etiqueta flotante cuando tiene foco o contenido
	    boolean mostrarLabel = tieneTexto || tieneFoco;
	
	    label.setVisibility(
	            mostrarLabel ? View.VISIBLE : View.GONE);
	
	    // Ocultar hint cuando aparece la etiqueta flotante
	    if (mostrarLabel) {
	        editText.setHint("");
	    } else {
	        if (editText == txtUSUARIO) {
	            editText.setHint(R.string.h_usuario);
	        } else if (editText == txtCLAVE) {
	            editText.setHint(R.string.h_clave);
	        } else if (editText == txtPIN) {
	            editText.setHint(R.string.h_pin);
	        }
	    }
	
	    // Cambiar apariencia del borde
	    if (tieneFoco) {
	        container.setBackgroundResource(
	                R.drawable.bg_input_focused);
	    } else {
	        container.setBackgroundResource(
	                R.drawable.bg_input_normal);
	    }
	}


	private void alternarVisibilidadClavex() {
	
	    int posicion = txtCLAVE.getSelectionStart();
	
	    claveVisible = !claveVisible;
	
	    if (claveVisible) {
	
	        txtCLAVE.setTransformationMethod(
	                HideReturnsTransformationMethod.getInstance());
	
	        //btnMostrarClave.setText("⊘");
	        btnMostrarClave.setContentDescription(
	                "Ocultar contraseña");
	
	    } else {
	
	        txtCLAVE.setTransformationMethod(
	                PasswordTransformationMethod.getInstance());
	
	        //btnMostrarClave.setText("◉");
	        btnMostrarClave.setContentDescription(
	                "Mostrar contraseña");
	    }
	
	    if (posicion >= 0) {
	        txtCLAVE.setSelection(
	                Math.min(posicion, txtCLAVE.length()));
	    }
	}

	private void alternarVisibilidadClave() {

	    int posicion = txtCLAVE.getSelectionStart();

	    claveVisible = !claveVisible;

	    if (claveVisible) {

	        txtCLAVE.setInputType(
	            android.text.InputType.TYPE_CLASS_TEXT |
	            android.text.InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS
	        );

	        txtCLAVE.setTransformationMethod(
	            android.text.method.HideReturnsTransformationMethod.getInstance()
	        );

	        btnMostrarClave.setImageResource(
	            R.drawable.ojo
	        );

	        btnMostrarClave.setContentDescription("Ocultar contraseña");

	    } else {

	        txtCLAVE.setInputType(
	            android.text.InputType.TYPE_CLASS_TEXT |
	            android.text.InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS |
	            android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
	        );

	        txtCLAVE.setTransformationMethod(
	            android.text.method.PasswordTransformationMethod.getInstance()
	        );

	        btnMostrarClave.setImageResource(
	            R.drawable.invisible
	        );

	        btnMostrarClave.setContentDescription("Mostrar contraseña");
	    }

	    if (posicion >= 0) {
	        txtCLAVE.setSelection(
	            Math.min(posicion, txtCLAVE.length())
	        );
	    }
	}
	
}
