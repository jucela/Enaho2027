package gob.inei.enaho2027.activity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONException;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.IBinder;
import android.os.StrictMode;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.util.Log;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout.LayoutParams;
import android.widget.ScrollView;
//import gob.inei.enaho.model.entity.AbstractVisitaEntity;
//import java.io.Serializable;
//import android.os.Parcel;
//import android.os.Parcelable;
//import android.util.Log;
import gob.inei.dnce.components.DialogFragmentComponent;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.GridFormComponent.Data;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.GenerarPINUtil;
import gob.inei.enaho.common.UnCaughtException;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.diagnostico.DiagnosticoEstado;
import gob.inei.enaho.dnce.components.AbstractCuestionarioFragmentActivity;
import gob.inei.enaho.dnce.components.ObservacionesDialog;
import gob.inei.enaho.fragment.ExportacionFragment;
import gob.inei.enaho.fragment.MarcoFragment;
import gob.inei.enaho.fragment.enaho01.dialog.AnexoDialog;
import gob.inei.enaho.fragment.enaho01.dialog.SeleccionarAnexoDialog;
import gob.inei.enaho.menu.Cap500IrPagDialog;
import gob.inei.enaho.menu.Enaho01AActionModeCallback;
import gob.inei.enaho.menu.Enaho01ActionModeCallback;
import gob.inei.enaho.menu.Enaho01BActionModeCallback;
import gob.inei.enaho.menu.Enaho02ActionModeCallback;
import gob.inei.enaho.menu.Enaho04ActionModeCallback;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.domain.reporte.ReporteEtiquetas;
import gob.inei.enaho.model.domain.reporte.ReporteSubetiquetas;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.AnexoEntity;
import gob.inei.enaho.model.entity.CAMPOENA01A_OBSERVACIONES_PERSONA;
import gob.inei.enaho.model.entity.CAMPOENA02_OBSERVACION;
import gob.inei.enaho.model.entity.CAMPOENA04_OBSERVACION;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.Enaho01BObservacionesEntity;
import gob.inei.enaho.model.entity.Enaho01ObservacionesEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.background.InfoGPS;
import gob.inei.enaho2027.R;

