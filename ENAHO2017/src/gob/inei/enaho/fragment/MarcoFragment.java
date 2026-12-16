package gob.inei.enaho.fragment;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.commonsware.cwac.merge.BuildConfig;
import com.loopj.android.http.RequestParams;

import android.app.ActionBar.LayoutParams;
import android.app.Activity;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.FragmentManager;
import android.util.Log;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.Toast;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.dnce.interfaces.Respondible;
import gob.inei.enaho.background.Exportacion;
import gob.inei.enaho.background.ExportacionListener;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.MyUtil;
import gob.inei.enaho.common.OnLeerArchivoListener;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.AbstractCuestionarioFragmentActivity;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.consistencia.ReporteRecuperacionDialog;
import gob.inei.enaho.fragment.consistencia.ReporteSupervisionDialog;
import gob.inei.enaho.http.HttpParams;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.domain.ubicacion.Vivienda;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.MensajesEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.model.entity.ViviendaMarcoEntity;
import gob.inei.enaho.service.CopiaBDService;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.EnahoWebService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.ConfigActivity;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.android.AndroidUtil;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;

public class MarcoFragment 
extends AbstractMarcoFragment {
	
	private boolean copiaBDcreada;
	
	@FieldAnnotation(orderIndex = 1)
	public SpinnerField spnODEI;
	@FieldAnnotation(orderIndex = 2)
	public SpinnerField spnMES;
	@FieldAnnotation(orderIndex = 3)
	public SpinnerField spnPERIODO;
	@FieldAnnotation(orderIndex = 4)	
	public SpinnerField spnCONGLOMERADO;
	
	private LabelComponent lbEstrato;
	private LabelComponent lbTipoSeleccion;
	private LabelComponent lbSeleccionadasReemplazo;
	
	public String conglomeradoBackup;
	public String viviendaBackup;
	public HogarEntity h;
	
	//private static final String SERVICE_URL_CONSULTA = Configuracion.URL_SERVIDOR_WEB_PRODUCCION+"/EnahoWeb/webresources/files/mensajes";	
	
	public List<MensajesEntity> lista;

	private TableComponentEnaho1 tcMarco;	
	private UbigeoService ubigeoService;
	private MarcoService service;
	private HogarService hogarService = AppContext.getServices().getHogarService();
	private ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	private Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	public MarcoService marcoService = AppContext.getServices().getMarcoService();	
	
	private EnahoWebService enahoWebService = AppContext.getServices().getEnahoWebService(); 
	private CopiaBDService copiaBDService = AppContext.getServices().getCopiaBDService();
	
	//private HogarEntity hogarSeleccionado;
	
	public static final int COLOR_VIVIENDA_AGRUPADA1 = R.color.blanco;
	public static final int COLOR_VIVIENDA_AGRUPADA2 = R.color.celeste_claro;
	public static final int COLOR_VIVIENDA_NOMARCO = R.color.gris;
	//public static final String NOMBRE_COLOR_VIVIENDA_SELECCIONADA = "Azul";
	public static final int COLOR_VIVIENDA_SELECCIONADA = R.color.blue;
	
	//public static final String NOMBRE_COLOR_VIVIENDA_REEMPLAZO = "Rojo";
	public static final int COLOR_VIVIENDA_REEMPLAZO = R.color.red;

	//https://stackoverflow.com/questions/15653737/oncreateoptionsmenu-inside-fragments
	@Override
	public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {	   
		//menu.clear();
		for(int i=0; i<menu.size(); i++)
			menu.getItem(i).setVisible(false);
		menu.findItem(R.id.action_configuracion).setVisible(true);	    
	}
	
	@Override
	public void onActivityCreated(@Nullable Bundle savedInstanceState) {		
		setHasOptionsMenu(true);
		
		boolean continuar = true; 
		Bundle b = getActivity().getIntent().getExtras();
		if(b!=null) {
			String f = b.getString(CuestionarioFragmentActivity.FRAGMENTO);
			if(f!=null) {
				FragmentoEnaho fe = FragmentoEnaho.valueOf(f);
				
				CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
				String conglome = b.getString(CuestionarioFragmentActivity.CONGLOME);
				String vivienda = b.getString(CuestionarioFragmentActivity.VIVIENDA);			
				try {
					List<HogarEntity> lista = hogarService.findReporteHome(null,null,null,conglome,vivienda,null);
					a.setHogar(lista.get(0).getHogarBean());
					a.nextFragment(fe.ordinal());
					continuar = false;
				} catch (SQLException e) {
					manejarExcepcion(e);
				}
			}
		}
		
		if(continuar) {
			//Desactivando doble toque
			spnODEI.setFocusableInTouchMode(false);
			spnMES.setFocusableInTouchMode(false);
			spnPERIODO.setFocusableInTouchMode(false);
			spnCONGLOMERADO.setFocusableInTouchMode(false);				
			
			verificarNuevaVersionDisponible();		
			
		}
		
		verificarVisitasCerradas();	
		super.onActivityCreated(savedInstanceState);		
		
	}

	
	private void verificarVisitasCerradas() {
		if(!Preferencias.getVisitasCerradas(this.getActivity())) {
			ConfigActivity.cerrarVisitas(this.getCuestionarioContext(), this.getActivity());		
			Preferencias.setVisitasCerradas(this.getActivity(), true);			
			this.getCuestionarioContext().mostrarMensaje("Visitas cerradas");
		}
	}
	
	private void verificarNuevaVersionDisponible() {
		boolean b = Preferencias.getDetectarAPK(this.getActivity());
		if(b) {
			new Thread(new Runnable() {			
				@Override
				public void run() {
					if(getActivity()!=null) {
						try {								
							EnahoUtil.leerUltimoAPK(new OnLeerArchivoListener() {		
								@Override
								public void onLeerArchivo(String ruta, final String archivo) throws NameNotFoundException {
									final String urlAPK = ruta+"/"+archivo;
									final PackageInfo pinfo = getActivity().getPackageManager().getPackageInfo(getActivity().getPackageName(), 0);
									
									getActivity().runOnUiThread(new Runnable() {								
										@Override
										public void run() {	
											if(getActivity()!=null) {
												if(!archivo.contains(pinfo.versionName)) {					
													AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());					
													d.setTitle("Actualización disponible");
													d.setMensaje("¿Desea descargar la versión '"+archivo+"'?");
													d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
														
														@Override
														public void onCerrar() throws Exception {
															
														}
														
														@Override
														public void onCancelar() throws Exception {
															
														}
														
														@Override
														public boolean onAceptar() throws Exception {
															EnahoUtil.descargarAPK(getActivity(), urlAPK);
															return true;
														}
													});
													d.show();
												}
											}
										}
									});
									
								}
							});
							
						} catch (final IOException e) {
							if(getActivity()!=null) {
								getActivity().runOnUiThread(new Runnable() {
									@Override
									public void run() {
										DialogComponent dlg2 = new DialogComponent(getActivity(), 
												new Respondible() {						
													@Override
													public void onCancel() {
														
													}
													
													@Override
													public void onAccept() {
														
													}
												}, 
											DialogComponent.TIPO_DIALOGO.NEUTRAL, 
											getResources().getString(R.string.app_name), 
											"No hay conexión a internet");
											dlg2.showDialog();
									};
								});
							}
						} catch (final Throwable e) {
							if(getActivity()!=null) {
								getActivity().runOnUiThread(new Runnable() {
									@Override
									public void run() {
										manejarExcepcion(e);
									};
								});
							}
						}
					}
				}
			}).start();
		}
		
	}

	protected void construirListado() {
		spnODEI = this.getSpnODEI();
		spnMES = this.getSpnMES();
		spnPERIODO = this.getSpnPERIODO();
		spnCONGLOMERADO = this.getSpnCONGLOMERADO();
		
		lbEstrato = new LabelComponent(this.getActivity())
		.negrita().textSize(17);
		
		lbTipoSeleccion = new LabelComponent(this.getActivity())
		.negrita().textSize(17);
		
		lbSeleccionadasReemplazo = new LabelComponent(this.getActivity())
		.negrita().textSize(17);
		
		tcMarco = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(900, 1300).dataColumHeight(65).headerHeight(65).headerTextSize(16));
		
		tcMarco.addHeader(R.string.m_activo, 0.08f);
		tcMarco.addHeader(R.string.m_conglomerado, 0.18f);
		tcMarco.addHeader(R.string.m_nro_vivienda, 0.1f);
		tcMarco.addHeader(R.string.m_seleccion_vivienda, 0.1f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_hogar, 0.10f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_viv_reemplazada, 0.10f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_resultado, 0.33f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_direccion, 0.43f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_puerta, 0.15f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_interior, 0.17f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_piso, 0.12f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_mz, 0.09f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_lt, 0.12f, ALIGN.LEFT);		
	}

	//Debe estar para que lo reconozca el CALLBACK
	public final void onConglomeradoChangeValue(FieldComponent component) {
		super.onConglomeradoChangeValue(component);
	}
	
	//Debe estar para que lo reconozca el CALLBACK
	public final void onComboChangeValue(FieldComponent component) throws SQLException {
		super.onComboChangeValue(component);		
	}
	
	@Override
	protected void createUI(LinearLayout form) {
		
		copiaBDcreada = false;
				
//		TextPicker tp = new TextPicker(getActivity());
//		tp.agregar("1", "Rojo");
//		tp.agregar("2", "Azul");
//		tp.agregar("3", "Verde");
//		form.addView(createQuestionSection(tp));
		
		/*		
		LabelComponent lb1 = new LabelComponent(this.getActivity())
		.negrita().textSize(15).text(NOMBRE_COLOR_VIVIENDA_REEMPLAZO).colorTexto(COLOR_VIVIENDA_REEMPLAZO);
		//lb1.setGravity(Gravity.RIGHT);
		
		LabelComponent lb1a = new LabelComponent(this.getActivity())
		.negrita().textSize(15).text("= Vivienda de reemplazo    ");
		LabelComponent lb2 = new LabelComponent(this.getActivity())
		.negrita().textSize(15).text(NOMBRE_COLOR_VIVIENDA_SELECCIONADA).colorTexto(COLOR_VIVIENDA_SELECCIONADA);
		LabelComponent lb2a = new LabelComponent(this.getActivity())
		.negrita().textSize(15).text("= Vivienda seleccionada");
		*/
		
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);		
		LinearLayout lyLeyenda = new LinearLayout(getActivity());
		
		lyLeyenda.addView(lbEstrato);
		lyLeyenda.addView(new LabelComponent(this.getActivity()).text(""));
		lyLeyenda.addView(lbTipoSeleccion);
		lyLeyenda.addView(new LabelComponent(this.getActivity()).text(""));
		lyLeyenda.addView(lbSeleccionadasReemplazo);
		lyLeyenda.setLayoutParams(params);

		LinearLayout qListado = createQuestionSection(lyLeyenda, tcMarco.getTableView());
		form.addView(qListado);
		
