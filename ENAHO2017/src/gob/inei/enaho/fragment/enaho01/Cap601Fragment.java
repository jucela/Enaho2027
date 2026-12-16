package gob.inei.enaho.fragment.enaho01;

import java.sql.SQLException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import android.content.Context;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.support.v4.app.FragmentManager;
import android.telephony.TelephonyManager;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.util.RespuestaLabel;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.consistencia.Cap601RelacionPreciosDialog;
import gob.inei.enaho.fragment.enaho01.dialog.P601Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.domain.reporte.ReporteCap601;
import gob.inei.enaho.model.entity.CategoriaProductoEntity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.service.CopiaBDService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.NumberUtil;
import util.StringUtil;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;

public class Cap601Fragment 

extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "601";
	private RegistroImpl rlt;
	
	GridFormComponent gf601;
	LinearLayout ly601;
	
	public ButtonComponent boton;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private CopiaBDService copiaBDService = AppContext.getServices().getCopiaBDService();
	public Hogar hogar;
	public LabelComponent[] lblSi = new LabelComponent[51];
	public LabelComponent[] lblNo = new LabelComponent[51];
	public Boolean all601 = true; 
	public String codigo601 = "";
	
	public RadioGroupOtherField rg102A;
	public Input1 in102A;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 601";
	}
	
	public void generarCopiaBD(String categoriaProducto) {
		if(categoriaProducto!=null) {
			int codigo = StringUtil.StringtoInt(categoriaProducto);
			if(codigo%5==0) {
				copiaBDService.generarEnSDExterna(getActivity());
			}
		}
	}
	
	@Override
	protected void buildFields() throws Exception {		
		Integer columna = 0;
		if (Configuracion.FUNCIONALIDAD_SINO_601) columna = 2; 
		gf601 = new GridFormComponent(this, altoComponente, 600, P601Dialog.class, true,columna);
		
		/*
		gf601.setRestriccion(new GridFormComponentRestriccion() {			
			@Override
			public String validar(boolean esSI, String codigo) throws Exception {
				//NOTA: No se debe obligar al encuestador a completar todos los items 
				//int v = Integer.parseInt(valor);
				//if(v>0)
				//	return "'"+p.toString()+"' tiene pendientes";
				return null;
			}
		});
		*/
				
		gf601.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public List<ReporteCap601> onAntesGuardar() throws Exception {
				return enaho01Service.findP601bPorCategoriaByHogar(hogar);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				copiaBDService.generarEnSDExterna(getActivity());
				hogarService.guadarLogTiempo(rlt);
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {
				
			}
			
			//NO SE ESTA USANDO, porque no es RadioGroup
			@Override
			public void onLimpiar(Pregunta item) throws Exception {
								
				String categoria = item.getCodigo();
				List<ProductoEntity> lista = hogarService.findProductosByCategoria(categoria);
				for(ProductoEntity e : lista) {
					enaho01Service.limpiarCap601(null,hogar, e.categoria+e.codigo);						
				}
								
				enaho01Service.eliminarOtrosProductosByHogarCategoria(hogar,categoria);
			}
		});
		
		LabelComponent lbl_1 = new LabelComponent(this.getActivity())
		.size(altoComponente, LinearLayout.LayoutParams.MATCH_PARENT)
		.textSize(20)		
		.centrar().negrita().colorFondo(R.color.griscabece)
		.text("PRODUCTOS")
		;		
		gf601.addComponent(lbl_1);
		
		LabelComponent lbl_2 = new LabelComponent(this.getActivity())
		.size(altoComponente, 80)
		.textSize(20)		
		.centrar().negrita().colorFondo(R.color.griscabece)
		.text("PEND.")
		;
		gf601.addComponent(lbl_2);
		
		LabelComponent lbl_3 = new LabelComponent(this.getActivity())
		.size(altoComponente, 50)
		.textSize(20)		
		.centrar().negrita().colorFondo(R.color.griscabece)
		.text("SI")
		;
		if (Configuracion.FUNCIONALIDAD_SINO_601) 
			gf601.addComponent(lbl_3);
		
		LabelComponent lbl_4 = new LabelComponent(this.getActivity())
		.size(altoComponente, 50)
		.textSize(20)		
		.centrar().negrita().colorFondo(R.color.griscabece)
		.text("NO")
		;
		if (Configuracion.FUNCIONALIDAD_SINO_601) 
			gf601.addComponent(lbl_4);
				
		hogar = this.getActivityParent().getHogar();
		//List<Cap200Entity> lista14 = enaho01Service.findCap200Menores14ParaCap602ByHogar(hogar);		
		List<CategoriaProductoEntity> lista = hogarService.findCategoriaProductos();
		int i=1;
		for(CategoriaProductoEntity c : lista) {
			//if ((lista14.isEmpty()) && c.codigo.equals("50")) 
			//	continue; 
			gf601.agregar(c.codigo, c.descripcion);
			//String si=""+enaho01Service.findP601aSiByHogar(hogar, c.codigo);
			//String no=""+enaho01Service.findP601aNoByHogar(hogar, c.codigo);
			if (Configuracion.FUNCIONALIDAD_SINO_601) {
				lblSi[i] = new LabelComponent(this.getActivity()).text("").textSize(20).centrar().negrita();
				lblNo[i] = new LabelComponent(this.getActivity()).text("").textSize(20).centrar().negrita();
				gf601.addComponent(lblSi[i]);
				gf601.addComponent(lblNo[i]);
			}
			++i;
		}
		
		gf601.setAlto("47", altoComponente*6);
		gf601.setAlto("50", altoComponente*5);		
		
		boton = new ButtonComponent(getActivity());
		boton.setText("Rel. Precios Extremos");
		boton.setSize(400, altoComponente);
		
		boton.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				try {
					verReportePrecios();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}	
			}
		});
		
	}


	protected int getLabelTabla601(){
		return R.string.p601;
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		if (Configuracion.FUNCIONALIDAD_REPORTES_OTROS_PRECIOS)	{
			contenedor.addView(ly601 = createQuestionSection(getLabelTabla601(),boton, gf601.component()));
		} else {
			contenedor.addView(ly601 = createQuestionSection(getLabelTabla601(), gf601.component()));
		}
		
	}
	
	protected void cargarDatosAdicionales() throws Exception {
		
	}
	
	@Override
	public final void cargarDatosOrThrow() throws Exception {
		if(isCargaInicial())
			rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,getFragmento());
		
		if (validaConexion()) {
			hogar = this.getActivityParent().getHogar();
			cargarDatosAdicionales();
			
			Date fecha = enaho01Service.findFecha601(getActivity(),hogar);		
			
			//MES DE REFERENCIA: EN LOS ULTIMOS 15 DIAS, DESDE… HASTA….
			
			TextView view = (TextView)ly601.getChildAt(0);
			String temp = view.getText().toString();				
			String tempPreg = getResources().getString(getLabelTabla601());
			Periodo ult15 = DateUtil.getUltimosDias(15,fecha);
			replaceText(ly601, Util.getListHashMap(temp, tempPreg));				
			replaceText(ly601, Util.getListHashMap("$", ult15.getInicioFinString()));
			
			
	//		Periodo ult15 = DateUtil.getUltimosDias(15,fecha);		
	//		replaceText(ly601, Util.getListHashMap("$", ult15.getInicioFinString()));
			
			/////////////////////////////////
			
			List<ReporteCap601> lista = enaho01Service.findP601bPorCategoriaByHogar(hogar);
			final Map<String,ReporteCap601> p601bMap = new HashMap<String, ReporteCap601>();
			
			TipoCuestionario t = EnahoUtil.aplicarCuestionario(getActivity(), hogar);
			
			if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL) {
				for(ReporteCap601 r: lista) {
					int c = StringUtil.StringtoInt(r.getCodigo());
					if(c>=43) {
						r.total = 1;
					}
					p601bMap.put(r.getCodigo(), r);
				}
			}
			else {
				for(ReporteCap601 r: lista) {
					p601bMap.put(r.getCodigo(), r);
				}
			}	
			
			gf601.setValue(new OnSetValue() {			
				@Override
				public String getValue(Pregunta it) throws Exception {				
					return p601bMap.get(it.getCodigo()).getPendientes()+"";
				}
	
				@Override
				public String getEspecifique(Pregunta p) {
					return null;
				}
			});
			
			gf601.iterarItemsModoResumen(new GridFormComponent.OnIterarItemModoResumen() {			
				@Override
				public void iterar(RespuestaLabel rl) {
					int v = Integer.parseInt(rl.getValor());
					if(v>0) {
						rl.getLblResultado().colorTexto(R.color.red);	
					}
					else {
						rl.getLblResultado().colorTexto(R.color.black);
					}
				}
			});
			if (Configuracion.FUNCIONALIDAD_SINO_601) 
				actualizarTabla600(all601, codigo601);
		} else {
			getActivityParent().nextFragment(FragmentoEnaho.CAP600.ordinal());
		}
	}
	
	protected String getFragmento() {
		return FRAGMENTO;
	}

	public void actualizarTabla600(Boolean all601, String codigo) throws SQLException {
		if (all601)
		for (int i = 1; i <=50; i++){
			String si=""+enaho01Service.findP601aSiByHogar(hogar, NumberUtil.intToString(i, 2));
			String no=""+enaho01Service.findP601aNoByHogar(hogar, NumberUtil.intToString(i, 2));
			lblSi[i].setText(si);
			lblNo[i].setText(no);
		}
		else {
			String si=""+enaho01Service.findP601aSiByHogar(hogar, codigo);
			String no=""+enaho01Service.findP601aNoByHogar(hogar, codigo);
			lblSi[Integer.valueOf(codigo)].setText(si);
			lblNo[Integer.valueOf(codigo)].setText(no);
		}
		
	}
	

	@Override
	public boolean grabarOrThrow() throws Exception {
		return gf601.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf601.guardarSinValidar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "600", "1", this);
	}
	
	public void verReportePrecios() throws SQLException {
		FragmentManager fm = getFragmentManager();
		DialogFragmentComponentWithoutXML dialogo = crearDialog();
		dialogo.setParent(this);
		dialogo.setTitulo("Relación de Precios Extremos Cong. "+hogar.getVivienda().getConglomerado().getCodigo()+" viv. "+
		hogar.getVivienda().getCodigo()+ " hog. "+hogar.getCodigoString() );
		dialogo.show(fm, "dialogTag");	
	}
	
	protected DialogFragmentComponentWithoutXML crearDialog() throws SQLException {
		Cap601RelacionPreciosDialog  d = new Cap601RelacionPreciosDialog();	
		String conglomerado;
		conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		ConglomeradoEntity con= segmentacionService.findConglomeradoEntity(conglomerado);
		d.setOdei(con.odei);
		d.setConglomerado(conglomerado);
		d.setVivienda(hogar.getVivienda().getCodigo());
		d.setHogar(hogar.getCodigoString());
		return d;	
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		hogar = this.getActivityParent().getHogar();
		if (enaho01Service.findFecha601(getActivity(),hogar)==null) {
			getActivityParent().nextFragment(FragmentoEnaho.CAP600.ordinal());
			return false;
		}
		return true;
	}

	public Boolean getAll601() {
		return all601;
	}

	public void setAll601(Boolean all601) {
		this.all601 = all601;
	}

	public String getCodigo601() {
		return codigo601;
	}

	public void setCodigo601(String codigo601) {
		this.codigo601 = codigo601;
	}
	
	public Boolean activoGps() {
		final LocationManager manager = (LocationManager)getActivity().getSystemService( Context.LOCATION_SERVICE );		
		return manager.isProviderEnabled( LocationManager.GPS_PROVIDER); 
		
	}
	
	public Boolean activoDatos() {
		ConnectivityManager cm = (ConnectivityManager)getActivity().getSystemService(Context.CONNECTIVITY_SERVICE);

		NetworkInfo activeNetwork = cm.getActiveNetworkInfo();		 
		return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
	}
	
	public Boolean tieneSim() {
		Boolean estado = true;
		TelephonyManager telMgr = (TelephonyManager)getActivity().getSystemService(Context.TELEPHONY_SERVICE);
	    int simState = telMgr.getSimState();
	            switch (simState) {
	                case TelephonyManager.SIM_STATE_ABSENT:
	                    estado = false;
	                    break;
	            }		 
		return estado;
	}
	
	public boolean isRedesEnabled() {
		ConnectivityManager cm = (ConnectivityManager)getActivity().getSystemService(Context.CONNECTIVITY_SERVICE);
		NetworkInfo ni = cm.getNetworkInfo(ConnectivityManager.TYPE_MOBILE);	
		if (ni == null) {
		    // Device does not have mobile data capability
			return false;
		}
		return true;
	}
	
	public boolean validaConexion() {
		if (Configuracion.FUNCIONALIDAD_GPSDATOS) {
			Boolean isGps = activoGps();
			if (!isGps && AppContext.geModoLogueo(getActivity()) == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
				ToastMessage.msgBox(getActivity(), "Debe tener activo el GPS",
						ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_LONG);
				return false;
			}
			
			Boolean isSim = tieneSim();
			if (!isSim && AppContext.geModoLogueo(getActivity()) == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
				ToastMessage.msgBox(getActivity(), "Debe tener Chip en la tablet",
						ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_LONG);
				return false;
			}
			
			Boolean isRed = isRedesEnabled();
			
			Boolean isConnected = activoDatos();
			if (isRed && !isConnected && AppContext.geModoLogueo(getActivity()) == ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
				ToastMessage.msgBox(getActivity(), "Debe tener activo el Plan de Datos",
						ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_LONG);
				return false;
			}
		}
		return true;
	}

	
}