public class CuestionarioFragmentActivity 
extends AbstractCuestionarioFragmentActivity 
{
	
	public static final String FRAGMENTO = "FRAGMENTO";	
	public static final String CONGLOME  = "CONGLOME";
	public static final String VIVIENDA  = "VIVIENDA";
	
//	private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	private final MarcoService marcoService = AppContext.getServices().getMarcoService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	private final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	private final Enaho01ActionModeCallback mEnaho01Menu = new Enaho01ActionModeCallback(this);
	private final Enaho01AActionModeCallback mEnaho01AMenu = new Enaho01AActionModeCallback(this);
	private final Enaho01BActionModeCallback mEnaho01BMenu = new Enaho01BActionModeCallback(this);
	private final Enaho02ActionModeCallback mEnaho02Menu = new Enaho02ActionModeCallback(this);
	private final Enaho04ActionModeCallback mEnaho04Menu = new Enaho04ActionModeCallback(this);
	
	private Cap200Entity miembro;
	private Hogar hogar;
	private Integer p208A;
	private String p2300A;
	private String p2500A;
	private String id2300;
	private String id2500;
	
	private String id01A559;
	
	
	public ScrollView lyexterno;
	public LayoutParams lyparamsLandscape;
	public LayoutParams lyparamsPortrait;
	
	/*variables para controlar servicio gps   */
	public boolean detectarVisitaGps = false;
	//private AbstractVisitaEntity visitaGPS ;
	private String conglomeGps;
	private String viviendaGps;
	private String hogarGps;
	private String visitaGps;
	private String resultado;
	private String tipo_visitaGps;
	private Integer nro_captura = 0;
	private String nombreFragmento;
	
	public Configuration config;
	//OrientationEventListener myOrientationEventListener;
	//SALTOS
//	private CuadroE cuadroE;
	
	//se llama desde MyNavigationClickListener al presionar "cargar muestra"
	//@Override
	//public final void uploadMarco() {
	//	recargarFragmentoMarco();		
	//	super.uploadMarco();
	//}
	
	public void recargarFragmentoMarco(boolean recargarComboConglomerado) throws SQLException {
		//FragmentForm ff_previo = activity.pageAdapter.getItem(prevPage);
		int f = viewPager.getCurrentItem();
		if(f==FragmentoEnaho.MARCO.ordinal()) {
			MarcoFragment ff = (MarcoFragment) pageAdapter.getItem(f);
			ff.recargar(recargarComboConglomerado);
		}		
	}
	

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		
		StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        
        Thread.setDefaultUncaughtExceptionHandler(new UnCaughtException(CuestionarioFragmentActivity.this));
        //http://stackoverflow.com/questions/18575903/serviceconnectionleaked-in-android
		Log.d("JUCE_CFA:","test GPS inicio onCreate");
		iniciarGpsService();		
		System.out.println("JUCE_CFA: CF_ONCREATE");
	}
	
	/*
	protected void agregarTransicionesPersonalizadas(Map<Integer,Integer> transicionesPersonalizadas) {
		transicionesPersonalizadas.put(FragmentoEnaho.CAP200_A.ordinal(), FragmentoEnaho.CAP200.ordinal());
	}
	*/
	
	@Override
	protected void onDestroy() {	
		super.onDestroy();
		detenerGpsService();
	}
	
	public void onResume(){
	    super.onResume();
	    DiagnosticoEstado.setPantalla(getClass().getSimpleName());
	    iniciarGpsService();
	}

	protected void onPause(){
	    super.onPause();
	    detenerGpsService();
	}
	
	
	@Override
	public void onConfigurationChanged(Configuration newConfig) {
	    super.onConfigurationChanged(newConfig);
	    //this.config = newConfig;
	    if (newConfig.orientation == Configuration.ORIENTATION_LANDSCAPE) {
	    	redimensionaLandscape();
	       // Toast.makeText(this, "landscape", Toast.LENGTH_SHORT).show();
	    } else if (newConfig.orientation == Configuration.ORIENTATION_PORTRAIT){
	    	redimensionaPortrait();
	    	//Toast.makeText(this, "portrait", Toast.LENGTH_SHORT).show();
	    }
	    
	}
	


	public void redimensionaLandscape() {
		if(lyexterno != null)
			lyexterno.setLayoutParams(lyparamsLandscape);
	}
	
	public void redimensionaPortrait() {
		if(lyexterno != null)
			lyexterno.setLayoutParams(lyparamsPortrait);
	}
		
	

	public LayoutParams getLyparamsLandscape() {
		return lyparamsLandscape;
	}

	public void setLyparamsLandscape(LayoutParams lyparamsLandscape) {
		this.lyparamsLandscape = lyparamsLandscape;
	}

	public LayoutParams getLyparamsPortrait() {
		return lyparamsPortrait;
	}

	public void setLyparamsPortrait(LayoutParams lyparamsPortrait) {
		this.lyparamsPortrait = lyparamsPortrait;
	}

	public ScrollView getLyexterno() {
		return lyexterno;
	}

	public void setLyexterno(ScrollView lyexterno) {
		this.lyexterno = lyexterno;
	}

	public String getEstrato() throws SQLException {
		Conglomerado c = getConglomerado();
		return c.getEstrato();
	}
	
	public Conglomerado getConglomerado() throws SQLException {
		return segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo());
	}
	
	public String getCodigoConglomerado() {
		return hogar.getVivienda().getConglomerado().getCodigo();
	}
	
	@Override
	protected List<FragmentForm> createFragments() {
		try {
			List<FragmentForm> fragments = new ArrayList<FragmentForm>();
			// INICIAL - CAPÍTULO 1
			
			///* 00 */fragments.add(new MarcoFragment().parent(this));
			///* 01 */fragments.add(new Vivienda1Fragment());
			
			for(FragmentoEnaho f: FragmentoEnaho.values()) {
				
//				if(!Configuracion.FUNCIONALIDAD_REPORTE_RELACION_PRECIOS) {
//					if(f==FragmentoEnaho.PRECIOS_CARATULA)
//						continue;
//				}
				
//				if(!Configuracion.FUNCIONALIDAD_REPORTES_OTROS) {
//					if(f==FragmentoEnaho.CAP601P)
//						continue;
//				}
				
				fragments.add(f.newInstance());
			}
			
			return fragments;
		}
		catch(Exception e) {
			manejarExcepcion(e);
		}
		return null;
	}
	
	
	public Hogar getHogar() {
		return hogar;
	}
	
	
	
	public String getOrdenHogar() {
		return hogar.getOrden();
	}
	
