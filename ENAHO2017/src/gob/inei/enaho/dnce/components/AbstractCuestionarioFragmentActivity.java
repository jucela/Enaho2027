package gob.inei.enaho.dnce.components;

import gob.inei.dnce.adapter.MyFragmentPagerAdapter;
import gob.inei.dnce.adapter.ZoomOutPageTransformer;
import gob.inei.dnce.components.CuestionarioSimpleOnPageChangeListener;
import gob.inei.dnce.components.DialogComponent;
import gob.inei.dnce.components.DialogComponent.TIPO_DIALOGO;
import gob.inei.dnce.components.DialogComponent.TIPO_ICONO;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.FragmentFormWithoutXML;
import gob.inei.dnce.components.FragmentViewPager;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.dnce.interfaces.Respondible;
import gob.inei.dnce.util.MensajeException;
import gob.inei.enaho.adapter.MyDrawerAdapter;
import gob.inei.enaho.background.Importacion;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.listener.MyNavigationClickListener;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.ConfigActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import gob.inei.enaho2027.activity.ImportacionFragmentActivity;

import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.Vector;

import paul.arian.fileselector.FileSelectionActivity;
import util.android.AndroidUtil;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.ActionBar.Tab;
import android.app.AlertDialog;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Bundle;
import android.support.v4.app.ActionBarDrawerToggle;
import android.support.v4.app.ActivityCompat;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
//import gob.inei.enedu2014.fragment.secundaria.C4_Cap02_02Fragment_003;
//import gob.inei.enedu2014.fragment.secundaria.C4_Cap02_02Fragment_004;
//import gob.inei.enedu2014.fragment.secundaria.C4_Cap02_02Fragment_005;