//		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
//		Log.d("Mensaje","test GPS entro marco");
//		a.iniciarGpsService();
	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
			PeriodoEntity periodo, ConglomeradoEntity conglomerado, ViviendaMarcoEntity viviendaMarcoEntity) throws SQLException {
		
		if(conglomerado!=null) {			
			lbEstrato.text("ESTRATO: "+ (conglomerado.estrato!=null?conglomerado.estrato:"") );
			lbTipoSeleccion.text("TIPO SELECCION: "+ (conglomerado.tiposeleccion!=null?conglomerado.tiposeleccion:""));
		}
		
		//SETEANDO DATA
		List<HogarEntity> lista = hogarService.findReporteHome(odei.cododei,mes.codigo,periodo.periodo,conglomerado.conglome, null, viviendaMarcoEntity);
		tcMarco.setData(lista,"getActivo", "getConglomerado", "getNroVivienda","getSeleccionVivienda",
				"getOrdenHogar","getViviendaReemplazada", "getResultado","getDireccion","getPuerta","getInterior",
				"getPiso","getManzana","getLote");
		
		//CAMBIANDO COLOR
		//tcMarco.setColorCondition("getEsReemplazo", Util.getHMObject(String.valueOf(2), R.color.azul_oscuro));			
		String viv_anterior = null;
		int i=0;
		int coloresCelda[] = new int[]{COLOR_VIVIENDA_AGRUPADA1 , COLOR_VIVIENDA_AGRUPADA2};
		int iColorCelda = 0;
		int colorCelda = coloresCelda[iColorCelda];
		
		int vSeleccionadas = 0;
		int vDeReemplazo = 0;
		int colorTexto = COLOR_VIVIENDA_SELECCIONADA;
		
		for(HogarEntity he : lista) {
			//String esReemp = he.getEsReemplazo();
			String viv = he.getNroViviendaCampo();
			
			if(viv!=null && !viv.equals(viv_anterior)) {
				iColorCelda = 1 - iColorCelda;
				colorCelda = coloresCelda[iColorCelda];
				
				if(he.getHogarBean().getVivienda().getViviendaMarco().getEsviviendamarco().equals("1")) {									
					if(he.getHogarBean().getVivienda().getViviendaMarco().isReemplazo()) {
						colorTexto = COLOR_VIVIENDA_REEMPLAZO;
						vDeReemplazo++;
					}
					else {
						
						colorTexto = COLOR_VIVIENDA_SELECCIONADA;
						vSeleccionadas++;
					}
				}
				else if(he.getHogarBean().getVivienda().getViviendaMarco().getEsviviendamarco().equals("0")) {
					colorTexto = COLOR_VIVIENDA_NOMARCO;
				}
			}
				
			//tcMarco.setCellTextColor(i++, -1, color);
			//tcMarco.setCellColor(i++, -1, color);				
			tcMarco.setCellColor(i++, -1, colorCelda, true, 16, colorTexto);
			
			viv_anterior = he.getNroVivienda();
		}
		
		lbSeleccionadasReemplazo.setText("("+vSeleccionadas+" seleccionadas, "+vDeReemplazo+" de reemplazo)");
		
		//Activa el menu que sale al mantener un click prolongado una fila
		registerForContextMenu(tcMarco.getListView());
		
		if(!copiaBDcreada) {	
		    Activity activity = this.getActivity();
		    if(activity != null) {
			copiaBDService.generarEnSDExterna(this.getActivity());
			copiaBDcreada = true;
		    }
		}
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		
        String usuario = AppContext.getNombreUsuarioLogueado();        
		//if(!AppContext.getNombreUsuarioLogueado().equals(Configuracion.USUARIO_SIS)) {
	    if (usuario != null && !Configuracion.USUARIO_SIS.equals(usuario)) {	
			
			try {
				if (view.equals(tcMarco.getListView())) {
					AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
					
					HogarEntity h = (HogarEntity) info.targetView.getTag();	
					Vivienda v = h.getHogarBean().getVivienda();
					
					boolean esHogar = !h.getHogar().isEmpty();
					
					String cong = v.getConglomerado().getCodigo();
					String viv = v.getViviendaMarco().getCodigo();
								
					StringBuilder sb = new StringBuilder();
					sb.append("Opciones: ");
					sb.append("Congl. ");
					sb.append(cong);
					sb.append(" - Viv. Sel. ");
					sb.append(viv);
					
					if(esHogar) {
						String hog_orden = h.getOrdenHogar(); 
						sb.append(" Hogar ");
						sb.append(hog_orden);
					}
					
					menu.setHeaderTitle(sb.toString());
					
					Date d = new Date();
					StringBuilder sbFecha = new StringBuilder();
					sbFecha.append("Fecha: "+DateUtil.DateToString(d,DateUtil.dateFormatFecha));
					sbFecha.append(" Hora: "+DateUtil.DateToString(d,DateUtil.dateFormatHora));
					menu.add(0,-1, 1, sbFecha.toString());//.setEnabled(false);	
					
					//ModoLogueoSistemaEntrevistas modoLogueo = AppContext.geModoLogueo();
								
					boolean aperturaVivienda = true;
					
					if(AppContext.getSubsistema(getActivity())==SubsistemaSistemaEntrevistas.CAMPO) {
						if(v.getViviendaMarco().isReemplazo())
							aperturaVivienda = hogarService.conglomeradoTieneViviendasParaReemplazar(cong);
					}
					
					if(aperturaVivienda) {
						String sufijo = "";
						if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(),cong,viv))
							sufijo = " (REDUCIDO)";
						if(EnahoUtil.aplicarCuestionario(getActivity(),cong,viv)==TipoCuestionario.COVID19_COMPLETO)
							sufijo = " (COMPLETO)";
						menu.add(0, 0, 1, "Aperturar Vivienda"+sufijo);					
					}
					
					SubMenu submenu = menu.addSubMenu(0,3,1,"MAS ...");
					
					boolean funcionalidad_descarga_enviar = true;
					if(Configuracion.FUNCIONALIDAD_CONGLOMERADO_PRUEBA) {
						ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(cong);
						funcionalidad_descarga_enviar = "1".equals(c.prueba);
					}
										
					if(Configuracion.FUNCIONALIDAD_SERVIDOR_DESCARGA_BACKUP && funcionalidad_descarga_enviar) {
						submenu.add(1, 8, 1, "Importación de backup de recuperación");
						
						if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
							submenu.add(1, 17, 1,"Importación de data inicial");
						}
					}
					
					if(esHogar) {
						if(Configuracion.FUNCIONALIDAD_SERVIDOR_ENVIAR_BACKUP && funcionalidad_descarga_enviar) {							
							menu.add(0, 1, 1, "Exportar y enviar al servidor");
						}
						menu.add(0, 2, 1, "Aperturar Hogar");
						menu.add(1, 1, 1, "ENAHO 01");
						
						if(enaho01Service.tieneMiembros(cong,viv,h.getHogar())) {						
							menu.add(1, 2, 1, "ENAHO 01A");
							
							if(!EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
								menu.add(1, 3, 1, "ENAHO 01B");
								
								if(!EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(),cong,viv)) {
									menu.add(1, 4, 1, "ENAHO 02");
									menu.add(1, 5, 1, "ENAHO 04");
								}
								
								if(EnahoUtil.aplicarSubsistemaSupervision(getActivity())) {							
									menu.add(1, 18, 1, "MANEJO DE CUESTIONARIO");
								}
								
								if(EnahoUtil.aplicarCuestionarioMigrante(cong)) {							
									menu.add(1, 16, 1, "MIGRACIÓN");
								}
							}
														
		//					if(Configuracion.CAP900 && Cap900Fragment.mostrar(cong)) {					
		//						if (enaho01Service.isCompletoCap200(cong, viv, h.getHogar())) 
		//							menu.add(1, 6, 1, "CAPITULO 900");
		//					}
						}
						
						//ConglomeradoEntity con = segmentacionService.findConglomeradoEntity(cong);					
	//					ConglomeradoEntity con= (ConglomeradoEntity)spnCONGLOMERADO.getValue();
	//					if(con!=null && con.tiposeleccion!=null && !con.tiposeleccion.equals("3")) 
							submenu.add(1, 7, 1, "Intercambio");
						
	//					if(Configuracion.FUNCIONALIDAD_REPORTE_RELACION_PRECIOS) {
	//						menu.add(1, 7, 1, "Relación de Precios");
	//					}
						
						if(Configuracion.FUNCIONALIDAD_SERVIDOR_DESCARGA_BACKUP) {
							//menu.add(1, 9, 1, "Reporte de Recuperación");
							submenu.add(1, 9, 1, "Reporte de Recuperación");
							submenu.add(1, 19, 1, "Reporte de Supervisión");
						}
						
						if (Configuracion.FUNCIONALIDAD_REPORTES_OTROS_CONSUMO)	{						
							menu.add(1, 10, 1, "Consumo Per-Cápita");												
						}
						
						if (Configuracion.FUNCIONALIDAD_REPORTES_OTROS_PRECIOS)	{
							menu.add(1, 11, 1, "Relación de Precios Extremos");												
						}
						
						if (Configuracion.FUNCIONALIDAD_REPORTES_OTROS_BALANCE)	{
							menu.add(1, 12, 1, "Balance por Hogar");						
						}
						
						if(Configuracion.FUNCIONALIDAD_REPORTES_INGRESOS) {
							menu.add(1, 13, 1, "Balance de Ingresos");
						}
						
						menu.add(1, 14, 1, "Entrega de incentivos");
						
						if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), cong, viv)) {
							if(Configuracion.CAP_PERCEPCION_FUNCIONARIO_CAMPO)
								menu.add(1, 15, 1, "Percepción del personal de campo");
						}
						
						if(Configuracion.FUNCIONALIDAD_AGUA) {					
							if (enaho01Service.isCompletoCap200(cong, viv, h.getHogar()) && AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR ) menu.add(1, 14, 1, "Evaluación Agua");
						}		
						
						/*
						SubMenu enaho01 = menu.addSubMenu(0,2,1,"ENAHO 01");					
						CuestionarioEnahoFragmentActivity ca = (CuestionarioEnahoFragmentActivity) getActivity();										
						*/	
					}
					
	//				if(v.getViviendaMarco().getEsviviendamarco().equals("1")) {
							
	//				}
	//				else if(v.getViviendaMarco().getEsviviendamarco().equals("0")) {
	//					ConglomeradoEntity con= (ConglomeradoEntity)spnCONGLOMERADO.getValue();
	//					if(con!=null && con.tiposeleccion!=null && !con.tiposeleccion.equals("3")) { 
	//						menu.add(1, 6, 1, "Traslado");
	//					}
	//				}		
									
					
					if(BuildConfig.DEBUG) {
						menu.add(0, 99, 1, "Fragmento actual");
					}
					
					tareasPorVivienda(cong,viv);
				}					
				
			} catch(Exception e) {
				AndroidUtil.mostrarExcepcionEnToast(getActivity(), e);
			}
		}
	}

	private void tareasPorVivienda(String conglome, String vivienda) throws SQLException {
		enaho01AService.corregirP500C_OtrosItem4(conglome, vivienda);
	}

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;
			
			final CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item
					.getMenuInfo();
			if (info!=null)
			{
				h = (HogarEntity) info.targetView.getTag();
				final Vivienda v = h.getHogarBean().getVivienda();
				conglomeradoBackup = v.getConglomerado().getCodigo();
				viviendaBackup = v.getViviendaMarco().getCodigo();
				//final ViviendaEntity vivienda = viviendaService.findViviendaConDireccion(cong, viv);
			}
			
			a.setHogar(h.getHogarBean());
			
			if (item.getGroupId() == 0) {				
				switch (item.getItemId()) {
				case 0:
					irAperturarVivienda(h);
					a.cerrarActionMode();
					break;
				case 1:
					exportarVivienda(h);
					break;
				case 2:
					a.irAperturarHogar(h);
					a.cerrarActionMode();
					break;												
				case 99:
					a.nextFragment(FragmentoEnaho.CAP700.ordinal());
					break;			
				}
			}
			else if (item.getGroupId() == 1) {
				switch (item.getItemId()) {
					case 1:
						a.irMenuEnaho01();
						break;
					case 2:
						a.nextFragment(FragmentoEnaho.C01A_CARATULA.ordinal());
						break;
					case 3:
						a.nextFragment(FragmentoEnaho.C01B_CARATULA.ordinal());
						break;
					case 4:
						a.nextFragment(FragmentoEnaho.C02_CARATULA.ordinal());
						break;
					case 5:
						a.nextFragment(FragmentoEnaho.C04_CARATULA.ordinal());
						break;
					case 6:
//						a.nextFragment(FragmentoEnaho.CAP900.ordinal());
//						break;
					case 7:
						//a.nextFragment(FragmentoEnaho.C02_CARATULA.ordinal());
						verIntercambio(h);						
						break;
					case 8:
//						SharedPreferences sharedPref4 = Preferencias.leerPreferencias(this.getActivity());
//						SharedPreferences.Editor editor4 = sharedPref4.edit();						
//						editor4.putString(Preferencias.VIVIENDA, h.getHogarBean().getVivienda().getCodigo());						
//						editor4.putString(Preferencias.CONGLOMERADO, h.getHogarBean().getVivienda().getConglomerado().getCodigo());
//						editor4.commit();
//						a.nextFragment(FragmentoEnaho.PRECIOS_CARATULA.ordinal());
						AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
						d.setTitle("Importación del backup");
						d.setMensaje("La importación va a eliminar la información de la vivienda actual, desea continuar?");
						d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
							@Override
							public void onCerrar() throws Exception {
							}			
							@Override
							public void onCancelar() throws Exception {
							}
							@Override
							public boolean onAceptar() throws Exception {
								
								enahoWebService.invokeDownload(getActivity(),conglomeradoBackup, viviendaBackup);
								
//								String rutadir = Configuracion.RUTA_BASE+"backups/2016-"+cong+"-"+viv+".zip";
//								List<File> fileList = new ArrayList<File>();
//								File myFile = new File(rutadir);
//								fileList.add(myFile);
//								if(myFile.exists() && !myFile.isDirectory()) {
//									Log.d("archiv o", "archivo encontrado");
//									viviendaService.eliminarVivienda(vivienda);
//									Importacion r = new Importacion(getActivity(), "Importando información. ");
//									r.setArchivos(fileList);
//									r.execute();
//								} else {
//									Log.d("archivo", "archivo no encontrado");
//								}								
								return true;
							}					
						});
						d.show();
						
						break;
					case 9:
						verReportePrecios(h.getHogarBean().getVivienda().getConglomerado().getCodigo(), h.getHogarBean().getVivienda().getCodigo());
						break;
					case 10:
						SharedPreferences sharedPref2 = Preferencias.leerPreferencias(this.getActivity());
						SharedPreferences.Editor editor2 = sharedPref2.edit();						
						editor2.putString(Preferencias.VIVIENDA, h.getHogarBean().getVivienda().getCodigo());						
						editor2.putString(Preferencias.CONGLOMERADO, h.getHogarBean().getVivienda().getConglomerado().getCodigo());
						editor2.commit();
						a.nextFragment(FragmentoEnaho.PERCAPITA_CARATULA.ordinal());
						break;
					case 11:
						SharedPreferences sharedPref5 = Preferencias.leerPreferencias(this.getActivity());
						SharedPreferences.Editor editor5 = sharedPref5.edit();						
						editor5.putString(Preferencias.VIVIENDA, h.getHogarBean().getVivienda().getCodigo());
						editor5.putString(Preferencias.CONGLOMERADO, h.getHogarBean().getVivienda().getConglomerado().getCodigo());
						editor5.commit();	
						//a.nextFragment(FragmentoEnaho.PRECIOSEXTREMOS2_CARATULA.ordinal());						
						a.nextFragment(FragmentoEnaho.PRECIOSEXTREMOS_CARATULA.ordinal());
						break;
					case 12:
						SharedPreferences sharedPref = Preferencias.leerPreferencias(this.getActivity());
						SharedPreferences.Editor editor = sharedPref.edit();						
						editor.putString(Preferencias.VIVIENDA, h.getHogarBean().getVivienda().getCodigo());
						editor.putString(Preferencias.CONGLOMERADO, h.getHogarBean().getVivienda().getConglomerado().getCodigo());
						editor.commit();	
						a.nextFragment(FragmentoEnaho.BALANCEHOGAR_CARATULA.ordinal());
						break;
					case 13:
						SharedPreferences sharedPref3 = Preferencias.leerPreferencias(this.getActivity());
						SharedPreferences.Editor editor3 = sharedPref3.edit();						
						editor3.putString(Preferencias.VIVIENDA, h.getHogarBean().getVivienda().getCodigo());
						editor3.putString(Preferencias.CONGLOMERADO, h.getHogarBean().getVivienda().getConglomerado().getCodigo());
						editor3.commit();	
						a.nextFragment(FragmentoEnaho.BALANCEINGRESOS_CARATULA.ordinal());
						break;
					case 14:					
						SharedPreferences sharedPref4 = Preferencias.leerPreferencias(this.getActivity());
						SharedPreferences.Editor editor4 = sharedPref4.edit();						
						editor4.putString(Preferencias.VIVIENDA, h.getHogarBean().getVivienda().getCodigo());
						editor4.putString(Preferencias.CONGLOMERADO, h.getHogarBean().getVivienda().getConglomerado().getCodigo());
						editor4.commit();	
						a.nextFragment(FragmentoEnaho.INCENTIVOS.ordinal());
						break;
					case 15:	
						SharedPreferences sharedPref15 = Preferencias.leerPreferencias(this.getActivity());
						SharedPreferences.Editor editor15 = sharedPref15.edit();						
						editor15.putString(Preferencias.VIVIENDA, h.getHogarBean().getVivienda().getCodigo());
						editor15.putString(Preferencias.CONGLOMERADO, h.getHogarBean().getVivienda().getConglomerado().getCodigo());
						editor15.commit();	
						a.nextFragment(FragmentoEnaho.PERCEPCION_FUNCIONARIO.ordinal());
						break;
					case 16:	
						//a.nextFragment(FragmentoEnaho.CAPMIGRACION.ordinal());
						break;
					case 17:
						AceptarCancelarDialogEnaho d1 = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
						d1.setTitle("Importación data inicial del servidor");
						d1.setMensaje("Desea continuar?");
						d1.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
							@Override
							public void onCerrar() throws Exception {
							}			
							@Override
							public void onCancelar() throws Exception {
							}
							@Override
							public boolean onAceptar() throws Exception {								
								enahoWebService.importarDataInicial(getActivity(),conglomeradoBackup, viviendaBackup);
//								recargar(false);
								irAperturarVivienda(h);
								a.cerrarActionMode();
								return true;
							}					
						});
						d1.show();
						
						break;
					case 18:	
						a.nextFragment(FragmentoEnaho.SUP_MANEJO_CUESTIONARIO.ordinal());
						break;	
						
                    case 19:    
                        verReporteSupervision(h.getHogarBean().getVivienda().getConglomerado().getCodigo(), h.getHogarBean().getVivienda().getCodigo());
                        System.out.println("GAEL:");
                        break;
				}
			}
			//MODO SUPERVISION