//	public String getCodigoHogar() {
//		return hogar.getCodigoString();
//	}
	
	public String getVivienda() {
		return hogar.getVivienda().getCodigo();
	}

	public final void setHogar(Hogar hogar) {
		this.hogar = hogar;
	}
	
	public void irAperturarHogar(HogarEntity h) throws SQLException {
		//h.getHogarBean().setCodigo(h.hogar);
		setHogar(h.getHogarBean());
		
		if(AppContext.getSubsistema(this)==SubsistemaSistemaEntrevistas.SUPERVISION) {
			nextFragment(FragmentoEnaho.APERTURA_HOGAR0A.ordinal());
		}
		else {
			nextFragment(FragmentoEnaho.APERTURA_HOGAR1.ordinal());
		}
	}

	
	public void abrirObservacionesEnaho01(final Hogar hogar, final String modulo, final String ocurrencia, FragmentForm fragmento) {
		ObservacionesDialog dialogo = new ObservacionesDialog() {
			
			@Override
			protected boolean onAceptar() throws Exception {	
				Enaho01ObservacionesEntity e = new Enaho01ObservacionesEntity();				
				e.conglome = hogar.getVivienda().getConglomerado().getCodigo();
				e.vivienda = hogar.getVivienda().getCodigo();
				e.hogar = hogar.getCodigoString();
				e.modulo = modulo;
				e.ocurrencia = ocurrencia;
				e.descripcion = getTxtDescripcion().getText().toString(); 
				enaho01Service.guardarObservaciones(e);
				return true;
			}
			
			@Override
			protected void cargarDatosOrThrow() throws Exception {
				Enaho01ObservacionesEntity e = new Enaho01ObservacionesEntity();				
				e.conglome = hogar.getVivienda().getConglomerado().getCodigo();
				e.vivienda = hogar.getVivienda().getCodigo();
				e.hogar = hogar.getCodigoString();
				e.modulo = modulo;
				e.ocurrencia = ocurrencia;
				
				Enaho01ObservacionesEntity bean = enaho01Service.findObservacionesEntityById(e);
				if(bean!=null)
					getTxtDescripcion().setText(bean.descripcion);				
			}
		};
		//dialogo.setKey(key);
		dialogo.setTitulo("Módulo "+modulo);
		dialogo.setParent(fragmento);
		dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);	
		
		FragmentManager fm = fragmento.getFragmentManager();
		dialogo.show(fm, "dialogTag");
	}
	
	public void abrirObservacionesEnaho01A(final Cap200Entity miembro, final String modulo, final String ocurrencia, FragmentForm fragmento) {
		ObservacionesDialog dialogo = new ObservacionesDialog() {
			
			@Override
			protected boolean onAceptar() throws Exception {	
				CAMPOENA01A_OBSERVACIONES_PERSONA e = new CAMPOENA01A_OBSERVACIONES_PERSONA();				
				e.conglome = miembro.conglome;
				e.vivienda = miembro.vivienda;
				e.hogar = miembro.hogar;
				e.persona = miembro.p201;
				e.modulo = modulo;
				e.ocurrencia = ocurrencia;
				e.descripcion = getTxtDescripcion().getText().toString(); 
				enaho01AService.guardarObservaciones(e);
				return true;
			}
			
			@Override
			protected void cargarDatosOrThrow() throws Exception {
				CAMPOENA01A_OBSERVACIONES_PERSONA e = new CAMPOENA01A_OBSERVACIONES_PERSONA();				
				e.conglome = hogar.getVivienda().getConglomerado().getCodigo();
				e.vivienda = hogar.getVivienda().getCodigo();
				e.hogar = hogar.getCodigoString();
				e.persona = miembro.p201;
				e.modulo = modulo;
				e.ocurrencia = ocurrencia;
				
				CAMPOENA01A_OBSERVACIONES_PERSONA bean = enaho01AService.findObservacionesEntityById(e);
				if(bean!=null)
					getTxtDescripcion().setText(bean.descripcion);				
			}
		};
		//dialogo.setKey(key);
		dialogo.setTitulo("Módulo "+modulo);
		dialogo.setParent(fragmento);
		dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);	
		
		FragmentManager fm = fragmento.getFragmentManager();
		dialogo.show(fm, "dialogTag");		
	}	
	
	public void abrirObservacionesEnaho01B(final Cap200Entity miembro, final String modulo, final String ocurrencia, FragmentForm fragmento) {
		ObservacionesDialog dialogo = new ObservacionesDialog() {
			
			@Override
			protected boolean onAceptar() throws Exception {	
				Enaho01BObservacionesEntity e = new Enaho01BObservacionesEntity();				
				e.conglome = hogar.getVivienda().getConglomerado().getCodigo();
				e.vivienda = hogar.getVivienda().getCodigo();
				e.hogar = hogar.getCodigoString();
				e.modulo = modulo;
				e.ocurrencia = ocurrencia;
				e.descripcion = getTxtDescripcion().getText().toString(); 
				enaho01BService.guardarObservaciones(e);
				return true;
			}
			
			@Override
			protected void cargarDatosOrThrow() throws Exception {
				Enaho01BObservacionesEntity e = new Enaho01BObservacionesEntity();				
				e.conglome = hogar.getVivienda().getConglomerado().getCodigo();
				e.vivienda = hogar.getVivienda().getCodigo();
				e.hogar = hogar.getCodigoString();
				e.modulo = modulo;
				e.ocurrencia = ocurrencia;
				
				Enaho01BObservacionesEntity bean = enaho01BService.findObservacionesEntityById(e);
				if(bean!=null)
					getTxtDescripcion().setText(bean.descripcion);				
			}
		};
		//dialogo.setKey(key);
		dialogo.setTitulo("Módulo "+modulo);
		dialogo.setParent(fragmento);
		dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);	
		
		FragmentManager fm = fragmento.getFragmentManager();
		dialogo.show(fm, "dialogTag");	
	}
	
	public void abrirObservacionesEnaho02(final Cap200Entity miembro, final String modulo, final String ocurrencia, FragmentForm fragmento) {
		ObservacionesDialog dialogo = new ObservacionesDialog() {
		
			@Override
			protected boolean onAceptar() throws Exception {	
				CAMPOENA02_OBSERVACION e = new CAMPOENA02_OBSERVACION();				
				e.conglome = miembro.conglome;
				e.vivienda = miembro.vivienda;
				e.hogar = miembro.hogar;
				e.codperso = miembro.p201;
				e.pregunta = modulo;
				e.ocurrencia = ocurrencia;
				e.descripcion = getTxtDescripcion().getText().toString(); 
				enaho02Service.guardarObservaciones(e);
				return true;
			}
			
			@Override
			protected void cargarDatosOrThrow() throws Exception {
				CAMPOENA02_OBSERVACION e = new CAMPOENA02_OBSERVACION();				
				e.conglome = hogar.getVivienda().getConglomerado().getCodigo();
				e.vivienda = hogar.getVivienda().getCodigo();
				e.hogar = hogar.getCodigoString();
				e.codperso = miembro.p201;
				e.pregunta = modulo;
				e.ocurrencia = ocurrencia;
				
				CAMPOENA02_OBSERVACION bean = enaho02Service.findObservacionesEntityById(e);
				if(bean!=null)
					getTxtDescripcion().setText(bean.descripcion);				
			}
		};
		//dialogo.setKey(key);
		dialogo.setTitulo("Módulo "+modulo);
		dialogo.setParent(fragmento);
		dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);	
		
		FragmentManager fm = fragmento.getFragmentManager();
		dialogo.show(fm, "dialogTag");	
	}
	
	public void abrirObservacionesEnaho04(final Cap200Entity miembro, final String modulo, final String ocurrencia, FragmentForm fragmento) {
		ObservacionesDialog dialogo = new ObservacionesDialog() {
		
			@Override
			protected boolean onAceptar() throws Exception {	
				CAMPOENA04_OBSERVACION e = new CAMPOENA04_OBSERVACION();				
				e.conglome = miembro.conglome;
				e.vivienda = miembro.vivienda;
				e.hogar = miembro.hogar;
				e.codperso = miembro.p201;
				e.activid = miembro.activ;
				e.modulo = modulo;
				e.pregunta = modulo;
				e.ocurrencia = ocurrencia;
				e.descripcion = getTxtDescripcion().getText().toString(); 
				enaho04Service.guardarObservaciones(e);
				return true;
			}
			
			@Override
			protected void cargarDatosOrThrow() throws Exception {
				CAMPOENA04_OBSERVACION e = new CAMPOENA04_OBSERVACION();				
				e.conglome = miembro.conglome;
				e.vivienda = miembro.vivienda;
				e.hogar = miembro.hogar;
				e.codperso = miembro.p201;
				e.activid = miembro.activ;
				e.modulo = modulo;
				e.pregunta = modulo;
				e.ocurrencia = ocurrencia;
				
				CAMPOENA04_OBSERVACION bean = enaho04Service.findObservacionesEntityById(e);
				if(bean!=null)
					getTxtDescripcion().setText(bean.descripcion);				
			}
		};
		//dialogo.setKey(key);
		dialogo.setTitulo("Enaho04 ");
		//dialogo.setTitulo("Enaho04 "+modulo);
		dialogo.setParent(fragmento);
		dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);	
		
		FragmentManager fm = fragmento.getFragmentManager();
		dialogo.show(fm, "dialogTag");	
	}
	
	public void abrirSeleccionarAnexo(Data data, final String pregunta, final String grupo, final String orden, FragmentForm fragmento) {
		SeleccionarAnexoDialog dialogo = new SeleccionarAnexoDialog(data) {		
			@Override
			protected boolean onAceptar() throws Exception {	
				return true;
			}
			
			@Override
			protected void cargarDatosOrThrow() throws Exception {
				if(orden==null) {
					List<AnexoEntity> lista = enaho01Service.findByAnexosByCategoriaOrderByOrden(pregunta, grupo);					
					for(AnexoEntity ae : lista) {
						this.agregar(ae.orden,ae.descripcion);
					}
					this.agregar("","--Especificar Otro--");
				}
				else {
					AnexoEntity bean = enaho01Service.findByAnexosByPregunta(pregunta, grupo, orden);
					if(bean!=null)
						this.agregar(null,bean.descripcion);						
				}
			}
		};
		if(orden==null)
			dialogo.setTitulo("Anexo "+pregunta + " - "+grupo);
		else
			dialogo.setTitulo("Anexo "+pregunta + " - "+grupo+" - "+orden);
		
		dialogo.setParent(fragmento);
		dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
		FragmentManager fm = fragmento.getFragmentManager();
		dialogo.show(fm, "dialogTag");	
	}
	
	public void abrirAnexo(final String pregunta, final String grupo, final String orden, FragmentForm fragmento) {
		AnexoDialog dialogo = new AnexoDialog() {		
			@Override
			protected boolean onAceptar() throws Exception {	
				return true;
			}
			
			@Override
			protected void cargarDatosOrThrow() throws Exception {
				if(orden==null) {
					List<AnexoEntity> lista = enaho01Service.findByAnexosByCategoriaOrderByOrden(pregunta, grupo);
					StringBuilder sb = new StringBuilder();
					for(AnexoEntity ae : lista) {
						sb.append(ae.orden+". "+ae.descripcion+"\n");
					}
					getTxt1().setText(sb.toString());
				}
				else{
					AnexoEntity bean = enaho01Service.findByAnexosByPregunta(pregunta, grupo, orden);
					if(bean!=null)
						getTxt1().setText(bean.descripcion);
				}
			}
		};
		if(orden==null)
			dialogo.setTitulo("Anexo "+pregunta + " - "+grupo);
		else
			dialogo.setTitulo("Anexo "+pregunta + " - "+grupo+" - "+orden);
		
		dialogo.setParent(fragmento);
		dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
		FragmentManager fm = fragmento.getFragmentManager();
		dialogo.show(fm, "dialogTag");	
	}
	
	public void abrirAnexoEtiquetas(String pregunta, final ReporteEtiquetas r, Fragment fragmento) {
		AnexoDialog dialogo = new AnexoDialog() {		
			@Override
			protected boolean onAceptar() throws Exception {	
				return true;
			}
			
			@Override
			protected void cargarDatosOrThrow() throws Exception {
				StringBuilder sb = new StringBuilder();				
				for(ReporteSubetiquetas it : r.getItems()) {
					sb.append(it.getEtiqueta()+"\n");
					for(String t : it.getSubetiquetas()) {
						sb.append("\t• "+t+"\n");
					}					
				}
				getTxt1().setText(sb.toString());
			}
		};
		
		dialogo.setTitulo("Anexo "+pregunta );		
		dialogo.setParent(fragmento);
		dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
		FragmentManager fm = fragmento.getFragmentManager();
		dialogo.show(fm, "dialogTag");
	}
	
	public FragmentForm fragmento;
	//public FragmentForm fragmento;
	public void abrirPagina(CuestionarioFragmentActivity a) {
		Cap500IrPagDialog irpag = new Cap500IrPagDialog(a) {

			@Override
			protected void cargarDatosOrThrow() throws Exception {
				// TODO Auto-generated method stub
				
			}

			@Override
			protected boolean onAceptar() throws Exception {
				// TODO Auto-generated method stub
				return true;
			}
 		};

 		irpag.setTitulo("Ir a Pregunta");
 		irpag.setParent(fragmento);
 		irpag.setAncho(DialogFragmentComponent.MATCH_PARENT);
		FragmentManager fm = fragmento.getFragmentManager();
		irpag.show(fm, "dialogTag");	
		
	}

	@Override
	protected void irAVisitas() {
		if(hogar!=null) {
			if(EnahoUtil.aplicarSubsistemaSupervision(getBaseContext()))
				irA(FragmentoEnaho.APERTURA_HOGAR0A.ordinal());				
			else
				irA(FragmentoEnaho.APERTURA_HOGAR1.ordinal());
		}
	}

	@Override
	protected void abrirOtrosMenus(int item_id) throws SQLException {		
		if(hogar==null)
			return ;		
		//this.setHogar(hogar);//para setear el subtitulo						
		switch(item_id) {
			
//			case R.id.action_enaho900:
//				nextFragment(FragmentoEnaho.CAP900.ordinal());
//				break;			
			case R.id.action_enaho01:
				irMenuEnaho01();	
				break;
			case R.id.action_enaho01A:
				nextFragment(FragmentoEnaho.C01A_CARATULA.ordinal());
				break;
			case R.id.action_enaho01B:
				nextFragment(FragmentoEnaho.C01B_CARATULA.ordinal());
				break;	
			case R.id.action_enaho02:
				nextFragment(FragmentoEnaho.C02_CARATULA.ordinal());
				break;	
			case R.id.action_enaho04:
				nextFragment(FragmentoEnaho.C04_CARATULA.ordinal());
				break;
		}
				
	}

	public void irMenuEnaho01() {
		startActionMode(mEnaho01Menu);
	}

	public void irMenuEnaho01A() {
		startActionMode(mEnaho01AMenu);
	}
	
	public void irMenuEnaho01B() {
		startActionMode(mEnaho01BMenu);
	}
	
	public void irMenuEnaho02() {
		startActionMode(mEnaho02Menu);
	}
	
	public void irMenuEnaho04() {
		startActionMode(mEnaho04Menu);
	}

	public void cerrarActionMode() {
		
		// TODO Auto-generated method stub
		startActionMode(new ActionMode.Callback() {
			
			@Override
			public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
				// TODO Auto-generated method stub
				return false;
			}
			
			@Override
			public void onDestroyActionMode(ActionMode mode) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public boolean onCreateActionMode(ActionMode mode, Menu menu) {
				mode.finish();
				return false;
			}
			
			@Override
			public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
				// TODO Auto-generated method stub
				return false;
			}
		});
		
	}

	
	public Cap200Entity getMiembro() {
		return miembro;
	}

	public void setMiembro(Cap200Entity miembro) {
		this.miembro = miembro;
	}
	
	@Override
	public final boolean puedeContinuar(int iFragment) {
		try {
			//if(AppContext.getNombreUsuarioLogueado().equals(Configuracion.USUARIO_SIS)) {
            if(Configuracion.USUARIO_SIS.equals(AppContext.getNombreUsuarioLogueado())) {
				mostrarMensaje("El usuario '"+Configuracion.USUARIO_SIS+"' no puede realizar entrevistas. Cierre la aplicación y vuelva a entrar con su propio usuario y clave.");
			}
			else if(AppContext.geModoLogueo(getBaseContext())==ModoLogueoSistemaEntrevistas.DIGITADOR && !isPINValido()) {
				mostrarMensaje("El PIN no es válido para acceder a la vivienda.");
				
			}
			else {
				if(this.hogar==null) {
					return true;
				}			
				String conglomerado = this.hogar.getVivienda().getConglomerado().getCodigo();
				String vivienda = this.hogar.getVivienda().getCodigo();
				String msj1 = ExportacionFragment.validarSiExisteVisitaSinCerrarExcepto(conglomerado,vivienda);				
				if(msj1!=null) {//Existe vivienda sin cerrar alguna visita
					mostrarMensaje(msj1);
				}
				else {		
					//Abre la vivienda
					if(iFragment>= FragmentoEnaho.CAP100_1.ordinal() && iFragment<FragmentoEnaho.FIN.ordinal()) {
						String msj = null;
						if (AppContext.geModoLogueo(getBaseContext())==ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
							msj = hogarService.puedeDiligenciarCuestionarios(getHogar(),this); 
						}
						List<Integer> fragmentosParaEncuestador = new ArrayList<Integer>();
						fragmentosParaEncuestador.add(FragmentoEnaho.INCENTIVOS.ordinal());
						fragmentosParaEncuestador.add(FragmentoEnaho.PERCEPCION_FUNCIONARIO.ordinal());
						if(msj==null || fragmentosParaEncuestador.contains(iFragment)
								     || fragmentosParaEncuestador.contains(getCurPage())) {
							return true;
						}
						else if(msj.isEmpty()) {
			//				cuestionarioSimpleOnPageChangeListener.setDebeGrabar(true);
			//				fragmento = FragmentoEnaho.MARCO.ordinal();
							FragmentForm ff = pageAdapter.getItem(viewPager.getCurrentItem()); 
							ff.onNoNextFragment();				
						} else {
							mostrarMensaje(msj);
						}
					}
					else {
						return true;
					}		
				}
			}
		}
		catch(Exception e) {
			manejarExcepcion(e);
		}
		return false;
	}
		
	private boolean isPINValido() throws SQLException, JSONException {		
		String conglome = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		ConglomeradoEntity c = AppContext.getServices().getSegmentacionService().findConglomeradoEntity(conglome);		
		if("1".equals(c.prueba) || EnahoUtil.aplicarCuestionarioCovidReducido(this, conglome,vivienda)) {
			return true;
		}
		else {
			String usuario = AppContext.getNombreUsuarioLogueado();
			String anho = Configuracion.nANHO+"";
			String pinGenerado = GenerarPINUtil.generarPINParaModoDigitador1(usuario, anho, conglome, vivienda);
			String pinUsuario = AppContext.getPIN();
			return pinGenerado.equals(pinUsuario);
		}
	}


	@Override
	public void nextFragment(final int iFragment){			
		if(puedeContinuar(iFragment))
			super.nextFragment(iFragment);
		
	}

	public Integer getP208A() {
		return p208A;
	}

	public void setP208A(Integer p208a) {
		p208A = p208a;
	}