@SuppressLint("UseSparseArrays")
public abstract class AbstractCuestionarioFragmentActivity 
extends MasterActivity 
implements 
ActionBar.TabListener, Respondible, Observer, 
CuestionarioContext
{
	private Menu menu;

	private enum PROCCES {
		MARCO, DATA, CARGA_COMPARTIDA
	}
  
	private static int REQUEST_CODE_PICK_MARCO = 1;
	private static int REQUEST_CODE_PICK_IMPORT = 2;
	private static int REQUEST_CODE_PICK_CARGA_COMPARTIDA = 3;
	private PROCCES action = null; 
	/**
	 * Fragment managing the behaviors, interactions and presentation of the
	 * navigation drawer.
	 */
	private DrawerLayout drawerLayout;
	private ListView drawerList;
	private ActionBarDrawerToggle drawerToggle;
	private Vector<String> opcionesMenu = new Vector<String>();
	/**
	 * Used to store the last screen title. For use in
	 * {@link #restoreActionBar()}.
	 */
	// public static int prevPage = -1;
	// public static int currentPage = 0;
	//private static String TAG = "CuestionarioRuralFragmentActivity";
	private static String TITULO = "";
	//private boolean sec4TE, sec4TE1;

	SharedPreferences preferencias;
	SharedPreferences.Editor editor;

	private static String PREFERENCIAS = "preferencias";
	private CharSequence mTitle;
//	private CuestionarioService cuestionarioService;
	//private SeccionCapitulo[] seccionesCargado;
	private String sufijoTitulo;

	public static Context baseContext;
	
	//protected abstract OnPageChangeListener createPageChangeListener();
	protected abstract List<FragmentForm> createFragments();
	
	protected final CuestionarioSimpleOnPageChangeListener cuestionarioSimpleOnPageChangeListener;
	
	public AbstractCuestionarioFragmentActivity() {
		cuestionarioSimpleOnPageChangeListener = new CuestionarioSimpleOnPageChangeListener(this);
	}
	
	@Override
	public void setTitulo(String titulo) {
		//TITULO = getResources().getString(R.string.app_name);
		if (titulo != null && !titulo.isEmpty()) {
			super.setTitulo(TITULO+sufijoTitulo +" - " + titulo);
		}
		else {
			super.setTitulo(TITULO+sufijoTitulo);
		}
	}


	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		
		if(Preferencias.getSubsistema(this)==SubsistemaSistemaEntrevistas.SUPERVISION) {
			COLOR_FONDO = Configuracion.COLOR_SUPERVISION;
		}
		
		this.sufijoTitulo = "";
		
		String version = "";
		try {
			version = "("+AndroidUtil.getVersionName(this)+")";
		} catch (NameNotFoundException e) {
			manejarExcepcion(e);
		}
		
		TITULO = getResources().getString(R.string.app_name)+version;
		
		
		baseContext = getApplicationContext();
		//TAG = this.getClass().toString();
		setContentView(R.layout.activity_principal);
		mTitle = getTitle();
		preferencias = this.getSharedPreferences(PREFERENCIAS,
				Context.MODE_PRIVATE);
		editor = preferencias.edit();
		List<FragmentForm> forms = createFragments();
		pageAdapter = new MyFragmentPagerAdapter(this, forms);
		viewPager = (FragmentViewPager) findViewById(R.id.pagerPrincipal);
		viewPager.setAdapter(pageAdapter);
		viewPager.setFragments(forms);
		viewPager.setPageTransformer(true, new ZoomOutPageTransformer());
		viewPager.setOnPageChangeListener(cuestionarioSimpleOnPageChangeListener);
		// viewPager.post(new Runnable() {
		// @Override
		// public void run() {
		// viewPagerListener.onPageSelected(viewPager.getCurrentItem());
		// }
		// });
		//MENU PRINCIPAL		
		for (String s : getResources().getStringArray(R.array.drawer_array)) {
			opcionesMenu.add(s);
		}
		
		//comentado por Ramón
//		if (App.getInstance().getUsuario().cargo_id != 25) {
//			opcionesMenu.remove(opcionesMenu.size() - 1);
//		}
		
		drawerLayout = (DrawerLayout) findViewById(R.id.drawer_principal_layout);
		drawerList = (ListView) findViewById(R.id.left_principal_drawer);
		drawerLayout.setDrawerShadow(R.drawable.drawer_shadow,
				GravityCompat.START);
		drawerList.setAdapter(new MyDrawerAdapter(opcionesMenu, this));
		navigationClickListener = new MyNavigationClickListener(this, 1,
				drawerList, drawerLayout);
		drawerList.setOnItemClickListener(navigationClickListener);
		
		final ActionBar actionBar = getActionBar();
		drawerToggle = new ActionBarDrawerToggle(this, drawerLayout,
				R.drawable.ic_navigation_drawer,
				R.string.navigation_drawer_open,
				R.string.navigation_drawer_close) {

			public void onDrawerClosed(View view) {
				// getActionBar().setIcon(R.drawable.ic_launcher);
				getActionBar().setTitle(TITULO);
				
				ActivityCompat
						.invalidateOptionsMenu(AbstractCuestionarioFragmentActivity.this);
			}

			public void onDrawerOpened(View drawerView) {
				// getActionBar().setIcon(R.drawable.ic_launcher);
				getActionBar().setTitle("Menu");
				ActivityCompat
						.invalidateOptionsMenu(AbstractCuestionarioFragmentActivity.this);
			}
		};
		actionBar.setDisplayHomeAsUpEnabled(true);
		actionBar.setHomeButtonEnabled(true);
		drawerLayout.setDrawerListener(drawerToggle);

		if (savedInstanceState != null) {
			//ESTA LINEA SE CAE con "Yoga Tablet 2"
//			actionBar.setSelectedNavigationItem(savedInstanceState.getInt(
//					"tab", 1));
		}
				
	}

	//public static final Integer MARCO = 0;
	//public static final Integer APERTURAR_VIVIENDA = 1;
	//public static final Integer VISITA = 4;	

	public void restoreActionBar() {
		ActionBar actionBar = getActionBar();
		actionBar.setNavigationMode(ActionBar.NAVIGATION_MODE_STANDARD);
		actionBar.setDisplayShowTitleEnabled(true);
		actionBar.setTitle(mTitle);
	}

	@Override
	public boolean onPrepareOptionsMenu(Menu menu) {
		//boolean menuAbierto = drawerLayout.isDrawerOpen(drawerList);
		// if (menuAbierto)
		// menu.findItem(R.id.menu_info).setVisible(false);
		// else
		// menu.findItem(R.id.menu_info).setVisible(true);
		
		//menu.findItem(R.id.action_grabar).setVisible(false);		
		//menu.setGroupVisible(0, false);
		this.menu = menu;
		
		return super.onPrepareOptionsMenu(menu);
	}
	
	
	public Menu getMenu() {
		return menu;
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		getMenuInflater().inflate(R.menu.cuestionario_activity, menu);
		// restoreActionBar();
		// ToastMessage.msgBox(this, "Grabo", ToastMessage.MESSAGE_INFO,
		// ToastMessage.DURATION_LONG);
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(this)) {
			menu.findItem(R.id.action_enaho01B).setVisible(false);
			menu.findItem(R.id.action_enaho02).setVisible(false);
			menu.findItem(R.id.action_enaho04).setVisible(false);
		}
		
		return super.onCreateOptionsMenu(menu);
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		try {
			// Handle action bar item clicks here. The action bar will
			// automatically handle clicks on the Home/Up button, so long
			// as you specify a parent activity in AndroidManifest.xml.
			if (drawerToggle.onOptionsItemSelected(item)) {
				return true;
			}
			int id = item.getItemId();
			if (id == R.id.action_configuracion) {
				Intent i = new Intent(this,ConfigActivity.class);
				startActivity(i);
			}
			else if (id == R.id.action_ir_marco) {
				irA(FragmentoEnaho.MARCO.ordinal());
			} else if (id == R.id.action_grabar) {
				continuar();//grabar() se ejecuta en onAdelantarPagina()
			} else if (id == R.id.action_salir) {
				grabarYSalir();
			} else if (id == R.id.action_ir_visitas) {
				if (viewPager.getCurrentItem() != FragmentoEnaho.MARCO.ordinal()) {
					irAVisitas();
				}
			} else if (id == R.id.action_ir_observaciones) {
				int currentPage = viewPager.getCurrentItem();
				FragmentForm ff = pageAdapter.getItem(currentPage);
				ff.abrirObservaciones();			
			}		
			abrirOtrosMenus(id);
		}
		catch(Exception e) {
			manejarExcepcion(e);
		}
		return super.onOptionsItemSelected(item);
	}
	
	protected abstract void abrirOtrosMenus(int item_id) throws SQLException;
	protected abstract void irAVisitas();

	public enum OBSV {LOCAL, INICIAL, PRIMARIA, SECUNDARIA};
	
	protected final void irA(int position) {
		nextFragment(position);
	}

	public final void grabarYSalir() {
		//guardarSinValidar();
		
		AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(this, this);
		d.setTitle("¿Seguro que desea salir y guardar?");
		d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
			
			@Override
			public void onCerrar() throws Exception {
			}
			
			@Override
			public void onCancelar() throws Exception {
				
			}
			
			@Override
			public boolean onAceptar() throws Exception {
				guardarSinValidar();
				return true;
			}			
		});
		d.show();
		
	}
	
	private void guardarSinValidar() {
		FragmentForm ff = pageAdapter.getItem(viewPager.getCurrentItem());
		if(ff instanceof FragmentFormWithoutXML) {
			FragmentFormWithoutXML ff_actual = (FragmentFormWithoutXML) ff;
			try {
				if(ff_actual.grabarSinValidar()) {
					mostrarMensaje("GUARDADO");
					nextFragment(FragmentoEnaho.MARCO.ordinal());
				}
				else {
					mostrarMensaje("No se pudo guardar");
				}				
			} catch (Exception e) {
				manejarExcepcion(e);
			}
		}
	}
	
	public final void grabarYcontinuar() {
		this.grabarYContinuar(viewPager.getCurrentItem() + 1, true);
	}
	
	public final void continuar() {
		this.grabarYContinuar(viewPager.getCurrentItem() + 1, false);
	}	

	private void grabarYContinuar(int position, boolean grabar) {
		int posicionActual = viewPager.getCurrentItem();
		FragmentForm ff = this.pageAdapter.getItem(posicionActual);
		//if(grabar && ff.isCargadoDatos())
		if(grabar)
			ff.grabar();
		
		if (posicionActual != FragmentoEnaho.MARCO.ordinal()) {
			//esArrastre = false;
			esArrastre = true;//para que este boton cause el mismo efecto que arrastrar hacia adelante
			if (posicionActual == viewPager.getCount() - 1) {
				ToastMessage.msgBox(this, "Registro Finalizado",
						ToastMessage.MESSAGE_INFO, ToastMessage.DURATION_SHORT);
				nextFragment(FragmentoEnaho.MARCO.ordinal());
			} else {
				nextFragment(position);
			}
			return;
		} else {
			esArrastre = false;
		}
	}

	@Override
	public boolean onKeyDown(int keyCode, KeyEvent event) {
		if (keyCode == KeyEvent.KEYCODE_BACK) {
			new AlertDialog.Builder(this)
					.setIcon(android.R.drawable.ic_dialog_alert)
					.setTitle("Salir")
					.setMessage(
							"Esta a punto de salir de la aplicaci\u00f3n, se perder\u00e1 todo aquello que no haya guardado. \u00bfEsta seguro que desea salir del sistema?")
					.setPositiveButton("Si",
							new DialogInterface.OnClickListener() {
								@Override
								public void onClick(DialogInterface dialog,
										int which) {
									finish();
								}
							}).setNegativeButton("No", null).show();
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
		// super.onSaveInstanceState(outState);
		outState.putInt("tab", getActionBar().getSelectedNavigationIndex());
	}

	
	
//	private CuestionarioService getCuestionarioService() {
//		if (cuestionarioService == null) {
//			cuestionarioService = CuestionarioService
//					.getInstance(getApplicationContext());
//		}
//		return cuestionarioService;
//	}

	//Importar
	@Override
	public void uploadData() {
		action = PROCCES.DATA;
		DialogComponent dialog = new DialogComponent(this, this,
				TIPO_DIALOGO.YES_NO, getResources()
						.getString(R.string.app_name),
				"Desea importar archivos de respaldo?");
		dialog.showDialog();
	}

	//Cargar muestra
	@Override
	public void uploadMarco() {
		action = PROCCES.MARCO;
		DialogComponent dialog = new DialogComponent(this, this,
				TIPO_DIALOGO.YES_NO, getResources()
						.getString(R.string.app_name),
				"Desea importar archivos de marco?");
		dialog.showDialog();
	}
	
	@Override
	public void importarDataCargaCompartida() {
		action = PROCCES.CARGA_COMPARTIDA;
		DialogComponent dialog = new DialogComponent(this, this,
				TIPO_DIALOGO.YES_NO, getResources()
						.getString(R.string.app_name),
				"Desea importar archivos de respaldo?");
		dialog.showDialog();
	}

	@Override
	public void onCancel() {
		action = null;
	}

	//Al presionar ACEPTAR en uploadData() y uploadMarco()
	@Override
	public void onAccept() {
		Intent intent = new Intent(this, FileSelectionActivity.class);
		String ruta = Configuracion.RUTA_BASE;
		if (action == PROCCES.MARCO) {
			ruta += "/config";
			File directorio = new File(ruta);
			if (!directorio.exists()) {
				directorio.mkdirs();
			}
			intent.putExtra(FileSelectionActivity.START_FOLDER, ruta);
			intent.putExtra("FILTER_EXTENSION", new String[] { "cfg", "zip" });
			startActivityForResult(intent, REQUEST_CODE_PICK_MARCO);
		} else if (action == PROCCES.DATA) {
			ruta += "/backups";
			File directorio = new File(ruta);
			if (!directorio.exists()) {
				directorio.mkdirs();
			}
			intent.putExtra(FileSelectionActivity.START_FOLDER, ruta);
			intent.putExtra("FILTER_EXTENSION", new String[] { "xml", "zip" });
			startActivityForResult(intent, REQUEST_CODE_PICK_IMPORT);
		} else if (action == PROCCES.CARGA_COMPARTIDA) {
			if(Configuracion.FUNCIONALIDAD_IMPORTAR_CARGA_COMPARTIDA) {
				ruta += "/backups";
				File directorio = new File(ruta);
				if (!directorio.exists()) {
					directorio.mkdirs();
				}
				intent.putExtra(FileSelectionActivity.START_FOLDER, ruta);
				intent.putExtra("FILTER_EXTENSION", new String[] { "xml", "zip" });
				startActivityForResult(intent, REQUEST_CODE_PICK_CARGA_COMPARTIDA);
			}
			else {
				mostrarMensaje("Opción en contrucción");
			}
		}
		action = null;
	}

	//Luego de startActivityForResult()
	@SuppressWarnings("unchecked")
	protected void onActivityResult(int requestCode, int resultCode, Intent data) {
		if (resultCode != RESULT_OK)
			return;
		ArrayList<File> files = (ArrayList<File>) data
				.getSerializableExtra(FileSelectionActivity.FILES_TO_UPLOAD);
		if (files != null && files.size() == 0) {
			ToastMessage.msgBox(this,
					"Ning\u00fan archivo ha sido seleccionado",
					ToastMessage.MESSAGE_ERROR, ToastMessage.DURATION_SHORT);
		}
		if (requestCode == REQUEST_CODE_PICK_MARCO) {
			importar(files);
		} else if (requestCode == REQUEST_CODE_PICK_IMPORT) {
			importar(files);
		}
		else if (requestCode == REQUEST_CODE_PICK_CARGA_COMPARTIDA) {
			//importar(files);
			Intent i = new Intent(this, ImportacionFragmentActivity.class);
			i.putExtra("files", files);
			this.startActivity(i);			
		}
	}

	private void importar(ArrayList<File> archivos) {
		DialogComponent dlg = new DialogComponent(this, this,
				DialogComponent.TIPO_DIALOGO.NEUTRAL, getResources().getString(
						R.string.app_name), "Seleccione algún item.");
		if (archivos.size() == 0) {
			dlg.showDialog();
			return;
		}
		Importacion r = new Importacion(this, "Importando información. ");
		r.setArchivos(archivos);
		r.execute();
	}

	@Override
	public void update(Observable observable, Object data) {

	}

	@Override
	public void calificar() {
		// TODO Auto-generated method stub
		
	}
		
	@Override
	public void mostrarMensaje(String mensaje) {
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
	public void manejarExcepcion(Exception e) {
		if(e instanceof MensajeException) {
			mostrarDialogo(e.getMessage(),null);
		}
		else {
			ToastMessage.msgBox(this, "ERROR: "+e.getMessage(),
					ToastMessage.MESSAGE_ERROR,
					ToastMessage.DURATION_LONG);	
			Log.e("CuestionarioActivity", "ERROR: ", e);
			//e.printStackTrace();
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

	public String getSufijoTitulo() {
		return sufijoTitulo;
	}

	public void setSufijoTitulo(String sufijoTitulo) {
		this.sufijoTitulo = sufijoTitulo;
	}

	
}