//			else if (item.getGroupId() == 2) {
//				switch (item.getItemId()) {
//					case 1:
//						
//						break;
//				}
//			}
		}
		catch(Exception e) {
			AndroidUtil.mostrarExcepcionEnToast(getActivity(), e);
		}
		return super.onContextItemSelected(item);
	}
	
	public void verReportePrecios(String conglomerado, String vivienda) throws SQLException {
		FragmentManager fm = getFragmentManager();
		DialogFragmentComponentWithoutXML dialogo = crearDialog(conglomerado, vivienda);
		String enc = marcoService.findEncuestadorRecuperacion(conglomerado, vivienda);
		dialogo.setParent(this);
		dialogo.setTitulo("Cobertura Cong:  "+conglomerado+" Viv: "+vivienda+" -  Enc: "+enc);
		dialogo.show(fm, "dialogTag");	
	}
	
	protected DialogFragmentComponentWithoutXML crearDialog(String conglomerado, String vivienda) throws SQLException {
		ReporteRecuperacionDialog  d = new ReporteRecuperacionDialog();
		ConglomeradoEntity con= segmentacionService.findConglomeradoEntity(conglomerado);
		d.setOdei(con.odei);
		d.setConglomerado(conglomerado);
		d.setVivienda(vivienda);
		d.setHogar("1");
		return d;
	}
	
	
	@Override
	public void cargarDatos() {		
		//((CuestionarioFragmentActivity) parent).setTitulo(null);
		//AndroidUtil.mostrarToast(getActivity().getBaseContext(), "CARGAR DATOS");
		
		actualizarTitulo();	
		
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		a.setHogar(null);//Para que no recuerde el ultimo cuestionario seleccionado
		Log.d("Mensaje","cargar datos GPS");
		
		//a.iniciarGpsService();
	}
	
	public MarcoService getService() {
		if (service == null) {
			service = AppContext.getServices().getMarcoService();
		}
		return service;
	}

	public UbigeoService getUbigeoService() {
		if (ubigeoService == null) {
			ubigeoService = AppContext.getServices().getUbigeoService();
		}
		return ubigeoService;
	}

	private void irAperturarVivienda(HogarEntity h) throws SQLException {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity()); 
		a.setHogar(h.getHogarBean());		
		
		String conglomerado = h.getHogarBean().getVivienda().getConglomerado().getCodigo();
		String vivienda = h.getHogarBean().getVivienda().getViviendaMarco().getCodigo();
		
		viviendaService.aperturarVivienda(getActivity(),conglomerado, vivienda);
		
		h.getHogarBean().getVivienda().setCodigo(vivienda);
		
		parent.nextFragment(FragmentoEnaho.APERTURA_VIVIENDA1.ordinal());
	}
	
	private void exportarVivienda(HogarEntity h) throws SQLException {
		final String conglomerado = h.getHogarBean().getVivienda().getConglomerado().getCodigo();
		final String vivienda = h.getHogarBean().getVivienda().getViviendaMarco().getCodigo();
		
		DialogComponent dlg2 = new DialogComponent(getActivity(), 
		new Respondible() {						
			@Override
			public void onCancel() {
				
			}
			
			@Override
			public void onAccept() {
				try {
					String msj = ExportacionFragment.validarAntesExportar(getActivity() ,conglomerado, vivienda);
					if(msj!=null) {
						DialogComponent dlg2 = new DialogComponent(getActivity(), 
								new Respondible() {						
									@Override
									public void onCancel() {
										
									}
									
									@Override
									public void onAccept() {
										
									}
								}, 
								DialogComponent.TIPO_DIALOGO.NEUTRAL, 
								getResources().getString(R.string.app_name), 
								msj);
						dlg2.showDialog();
					}
					else {
						final Exportacion exporta = new Exportacion(MarcoFragment.this.getActivity(), 
								Configuracion.RUTA_BASE + "/backups/", "" +
										"Exportando información. ",
										new ArrayList<String>(),
										"all");
						List<ViviendaEntity> viviendas = new ArrayList<ViviendaEntity>();
						
						viviendas.add(viviendaService.findVivienda(conglomerado, vivienda));
						
						exporta.setViviendas(viviendas);
						
						exporta.setListener(new ExportacionListener() {				
							@Override
							public void onExportadoCorrectamente() {
								try {
									//ENVIAR AL SERVIDOR
									final String conexion = MyUtil.getNetworkClass(getActivity().getApplicationContext());
									//Toast.makeText(getActivity().getApplicationContext(), "Conexion: "+conexion, Toast.LENGTH_SHORT).show();
									//RequestParams params = new RequestParams();
									HttpParams params = new HttpParams();
									String usuario = AppContext.getNombreUsuarioLogueado();
									List<File> fileList = new ArrayList<File>();
									for (String archivoRuta: exporta.getArchivosEportados())					
									{
										File myFile = new File(archivoRuta);
										fileList.add(myFile);
									}
									File[] listOfFiles = fileList.toArray(new File[fileList.size()]);		
									params.put("file", listOfFiles);
									params.put("usuario", usuario);
									params.put("conexion", conexion);
									enahoWebService.invokeWSUploadFileExportacion(getActivity(),params);
								}
								catch(Exception ex) {
									manejarExcepcion(ex);
								}
							}
						});
						
						//EXPORTAR
						exporta.execute();
					}
				} catch (SQLException e) {
					manejarExcepcion(e);
				}
			}
		}, 
		DialogComponent.TIPO_DIALOGO.YES_NO, 
		getResources().getString(R.string.app_name), 
		"¿Está seguro de exportar y enviar al servidor la vivienda "+conglomerado+"-"+vivienda+"?");
		dlg2.showDialog();		
	}
	
	private void manejarExcepcion(Throwable ex) {
		DialogComponent dlg2 = new DialogComponent(getActivity(), 
				new Respondible() {						
					@Override
					public void onCancel() {
						
					}
					
					@Override
					public void onAccept() {
						
					}
				}, 
				DialogComponent.TIPO_DIALOGO.NEUTRAL, 
				getResources().getString(R.string.app_name), 
				"ERROR: "+ex.getMessage());
				dlg2.showDialog();
	}

	@Override
	public Integer getPaginaSiguiente() throws Exception {		
		return null;
	}
	
	//private void irVisitas() {
	//	parent.nextFragment(CuestionarioFragmentActivity.VISITA);
	//}
	
	