//	public CuadroE getCuadroE() {
//		return cuadroE;
//	}
//
//	public void setCuadroE(CuadroE cuadroE) {
//		this.cuadroE = cuadroE;
//	}

	public String getP2300A() {
		return p2300A;
	}

	public void setP2300A(String p2300a) {
		p2300A = p2300a;
	}

	public String getId2300() {
		return id2300;
	}

	public void setId2300(String id2300) {
		this.id2300 = id2300;
	}

	public String getP2500A() {
		return p2500A;
	}

	public void setP2500A(String p2500a) {
		p2500A = p2500a;
	}

	public String getId2500() {
		return id2500;
	}

	public void setId2500(String id2500) {
		this.id2500 = id2500;
	}
	
	public Configuration getConfig() {
		return config;
	}

	public String getId01A559() {
		return id01A559;
	}

	public void setId01A559(String id01a559) {
		id01A559 = id01a559;
	}
    		
	/*@Override
	public void onDestroy() {
		Intent service = new Intent(this, InfoGPS.class);
		this.stopService(service);
		Log.d("Mensaje","test destroy cuestionario");
		//this.visitaGPS = null;
		this.detectarVisitaGps = false;
		super.onDestroy();
	}*/
	
	/*@Override
	public void onPause() {
		
		Intent service = new Intent(this, InfoGPS.class);
		this.stopService(service);
		Log.d("Mensaje","test pause cuestionario");
		super.onPause();
	}*/
	
	/*
	@Override
	public void onStop() {
		Intent service = new Intent(this, InfoGPS.class);
		this.stopService(service);
		Log.d("Mensaje","test stop cuestionario");
		super.onStop();
	}
	
	@Override
	public void onRestart() {
		if(detectarVisitaGps) {
			Intent service = new Intent(this, InfoGPS.class);
			Bundle mBundle = new Bundle(); 
			mBundle.putParcelable("actividad", this); 
			service.putExtras(mBundle); 
			Log.d("Mensaje","test restart cuestionario");
			this.startService(service);
		}
		super.onStop();
	} */

		

		public String getConglomeGps() {
			return conglomeGps;
		}

		public void setConglomeGps(String conglomeGps) {
			this.conglomeGps = conglomeGps;
		}

		public String getViviendaGps() {
			return viviendaGps;
		}

		public void setViviendaGps(String viviendaGps) {
			this.viviendaGps = viviendaGps;
		}

		public String getHogarGps() {
			return hogarGps;
		}

		public void setHogarGps(String hogarGps) {
			this.hogarGps = hogarGps;
		}

		public String getVisitaGps() {
			return visitaGps;
		}

		public void setVisitaGps(String visitaGps) {
			this.visitaGps = visitaGps;
		}

		public String getTipo_visitaGps() {
			return tipo_visitaGps;
		}

		public void setTipo_visitaGps(String tipo_visitaGps) {
			this.tipo_visitaGps = tipo_visitaGps;
		}

		public Integer getNro_captura() {
			return nro_captura;
		}

		public void setNro_captura(Integer nro_captura) {
			this.nro_captura = nro_captura;
		}

		public String getNombreFragmento() {			
			FragmentoEnaho a =  FragmentoEnaho.values()[getCurPage()];
			nombreFragmento = a.name();
			return nombreFragmento;
		}

		public void setNombreFragmento(String nombreFragmento) {
			this.nombreFragmento = nombreFragmento;
		}
		
		public String getResultado() {
			return resultado;
		}

		public void setResultado(String resultado) {
			this.resultado = resultado;
		}

		private InfoGPS serviceGps;
		//private Boolean bound = false;

		private ServiceConnection mConnection = new ServiceConnection() {
			    @Override
			    public void onServiceConnected(ComponentName componentName, IBinder service) {
			    	
			        InfoGPS.LocalBinder binder = (InfoGPS.LocalBinder) service;
			        serviceGps= binder.getService();
			        serviceGps.setData(CuestionarioFragmentActivity.this);
			        //bound = true;
			        System.out.println("JUCE_CFA: onServiceConnected");
			    }

			    @Override
			    public void onServiceDisconnected(ComponentName componentName) {
			    	serviceGps = null;
			        //bound = false;
			    	System.out.println("JUCE_CFA: onServiceDisconnected");
			    }
				
		};
		
		public void iniciarGpsService() {
			Intent service = new Intent(this, InfoGPS.class);
		    bindService(service, mConnection,  BIND_AUTO_CREATE);
		    detectarVisitaGps = true;		
		}
		
		public void detenerGpsService() {
			//Intent service = new Intent(this, InfoGPS.class);	
			if(detectarVisitaGps) {
				unbindService(mConnection);
				nro_captura = 0;
				detectarVisitaGps = false;
			}
		    //bindService(service, mConnection,  BIND_AUTO_CREATE);
		}


		
	
}