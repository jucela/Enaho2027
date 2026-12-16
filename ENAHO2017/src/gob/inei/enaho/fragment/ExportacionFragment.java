package gob.inei.enaho.fragment;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.loopj.android.http.RequestParams;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.FragmentManager;
import android.util.Log;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.LinearLayout;
import android.widget.Toast;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.DialogComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TableComponent;
import gob.inei.dnce.components.TableComponent.ALIGN;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.dnce.interfaces.IDetailEntityComponent;
import gob.inei.dnce.interfaces.Respondible;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.background.Exportacion;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.MyUtil;
import gob.inei.enaho.context.Aplicacion;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.http.ConsultaSubidosListener;
import gob.inei.enaho.http.ExportacionListener;
import gob.inei.enaho.http.HttpParams;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.domain.reporte.Archivo;
import gob.inei.enaho.model.domain.reporte.ReporteSubidosDialogFragment;
import gob.inei.enaho.model.domain.reporte.ReporteSubidosListener;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.domain.ubicacion.Vivienda;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.MiembrosAptos01B;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.model.entity.VisitaEncuestadorEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.model.entity.ViviendaMarcoEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.EnahoWebService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.InfoActivity;
import paul.arian.fileselector.FolderSelectionActivity;
import util.android.window.OnAceptarCancelarListener;

public class ExportacionFragment 
extends AbstractMarcoFragment  
implements Respondible, ReporteSubidosListener {	

	private String TAG = ExportacionFragment.this.getClass().getSimpleName();
	
	private Exportacion exporta;

	@FieldAnnotation(orderIndex = 1)
	public SpinnerField spnODEI;
	@FieldAnnotation(orderIndex = 2)
	public SpinnerField spnMES;
	@FieldAnnotation(orderIndex = 3)
	public SpinnerField spnPERIODO;
	@FieldAnnotation(orderIndex = 4)	
	public SpinnerField spnCONGLOMERADO;
	
	private List<ViviendaEntity> viviendas;
	
//	private static Periodo PERIODO;
//	private static Ubigeo DEPARTAMENTO;
//	private static Ubigeo PROVINCIA;
//	private static Ubigeo DISTRITO;	
	
	private TableComponent tcMarco;
//	private UbigeoService ubigeoService;
//	private GridComponent2 grid1;
	
	private GridComponent grid;
	//private LabelComponent dummy;	
	private ButtonComponent btnServidor;
	private ButtonComponent btnTablet;
	private ButtonComponent btnConsulta;
//	private MarcoService service;
//	private SegmentacionService segmentacionService;
//	private CuestionarioService cuestionarioService;
//	private VisitaService visitaService;
	private static enum PROCESS{EXPORTAR, ENVIAR};
	private PROCESS accion;
	private String ruta;
	private static int REQUEST_CODE_PICK_FOLDER = 1;
	
	public ProgressDialog prgDialog;
	public List<String> archivosExportados = new ArrayList<String>();
	
	//Enaho01Service enaho01Service  = AppContext.getServices().getEnaho01Service();
	public static Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	HogarService hogarService = AppContext.getServices().getHogarService();
	private SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private EnahoWebService enahoWebService = AppContext.getServices().getEnahoWebService();
	
	@Override
	public void onActivityCreated(@Nullable Bundle savedInstanceState) {
		//Desactivando doble toque
//		spnODEI.setFocusableInTouchMode(false);
//		spnMES.setFocusableInTouchMode(false);
//		spnPERIODO.setFocusableInTouchMode(false);
//		spnCONGLOMERADO.setFocusableInTouchMode(false);
		
		spnODEI.setFocusableInTouchMode(false);
		spnMES.setFocusableInTouchMode(false);
		spnPERIODO.setFocusableInTouchMode(false);
		spnCONGLOMERADO.setFocusableInTouchMode(false);
		
		super.onActivityCreated(savedInstanceState);
	}	
	
	public ExportacionFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	
	protected void construirListado() {
		getLblTitulo().text(R.string.titulo_exportacion);
		
//		spnODEI = this.getSpnODEI();
//		spnMES = this.getSpnMES();
//		spnPERIODO = this.getSpnPERIODO();
//		spnCONGLOMERADO = this.getSpnCONGLOMERADO();
		
		spnODEI = this.getSpnODEI();
		spnMES = this.getSpnMES();
		spnPERIODO = this.getSpnPERIODO();
		spnCONGLOMERADO = this.getSpnCONGLOMERADO();
		
		
//		tcMarco = new TableComponent(getActivity(), this,R.style.styleHeaderRedBeca18).size(600, 2000).dataColumHeight(65).headerHeight(65).headerTextSize(19);
		tcMarco = (TableComponent) (new TableComponentEnaho1(getActivity(), this,false).size(600, 1250).dataColumHeight(65).headerHeight(65).headerTextSize(16));
		
		tcMarco.addCallback(0, "onSeleccionadoChangeValue");
		
		tcMarco.addHeader(R.string.selecionado, 0.05f, CheckBoxField.class);
		tcMarco.addHeader(R.string.m_conglomerado, 0.09f);
		tcMarco.addHeader(R.string.m_nro_vivienda, 0.1f);
		tcMarco.addHeader(R.string.m_seleccion_vivienda, 0.1f, ALIGN.LEFT);
		tcMarco.addHeader(R.string.m_nro_hogares, 0.15f, ALIGN.LEFT);
//		tcMarco.addHeader(R.string.m_resultado, 0.30f, ALIGN.LEFT);
//		tcMarco.addHeader(R.string.m_direccion, 0.6f, ALIGN.LEFT);
//		tcMarco.addHeader(R.string.m_puerta, 0.15f, ALIGN.LEFT);
//		tcMarco.addHeader(R.string.m_interior, 0.17f, ALIGN.LEFT);
//		tcMarco.addHeader(R.string.m_piso, 0.12f, ALIGN.LEFT);
//		tcMarco.addHeader(R.string.m_mz, 0.1f, ALIGN.LEFT);
//		tcMarco.addHeader(R.string.m_lt, 0.15f, ALIGN.LEFT);
		
//		dummy = new LabelComponent(getActivity()).text("")
//				.size(MATCH_PARENT, 30).textSize(24)
//				.colorFondo(R.color.WhiteSmoke);		
		btnConsulta = new ButtonComponent(getActivity()).text(
				R.string.btnConsulta).size(200, 60);
		btnServidor = new ButtonComponent(getActivity()).text(				
				R.string.btnServidor).size(200, 60);
		btnTablet = new ButtonComponent(getActivity()).text(
				R.string.btnTablet).size(200, 60);
		btnConsulta.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				//enviar();
				try {
					consultaAlServidor();
				} catch (Exception e) {				
					e.printStackTrace();
				}
			}
		});
		btnServidor.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				//enviar();
				try {
					enviarAlServidor();
				} catch (Exception e) {				
					e.printStackTrace();
				}
			}
		});
		btnTablet.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				try {
					exportar();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		});
		
		grid = new GridComponent(getActivity(), Gravity.CENTER, 3, 0);