//	private void actualizarPreferenciaReentrevista(){
//		try {			
//			if(!EnahoUtil.checkReentrevistaEditable()) {
//				String usuario = AppContext.getNombreUsuarioLogueado();
//				PersonalService ps = AppContext.getServices().getPersonalService();
//				PersonalEntity p = ps.findByUsuario(usuario);
//				if(p!=null)
//					Preferencias.setCuestionarioReentrevista(getActivity(), "1".equals(p.reentrevista));
//			}
//			
//		} catch (Exception e) {
//			manejarExcepcion(e);
//		}
//	}
	
	@Override
	protected void actualizarTitulo() {
		AbstractCuestionarioFragmentActivity a = (AbstractCuestionarioFragmentActivity) this.getActivity();
		
//		actualizarPreferenciaReentrevista();
		StringBuilder sb = new StringBuilder();
		switch(AppContext.geModoLogueo(this.getActivity())) {
		case ENCUESTADOR:
			sb.append("[E]");
			break;
		case DIGITADOR:
			sb.append("[D]");
			break;
		}
		
		switch(AppContext.getSubsistema(a)) {
		case CAMPO:
			sb.append("[C]");
			break;
		case REENTREVISTA:
			sb.append("[R]");
			break;
		case SUPERVISION:
			sb.append("[S]");
			break;
		}
		
		a.setTitulo("MARCO DE VIVIENDAS");
		a.setSubTitulo("");
		a.setSufijoTitulo(sb.toString());		
	}	
	
	@Override
	public void onResume() {
		actualizarTitulo();
		super.onResume();
	}


	public void verIntercambio(HogarEntity h) {
		//if(AppContext.getNombreUsuarioLogueado().equals(Configuracion.USUARIO_SIS)) {
        if (Configuracion.USUARIO_SIS.equals(AppContext.getNombreUsuarioLogueado())) {
			getCuestionarioContext().mostrarMensaje("El usuario '"+Configuracion.USUARIO_SIS+"' no puede realizar intercambios. Cierre la aplicación y vuelva a entrar con su propio usuario y clave.");
		}
		else {
			FragmentManager fm = getFragmentManager();
			DialogFragmentComponentWithoutXML dialogo = crearDialog(h);
			dialogo.setParent(this);
			dialogo.setTitulo("Intercambio de viviendas");
			dialogo.show(fm, "dialogTag");
		}
	}
	
	protected DialogFragmentComponentWithoutXML crearDialog(HogarEntity h) {
		IntercambioViviendasDialog d = new IntercambioViviendasDialog(MarcoFragment.this);
		d.nroVivienda = h.getNroVivienda();
		d.setConglomerado(h.getConglomerado());
		d.setVivienda(h.getSeleccionVivienda());
		return d;
	}
	
    public void verReporteSupervision(String conglomerado, String vivienda) throws SQLException {
        FragmentManager fm = getFragmentManager();
        DialogFragmentComponentWithoutXML dialogo = crearDialog(conglomerado, vivienda,"0","asa");
        String enc = marcoService.findEncuestadorRecuperacion(conglomerado, vivienda);
        dialogo.setParent(this);
        dialogo.setTitulo("Reporte Supervisión:"+conglomerado+"| Vivienda: "+vivienda+" | Enc: "+enc);
        dialogo.show(fm, "dialogTag");    
    }
    
    protected DialogFragmentComponentWithoutXML crearDialog(String conglomerado, String vivienda,String value,String asasas) throws SQLException {
        ReporteSupervisionDialog  d = new ReporteSupervisionDialog();
        ConglomeradoEntity con= segmentacionService.findConglomeradoEntity(conglomerado);
        d.setOdei(con.odei);
        d.setConglomerado(conglomerado);
        d.setVivienda(vivienda);
        d.setHogar("1");
        return d;
    }
	
}