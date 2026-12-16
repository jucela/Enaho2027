package gob.inei.enaho2027.activity;

import gob.inei.dnce.adapter.MyFragmentPagerAdapter;
import gob.inei.dnce.components.DialogComponent;
import gob.inei.dnce.components.DialogComponent.TIPO_DIALOGO;
import gob.inei.dnce.components.DialogComponent.TIPO_ICONO;
import gob.inei.dnce.components.DialogFragmentComponent;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.FragmentViewPager;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.dnce.interfaces.Respondible;
import gob.inei.enaho.adapter.MyDrawerAdapter;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.ObservacionesDialog;
import gob.inei.enaho.fragment.enaho01.dialog.AnexoDialog;
import gob.inei.enaho.fragment.verificar.CaratulaVerificacionFragment;
import gob.inei.enaho.fragment.verificar.EnfermedadesVerificacionFragment;
import gob.inei.enaho.fragment.verificar.OcupacionVerificacionFragment;
import gob.inei.enaho.fragment.verificar.OtrosVerificacionFragment;
import gob.inei.enaho.fragment.verificar.ProductosCompradosVerificacionFragment;
import gob.inei.enaho.fragment.verificar.ProductosNoCompradosVerificacionFragment;
import gob.inei.enaho.fragment.verificar.ViviendaVerificacionFragment;
import gob.inei.enaho.listener.MyNavigationClickListener;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.AnexoEntity;
import gob.inei.enaho.model.entity.CAMPOENA01A_OBSERVACIONES_PERSONA;
import gob.inei.enaho.model.entity.CAMPOENA02_OBSERVACION;
import gob.inei.enaho.model.entity.CAMPOENA04_OBSERVACION;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Enaho01ObservacionesEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import android.app.ActionBar;
import android.app.ActionBar.Tab;
import android.app.AlertDialog;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.v4.app.ActionBarDrawerToggle;
import android.support.v4.app.ActivityCompat;
import android.support.v4.app.FragmentManager;
import android.support.v4.view.GravityCompat;
import android.support.v4.view.ViewPager;
import android.support.v4.widget.DrawerLayout;
import android.util.Log;
import android.view.ActionMode;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout.LayoutParams;
import android.widget.ListView;
import android.widget.ScrollView;