//		grid.addComponent(btnConsulta);		
//		grid.addComponent(btnServidor);		
//		grid.addComponent(btnTablet);
		
		if(!Configuracion.FUNCIONALIDAD_SERVIDOR_ENVIAR_BACKUP) {
			btnServidor.setVisibility(View.GONE);
			btnConsulta.setVisibility(View.GONE);
		}

	}
	
	@Override
	protected void actualizarTitulo() {
		MasterActivity a = (MasterActivity) this.getActivity();
		a.getActionBar().setTitle("EXPORTACION DE VIVIENDAS");
		a.getActionBar().setSubtitle("");			
	}
	
	//Debe estar para que lo reconozca el CALLBACK
	public final void onConglomeradoChangeValue(FieldComponent component) {
		super.onConglomeradoChangeValue(component);
	}
	
	//Debe estar para que lo reconozca el CALLBACK
	public final void onComboChangeValue(FieldComponent component) throws SQLException {
		super.onComboChangeValue(component);
	}
	
	public void onSeleccionadoChangeValue(Object entity, Integer row, Integer opcion) throws SQLException {
		if (entity != null) {
			RowExportar r = (RowExportar) entity;			
			r.seleccionado = opcion;
		}		
	}

	@Override
	protected void createUI(LinearLayout form) {		
		form.addView(createQuestionSection(tcMarco.getTableView(),grid.component()));
//		if(AppContext.getSubsistema()==SubsistemaSistemaEntrevistas.SUPERVISION) {
//			form.addView(EnahoUtil.getAviso(this.getActivity(), R.string.aviso_modo_supervision));
//		}
		form.addView(createQuestionSection(0, Gravity.CENTER,LinearLayout.HORIZONTAL, btnConsulta, btnServidor, btnTablet));
	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
			PeriodoEntity periodo, ConglomeradoEntity conglomerado, ViviendaMarcoEntity viviendaMarcoEntity) throws SQLException {
		//List<ViviendaEntity> viviendas = viviendaService.findViviendas();
		List<ViviendaEntity> viviendas = viviendaService.findViviendas(odei.cododei,mes.codigo,periodo.periodo,conglomerado.conglome);
		List<RowExportar> filas = new ArrayList<RowExportar>(); 
		for(ViviendaEntity v : viviendas) {
			filas.add(new RowExportar(0, v));
		}
		
		tcMarco.setData(filas, "seleccionado","getConglomerado", "getNroVivienda","getSeleccionVivienda","getNroHogares"
				//"getDireccion","getPuerta","getInterior",
				//"getPiso","getManzana","getLote"
				);
		
		registerForContextMenu(tcMarco.getListView());
		
	}
	
