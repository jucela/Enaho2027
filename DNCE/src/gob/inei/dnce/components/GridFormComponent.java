package gob.inei.dnce.components;

import gob.inei.dnce.R;
import gob.inei.dnce.adapter.EntitySpinnerAdapter;
import gob.inei.dnce.components.DialogComponent.TIPO_DIALOGO;
import gob.inei.dnce.components.DialogComponent.TIPO_ICONO;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.interfaces.Respondible;
import gob.inei.dnce.interfaces.RespondibleDialog;
import gob.inei.dnce.interfaces.Respuesta;
import gob.inei.dnce.listeners.GridFormComponentListener;
import gob.inei.dnce.listeners.GridFormComponentRestriccion;
import gob.inei.dnce.listeners.OnGuardarPregunta;
import gob.inei.dnce.listeners.OnMostrarCodigo;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.listeners.OnSetValueEspecifique;
import gob.inei.dnce.listeners.OnSetVisibilidad;
import gob.inei.dnce.listeners.Restriccion;
import gob.inei.dnce.util.EspecifiqueDinamico;
import gob.inei.dnce.util.ItemImpl;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.dnce.util.RespuestaLabel;
import gob.inei.dnce.util.RespuestaRadioGroup;
import gob.inei.dnce.util.Util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ScrollView;
import android.widget.TableRow;
import android.widget.Toast;

/**
 * 
 * @author Rdelacruz
 * @since 2015
 */