public class VerificacionFragmentActivity 
extends MasterActivity implements ActionBar.TabListener, Respondible, CuestionarioContext
{
	
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
//	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	private final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	
	private Cap200Entity miembro;
	private Hogar hogar;
	private Integer p208A;
	private String p2300A;
	private String p2500A;
	private String id2300;
	private String id2500;
	
	private DrawerLayout drawerLayout;
	private ListView drawerList;
	private ActionBarDrawerToggle drawerToggle;
	private Vector<String> opcionesMenu = new Vector<String>();
	
	
	private static String TAG = "VerificacionFragmentActivity";
	
	SharedPreferences preferencias;
	SharedPreferences.Editor editor;
	
	public ScrollView lyexterno;
	public LayoutParams lyparamsLandscape;
	public LayoutParams lyparamsPortrait;
	
	private static String PREFERENCIAS = "preferencias";
	private CharSequence mTitle;
    private List<FragmentForm> forms;

	
	public Configuration config;
	//OrientationEventListener myOrientationEventListener;
	//SALTOS
//	private CuadroE cuadroE;

	@Override
	protected void onCreate(Bundle savedInstanceState) {

    	super.onCreate(savedInstanceState);
        TAG = this.getClass().toString();
		setContentView(R.layout.activity_principal);
        mTitle = getTitle();    
        
        preferencias = this.getSharedPreferences(PREFERENCIAS, Context.MODE_PRIVATE);
		editor = preferencias.edit();
		forms = createFragments();
        pageAdapter = new MyFragmentPagerAdapter(this, forms);
        viewPager = (FragmentViewPager) findViewById(R.id.pagerPrincipal);
        viewPager.setAdapter(pageAdapter);
        viewPager.setFragments(forms);
        ReemplazoSimpleOnPageChangeListener viewPagerListener = new ReemplazoSimpleOnPageChangeListener();
        viewPager.setOnPageChangeListener(viewPagerListener);
        for (String s : getResources().getStringArray(R.array.drawer_array)) {
			opcionesMenu.add(s);
		}
//        if (App.getInstance().getUsuario().cargo_id != 25) {
//			opcionesMenu.remove(opcionesMenu.size()-1);
//		}
        drawerLayout = (DrawerLayout) findViewById(R.id.drawer_principal_layout);
		drawerList = (ListView) findViewById(R.id.left_principal_drawer);
		drawerLayout.setDrawerShadow(R.drawable.drawer_shadow,GravityCompat.START);
		drawerList.setAdapter(new MyDrawerAdapter(opcionesMenu, this));
		drawerList.setOnItemClickListener(new MyNavigationClickListener(this, 2, drawerList, drawerLayout));
		final ActionBar actionBar = getActionBar();
		drawerToggle = new ActionBarDrawerToggle(this, drawerLayout,
				R.drawable.ic_navigation_drawer, R.string.navigation_drawer_open,
				R.string.navigation_drawer_close) {

			public void onDrawerClosed(View view) {
				getActionBar().setTitle(R.string.app_name);
				ActivityCompat.invalidateOptionsMenu(VerificacionFragmentActivity.this);
			}

			public void onDrawerOpened(View drawerView) {
				getActionBar().setTitle("Menu");
				ActivityCompat.invalidateOptionsMenu(VerificacionFragmentActivity.this);
			}
		};
		actionBar.setDisplayHomeAsUpEnabled(true);
		actionBar.setHomeButtonEnabled(true);
		drawerLayout.setDrawerListener(drawerToggle);

		if (savedInstanceState != null) {
			actionBar.setSelectedNavigationItem(savedInstanceState.getInt("tab", 1));
		}
    
	}
	
	public void restoreActionBar() {
        ActionBar actionBar = getActionBar();
        actionBar.setNavigationMode(ActionBar.NAVIGATION_MODE_STANDARD);
        actionBar.setDisplayShowTitleEnabled(true);
        actionBar.setTitle(mTitle);
    }
	
	 @Override
		public boolean onPrepareOptionsMenu(Menu menu) {
			boolean menuAbierto = drawerLayout.isDrawerOpen(drawerList);
			return super.onPrepareOptionsMenu(menu);
		}
	    
	    @Override
		public boolean onCreateOptionsMenu(Menu menu) {
			getMenuInflater().inflate(R.menu.verificacion_activity, menu);
			return super.onCreateOptionsMenu(menu);
		}
	    
	    
		private List<FragmentForm> createFragments() {
			List<FragmentForm> fragments = new ArrayList<FragmentForm>();
			fragments.add(new CaratulaVerificacionFragment().parent(this));
			fragments.add(new ViviendaVerificacionFragment().parent(this));
			fragments.add(new EnfermedadesVerificacionFragment().parent(this));
			fragments.add(new ProductosCompradosVerificacionFragment().parent(this));
			fragments.add(new ProductosNoCompradosVerificacionFragment().parent(this));
			fragments.add(new OtrosVerificacionFragment().parent(this));
			fragments.add(new OcupacionVerificacionFragment().parent(this));
			
			
			return fragments;
		}

		 @Override
		    public boolean onOptionsItemSelected(MenuItem item) {
		        // Handle action bar item clicks here. The action bar will
		        // automatically handle clicks on the Home/Up button, so long
		        // as you specify a parent activity in AndroidManifest.xml.
		    	if (drawerToggle.onOptionsItemSelected(item)) {
					return true;
				}
				int id = item.getItemId();
				switch(id) {
					
					case R.id.action_viviendas:
						nextFragment(1);
						break;
					case R.id.action_enfermedades:
						nextFragment(2);
						break;
					case R.id.action_productos_comprados:
						nextFragment(3);
						break;
					case R.id.action_productos_nocomprados:
						nextFragment(4);
						break;
					case R.id.action_preguntas_otros:
						nextFragment(5);
						break;
					case R.id.action_literal_actividades:
						nextFragment(6);
						break;					
				}
		        return super.onOptionsItemSelected(item);
		    }   
	    
	
		 @Override
			public boolean onKeyDown(int keyCode, KeyEvent event) {			 	
				if (keyCode == KeyEvent.KEYCODE_BACK) {
					new AlertDialog.Builder(this)
				        .setIcon(android.R.drawable.ic_dialog_alert)
				        .setTitle("Salir")
				        .setMessage("Esta a punto de salir de la aplicaci\u00f3n, se perder\u00e1 todo aquello que no haya guardado. \u00bfEsta seguro que desea salir del sistema?")
				        .setPositiveButton("Si", new DialogInterface.OnClickListener(){
					        @Override
					        public void onClick(DialogInterface dialog, int which) {
					        	finish();
					        }
					    })
					    .setNegativeButton("No", null)
					    .show();
				}				
				return super.onKeyDown(keyCode, event);
			}
		 
		 
		 @Override
			public void onTabReselected(Tab tab, FragmentTransaction ft) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void onTabSelected(Tab tab, FragmentTransaction ft) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void onTabUnselected(Tab tab, FragmentTransaction ft) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			protected void onResume() {
				super.onResume();
				if (preferencias.getBoolean("primera_ejecucion", true)) {
					editor.putBoolean("primera_ejecucion", false);
					editor.commit();
					drawerLayout.postDelayed(new Runnable() {
						@Override
						public void run() {
							drawerLayout.openDrawer(Gravity.LEFT);
						}
					}, 500);
				}

			}

			@Override
			protected void onSaveInstanceState(Bundle outState) {
				outState.putInt("tab", getActionBar().getSelectedNavigationIndex());
			}
		 
		 
	/*
	protected void agregarTransicionesPersonalizadas(Map<Integer,Integer> transicionesPersonalizadas) {
		transicionesPersonalizadas.put(FragmentoEnaho.CAP200_A.ordinal(), FragmentoEnaho.CAP200.ordinal());
	}
	*/
	
	 public static final int MARCO_COBERTURA = 0;    
	 public static final int COBERTURA_001 = 1;
	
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
	
	public void irAperturarVivienda(ViviendaEntity v) throws SQLException {
		Intent i = new Intent(getApplicationContext(), CuestionarioFragmentActivity.class);
		i.putExtra(CuestionarioFragmentActivity.FRAGMENTO, FragmentoEnaho.APERTURA_VIVIENDA1.toString() );
		i.putExtra(CuestionarioFragmentActivity.CONGLOME, v.conglome );
		i.putExtra(CuestionarioFragmentActivity.VIVIENDA, v.vivienda );
		startActivity(i);
		finish();
	}
	
//	public void irAperturarHogar(HogarEntity h) throws SQLException {
//		//h.getHogarBean().setCodigo(h.hogar);
//		setHogar(h.getHogarBean());		
//		nextFragment(FragmentoEnaho.APERTURA_HOGAR1.ordinal());
//	}

	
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
	
	//NOTA: Enaho01B no tiene tabla de observaciones. Por eso usa la tabla de Enaho01
	public void abrirObservacionesEnaho01B(final Cap200Entity miembro, final String modulo, final String ocurrencia, FragmentForm fragmento) {
		abrirObservacionesEnaho01(hogar, modulo, ocurrencia, fragmento);	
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
	
	public void abrirAnexo(final String pregunta, final String grupo, final String orden, FragmentForm fragmento) {
		AnexoDialog dialogo = new AnexoDialog() {		
			@Override
			protected boolean onAceptar() throws Exception {	
				return true;
			}
			
			@Override
			protected void cargarDatosOrThrow() throws Exception {				
				AnexoEntity bean = enaho01Service.findByAnexosByPregunta(pregunta, grupo, orden);
				if(bean!=null)
					getTxt1().setText(bean.descripcion);
			}
		};
		
		dialogo.setTitulo("Anexo "+pregunta + " - "+grupo+" - "+orden);
		dialogo.setParent(fragmento);
		dialogo.setAncho(DialogFragmentComponent.MATCH_PARENT);
		FragmentManager fm = fragmento.getFragmentManager();
		dialogo.show(fm, "dialogTag");	
	}
	
	public FragmentForm fragmento;
	//public FragmentForm fragmento;
	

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

	

	@Override
	public void onCancel() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onAccept() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void uploadData() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void uploadMarco() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void calificar() {
		// TODO Auto-generated method stub
		
	}
	
	private class ReemplazoSimpleOnPageChangeListener extends FragmentViewPager.SimpleOnPageChangeListener {		
		@Override
		public void onPageScrollStateChanged(int state) {
			if (state == ViewPager.SCROLL_STATE_DRAGGING) {
				VerificacionFragmentActivity.this.setPrevPage(viewPager.getCurrentItem());
				esArrastre = true;
			}
			super.onPageScrollStateChanged(state);
    	}
    	
    	@Override
		public void onPageSelected(int position) {
    		
    		VerificacionFragmentActivity.this.setCurPage(position);
    		Log.e("","position="+position);
    		Log.e("","MARCO_COBERTURA="+MARCO_COBERTURA);
//    		if (position > MARCO_COBERTURA) {
//    			esArrastre = false;
//    			Log.e("","AAAAAAAAA");
//    			nextFragment(CoberturaFragmentActivity.this.getPrevPage());
//    			return;
//			}    		
    		boolean flag = false;
    		if (VerificacionFragmentActivity.this.getPrevPage() < VerificacionFragmentActivity.this.getCurPage()) {
        		flag = VerificacionFragmentActivity.this.pageAdapter.getItem(VerificacionFragmentActivity.this.getPrevPage()).grabar();
        		if (!flag) {
        			esArrastre = false;
        			Log.e("","BBBBBBBBBBBB");
        			nextFragment(VerificacionFragmentActivity.this.getPrevPage());
        			return;
				}
        		esArrastre = true;
			}
    		if (esArrastre) {
    			VerificacionFragmentActivity.this.pageAdapter.getItem(VerificacionFragmentActivity.this.getCurPage()).cargarDatos();
			}
    		esSalto = false;
    		   		
    	}
	}

	@Override
	public void manejarExcepcion(Exception e) {
		// TODO Auto-generated method stub
		ToastMessage.msgBox(this, "ERROR: "+e.getMessage(),
				ToastMessage.MESSAGE_ERROR,
				ToastMessage.DURATION_LONG);	
		Log.e("CuestionarioActivity", "ERROR: ", e);
	}

	@Override
	public void mostrarMensaje(String mensaje) {
		// TODO Auto-generated method stub
		if(mensaje.length()<30) {//usando una heuristica
			ToastMessage.msgBox(this, mensaje,
				ToastMessage.MESSAGE_INFO,
				ToastMessage.DURATION_LONG);
		}
		else {
			mostrarDialog(mensaje);
		}
	}

	@Override
	public final void mostrarDialogo(String mensaje, OnAceptarCancelarListener listener) {
		AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(this,this);
		d.setTitle("Advertencia");
		d.setMensaje(mensaje);
		d.setOnAceptarCancelarListener(listener);
		d.show();
	}
	
	private void mostrarDialog(String mensaje) {
		Respondible r = new Respondible() {
			@Override
			public void onCancel() {
				
			}
			
			@Override
			public void onAccept() {
				
			}
		}; 
		
		DialogComponent dialog= new DialogComponent(this, r,
                TIPO_DIALOGO.NEUTRAL, getResources().getString(R.string.app_name),
                mensaje, TIPO_ICONO.ALERT);  
        //dialog.put("marco", vivienda);  
  		dialog.showDialog();
	}

	@Override
	public void importarDataCargaCompartida() {
		// TODO Auto-generated method stub
		
	}
		
}