//	protected void llenarListado(OdeiEntity odei, MesEntity mes,
//			PeriodoEntity periodo, ConglomeradoEntity conglomerado) throws SQLException {
//		List<ViviendaEntity> viviendas = viviendaService.findViviendas(odei.cododei,mes.codigo,periodo.periodo,conglomerado.conglome);
//		
//		List<RowExportar> filas = new ArrayList<RowExportar>(); 
//		for(ViviendaEntity v : viviendas) {
//			filas.add(new RowExportar(0, v));
//		}
//		
//		tcMarco.setData(filas, "seleccionado","getConglomerado", "getNroVivienda","getSeleccionVivienda","getNroHogares"
//				//"getDireccion","getPuerta","getInterior",
//				//"getPiso","getManzana","getLote"
//				);
//		
//		registerForContextMenu(tcMarco.getListView());
//		
//	}

	@Override
	public void onCreateContextMenu(ContextMenu menu, View v,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, v, menuInfo);
	}

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		if (!getUserVisibleHint())
			return false;
//		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
		

		return super.onContextItemSelected(item);
	}

	//////////////////////////////////////////////////////////////////////////////////////
	//////////////////////////////////////////////////////////////////////////////////////
		
	public static String validarAntesExportar(Context context, String conglome, String vivienda) throws SQLException {
		String msj = validarSiExisteVisitaSinCerrarExcepto(null,null);
		
		try {
			EnahoUtil.verificarGpsActivado(context);
		}
		catch(Exception e) {
			msj = e.getMessage();
		}
		
		if(msj==null) {
			msj = validarOtrosDatosObligatorios(conglome,vivienda);
		}
		if(msj==null) {
			HogarService hogarService = AppContext.getServices().getHogarService();
			List<HogarEntity> hogares = hogarService.findByVivienda(conglome, vivienda);
			if(hogares.isEmpty())
				msj = "No puede exportar la vivienda "+conglome+"-"+vivienda+" porque no tiene hogares.";
		}
		if(msj==null) {
			msj =  validarSiExisteInformante(conglome, vivienda);
		}
		if(Configuracion.FUNCIONALIDAD_CONGLOMERADO_PRUEBA) {
			SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
			ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(conglome);
			if(!"1".equals(c.prueba)) {
				return "No tiene permisos para exportar el conglomerado "+conglome;
			}
		}
		return msj;
	}

	public static String validarSiExisteVisitaSinCerrarExcepto(String conglomerado, String vivienda) throws SQLException {
		HogarService hogarService = AppContext.getServices().getHogarService();
		SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
		List<VisitaEncuestadorEntity> lista = hogarService.findVisitasEncuestadorsinDatosObligatorios();
		if (!lista.isEmpty()) {					
			for ( VisitaEncuestadorEntity item: lista) {
				if(item.conglome.equals(conglomerado) && item.vivienda.equals(vivienda))
					break;
				ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(item.conglome);
				//hogares=hogares+item.hogar+" ";
				return "\nERROR. El hogar N°"+item.hogar+" de la vivienda "+item.conglome+"-"+item.vivienda+" (Odei="+c.odei+",Mes="+c.mes+",Periodo="+c.periodo+")"
					+" no tiene resultado final, hora final o lugar de la visita en la visita N° "+item.visita_orden+". Por favor aperture dicho hogar y cierre dicha visita.";
			}
		}
		return null;
	}
	
	private static String validarOtrosDatosObligatorios(String conglome, String vivienda) throws SQLException {		
		HogarService hogarService = AppContext.getServices().getHogarService();
		SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
		List<HogarEntity> hogaresSinDni = hogarService.findHogaresSinOtrosDatosObligatorios();
		if(Preferencias.getSubsistema(Aplicacion.getAplicacion().getBaseContext())!=SubsistemaSistemaEntrevistas.SUPERVISION) {
			for(HogarEntity h : hogaresSinDni) {
				ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(h.conglome);
				return "\nEl hogar N°"+h.hogar_orden+" de la vivienda "+h.conglome+"-"+h.vivienda+" (Odei="+c.odei+",Mes="+c.mes+",Periodo="+c.periodo+")"
						+" no tiene DNI del encuestador o tiene un DNI incorrecto.";
			}
		}
		
		if(Preferencias.getSubsistema(Aplicacion.getAplicacion().getBaseContext())==SubsistemaSistemaEntrevistas.CAMPO) {
			Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
			Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
			List<HogarEntity> hogares = hogarService.findByVivienda(conglome, vivienda);
			for(HogarEntity h : hogares) {				
				Conglomerado c = new Conglomerado();
				c.setCodigo(h.conglome);
				Vivienda v = new Vivienda();
				v.setCodigo(h.vivienda);
				v.setConglomerado(c);
				Hogar hogar = new Hogar();
				hogar.setCodigo(h.hogar);
				hogar.setVivienda(v);
				
				List<MiembrosAptos01B> lista = enaho01BService.listaMiembros200Para01B(h);
				if(!lista.isEmpty()) {
					if(!enaho01BService.tieneEnaho01b_A_C_Completos(h)) {//El monitorista Carlos Rodriguez solo valida secciones A y C					
						boolean todosCompleto = true;
						for(MiembrosAptos01B m : lista) {
							if(!(
								enaho01AService.tieneCap300Completo(hogar,m) 
								&& enaho01AService.tieneCap400Completo(hogar,m)
								&& enaho01AService.tieneCap500Completo(hogar,m)
								)) {
								todosCompleto = false;
								break;							
							}
						}					
						if(todosCompleto) {
							ConglomeradoEntity ce = segmentacionService.findConglomeradoEntity(h.conglome);
							return "\nEl hogar N°"+h.hogar_orden+" de la vivienda "+h.conglome+"-"+h.vivienda+" (Odei="+ce.odei+",Mes="+ce.mes+",Periodo="+ce.periodo+")"
									+" tiene a todas las personas aptas para el cuestionario 01B con los capítulos 300, 400 y 500 completos, sin embargo no tiene ENAHO_01B, o lo tiene incompleto o falta indicar omisión de 01B.";
						}
					}
				}
			}
		}
		return null;
	}
	
	
	public static String validarSiExisteInformante(String conglomerado, String vivienda) throws SQLException {	
		HogarService hogarService = AppContext.getServices().getHogarService();
		List<VisitaEncuestadorEntity> listaVisitasCompletas = hogarService.findVisitasCompletas(conglomerado,vivienda);			
		Log.e("EXPORTAR","VISITAS_COMPL_SIZE:"+listaVisitasCompletas.size());
		if (!listaVisitasCompletas.isEmpty()){//HAI VISITAS COMPLETAS
			for(VisitaEncuestadorEntity y : listaVisitasCompletas){//LISTA DE VISITAS COOMPLETAS
				Log.e("EXPORTAR","CONGLOMERADO="+y.conglome+"|"+"VIVIENDA="+y.vivienda+"|"+"HOGAR="+y.hogar+"|"+"VISITA="+y.visita);
				List<Cap200Entity> lista = enaho01Service.getPersonaInformanteCap200(y.conglome,y.vivienda,y.hogar);
				if(lista.size()==1) {//SIEMPRE TRAERA UN REGISTRO
					return "* Falta Informante en Cap.200: Conglo.="+conglomerado+" | Viv.="+vivienda+".\n";
				}
			}						
		}
		return null;
	}
		
	private void exportar() throws SQLException {				
		List<IDetailEntityComponent> filas = tcMarco.getData();		
		viviendas = new ArrayList<ViviendaEntity>();
		StringBuilder mensaje = new StringBuilder();
	
		if (filas != null) {
			for (IDetailEntityComponent f : filas) {
				RowExportar row = (RowExportar) f; 
				if (!Util.esDiferente(row.seleccionado, 1)) {
					
					String msj = validarAntesExportar(getActivity(), row.getConglomerado(), row.getSeleccionVivienda());
					if(msj!=null)
						mensaje.append(msj);		
					
					viviendas.add(row.registro);					
				}
			}
		}		
		
		if (viviendas.size() == 0 ) {
			DialogComponent dlg = new DialogComponent(getActivity(), this, DialogComponent.TIPO_DIALOGO.NEUTRAL, 
					getResources().getString(R.string.app_name), "Seleccione algún item.");
			dlg.showDialog();
			return;
		} else if (mensaje.length()>0) {
			DialogComponent dlg2 = new DialogComponent(getActivity(), this, DialogComponent.TIPO_DIALOGO.NEUTRAL, 
					getResources().getString(R.string.app_name), mensaje.toString());
			accion = null;
			dlg2.showDialog();
			return;
		}
		else {
			accion = PROCESS.EXPORTAR;
			seleccionarRuta();
		}
				
	}
	
	private void seleccionarRuta() {
		ruta = Configuracion.RUTA_BASE + "/backups/";
		File directorio = new File(ruta);
		if (!directorio.exists()) {
			directorio.mkdirs();
		}
		Intent intent = new Intent(this.getActivity(), FolderSelectionActivity.class);
		intent.putExtra(FolderSelectionActivity.START_FOLDER, ruta);
		startActivityForResult(intent, REQUEST_CODE_PICK_FOLDER);
	}
	
	@Override
	public void onCancel() {
		Log.e(TAG, "onCancel()");
	}

	@Override
	public void onAccept() {
		if(accion == null) return;
		switch (accion) {
		case EXPORTAR:
			escribirEnTablet();
			break;
		case ENVIAR:
			try {
				enviarAlServidor();
			} catch (Exception e) {				
				e.printStackTrace();
			}
			break;
		default:
			Log.e(TAG, "Operacion no programada");
			break;
		}
	}
	
	//EXPORTACION
	private void escribirEnTablet() {	
		if (exporta != null) archivosExportados = exporta.getArchivosEportados();
		exporta = new Exportacion(this.getActivity(), ruta, "Exportando información. ",archivosExportados,"all");
		exporta.setViviendas(viviendas);
		exporta.execute();
	}
	
	
	private void consultaAlServidor() throws Exception {
		
			//String usuario = AppContext.getNombreUsuarioLogueado();			
			//enahoWebService.invokeConsultaUploadExportacion(this,usuario);
			String usuario = AppContext.getNombreUsuarioLogueado();	
	      	final ProgressDialog prgDialog = new ProgressDialog(getActivity());
			prgDialog.setMessage("Consultando archivos subidos al servidor,Por favor espere....");
			prgDialog.setIndeterminate(false);
			prgDialog.setCancelable(false);
	        prgDialog.show();
	        try {
				enahoWebService.invokeConsultaUploadExportacion(getActivity(),usuario,new ConsultaSubidosListener() {						
					@Override
					public void onSuccess(List<Archivo> lista) {
						prgDialog.dismiss();
						abrirDialog(lista);
					}							
					@Override
					public void onFailure(Exception e) {
						//prgDialog.dismiss();
                        //AlertDialog alertDialog = dialogMensaje(getActivity(),"Aviso","Hubo un error, revise su conexion o intente en unos instantes2");
                        //alertDialog.show();								
					}
				} );
			} catch (Exception e) {
				e.printStackTrace();
			}

	}
	
	private AlertDialog dialogMensaje(Context context,String titulo,String mensaje) {
		AlertDialog alertDialog = new AlertDialog.Builder(context).create();
    	alertDialog.setTitle(titulo);
    	alertDialog.setMessage(mensaje);
    	alertDialog.setButton(AlertDialog.BUTTON_NEUTRAL, "OK",
    	    new DialogInterface.OnClickListener() {
    	        public void onClick(DialogInterface dialog, int which) {
    	            dialog.dismiss();
    	        }
    	    });
    	return alertDialog;
	}
	
	
	private void enviarAlServidor() throws Exception {
		List<IDetailEntityComponent> filas = tcMarco.getData();
		List<ViviendaEntity> viviendaSel = new ArrayList<ViviendaEntity>();
		final List<String> tempArchivosExportados = new ArrayList<String>();
		if (filas != null) {
			for (IDetailEntityComponent f : filas) {
				RowExportar row = (RowExportar) f; 
				if (!Util.esDiferente(row.seleccionado, 1)) 					
						viviendaSel.add(row.registro);					
			}
		}
		if (!(exporta == null) && !exporta.getArchivosEportados().isEmpty()) {
			String faltantes = "";
			if (viviendaSel.size() == 0 ) {
				AlertDialog alertDialog = dialogoExporta("aviso","Seleccione alguna vivienda...");				
	        	alertDialog.show();
			} else {				
				
				for (ViviendaEntity v : viviendaSel) {
					Boolean faltaVivienda = true;
					Conglomerado c = segmentacionService.findConglomeradoById(v.conglome);
					for (String item : exporta.getArchivosEportados()) {
						if(item.contains(c.getAnho()+"-"+c.getCodigo()+"-"+v.vivienda)) {
							faltaVivienda = false;
							tempArchivosExportados.add(item);
							break;
						}
					}
					if (faltaVivienda) faltantes = faltantes + "  "+c.getCodigo()+"-"+v.vivienda;
						
				}
				
				if (faltantes.equals("")) {
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("ENAHO"+Configuracion.nANHO);
					d.setMensaje("Esta seguro de enviar los archivos seleccionados al servidor?");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}			
						@Override
						public void onCancelar() throws Exception {							
						}
						@Override
						public boolean onAceptar() throws Exception {
					
				
						final String conexion = MyUtil.getNetworkClass(getActivity().getApplicationContext());
						//Toast.makeText(getActivity().getApplicationContext(), "Conexion: "+conexion, Toast.LENGTH_SHORT).show();
						
						if (conexion.equals("2G") && exporta.getArchivosEportados().size()!=1) { 
							AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
							d.setTitle("Debido a la señal de su conexion: "+conexion);
							d.setMensaje("Se recomienda subir un solo archivo a la vez, desea continuar?");
							d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
								@Override
								public void onCerrar() throws Exception {
								}			
								@Override
								public void onCancelar() throws Exception {							
								}
								@Override
								public boolean onAceptar() throws Exception {
										//RequestParams params = new RequestParams();
									    HttpParams params = new HttpParams(); 
										String usuario = AppContext.getNombreUsuarioLogueado();
										List<File> fileList = new ArrayList<File>();
										//for (String archivoRuta: exporta.getArchivosEportados())
										for (String archivoRuta: tempArchivosExportados)
										{
											File myFile = new File(archivoRuta);
											fileList.add(myFile);
										}
										File[] listOfFiles = fileList.toArray(new File[fileList.size()]);		
										params.put("file", listOfFiles);
										params.put("usuario", usuario);
										params.put("conexion", conexion);
										enahoWebService.invokeWSUploadFileExportacion(getActivity(),params);
									return true;
								}					
							});
							d.show();
						} else {	
								//RequestParams params = new RequestParams();
							    HttpParams params = new HttpParams();
								String usuario = AppContext.getNombreUsuarioLogueado();
								List<File> fileList = new ArrayList<File>();
								//for (String archivoRuta: exporta.getArchivosEportados())
								for (String archivoRuta: tempArchivosExportados)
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
						return true;
						}					
					});
					d.show();
				
				} else {
					AlertDialog alertDialog = dialogoExporta("aviso","No se ha generado los backups de las siguientes viviendas: "+faltantes);					
		        	alertDialog.show();
				}
			}
		} else {
				AlertDialog alertDialog = dialogoExporta("aviso","Primero debe exportar la vivienda seleccionada al Tablet!");
	        	alertDialog.show();
		}
	}
	
	public boolean isOnline() {
	    Runtime runtime = Runtime.getRuntime();
	    try {
	        Process ipProcess = runtime.exec("/system/bin/ping -c 1 8.8.8.8");
	        int     exitValue = ipProcess.waitFor();
	        return (exitValue == 0);
	    } catch (IOException e)          { e.printStackTrace(); } 
	      catch (InterruptedException e) { e.printStackTrace(); }
	    return false;
	}
		
	public AlertDialog dialogoExporta(String titulo,String mensaje) {
		AlertDialog alertDialog = new AlertDialog.Builder(getActivity()).create();
    	alertDialog.setTitle(titulo);
    	alertDialog.setMessage(mensaje);
    	alertDialog.setButton(AlertDialog.BUTTON_NEUTRAL, "OK",
    	    new DialogInterface.OnClickListener() {
    	        public void onClick(DialogInterface dialog, int which) {
    	            dialog.dismiss();
    	        }
    	    });
    	return alertDialog;
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public Boolean getMobileConnectivity(Context context) {
		boolean mobileDataEnabled = false; // Assume disabled
	    ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
	    try {
	        Class cmClass = Class.forName(cm.getClass().getName());
	        Method method = cmClass.getDeclaredMethod("getMobileDataEnabled");
	        method.setAccessible(true); // Make the method callable	     
	        mobileDataEnabled = (Boolean)method.invoke(cm);
	    } catch (Exception e) {
	        // Some problem accessible private API
	        // TODO do whatever error handling you want here
	    }
	    return mobileDataEnabled;
	}
	
	
	public void abrirDialog(List<Archivo> lista, String usuario) {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentWithoutXML dialogo = crearDialog(lista, usuario);
		dialogo.setParent(this);
		dialogo.setTitulo("Reporte de backups subidos al servidor");
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentWithoutXML crearDialog(List<Archivo> lista, String usuario) {
		ReporteSubidosDialogFragment d = new ReporteSubidosDialogFragment(ExportacionFragment.this);
		d.setLista(lista);
		d.setUsuario(usuario);
		return d;
	}
		
	/*
	public void cargarMarco(Periodo periodo,	Ubigeo departamento) {
		PERIODO = periodo;
		DEPARTAMENTO = departamento;
		if (departamento == null || periodo == null) {	
			return;
		}
		marcos = getService().getMarcoInicial(periodo, departamento,App.getInstance().getUsuario());
		recargarLista();
		//
	}
	*/

	@Override
	public boolean grabar() {
		return true;
	}

	@Override
	public void cargarDatos() {
		
		/*
		Log.e("","App.getInstance().setMarco(null);");
		
		App.getInstance().setMarco(null);
		if (PERIODO != null) {
			spnPERIODO.setSelectionKey(PERIODO.periodo);
			onRegionChangeValue(spnPERIODO);
		}
		((CuestionarioFragmentActivity) parent).setTitulo(null);
		*/
	}

	@SuppressWarnings("unused")
	private class MarcoAdapter implements OnItemClickListener {
//		private List<Vivienda> localesAdapter;

//		public MarcoAdapter(List<Vivienda> objetos) {
//			localesAdapter = new ArrayList<Vivienda>();
//			localesAdapter.addAll(objetos);
//		}

		@Override
		public void onItemClick(AdapterView<?> parent, View view, int position,
				long id) {
//			Vivienda local = localesAdapter.get(position);
//			Log.e(TAG, local.toString());
		}

	}
	 
	 
	@Override
	public void onActivityResult(int requestCode, int resultCode, Intent data) {
		if( resultCode != Activity.RESULT_OK ) return;
		File carpeta = (File) data.getExtras().getSerializable(FolderSelectionActivity.FILES_TO_UPLOAD);
		ruta = carpeta.getAbsolutePath();
		DialogComponent dlg = new DialogComponent(getActivity(), this, 
		DialogComponent.TIPO_DIALOGO.YES_NO, getResources().getString(R.string.app_name), 
			"Esta seguro de guardar los archivos en: "+ ruta+"?");
		dlg.showDialog();
	}

	
	protected class RowExportar implements IDetailEntityComponent {
		public Integer seleccionado;
		private ViviendaEntity registro;
		
		public RowExportar(int seleccionado, ViviendaEntity registro) {
			super();
			this.seleccionado = seleccionado;
			this.registro = registro;
		}

		@Override
		public boolean isTitle() {
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public void cleanEntity() {
			// TODO Auto-generated method stub
			
		}
		
		public String getConglomerado() {
			return registro.conglome;
		}
		public String getNroVivienda() {
			return registro.nrovivienda;
		}
		public String getSeleccionVivienda() {
			return registro.vivienda;
		}
		public String getNroHogares() {
			return registro.nrohogares;
		}
	}


	@Override
	public void abrirDialog(List<Archivo> lista) {
		this.abrirDialog(lista, "prueba");
	}
	
	 
}