public class GridFormComponent 
extends GridComponent2 
implements View.OnClickListener, View.OnLongClickListener
{

	private Boolean relevanciaFija;
	private Pregunta preguntaPadre;
	
	private final int altoItem, anchoItem;
	private final Fragment fragmento;
	private final Class<? extends DialogFragmentComponentItem> claseDialogo;
	
	private final List<ItemImpl> listaItems;
	private final Map<String,ItemImpl> mapItems;
	private final List<LinearLayout> trOtrosAlFinal;
	private final boolean modoResumen;
	
	private GridFormComponentRestriccion advertenciaInmediata;//NOTA: solo se está ejecutando al presionar, pero no al guardar
	private GridFormComponentRestriccion restriccionInmediata;
	private Restriccion restriccion;
		
	private GridFormComponentListener listener;
	private OnGuardarPregunta onGuardar; 
//	private OnEliminarPregunta onEliminarOtroDinamico; 
	
	private boolean construido = false;	
	private LinearLayout lyAgregarOtros;
		
	private final int TAMANHO_ETIQUETA = 22;
	private final int ANCHO_RADIOGROUP_DEFAULT = 220;//Para el caso que muestran su numero se necesita este ancho
		
	private enum Estado { INICIAL, SI_PRESIONADO, DIALOGO_ABIERTO};
	private Estado estado;
	
	
	private boolean concatenarCodigo;
	private boolean mostrarValorSiNo;//1. Si; 2. No
//	private boolean eliminarOtrosAgregados;
	private OnMostrarCodigo onMostrarCodigo;
	private boolean mostrarDialogo = true;
	
	private View contenedores[];
	
	private final int LONGITUD_OTROS = 250;
	
	private boolean activarNoCorresponde;
	private Integer idRecursoTextoNoCorresponde;
	
	private Integer anchoRadioGroup;
	
	private OnSetValue onSetValue;

	private boolean relevancia;
	
	private View.OnClickListener onClickAgregarOtros = null;
	
	public static enum Valor {
		SI(1),
		NO(2),
		NO_CORRESPONDE(3),		
		MISSING(9);
		
		private final int valor;
		private Valor(int valor) {
			this.valor=valor;
		}
		
		
		protected final int getValor() {
			return valor;
		}

		protected final String getValorString() {
			return valor+"";
		}

		public static Valor getEnum(String valor) {
			if(valor!=null && !valor.isEmpty()) {
				int v = Integer.parseInt(valor);
				if(v==MISSING.getValor())
					return MISSING;
				
				int i = v - 1;
				return Valor.values()[i];
			}
			return null;
		}
		
	}
	
	public static enum TipoOpciones {
		DIALOG,
		DIALOG_SPINNER,
		PICKER;
	}

	public GridFormComponent(
			Fragment fragmento, 
			int altoItem, int anchoItem, 
			Class<? extends DialogFragmentComponentItem> claseDialogo) {
		this(fragmento,altoItem,anchoItem,claseDialogo,false,0);		
	}
	
	public GridFormComponent(
			Fragment fragmento, 
			int altoItem, int anchoItem, 
			Class<? extends DialogFragmentComponentItem> claseDialogo,
			boolean modoResumen, int nColumnasAdicionales) {
		super(fragmento.getActivity(), 2 + nColumnasAdicionales);
		this.altoItem = altoItem;
		this.anchoItem = anchoItem;
		this.fragmento = fragmento;
		this.claseDialogo = claseDialogo;
		this.listaItems = new ArrayList<ItemImpl>();
		this.mapItems = new HashMap<String, ItemImpl>();
		this.trOtrosAlFinal = new ArrayList<LinearLayout>();
		this.modoResumen = modoResumen;
		this.concatenarCodigo = true;
		
		this.mostrarValorSiNo = true;
		this.activarNoCorresponde = false;
		this.idRecursoTextoNoCorresponde = null;
		
//		this.eliminarOtrosAgregados = false;
		this.contenedores = null;
//		this.onEliminarOtroDinamico = null;
		estado = Estado.INICIAL;
		
		this.anchoRadioGroup = null;
		this.relevancia = true;
		
		//POR DEFECTO
		onMostrarCodigo = new OnMostrarCodigo() {
			@Override
			public String getCodigo(String codigo, String subcodigo) {				
				return codigo;
			}
		};
		
	}
	
	public boolean isRelevante() {
		return relevancia;
	}
	
	public void setAnchoRadioGroup(Integer anchoRadioGroup) {
		this.anchoRadioGroup = anchoRadioGroup;
	}

	@SuppressWarnings("unused")
	private void onCambioValor(RadioGroupOtherField rg) throws Exception {
		getItem(rg).getRespuesta().onCambioValor();
	}
	
	private ItemImpl getItem(RadioGroupOtherField rg) {
		return (ItemImpl) mapItems.get((String)rg.getTag());
	}
	
	private ItemImpl getItem(String codigoItem) {
		return (ItemImpl) mapItems.get(codigoItem);
	}
		
	//NOTA: En la practica este método es solo para RespuestaRadioGroup, ya que RespuestaLabel tiene su propio onClick()
	@Override
	public void onClick(View v) {
		
		try {
			//Toast.makeText(getContext(), "onClick "+v.getClass(), Toast.LENGTH_LONG).show();
			
			boolean exito = false;
			String msjRestriccion = null; 
			String msjAdvertencia = null; 
			RadioGroupOtherField rg = (RadioGroupOtherField) v.getTag(R.id.padre);				
			final ItemImpl itActual = getItem(rg);
			
			if(estado==Estado.INICIAL) {
				int i = (Integer) v.getTag();
								
				RespuestaRadioGroup resp = (RespuestaRadioGroup) itActual.getRespuesta();
				
				if(i==1) {//SI					
					msjRestriccion = restriccionInmediata!=null ? restriccionInmediata.validar(itActual.getCodigo(),itActual.getSubCodigo(), Valor.SI) : null;
					if(!itActual.isAdvertenciaAceptada())
						msjAdvertencia = advertenciaInmediata!=null ? advertenciaInmediata.validar(itActual.getCodigo(),itActual.getSubCodigo(), Valor.SI) : null;
							
					if(msjRestriccion==null) {
						if(msjAdvertencia==null) {
							exito = true;
							estado = Estado.SI_PRESIONADO;						
							if(abrirDialogo(itActual)) {
								if(!modoResumen) {
									resp.onCambioValor(i+"");
								}	
							}
							else {
								if(!itActual.isMostrarDialogo())
									resp.onCambioValor(i+"");
								estado = Estado.INICIAL;
							}						
						}
					}
					else {
						if(resp.isTipoSI_NO()) {
							//PASE AUTOMATICO AL NO, si no cumple restriccion 
							if(restriccionInmediata==null || restriccionInmediata.validar(itActual.getCodigo(),itActual.getSubCodigo(),Valor.NO)==null) {
								String val = "2";
								resp.setValor(val);
							}
						}
					}
				}
				else if(i==2) {//NO
					msjRestriccion = restriccionInmediata!=null ? restriccionInmediata.validar(itActual.getCodigo(),itActual.getSubCodigo(),Valor.NO) : null;
					if(!itActual.isAdvertenciaAceptada())
						msjAdvertencia = advertenciaInmediata!=null ? advertenciaInmediata.validar(itActual.getCodigo(),itActual.getSubCodigo(), Valor.NO) : null;
					
					if(msjRestriccion==null) {
						if(msjAdvertencia==null) {
							exito = true;
							listeners(resp,i+"");
						}
					}
					else {
						//PASE AUTOMATICO AL SI, si no cumple restriccion (DESCARTADO)
						//Es mejor que el usuario presione SI para ingresar los datos del Dialog
						/*
						if(resp.isTipoSI_NO()) {
							if(restriccion==null || restriccion.validar(itActual.getCodigo(), true)==null) {
								itActual.getRespuesta().setValor("1");
							}
						}
						*/
					}
				}	
				else if(i==3) {//NO CORRESPONDE
					msjRestriccion = restriccionInmediata!=null ? restriccionInmediata.validar(itActual.getCodigo(),itActual.getSubCodigo(), Valor.NO_CORRESPONDE) : null;
					if(!itActual.isAdvertenciaAceptada())
						msjAdvertencia = advertenciaInmediata!=null ? advertenciaInmediata.validar(itActual.getCodigo(),itActual.getSubCodigo(), Valor.NO_CORRESPONDE) : null;
					
					if(msjRestriccion==null) {
						if(msjAdvertencia==null){
							exito = true;
						}
					}
					else {
						//con exito=false se limpia
						
						//resp.setValor("");//NO USAR sale ERROR de parseo
					}
				}
			}
			
			if(msjRestriccion!=null) {				
				mostrarMensajeAceptar(msjRestriccion);
			}
			else if(msjAdvertencia!=null) {
				mostrarMensajeAceptarCancelar(msjAdvertencia, new Respondible() {					
					@Override
					public void onCancel() {
												
					}
					
					@Override
					public void onAccept() {
						itActual.setAdvertenciaAceptada(true);						
					}
				});
			}
			
			if(exito) {
				OnClickListener onClickListenerRadioButton = (OnClickListener)v.getTag(R.id.onClickListener);
				if(onClickListenerRadioButton!=null)
					onClickListenerRadioButton.onClick(v);
			} else {
				RadioButton rb = (RadioButton) v;
				
				if(msjAdvertencia==null)
					rb.setChecked(false);
			}
		}
		catch(Exception e) {
			manejarExcepcion(e);
		}
		
	}
	
	private void listeners(RespuestaRadioGroup resp, String valor) throws Exception {
		if(!modoResumen) {							
			resp.onCambioValor(valor);			
			if(listener!=null) {				
				if(isTodosNo())
					listener.onTodosNo();
			}
		}
	}
	
	public boolean isTodosNo() {
		boolean todosNO = true;
		String valorNO = Valor.NO.getValorString();
		for(ItemImpl it: listaItems) {
			String val = it.getRespuesta().getValor();
			if(!(val!=null && val.equals(valorNO))) {
				todosNO = false;
				break;
			}
		}
		return todosNO;
	}

	private void mostrarMensajeAceptar(String mensaje) {
		Respondible r = new Respondible() {
			@Override
			public void onCancel() {
				
			}
			
			@Override
			public void onAccept() {
				
			}
		};
		
		DialogComponent dialog= new DialogComponent(this.getContext(), r,
                TIPO_DIALOGO.NEUTRAL, getResources().getString(R.string.app_name),
                mensaje, TIPO_ICONO.ALERT);  
  		dialog.showDialog();
  		
  		/*
  		ToastMessage.msgBox(this.getContext(), mensaje,
				ToastMessage.MESSAGE_INFO,
				ToastMessage.DURATION_LONG);
		*/
	}
	private void mostrarMensajeAceptarCancelar(String mensaje, Respondible r) {		
		DialogComponent dialog= new DialogComponent(this.getContext(), r,
                TIPO_DIALOGO.YES_NO, getResources().getString(R.string.app_name),
                mensaje, TIPO_ICONO.ALERT);  
  		dialog.showDialog();
	}
	
	private void manejarExcepcion(Exception e) {
		String mensaje = "ERROR: "+e.toString();
		
		Toast toast = Toast.makeText(this.getContext(),mensaje,Toast.LENGTH_LONG);
		toast.setGravity(Gravity.CENTER|Gravity.CENTER, 0, 0);
		toast.show();
		
		e.printStackTrace();
	}
	
	@Override
	public boolean onLongClick(View v) {
		
		RadioGroupOtherField rg = (RadioGroupOtherField) v.getTag(R.id.padre);				
		final ItemImpl it = getItem(rg);
		FragmentManager fm = fragmento.getFragmentManager();
		
		OnLongDialog dialogo = new OnLongDialog();		
		dialogo.setCodigo(null);
		dialogo.setTitulo("Desea limpiar el valor de '"+it.toString()+"'");
		dialogo.setParent(fragmento);
		dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
		dialogo.setResponsibleListener(new RespondibleDialog() {
			
			@Override
			public void onCancel() {
				
			}
			
			@Override
			public void onAccept() {
				try {
					it.getRespuesta().setValor(null);
				} catch (Exception e) {
					manejarExcepcion(e);
				}
			}
			
			@Override
			public void onCerrar() {
				
			}
		});	
				
		dialogo.show(fm, "dialogTag");
		return false;
	}

	@Override
	public boolean onInterceptTouchEvent(MotionEvent ev) {
		//Toast.makeText(getContext(), "onInterceptTouchEvent "+ev.getClass().getDeclaringClass(), Toast.LENGTH_LONG).show();
		
		if(!modoResumen) {
			if(estado==Estado.INICIAL) {
				//Actualizando estados de RadioGroup antes de onClick
				for(ItemImpl it: listaItems) {
					if(it.getRespuesta()!=null)
						((RespuestaRadioGroup)it.getRespuesta()).registrarValor();
				}
			}
		}
		return super.onInterceptTouchEvent(ev);
	}

	/*
	@Override
	public void setLayoutParams(android.view.ViewGroup.LayoutParams params) {
		super.setLayoutParams(params);		
		component();//para renderizar el GriComponent2
	}
	*/
	
	public GridComponent2 component(){
		if(!construido) {
			super.component();			
			
			/*
			//TableRow.LayoutParams lp = new TableRow.LayoutParams();
			//lp.span = 2;
			TableRow tr = new TableRow(getContext());
			TextView tv = new TextView(getContext());
			tv.setText("PRUEBA");
			//addView(addLayoutObject(tv,2,true));			
			//tly.addView(tr);
			*/
			
			agregarOtrosDinamicos();
			
			construido = true;
		}
		return this;
	}
	
	private void agregarOtrosDinamicos() {
		//ver porque se borran las filas al cambiar de orientacion
		if(lyAgregarOtros!=null)
			addView(lyAgregarOtros);
					
		for(LinearLayout ly : trOtrosAlFinal) {
			addView(ly);
		}
	}
	
	@Override
	protected void onConfigurationChanged(Configuration newConfig) {
		super.onConfigurationChanged(newConfig);
		agregarOtrosDinamicos();
	}
	
	public Data agregarEspecifique(String codigo, int etiquetaID) {
		return agregarEspecifique(codigo,etiquetaID,(OpcionesGridForm)null);
	}
	
	public Data agregarEspecifique(String codigo, int etiquetaID, OpcionesGridForm opciones) {
		return agregarEspecifique(codigo,getResources().getString(etiquetaID), opciones);
	}
	
	public Data agregarEspecifique(String codigo, String etiqueta) {
		return agregarEspecifique(codigo,etiqueta,(OpcionesGridForm)null);
	}
	
	public Data agregarEspecifique(String codigo, String etiqueta, OpcionesGridForm opciones) {
		boolean especifiqueDinamico = false;
//		if(opciones!=null && opciones.isAgregarVarios())
//			especifiqueDinamico = true;
		return agregarEspecifique(codigo,null,etiqueta,null,especifiqueDinamico,opciones);
	}
	
	public Data agregarEspecifique(String codigo, String subcodigo, int etiquetaID) {
		return agregarEspecifique(codigo,subcodigo,getResources().getString(etiquetaID), null, false,null);
	}
	
	public Data agregarEspecifique(String codigo, String subcodigo, String etiqueta) {
		return agregarEspecifique(codigo,subcodigo,etiqueta,null,false,null);
	}
	
	public Data agregarEspecifiqueSoloLectura(String codigo, String subcodigo, int etiquetaID) {
		return agregarEspecifiqueSoloLectura(codigo,subcodigo,getResources().getString(etiquetaID));
	}
	
	public Data agregarEspecifiqueSoloLectura(String codigo, String subcodigo, String etiqueta) {
		return agregarEspecifiqueSoloLectura(codigo,subcodigo,etiqueta,null);
	}
	
	public Data agregarEspecifiqueSoloLectura(String codigo, String subcodigo, String etiqueta, OpcionesGridForm opciones) {
		return agregarEspecifique(codigo,subcodigo,etiqueta,null,true,opciones);
	}
	
//	public Data agregarEspecifique(String codigo, String etiqueta, EspecifiqueDinamico especifiqueDinamico) {
//		return agregarEspecifique(codigo,null,etiqueta,especifiqueDinamico, false);
//	}
	
//	private <T extends Item> Data agregarEspecifique(
//			String codigo, 
//			String subcodigo, 
//			String etiqueta, 
//			EspecifiqueDinamico especifiqueDinamico, 
//			boolean soloLectura
//			) {
//		return agregarEspecifique(
//				codigo,
//				subcodigo,
//				etiqueta,
//				especifiqueDinamico,
//				soloLectura, 
//				new OpcionesGridForm());
//	}
	
	private <T extends Item> Data agregarEspecifique(
			String codigo, 
			String subcodigo, 
			String etiqueta, 
			EspecifiqueDinamico especifiqueDinamico, 
			boolean soloLectura,
			OpcionesGridForm opcionesGridForm
			) {
		
		if(opcionesGridForm==null)
			opcionesGridForm = new OpcionesGridForm();
		
		RespuestaRadioGroup.TIPO tipo = RespuestaRadioGroup.TIPO.OTRO_FIJO;
		//if(opcionesGridForm.isAgregarVarios())
		//	tipo = RespuestaRadioGroup.TIPO.OTRO_DINAMICO;
			 
		ItemImpl it = agregarEspecifiquePrivado(null,especifiqueDinamico,codigo,subcodigo,etiqueta,tipo,soloLectura,opcionesGridForm);
		Data d = new Data(it);
		d.textFieldLectura = it.getTxtEspecifiqueLectura();
		d.textField = it.getTxtEspecifiqueEtiqueta();
		

		//GINO
		if (soloLectura) {
			d.textField.setTypeface(null, Typeface.BOLD);
			d.textField.setTextColor(getResources().getColor(R.color.blue));
			d.textField.setBackgroundColor(getResources().getColor(R.color.blanco));
		}
		d.radioGroup = it.getRadioGroup();
		
		if(opcionesGridForm!=null && opcionesGridForm.getBoton()!=null) {
			opcionesGridForm.getBoton().setTag(d);
		}
		
		return d;
	}
	
	private int calcularAlto(String texto, int anchoLabel) {
		int anchoCaracter = 13;//En 370 entran 30
		
		int r = texto.toUpperCase(Locale.getDefault()).equals(texto)? 10 : 0;//debido a las mayusculas entran menos caracteres
		int caracteres_por_linea = anchoLabel/anchoCaracter - r;

		int nTexto = texto.length();
		int s = nTexto%caracteres_por_linea>0 ? 1:0;
		int nLineas = nTexto/caracteres_por_linea + s; 
		return nLineas*altoItem;
	}
	
	//Codigo Externo: El que se ve
	//Codigo Interno: El que pasa al Dialog
	private ItemImpl agregarEspecifiquePrivado(
			Item itemDominio,//se usa en los otros: puede ser una opcion o un item inicial de especifiqueDinamico
			final EspecifiqueDinamico especifiqueDinamico, 
			String codigoInterno,
			String subcodigoInterno,
			String etiqueta, 
			RespuestaRadioGroup.TIPO tipo,
			boolean soloLectura,
			OpcionesGridForm opciones
			) {
		String codigoExterno = onMostrarCodigo.getCodigo(codigoInterno,subcodigoInterno);
		
		boolean horizontal;
		
		//1. LABEL
		int anchoLabel = 0;
//		int altoLabel = LinearLayout.LayoutParams.WRAP_CONTENT;//GridComponent lo ignora		
		int altoLabel = altoItem;
		
		LabelComponent lblEspecifique = new LabelComponent(getContext())
		.textSize(20).negrita().colorFondo(R.color.griscabece);
		
		String etiquetaFinal = null;
		
		if(etiqueta==null || etiqueta.trim().isEmpty()) {
			if(concatenarCodigo) {
				anchoLabel = 35*codigoExterno.length();//HEURISTICA
				etiquetaFinal = codigoExterno+".";
			}
			horizontal = true;
		}
		else {
						
			if(concatenarCodigo) {		
				etiquetaFinal = codigoExterno+". "+etiqueta;				
			}
			else {
				etiquetaFinal = etiqueta;
			}
			
			if(etiquetaFinal.length()>30) {//HEURISTICA
				//VERTICAL
				horizontal = false;
				anchoLabel = anchoItem;
			}
			else {
				//HORIZONTAL
				horizontal = true;
				anchoLabel = (int)(anchoItem*0.5);
			}
			altoLabel = calcularAlto(etiquetaFinal, anchoLabel);
		}
		
		if(etiquetaFinal!=null)
			lblEspecifique.setText(etiquetaFinal);
		
		if(opciones.getAlto()!=0)
			altoLabel = opciones.getAlto();
		
		lblEspecifique.size(altoLabel, anchoLabel);
		
		//2. ESPECIFIQUE
		int altoEspecifique, anchoEspecifique; 
		if(horizontal) {
			altoEspecifique = altoItem;
			anchoEspecifique = anchoItem - anchoLabel -10;
		}
		else {
			altoEspecifique = altoItem;
			anchoEspecifique = anchoLabel;
		}
		
		TextField tfEspecifique = new TextField(getContext())
		.size(altoEspecifique, anchoEspecifique)
		.maxLength(LONGITUD_OTROS).soloTexto()
		;
		
		if(especifiqueDinamico!=null && especifiqueDinamico.isAceptarComasEnDescripcion())
			tfEspecifique.setTipoTexto(TextField.TEXTO_NUMERO_COMA);
		else
			tfEspecifique.alfanumerico();
		
		String temp = "--NUEVO--";
		tfEspecifique.setHint("(Especifique)");
		if (itemDominio!=null &&  (itemDominio.getClass().equals(ItemImpl.class) || itemDominio.getClass().getName().equals("gob.inei.enaho.model.entity.AnexoEntity"))) { 
			if (itemDominio.getNombre()!=null && itemDominio.getNombre().trim().equals(temp)) 
				tfEspecifique.readOnly(false);
			else tfEspecifique.readOnly(true);
		}
		
		
		
		((LinearLayout.LayoutParams)tfEspecifique.getLayoutParams()).gravity = Gravity.CENTER_VERTICAL;
		
		//if(nombreInicial!=null)
		//	tf.setValue(nombreInicial);
		
		LinearLayout lyB = new LinearLayout(getContext());
		if(horizontal)
			lyB.setOrientation(LinearLayout.HORIZONTAL);
		else
			lyB.setOrientation(LinearLayout.VERTICAL);
		
		lyB.addView(lblEspecifique);
		
		TextField tfLectura = null;
		if(opciones.isAgregarEspecifiqueLectura()) {
			tfLectura = new TextField(getContext())
			.alfanumerico().size(altoEspecifique, 100)
			.maxLength(LONGITUD_OTROS)
			;
			tfLectura.setEnabled(false);
			tfLectura.setTypeface(null, Typeface.BOLD);
			lyB.addView(tfLectura);
		}
		
		lyB.addView(tfEspecifique);
						
		ItemImpl itGrid = crearItem(codigoInterno, subcodigoInterno, codigoExterno, etiqueta);		
		itGrid.setRequerido(false);		
		itGrid.setTxtEspecifiqueEtiqueta(tfEspecifique);
		itGrid.setTxtEspecifiqueLectura(tfLectura);
		itGrid.setMostrarDialogo(opciones.isMostrarDialogo());
		
		//RespuestaRadioGroup.TIPO tipo = agregarAlFinal? RespuestaRadioGroup.TIPO.OTRO_DINAMICO : RespuestaRadioGroup.TIPO.OTRO_FIJO;
		View vistaCreada = crearComponenteResultado(itGrid,lblEspecifique, tipo, especifiqueDinamico, opciones.getBoton());
		
		if(tipo==RespuestaRadioGroup.TIPO.OTRO_DINAMICO) {
			itGrid.setOtro(true);
			itGrid.setSiRequerido(true);
//			it.setEliminarOtro(eliminarOtrosAgregados);
			
			LinearLayout ly = new LinearLayout(getContext());
			//ly.setOrientation(LinearLayout.VERTICAL);
			ly.setLayoutParams(new TableRow.LayoutParams(
			TableRow.LayoutParams.MATCH_PARENT,
			2*altoItem
			));
			
			ly.addView(lyB);
			//ly.addView(it.getRespuesta().getView());
			ly.addView(vistaCreada);
			
			if(construido) {
				addView(ly);
			}
					
			trOtrosAlFinal.add(ly);
		}
		else if(tipo==RespuestaRadioGroup.TIPO.OTRO_FIJO) {
			int altoLayout;
			//debido al tamaño escalado uso getLayoutParams()  
			if(horizontal)
				altoLayout = lblEspecifique.getLayoutParams().height;
			else
				altoLayout = lblEspecifique.getLayoutParams().height + tfEspecifique.getLayoutParams().height;
			
			if(opciones.isAgregarEspecifiqueLectura()) {
				altoLayout += tfEspecifique.getLayoutParams().height;				
			}
				
			lyB.setLayoutParams(new LinearLayout.LayoutParams(anchoItem,altoLayout));
			addComponent(lyB);			
			//addComponent(it.getRespuesta().getView());
			addComponent(vistaCreada);
			
			if(especifiqueDinamico!=null || soloLectura) {
				//it.habilitarEspecifique(false);
				itGrid.setSoloLecturaEspecifique(soloLectura);
				
				//setOnclickListener
			}
		}
		
		
		itGrid.setItemDominio(itemDominio);				
		return itGrid;
	}
		
	@SuppressLint("DefaultLocale")
	private ItemImpl agregarEspecifique(
			Item itemDominio,
			EspecifiqueDinamico especifiqueDinamico,
			String codigoInterno,
			String subcodigoInterno,
			String etiquetaInicial, 
			RespuestaRadioGroup.TIPO tipo,
			boolean soloLectura,
			OpcionesGridForm opcionesGridForm
			) {
		
		final ItemImpl itemGrid = agregarEspecifiquePrivado(itemDominio,null,codigoInterno,subcodigoInterno,null,tipo,soloLectura,opcionesGridForm);
		
		TipoOpciones tipoOpciones = especifiqueDinamico.getTipoOpciones();
		final List<? extends Item> opciones = especifiqueDinamico.getOpciones();
		
		if(itemGrid.getRespuesta() instanceof RespuestaRadioGroup)
			especifiqueDinamico.onRespuestaRadioGroupCreado((RespuestaRadioGroup)itemGrid.getRespuesta());
		
		if(opciones!=null) {
			if(tipoOpciones==TipoOpciones.DIALOG_SPINNER) {
				itemGrid.getTxtEspecifiqueEtiqueta().setOnLongClickListener(new OnLongClickListener() {			
					@Override
					public boolean onLongClick(View v) {
						if(!opciones.isEmpty()) {
							FragmentManager fm = fragmento.getFragmentManager();
							OtroSpinnerDialog dialogo = new OtroSpinnerDialog(itemGrid.getTxtEspecifiqueEtiqueta(),opciones);				
							dialogo.setTitulo(itemGrid.toString());				
							dialogo.setParent(fragmento);
							dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
							dialogo.show(fm, "OtroTag");
						}
						return false;
					}
				});		
			}
		}
		
		if(etiquetaInicial!=null) {
			itemGrid.getTxtEspecifiqueEtiqueta().setValue(etiquetaInicial.toUpperCase());
		}
		
		return itemGrid;
	}
	
	//Agrega al final
	public int agregarEspecifique(EspecifiqueDinamico especifiqueDinamico) throws Exception {
		int nItemsAgregarEspecifique = 0;
		
		final OpcionesGridForm opcionesGridForm = new OpcionesGridForm();
				
		//VALORES INICIALES
		List<? extends Item> itemsIniciales = especifiqueDinamico.getItemsIniciales(preguntaPadre); 
		if(itemsIniciales!=null) {
			for(Item it : itemsIniciales) {
				String codigo = it.getCodigo();
				String subcodigo = it.getSubCodigo();
				ItemImpl ite = agregarEspecifique(it,especifiqueDinamico,codigo, subcodigo, null, RespuestaRadioGroup.TIPO.OTRO_DINAMICO,false,opcionesGridForm);
				String nombreInicial = it.getNombre();
				if(nombreInicial!=null)
					ite.getTxtEspecifiqueEtiqueta().setText(nombreInicial);
				nItemsAgregarEspecifique++;
			}
		}
		
		//CREANDO EL BOTON AGREGAR
		crearBotonAgregarOtros(especifiqueDinamico, opcionesGridForm);
		return nItemsAgregarEspecifique;
	}
	
	private void crearBotonAgregarOtros(final EspecifiqueDinamico especifiqueDinamico, final OpcionesGridForm opcionesGridForm) {
		//Creando el boton AGREGAR
		ButtonComponent btnAgregarOtros = new ButtonComponent(getContext(),
				gob.inei.dnce.R.style.btnStyleButtonGreen)
				.size(250,altoItem);
		btnAgregarOtros.setText("AGREGAR OTROS");
				
		lyAgregarOtros = new LinearLayout(getContext());
		lyAgregarOtros.setGravity(Gravity.CENTER_VERTICAL);
		lyAgregarOtros.setOrientation(LinearLayout.VERTICAL);
		lyAgregarOtros.setLayoutParams(new TableRow.LayoutParams(
				TableRow.LayoutParams.MATCH_PARENT,
				3*altoItem//TableRow.LayoutParams.WRAP_CONTENT//altoItem
				));
		
		if( !especifiqueDinamico.tieneOpciones() || especifiqueDinamico.getTipoOpciones()==TipoOpciones.DIALOG_SPINNER) {
			onClickAgregarOtros = new View.OnClickListener() {			
				@Override
				public void onClick(View v) {
					agregarEspecifique_desdeBotonAgregarOtros(null,especifiqueDinamico, null, RespuestaRadioGroup.TIPO.OTRO_DINAMICO,false,opcionesGridForm);				
				}
			};
			btnAgregarOtros.setOnClickListener(onClickAgregarOtros);
			lyAgregarOtros.addView(btnAgregarOtros);
		}
		else if(especifiqueDinamico.getTipoOpciones()==TipoOpciones.PICKER) {
			LinearLayout lyPicker = new LinearLayout(getContext());
			lyPicker.setOrientation(LinearLayout.HORIZONTAL);
			lyPicker.setLayoutParams(new LinearLayout.LayoutParams(
					LinearLayout.LayoutParams.WRAP_CONTENT, 
					2*altoItem));
			
			final TextPicker<Item> txtPicker = new TextPickerItem<Item>(getContext());

			//String NUEVO = "--NUEVO--";			
			ItemImpl itNuevo = new ItemImpl();
			itNuevo.setCodigo("");
			itNuevo.setNombre("--NUEVO--");
			
			txtPicker.agregar(itNuevo);
			for(Item it : especifiqueDinamico.getOpciones()) {
				txtPicker.agregar(it);
			}
			txtPicker.agregar(itNuevo);
			
			lyPicker.addView(txtPicker);
		
			onClickAgregarOtros = new View.OnClickListener() {			
				@Override
				public void onClick(View v) {
					Item it = txtPicker.getItemSeleccionado();
					
					if(it!=null) {
						String etiqueta;						
						if(it.getCodigo().isEmpty())
							etiqueta = "";
						else
							etiqueta = it.getNombre();
						
						agregarEspecifique_desdeBotonAgregarOtros(it,especifiqueDinamico, etiqueta, RespuestaRadioGroup.TIPO.OTRO_DINAMICO,false,opcionesGridForm);
					}
				}
			};
			btnAgregarOtros.setOnClickListener(onClickAgregarOtros);
			lyPicker.addView(btnAgregarOtros);
			
			lyAgregarOtros.addView(lyPicker);
		}
	}

	private void agregarEspecifique_desdeBotonAgregarOtros(
			Item itOpcion,
			EspecifiqueDinamico especifiqueDinamico,
			String etiquetaInicial,
			RespuestaRadioGroup.TIPO tipo,
			boolean especifiqueSoloLectura,
			OpcionesGridForm opcionesGridForm
			) {
		String codigoInternoGenerado = generarCodigo(especifiqueDinamico);
		String subcodigoInternoGenerado;
		if(preguntaPadre==null) {
			codigoInternoGenerado = generarCodigo(especifiqueDinamico);
			subcodigoInternoGenerado = null;
		}
		else {
			codigoInternoGenerado = preguntaPadre.getCodigo();			
			subcodigoInternoGenerado = generarCodigo(especifiqueDinamico); 
		}
        agregarEspecifique(itOpcion,especifiqueDinamico,codigoInternoGenerado, subcodigoInternoGenerado, etiquetaInicial, tipo,especifiqueSoloLectura,opcionesGridForm);
	}
	
	private String generarCodigo(EspecifiqueDinamico especifiqueDinamico) {
		//Obteniendo ultimo key
		String key_anterior = null;
		if(!listaItems.isEmpty()) {
			Item ultimo = listaItems.get(listaItems.size()-1);
			key_anterior = ultimo.getCodigo();
		}
				
        int nfila = listaItems.size() + 1;
        return especifiqueDinamico.getEspecifiqueDinamicoListener().onGenerarCodigo(nfila, key_anterior);
	}
	
	public LabelComponent agregarTitulo(int tituloID) {
		return agregarTitulo(this.getResources().getString(tituloID));
	}
	
	public LabelComponent agregarTitulo(String titulo) {
		int altoLabel = LinearLayout.LayoutParams.WRAP_CONTENT;
		/*
		int altoLabel = altoItem;		
		if(titulo.length()>45) {//HEURISTICA
			altoLabel = 2*altoItem;
		}
		*/		
		LabelComponent lbl1 = new LabelComponent(this.getContext())
		.size(altoLabel, anchoItem)
		.textSize(22)		
		.centrar().negrita().colorFondo(R.color.celesteclaro)
		.text(titulo)
		;
		
		addComponent(lbl1,2);
		
		return lbl1;
	}
	
	public void agregarEtiqueta(String texto) {
		int altoLabel = LinearLayout.LayoutParams.WRAP_CONTENT;
		LabelComponent lblEtiqueta = new LabelComponent(this.getContext())
		.size(altoLabel, LinearLayout.LayoutParams.WRAP_CONTENT)
		.textSize(22)		
		//.centrar()
		.negrita().colorFondo(R.color.griscabece)			
		;		
		lblEtiqueta.text(texto);
		addComponent(lblEtiqueta);
	}
	
	public RadioGroupOtherField agregar(String codigo, int etiquetaID) {
		return agregar(codigo,etiquetaID,new OpcionesGridForm());
	}
	
	public RadioGroupOtherField agregar(String codigo, int etiquetaID, OpcionesGridForm opciones) {
		return agregar(codigo,null,etiquetaID, opciones);
	}
	
	public RadioGroupOtherField agregar(String codigo, String etiqueta) {		
		return agregar(codigo,etiqueta,new OpcionesGridForm());
	}
	
	public RadioGroupOtherField agregar(String codigo, String etiqueta, OpcionesGridForm opciones) {		
		return agregar(codigo,null,etiqueta,opciones);
	}
			
	public RadioGroupOtherField agregar(String codigo, String subcodigo, int etiquetaID) {
		return agregar(codigo,subcodigo,etiquetaID,new OpcionesGridForm());
	}
		
	public RadioGroupOtherField agregar(String codigo, String subcodigo, String etiqueta) {		
		return agregar(codigo,subcodigo,etiqueta,new OpcionesGridForm());
	}
	
	public RadioGroupOtherField agregar(String codigo, String subcodigo, int etiquetaID, OpcionesGridForm opciones) {
		return agregar(codigo,subcodigo,getResources().getString(etiquetaID),opciones);
	}
	
	public RadioGroupOtherField agregar(String codigo, String subcodigo, String etiqueta, OpcionesGridForm opciones) {		
		
		int alto = opciones.getAlto();
		ButtonComponent btn = opciones.getBoton();
		
		ItemImpl it = crearItem(codigo, subcodigo, codigo, etiqueta);
		it.setClaseDialogo(opciones.getClaseDialogo());
		it.setMostrarDialogo(opciones.isMostrarDialogo());
		
		String etiquetaFinal = it.toString();
		
//		if(etiquetaFinal.length()>=40)
//			alto = 2*altoItem;
//		if(etiquetaFinal.length()>=100)
//			alto = 3*altoItem;
		if(alto==0)
			alto = calcularAlto(etiquetaFinal, anchoItem);
		
		LabelComponent lblEtiqueta = new LabelComponent(this.getContext())
		.size(alto, anchoItem)
		.textSize(TAMANHO_ETIQUETA)		
		//.centrar()
		.negrita().colorFondo(R.color.griscabece)			
		;
		
		lblEtiqueta.text(etiquetaFinal);
		addComponent(lblEtiqueta);
				
		addComponent(crearComponenteResultado(it,lblEtiqueta,RespuestaRadioGroup.TIPO.NORMAL,null,btn));
		
		return it.getRadioGroup();
	}
	
	private ItemImpl crearItem(String codigoInterno, String subcodigoInterno, String codigoExterno, String etiqueta) {
		ItemImpl it = new ItemImpl();
		it.setCodigo(codigoInterno);
		it.setSubCodigo(subcodigoInterno);
		it.setCodigoExterno(codigoExterno);
		it.setNombre(etiqueta);
		it.setConcatenarCodigo(concatenarCodigo);
		return it;
	}
	
	
	//LLEGA CODIGO DEL PADRE
	private View crearComponenteResultado(
			final ItemImpl it, 
			LabelComponent lblEtiqueta, 
			RespuestaRadioGroup.TIPO tipo,
			final EspecifiqueDinamico especifiqueDinamico,
			ButtonComponent btn
			) {
		View vistaCreada = null;
		
		Respuesta respuesta = null;
		
		String codigo_subcodigo = it.getCodigo();
		if(it.getSubCodigo()!=null)
			codigo_subcodigo += it.getSubCodigo();	
		
		if(modoResumen) {
			
			OnClickListener listener = new OnClickListener() {
				@Override
				public void onClick(View v) {					
					try {
						LabelComponent lblResultado = (LabelComponent) v;
						ItemImpl it = (ItemImpl) mapItems.get((String)lblResultado.getTag());
						abrirDialogo(it);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			};
			
			lblEtiqueta.setOnClickListener(listener);	
			lblEtiqueta.setTag(codigo_subcodigo);
			
			int alto = altoItem; 
			LabelComponent lblResultado = new LabelComponent(this.getContext())
			.size(alto, 100)
			.textSize(20)		
			.centrar().negrita().colorFondo(R.color.griscabece)		
			;
			lblResultado.setOnClickListener(listener);
			
			respuesta = new RespuestaLabel(lblResultado);
			vistaCreada = respuesta.getView(); 
		}
		else {
			
			if(especifiqueDinamico!=null && especifiqueDinamico.tieneOpciones()) {
				//OTRO_FIJO dinamico
				ButtonComponent btnAgregar = new ButtonComponent(this.getContext());
				btnAgregar.size(LinearLayout.LayoutParams.WRAP_CONTENT, 50);
				btnAgregar.setText("Agregar");
				btnAgregar.setOnClickListener(new OnClickListener() {					
					@Override
					public void onClick(View v) {						
						FragmentManager fm = fragmento.getFragmentManager();						
						OtroDinamicoDialog dialogo = new OtroDinamicoDialog(it,especifiqueDinamico);				
						dialogo.setParent(fragmento);
						dialogo.setTitulo(it.toString());
						//dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
						dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
						dialogo.show(fm, "OtroDinamicoTag");
					}
				});
				vistaCreada = btnAgregar;
			}
			else {
				RadioGroupOtherField rg = null;
				if(mostrarValorSiNo) {
					if(activarNoCorresponde) {
						int idNC = (this.idRecursoTextoNoCorresponde ==null ? R.string.op_valor_no_corresponde : this.idRecursoTextoNoCorresponde);
						rg = new RadioGroupOtherField(getContext(), R.string.op_valor_si, R.string.op_valor_no, idNC);
					}
					else
						rg = new RadioGroupOtherField(getContext(), R.string.op_valor_si, R.string.op_valor_no);
				}
				else {
					if(activarNoCorresponde) {
						int idNC = (this.idRecursoTextoNoCorresponde ==null ? R.string.op_no_corresponde : this.idRecursoTextoNoCorresponde);
						rg = new RadioGroupOtherField(getContext(), R.string.op_si, R.string.op_no, idNC);
					}
					else
						rg = new RadioGroupOtherField(getContext(), R.string.op_si, R.string.op_no);
				}
				
				//Para el caso de P612 que setea el radioGroup en NO
				/*				
				rg.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {					
					@Override
					public void onCheckedChanged(RadioGroup group, int checkedId) {
						int i = (Integer) group.getTag();
						if(i==2)//NO
							onClick(group);
					}
				});
				*/
				
				rg.setGravity(Gravity.CENTER_VERTICAL);
				
				int ancho;
				if(anchoRadioGroup==null) {
					if(activarNoCorresponde)
						ancho = ANCHO_RADIOGROUP_DEFAULT + 50;
					else
						ancho = ANCHO_RADIOGROUP_DEFAULT;
				}
				else {
					ancho = anchoRadioGroup;
				}
						
				if(activarNoCorresponde) {
					rg.size(altoItem+80, ancho);//para que entre no corresponde
					rg.orientation(ORIENTATION.VERTICAL);
				}
				else {
					rg.size(altoItem, ancho);
				}
				
				//rg.setTag(R.id.item,it);		
				rg.setTag(R.id.padre, this);
				
				int n = rg.getChildCount();
				for (int i = 0; i < n; i++) {
					View v = rg.getChildAt(i); 
					inicializarButton((RadioButton)v,rg);
				}
				
				RespuestaRadioGroup r = new RespuestaRadioGroup(rg, tipo);
				r.setListener(new RespuestaRadioGroup.Listener() {			
					@Override
					public void onCambioValor(boolean si) throws Exception {
						//GridFormComponent.this.onCambioValor(it,valor);					
						if(listener!=null)
							listener.onCambioValor(it.getCodigo(), it.getSubCodigo(), si);
					}
				});
				
				respuesta = r;				
				vistaCreada = respuesta.getView();
			}		
			
		}		
		
		if(respuesta!=null) {
			it.setRespuesta(respuesta);
			respuesta.getView().setTag(codigo_subcodigo);
		}
		
		it.setLblEtiqueta(lblEtiqueta);		
		
		listaItems.add(it);
		mapItems.put(codigo_subcodigo, it);
		
		if(btn!=null) {
			LinearLayout lyResultado = new LinearLayout(getContext()) ;
			lyResultado.setOrientation(LinearLayout.VERTICAL);
			lyResultado.addView(btn);
			lyResultado.addView(vistaCreada);
			int alto = btn.getLayoutParams().height + vistaCreada.getLayoutParams().height;
			alto = (int)(1.1*alto);//agregando el 10%
			//int ancho = LinearLayout.LayoutParams.WRAP_CONTENT;
			int ancho = Math.max(btn.getLayoutParams().width, vistaCreada.getLayoutParams().width);
			lyResultado.setLayoutParams(new LinearLayout.LayoutParams(
					ancho, 
					alto
					));
			
			vistaCreada = lyResultado;
		}
		
		return vistaCreada;
	}
	
	private void inicializarButton(RadioButton rb,RadioGroupOtherField rg) {
		rb.setOnClickListener(this);	
		rb.setOnLongClickListener(this);		
		rb.setTag(R.id.padre,rg);
		
//		rb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {			
//			@Override
//			public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
//				String m = "hola mundo";
//				m = "abc";
//			}
//		});
	}
	
	@Deprecated
	public Data agregarEspecifiqueSI(String key, String etiqueta) {
		
		RadioGroupOtherField rg = this.agregar(key, etiqueta); 
		ItemImpl it = mapItems.get(key);
		
		rg.size(2*altoItem, 500);
		rg.orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
				
		Data d = new Data(it);
		d.textField = new TextField(getContext())
		.maxLength(50)
		.size(altoItem, 400)
		.hint(R.string.especifique)
		.alfanumerico();		
		//d.checkBox.setTag(R.id.textview, d.textField);		
		//Util.lockView(getContext(), true, d.textField);
		it.setTxtEspecifiqueSi(d.textField);
		
		RadioButton rb = rg.agregarEspecifique(0, d.textField);//agregando al SI
		inicializarButton(rb,rg);
		
		d.radioGroup = rg;
		
		return d;
	}

	//public
	@SuppressWarnings("unused")
	private void limpiarDialogos() throws Exception {
		for(ItemImpl it : listaItems) {
			if(onGuardar!=null) {
				onGuardar.onGuardar(it, false);
			}
		}
	}	
	
	private boolean abrirDialogo(final ItemImpl it) throws Exception {
		Class<? extends DialogFragmentComponentItem> claseDialogoItem = (it.getClaseDialogo() == null ? claseDialogo : it.getClaseDialogo());
		if(claseDialogoItem==null)
			return false;
		
		//para evitar que se abran 2 dialogos iguales, al presionar dos veces seguidas
		//if(!dialogoAbierto) {
		
			boolean validarEspecificar = true;
			String nombre = "";
			if(it.isEspecifique()) {
				nombre = it.getEspecifique();
				if(it.isEspecifiqueSoloLectura())
					validarEspecificar = false;
			}
			else
				nombre = it.getNombre();
				
			if(validarEspecificar && nombre.trim().isEmpty()) {
				mostrarMensajeAceptar("Debe especificar el item '"+it.toString()+"'");
				
				if(it.isEspecifique()) {
					it.getRespuesta().limpiar();//deberia llamar a onCambioValor() y este a su vez a habilitarEspecifique(true) 
					//it.habilitarEspecifique(true);//habilitando al presionar SI
				}
				else {
					deshacerValorRadioGroup(it);
				}				
				return false;
			}
			
			if(mostrarDialogo && it.isMostrarDialogo()) {
				String titulo = null;				
				if(concatenarCodigo) {
					titulo = it.toString();
				}
				else {
//					if(!it.isConcatenarCodigo())
//						titulo = it.getCodigo();
					
					//debido a que a veces la etiqueta cambia dinamicamente, pero el item no se llega actualizar
					if(it.getLblEtiqueta()!=null) {
						String s = it.getLblEtiqueta().getText().toString();
						//System.out.println("s="+s);
						if(s!=null) {
							titulo = s;
	//						it.setNombre(s);
							//it.setConcatenarCodigo(!concatenarCodigo);
	//						if(concatenarCodigo) {
	//							it.setConcatenarCodigo(false);
	//						}
						}
					}
					else {
						titulo = it.toString();
					}
				}
				
				FragmentManager fm = fragmento.getFragmentManager();
				
				DialogFragmentComponentItem dialogo = claseDialogoItem.newInstance();							
				dialogo.setCodigo(it.getCodigo());
				dialogo.setSubCodigo(it.getSubCodigo());
				
				dialogo.setTitulo(titulo);
				dialogo.setNombreItem(nombre);
				
				dialogo.setPregunta(it);
				dialogo.setItem(it.getItemDominio());
				
				dialogo.setParent(fragmento);
				dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
				dialogo.setResponsibleListener(new RespondibleDialog() {
					
					@Override
					public void onCancel() {
						try {
							deshacerValorRadioGroup(it);
						} catch (Exception e) {
							manejarExcepcion(e);
						}						
					}
					
					@Override
					public void onAccept() {
						
					}
					
					@Override
					public void onCerrar() {
						//dialogoAbierto = false;
						estado = Estado.INICIAL;
					}
				});
				
				/*
				Bundle args = new Bundle();
				args.putSerializable("detalle", detalle);
				args.putSerializable("index", index);
				f.setArguments(args);
				*/		
						
				dialogo.show(fm, "dialogTag");
							
				//dialogoAbierto = true;
				estado = Estado.DIALOGO_ABIERTO;
				return true;
			}
			else
				return false;
		//}
			
			
	}
	
	private void deshacerValorRadioGroup(ItemImpl it) throws Exception {
		Respuesta r = it.getRespuesta();
		if(r instanceof RespuestaRadioGroup) {
			RespuestaRadioGroup rrg = (RespuestaRadioGroup)r;
			Integer valorAntesOnClick = rrg.getValorRegistrado();
			if(valorAntesOnClick==null //ningun valor seleccionado 
					|| valorAntesOnClick!=1) //seleccionado SI
				rrg.setValor(valorAntesOnClick);
		}
	}	
	
	public class Data {
		private ItemImpl it;
		public Data(ItemImpl it) {
			this.it = it;
		}
		public RadioGroupOtherField radioGroup;
		public TextField textFieldLectura;
		public TextField textField;
		
		public void setSubcodigo(String subcodigo) {
			it.setSubCodigo(subcodigo);
		}
	}
	
	private void setRelevancia(ItemImpl it, boolean relevancia) {
		RadioGroupOtherField rg = it.getRadioGroup();
		//RadioGroupOtherField rg = mapRadioGroups.get(codigo);
				
		if(relevancia) {
			/*
			LabelComponent lb = (LabelComponent) rg.getTag(R.id.textview);
			SpannableString content = new SpannableString(lb.getText().toString());
			content.setSpan(new UnderlineSpan(), 0, content.length(), 0);
			lb.setText(content);
			 */
			
			rg.setVisibility(View.VISIBLE);
			Util.lockView(getContext(), false, rg);
		}
		else {
			rg.setVisibility(View.INVISIBLE);
			//rg.setVisibility(View.GONE);//para que el campo OTRO no ocupe espacio por gusto
			
			Util.lockView(getContext(), true, rg);
		}
		
		if(it.isEspecifique()) {
			Util.lockView(getContext(), !relevancia, it.getTxtEspecifiqueEtiqueta());
		}
		
		//rg.setTag(R.id.relevancia, relevancia);
		it.setRelevancia(relevancia);
	}
	
	public void setRelevanciaFija(Boolean relevancia) {			
		if(relevancia!=null) {
			setRelevancia(relevancia);
		}
		this.relevanciaFija = relevancia;
	}
	
	public void setRelevancia(boolean relevancia) {	
		if(relevanciaFija==null) {
			for(ItemImpl it : listaItems) {
				setRelevancia(it,relevancia);
			}
			
			this.relevancia = relevancia;
			
			if(contenedores!=null) {
				int vis;
				if(relevancia)
					vis = View.VISIBLE;
				else
					vis = View.GONE;
				
				for(View v:contenedores) {
					v.setVisibility(vis);
				}
			}
		}
	}
	
	public void setRelevancia(String codigo, boolean relevancia) {
		if(relevanciaFija==null) {
			setRelevancia(mapItems.get(codigo),relevancia);
		}
	}
	
	private Map<String,Item> getRespuestasAnteriores() throws Exception {
		List<? extends Item> listaRespuestasAnteriores = onGuardar.onAntesGuardar();
		Map<String,Item> mapRespuestasAnteriores = null;
		if(listaRespuestasAnteriores!=null) {
			mapRespuestasAnteriores = new HashMap<String,Item>();
			for(Item it : listaRespuestasAnteriores) {
				mapRespuestasAnteriores.put(it.getCodigo()+it.getSubCodigo(), it);
			}		 
		}
		return mapRespuestasAnteriores;
	}
	
	public boolean guardarSinValidar() throws Exception {
		if(onGuardar==null) {
			throw new Exception("Listener onGuardar indefinido!!");
		}
		
		Map<String,Item> mapRespuestasAnteriores = getRespuestasAnteriores();
		for(ItemImpl it : listaItems) {
			String valor = it.getRespuesta().getValor();
			boolean guardado = guardarSinValidar(it, valor, mapRespuestasAnteriores);			
			if(!guardado)
				return false;
		}		
		return true;
	}
	
	public boolean guardar() throws Exception {		
		if(onGuardar==null) {
			throw new Exception("Listener onGuardar indefinido!!");
		}
		
		if(relevancia && restriccion!=null) {
			String msj = restriccion.validar();
			if(msj!=null) {
				mostrarMensajeAceptar(msj);
				return false;
			}
		}
		
		Map<String,Item> mapRespuestasAnteriores = getRespuestasAnteriores();
		
		for(ItemImpl it : listaItems) {
			Boolean guardado = guardar(it, true,mapRespuestasAnteriores);			
			if(guardado==null)
				continue;
			
			if(!guardado)
				return false;
		}
		
		onGuardar.onDespuesGuardar();	
		
		//if(mostrarMensaje) {
		//	ToastMessage.msgBox(this.getContext(), "GUARDADO",
		//			ToastMessage.MESSAGE_INFO,
		//			ToastMessage.DURATION_LONG);
		//}		
		
		return true;
	}
	
	public void guardar(RadioGroupOtherField rg) throws Exception {
		if(onGuardar==null) {
			//throw new Exception("Listener onGuardar indefinido!!");
			return ;
		}
		
		ItemImpl it = mapItems.get( (String)rg.getTag() );
		guardar(it, false, null);
	}
	
	private Boolean guardar(ItemImpl it, boolean validar, Map<String,Item> mapRespuestasAnteriores) throws Exception {
		Boolean guardar = true;		
		Respuesta r = it.getRespuesta();
		
		if(r!=null) {
			String valor = r.getValor();
			
			
			RespuestaRadioGroup rg = null;
			if(r instanceof RespuestaRadioGroup) {
				rg = (RespuestaRadioGroup)r;
			}
			
			if(it.isRelevante()) {
				if(validar) {
	//				String item = it.toString();				
					String mensaje = r.validar(valor);
					
					if(mensaje==null) {
						//	mensaje = onGuardar.onValidar(valor,it);
						
						if(!modoResumen) {//solo para RespuestaRadioGroup
							if(restriccionInmediata!=null)
								mensaje = restriccionInmediata.validar(it.getCodigo(), it.getSubCodigo(),Valor.getEnum(valor));
						}
					}
								
					if(mensaje!=null) {
						if(mensaje.isEmpty()) {
							guardar = null; //se ignora el item						
						}
						else {
							mostrarMensajeAceptar(mensaje);
							it.requestFocus();
							guardar = false;
						}
					}
					
				}
			}
			
			if(rg!=null && rg.getTipo()==RespuestaRadioGroup.TIPO.OTRO_DINAMICO && guardar==null) {
				onGuardar.onEliminarOtroDinamico(it);
			}
			else if(guardar) {
				guardarSinValidar(it,valor,mapRespuestasAnteriores);			
			}		
		}
		
		return guardar;
	}
	
	
	
	private boolean guardarSinValidar(ItemImpl it, String valor, Map<String,Item> mapRespuestasAnteriores) throws Exception {
		boolean ejecutarGuardar = true;
		
		//Para acelerar el guardado, ignoramos el guardado de items con el mismo valor que tenian anteriormente (en la BD)
		//cuando es Especifique siempre se deberia ejecutar para que guarde el campo ESPECIFIQUE.
		if(!it.isEspecifique() && mapRespuestasAnteriores!=null) {			
			Item respuestaAnterior = mapRespuestasAnteriores.get(it.getCodigo()+it.getSubCodigo());
			String valorAnterior = respuestaAnterior!=null ? respuestaAnterior.getValor() : null;
			
			if(valor!=null && valorAnterior!=null && valor.equals(valorAnterior))
				ejecutarGuardar = false;
		}
		
		if(ejecutarGuardar) {
			boolean limpiar = false;
			
			if(it.isRelevante()) {
				//NO o MISSING
				if(it.getRespuesta().debeLimpiar()) {				
					//onGuardar.onLimpiar(it);
					limpiar = true;
				}
			}
			else {
				//NO RELEVANTE
				//onGuardar.onLimpiar(it);
				limpiar = true;
			}
			
			onGuardar.onGuardar(it, limpiar);
		}
		
		return true;
	}
	
	public static interface OnIterarItemModoResumen {
		void iterar(RespuestaLabel rl) throws Exception;
	}
	
	public static interface OnIterarItemRadioGroup {
		void iterar(RespuestaRadioGroup rl) throws Exception;
	}
	
	public void iterarItemsModoResumen(OnIterarItemModoResumen onIterarItem) throws Exception {
		if(modoResumen) {
			for(ItemImpl it : listaItems) {
				RespuestaLabel rl = (RespuestaLabel) it.getRespuesta();				
				onIterarItem.iterar(rl);
			}
		}
	}
	
	public void iterarItemsRadioGroup(OnIterarItemRadioGroup onIterarItem) throws Exception {
		if(!modoResumen) {
			for(ItemImpl it : listaItems) {
				RespuestaRadioGroup rl = (RespuestaRadioGroup) it.getRespuesta();				
				onIterarItem.iterar(rl);
			}
		}
	}
			
	public void setValue(OnSetValue onSetValue) throws Exception {
		this.onSetValue = onSetValue;		
		for(ItemImpl it : listaItems) {
			setValue(it,onSetValue);			
		}
	}
	
	//todos: cuando codigo==null
	//uno: cuando codigo!=null
	public void setValueUnoOTodos(String codigo, String subcodigo, OnSetValue onSetValue) throws Exception {
		if(codigo==null) {
			setValue(onSetValue);
		}
		else {
			String codigo_subcodigo = codigo+subcodigo;
			ItemImpl it = mapItems.get(codigo_subcodigo);
			if(it!=null) {
				setValue(it,onSetValue);
			}
		}
	}
	
	private void setValue(ItemImpl it, OnSetValue onSetValue) throws Exception {
		//String codigo = it.getCodigo();
		String valor = onSetValue.getValue(it);
		
		if(it.getRespuesta()!=null)
			it.getRespuesta().setValor(valor);
		
		if(it.isEspecifique()) {
			String nombreInicial = onSetValue.getEspecifique(it);
			if(nombreInicial!=null)
				it.getTxtEspecifiqueEtiqueta().setText(nombreInicial);
		}
	}
	
	public void setVisibilidad(OnSetVisibilidad onSetVisibilidad) throws Exception {
		for(ItemImpl it : listaItems) {
			boolean v = onSetVisibilidad.setVisible(it);
			if(it.getRadioGroup()!=null)
				it.getRadioGroup().setVisibility(v ? View.VISIBLE : View.INVISIBLE);
			else {
				((View)it.getLblEtiqueta().getParent()).setVisibility(v ? View.VISIBLE : View.GONE);
				it.getRespuesta().getView().setVisibility(v ? View.VISIBLE : View.GONE);
			}
		}
	}
	
	public void setVisibilidadFila(String codigo, String subcodigo, boolean visibilidad) throws Exception {
		ItemImpl it = getItem(codigo+subcodigo);
		if(it.getRadioGroup()!=null) {
			View vEtiqueta = ((View)it.getLblEtiqueta().getParent());
			int vis = vEtiqueta.getVisibility();
			if((visibilidad && vis!=View.VISIBLE) || (!visibilidad && vis==View.VISIBLE)) {
				vEtiqueta.setVisibility(visibilidad ? View.VISIBLE : View.GONE);
				((View)it.getRadioGroup().getParent()).setVisibility(visibilidad ? View.VISIBLE : View.GONE);
			}
		}
	}
	
	public void setValueEspecifiqueSoloLectura(OnSetValueEspecifique onSetValue) throws Exception {
		//this.onSetValue = onSetValue;
		
		for(ItemImpl it : listaItems) {
			if(it.isEspecifiqueSoloLectura()) {
				String nombreInicial = onSetValue.getEspecifique(it);
				if(nombreInicial!=null)
					it.getTxtEspecifiqueEtiqueta().setText(nombreInicial);
			}			
		}
	}
	
	public void setValueEspecifique(String codigo, String texto) throws Exception {
		ItemImpl it = mapItems.get(codigo);
		if(texto!=null)
			it.getTxtEspecifiqueEtiqueta().setText(texto);
	}
	
	public void setOnGuardar(OnGuardarPregunta onGuardar) {
		this.onGuardar = onGuardar;
	}
	
	public void setDesactivarNo() {
		for(ItemImpl it : listaItems) {
			it.desactivarNo();
		}
	}
	
//	public void setEtiqueta(String codigoItem, String etiqueta) {
//		getItem(codigoItem).setE;
//	}
	
	public void setActivarNo(String codigoItem) {
		getItem(codigoItem).activarNo();
	}
	
	public void setSiRequerido(boolean siRequerido) {
		for(ItemImpl it : listaItems) {
			it.setSiRequerido(siRequerido);
		}
	}
	
	public void setSiRequerido(String codigoItem, boolean valor) {
		getItem(codigoItem).setSiRequerido(valor);
	}
	
	public void setRequerido(boolean requerido) {
		for(ItemImpl it : listaItems) {
			it.setRequerido(requerido);
		}
	}
	
	public void setOmitible(boolean omitible) {
		for(ItemImpl it : listaItems) {
			it.setOmitible(omitible);
		}
	}
	
	public class OnLongDialog extends DialogFragmentComponentItem {

		@Override
		protected void buildFields(String codigo) throws Exception {
			// TODO Auto-generated method stub
			
		}

		@Override
		protected void cargarDatosOrThrow(String codigo) throws Exception {
			// TODO Auto-generated method stub
			
		}

		@Override
		protected void addComponents(LinearLayout contenedor, String codigo) {
			// TODO Auto-generated method stub
			
		}

		@Override
		protected boolean onAceptar() throws Exception {
			return true;
		}
		
	}
		
	

	public void setListener(GridFormComponentListener listener) {
		this.listener = listener;
	}

	public void setRestriccionInmediata(GridFormComponentRestriccion restriccionInmediata) {
		this.restriccionInmediata = restriccionInmediata;
	}
	
	public void setAdvertenciaInmediata(GridFormComponentRestriccion advertenciaInmediata) {
		this.advertenciaInmediata = advertenciaInmediata;
	}	

	public void setMostrarSoloEtiqueta() {
		this.concatenarCodigo = false;
	}
	
	public String getValor(String codigo) {
		ItemImpl it = mapItems.get(codigo);
		return it!=null ? it.getValor() : null;
	}

	public boolean isMostrarValorSiNo() {
		return mostrarValorSiNo;
	}

	public void setMostrarValorSiNo(boolean mostrarValorSiNo) {
		this.mostrarValorSiNo = mostrarValorSiNo;
	}


	public void setContenedor(View ... views) {
		this.contenedores = views;
	}
//	public void setOnEliminarOtroDinamico(OnEliminarPregunta onEliminarOtroDinamico) {
//		this.onEliminarOtroDinamico = onEliminarOtroDinamico;
//	}
//	

	public boolean isActivarNoCorresponde() {
		return activarNoCorresponde;
	}
	
	public void setActivarNoCorresponde(boolean activarNoCorresponde) {
		setActivarNoCorresponde(true,null);
	}

	public void setActivarNoCorresponde(boolean activarNoCorresponde, Integer idRecursoTexto) {
		this.activarNoCorresponde = activarNoCorresponde;
		this.idRecursoTextoNoCorresponde = idRecursoTexto;
	}

	public void setOnMostrarCodigo(OnMostrarCodigo onMostrarCodigo) {
		this.onMostrarCodigo = onMostrarCodigo;
	}		
	
	public void setAlto(String codigo, int alto) {
		ItemImpl it = mapItems.get(codigo);
		it.getLblEtiqueta().getLayoutParams().height = alto;
	}
	
	/////////////////////////////////////////////////////////////////////////////////
	
	public class OtroSpinnerDialog extends DialogFragmentComponent {
		
		private String titulo;
		private TextField txtLabel;
		private List<? extends Item> lista;
		
		public OtroSpinnerDialog(TextField txtLabel, List<? extends Item> lista) {
			setRetainInstance(true);
			this.txtLabel = txtLabel;
			this.lista = lista;
		}

		@Override
		public final View onCreateView(LayoutInflater inflater, ViewGroup container,
				Bundle savedInstanceState) {
			ScrollView viewRoot = createForm();
			LinearLayout layout = (LinearLayout) viewRoot.getChildAt(0);
			
			this.getDialog().setTitle(titulo);
			
			final SpinnerField spnLabel = new SpinnerField(getContext()).size(altoItem+20, LinearLayout.LayoutParams.MATCH_PARENT);
						
			List<Item> listaItems = new ArrayList<Item>();
			
			//Item vacio
	        ItemImpl it = new ItemImpl();
	        it.setCodigo("");
	        it.setCodigoExterno("");
	        it.setNombre("");
			listaItems.add(it);
			
			//Otros Items
			for(Item obj : lista) {
				listaItems.add(obj);
			}
			
			spnLabel.setAdapter(new EntitySpinnerAdapter<Item>(getContext(), android.R.layout.simple_spinner_item, listaItems));
			
			spnLabel.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
				
				private boolean inicializado = false;

				@SuppressLint("DefaultLocale")
				@Override
				public void onItemSelected(AdapterView<?> parent, View view,
						int position, long id) {
					Item it = (Item) spnLabel.getSelectedItem();
					
					if(inicializado) {
						String texto = it.getNombre().toUpperCase()
								.replace('Á', 'A')
								.replace('É', 'E')
								.replace('Í', 'I')
								.replace('Ó', 'O')
								.replace('Ú', 'U')
								;
						txtLabel.setValue(texto);
						
						dismiss();//cerrando el DIALOG
					}
					
					inicializado = true;
				}

				@Override
				public void onNothingSelected(AdapterView<?> parent) {
					
				}
			});
			
			
			ButtonComponent btn = new ButtonComponent(getContext(),
					gob.inei.dnce.R.style.btnStyleButtonGreen)
					.size(200,altoComponente);
			btn.setText("Cancelar");
			btn.setOnClickListener(new View.OnClickListener() {
				
				@Override
				public void onClick(View v) {
					//grid.agregarEspecifique(lista, itAdp);
					dismiss();
				}
			});
			
			layout.addView(createQuestionSection(spnLabel,btn));
			
			return viewRoot;
		}
		
		@Override
		protected View createUI() {
			return null;
		}

		@Override
		protected void buildFields() throws Exception {
			
		}

		public String getTitulo() {
			return titulo;
		}

		public void setTitulo(String titulo) {
			this.titulo = titulo;
		}
		
		
	}
	
	public class OtroDinamicoDialog extends DialogFragmentComponentWithoutXML {
		
		private final Pregunta padre;
		private String titulo;
		private GridFormComponent gridOtros;
		private final EspecifiqueDinamico especifiqueDinamico;
		
		public OtroDinamicoDialog(Pregunta preguntaPadre, EspecifiqueDinamico especifiqueDinamico) {
			setRetainInstance(true);
			this.especifiqueDinamico = especifiqueDinamico;
			this.padre = preguntaPadre;
		}

		@Override
		protected void buildFields() throws Exception {
			this.getDialog().setTitle(titulo);
			
			gridOtros = new GridFormComponent(
					GridFormComponent.this.fragmento, 
					GridFormComponent.this.altoItem , 400, 
					GridFormComponent.this.claseDialogo);
			
			//debe ir antes de gridOtros.agregarEspecifique()
			gridOtros.preguntaPadre = this.padre;
			
			//debe ir antes de gridOtros.agregarEspecifique()
			gridOtros.setOnMostrarCodigo(new OnMostrarCodigo() {				
				@Override
				public String getCodigo(String codigo, String subcodigo) {
					return subcodigo;
				}
			});
									
			gridOtros.setOnGuardar(GridFormComponent.this.onGuardar);
			
			gridOtros.agregarEspecifique(especifiqueDinamico);			
			
		}

		@Override
		protected void addComponents(LinearLayout contenedor) throws Exception {
			contenedor.addView(createQuestionSection(gridOtros.component()));
		}

		@Override
		protected void cargarDatosOrThrow() throws Exception {
			gridOtros.setValue(GridFormComponent.this.onSetValue);
			
			/*
			gridOtros.setValue(new OnSetValue() {				
				@Override
				public String getValue(Pregunta item) throws Exception {
					Item it = especifiqueDinamico.getItemInicial(item.getCodigo(), item.getSubCodigo());
					if(it!=null)
						return it.getValor();
					return null;
				}
				
				@Override
				public String getEspecifique(Pregunta item) throws Exception {
					return null;
				}
			});
			*/
			
		}

		@Override
		protected boolean onAceptar() throws Exception {
			return gridOtros.guardar();
		}

		public String getTitulo() {
			return titulo;
		}

		public void setTitulo(String titulo) {
			this.titulo = titulo;
		}
					
	}

	public void setRestriccion(Restriccion restriccion) {
		this.restriccion = restriccion;
	}

	public View.OnClickListener getOnClickAgregarOtros() {
		return onClickAgregarOtros;
	}

	public LinearLayout getLyAgregarOtros() {
		return lyAgregarOtros;
	}

	public boolean isMostrarDialogo() {
		return mostrarDialogo;
	}

	public void setMostrarDialogo(boolean mostrarDialogo) {
		this.mostrarDialogo = mostrarDialogo;
	}
	
	public LabelComponent getEtiqueta(String codigo_subcodigo) {
		return mapItems.get(codigo_subcodigo).getLblEtiqueta();
	}
		
}
