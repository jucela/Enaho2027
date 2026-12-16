package gob.inei.enaho.fragment.enaho01b;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.FragmentFormEnaho;
import gob.inei.enaho.fragment.enaho01b.dialog.DiaMesDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.CAMPOENA01B_A;
import gob.inei.enaho.model.entity.CAMPOENA01B_PERSONA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.MiembrosAptos01B;
import gob.inei.enaho.service.CopiaBDService;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.sql.SQLException;
import java.util.List;

import util.form.respuesta.RegistroImpl;
import android.content.Context;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.support.v4.app.FragmentManager;
import android.telephony.TelephonyManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;

public class Caratula01BFragment 
extends FragmentFormEnaho {
	
	private TableComponentEnaho1 tcMiembros;
	
	public Hogar hogar;
	
	ButtonComponent btnGobernabilidad;
	ButtonComponent btnCorrupcion;
	
	private static final int COLOR_CELDA = R.color.celeste_claro;
	private static final int COLOR_CELDA_WHITE = R.color.WhiteSmoke;
	private static final int COLOR_TEXTO = R.color.blue;
	private static final int COLOR_TEXTO_BLACK = R.color.black;
		
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	//private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	//private final HogarService hogarService = AppContext.getServices().getHogarService();
	private CopiaBDService copiaBDService = AppContext.getServices().getCopiaBDService();
	
	@Override
	public String getTitulo() {
		return "Cuestionario ENAHO.01B - GOBERNABILIDAD, DEMOCRACIA Y TRANSPARENCIA";
	}
	
	@Override
	protected void buildFields() throws Exception {
		tcMiembros = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(600, 1000)
				.dataColumHeight(65).headerHeight(65).headerTextSize(19));
		
		tcMiembros.addHeader(R.string.enaho01b_nro, 0.3f);
		tcMiembros.addHeader(R.string.enaho01b_nombres, 1f);
		tcMiembros.addHeader(R.string.enaho01b_apellidos, 1f);
		tcMiembros.addHeader(R.string.enaho01b_edad, 0.4f);
		tcMiembros.addHeader(R.string.enaho01b_dia, 0.3f);
		tcMiembros.addHeader(R.string.enaho01b_mes, 0.3f);
		tcMiembros.addHeader(R.string.enaho01b_seleccion, 1f);
		
		btnGobernabilidad = new ButtonComponent(getActivity(),
				gob.inei.dnce.R.style.btnStyleButtonGreen).text(
				R.string.campoena01b_gobernabilidad).size(250, 90);
		btnGobernabilidad.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					CAMPOENA01B_PERSONA sel = enaho01BService.getSeleccionado01B(hogar);
					if(sel==null) getCuestionarioContext().mostrarMensaje("Falta indicar la persona seleccionada");
						else ((CuestionarioFragmentActivity) getActivity()).nextFragment(FragmentoEnaho.GOBERNABILIDAD.ordinal());
				}
				catch(Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});
		
		btnCorrupcion = new ButtonComponent(getActivity(),
				gob.inei.dnce.R.style.btnStyleButtonGreen).text(
				R.string.campoena01b_corrupcion).size(250, 90);
		btnCorrupcion.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					CAMPOENA01B_A capA = enaho01BService.findCap01BAEntity(hogar);
					
					//Persona seleccionada para el modulo de Gobernabilidad
					CAMPOENA01B_PERSONA sel = enaho01BService.getSeleccionado01B(hogar);
					
					boolean entrar = false;
					
					//Yamile pidio independizar corrupcion-percepcion de gobernabilidad
					if(sel==null){						
						//getCuestionarioContext().mostrarMensaje("Falta indicar la persona seleccionada");
						entrar = true;
					}
					else {
						//((CuestionarioFragmentActivity) getActivity()).nextFragment(FragmentoEnaho.CORRUPCION.ordinal());
						//@observacion SistemaEntrevistas - error null en caratula Enaho01B
						if(capA==null || !capA.isDiligenciadoUomitido())
							getCuestionarioContext().mostrarMensaje("Antes debe diligenciar u omitir el módulo de Gobernabilidad");
						else
							entrar = true;
					}
					
					if(entrar)
						((CuestionarioFragmentActivity) getActivity()).nextFragment(FragmentoEnaho.CORRUPCION.ordinal());
					
				}
				catch(Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});
		
	}
	

	public void cargarTablaMiembros(Hogar hogar, TableComponentEnaho1 tcMiembros) {		
		List<MiembrosAptos01B> lista200 = null;
		List<MiembrosAptos01B> lista = null;
		try {			
			lista200 = enaho01BService.listaMiembros200Para01B(hogar);			
			for (MiembrosAptos01B item:lista200) {				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("CODPERSO", item.p201);				
				if (!(item.dianac==null)) reg.agregar("DIANAC",  item.dianac);
				if (!(item.mesnac==null)) reg.agregar("MESNAC",  item.mesnac);
				enaho01BService.guardar01BPersona(reg,false);				
			}
			lista = enaho01BService.listaMiembros01B(hogar);			
		} catch (SQLException e) {
			e.printStackTrace();
		}

		tcMiembros.setData(lista, "p201_orden","p202a","p202b","p208a","dianac","mesnac","seleccion");
		Integer ii=0;
		for (MiembrosAptos01B item:lista) {
			if (!(item.seleccion==null) && item.seleccion.equals("1")) tcMiembros.setCellColor(ii, -1, COLOR_CELDA, true, 16, COLOR_TEXTO);
			else tcMiembros.setCellColor(ii, -1, COLOR_CELDA_WHITE, false, 16, COLOR_TEXTO_BLACK);
			ii++;
		}
	}

	public void cargarTabla() {
		List<MiembrosAptos01B> lista = null;
		try {
			lista = enaho01BService.listaMiembros01B(hogar);			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		tcMiembros.setData(lista, "p201_orden","p202a","p202b","p208a","dianac","mesnac","seleccion");
		Integer ii=0;
		for (MiembrosAptos01B item:lista) {				
			if (!(item.seleccion==null) && item.seleccion.equals("1")) tcMiembros.setCellColor(ii, -1, COLOR_CELDA, true, 16, COLOR_TEXTO);
			else tcMiembros.setCellColor(ii, -1, COLOR_CELDA_WHITE, false, 16, COLOR_TEXTO);
			ii++;
		}		
	}
	
	protected void abrirMenu(CuestionarioFragmentActivity a) {
		a.irMenuEnaho01B();
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);				
		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;		
		MiembrosAptos01B miembroApto = (MiembrosAptos01B) info.targetView.getTag();	
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		Cap200Entity miembro = enaho01Service.findCap200EntityByID(hogar, miembroApto.p201);
		a.setMiembro(miembro);
		abrirDialog(miembroApto.p201, miembroApto.dianac, miembroApto.mesnac, miembroApto.seleccion);
		//menu.add(0, 1, 1, "Seleccionar miembro "+miembro.p201);
		//abrirMenu(a);
	}
	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();			
			if (item.getGroupId() == 0) {											
				final MiembrosAptos01B e = (MiembrosAptos01B) info.targetView.getTag();				
				switch (item.getItemId()) {
				case 1:					
					abrirDialog(e.p201, e.dianac, e.mesnac, e.seleccion);
					break;	
				case 2:	
					break;	
				}
			}			
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}

	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		contenedor.addView(createQuestionSection(R.string.campoena01b_caratula_titulo, tcMiembros.getTableView()));
		contenedor.addView(createQuestionSection(0, Gravity.CENTER, LinearLayout.HORIZONTAL,
				btnGobernabilidad,btnCorrupcion));
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		CAMPOENA01B_PERSONA sel = enaho01BService.getSeleccionado01B(hogar);
		if(sel==null) {
				getCuestionarioContext().mostrarMensaje("Falta indicar la persona seleccionada");
				return false;
		}	
		return true;
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return true;
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		if (validaConexion()) {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		hogar = a.getHogar();
		CAMPOENA01B_PERSONA sel = enaho01BService.getSeleccionado01B(hogar);
		if (sel!=null) {
			Cap200Entity miembroTemp = enaho01Service.findCap200EntityByID(hogar, sel.codperso);
			if (miembroTemp.p204!=null && miembroTemp.p204.equals("2")) {
			RegistroImpl reg = new RegistroImpl();
			reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
			reg.agregar("HOGAR", hogar.getCodigoString());				
			reg.agregar("CODPERSO", sel.codperso);
			reg.agregar("SELECCION", null);
			enaho01BService.guardar01BPersona(reg,false);
			}
		}				 				
		cargarTablaMiembros(hogar,tcMiembros);
		registerForContextMenu(tcMiembros.getListView());
		
		copiaBDService.generarEnSDExterna(a);
		} else {
			getActivityParent().nextFragment(FragmentoEnaho.C01A_CARATULA.ordinal());
		}
	}
	
	protected void abrirDialog(String codigo, String dia, String mes, String seleccion) {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentWithoutXML dialogo = crearDialog(codigo, dia, mes, seleccion);
		dialogo.setParent(this);
		dialogo.setTitulo("Miembros del Hogar");
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentWithoutXML crearDialog(String codigo, String dia, String mes, String seleccion) {
		DiaMesDialog d = new DiaMesDialog(Caratula01BFragment.this);
		d.setCodperso(codigo);
		d.setDia(dia);
		d.setMes(mes);
		d.setSeleccion(seleccion);
		return d;
	}
	
	@Override
	public Integer getPaginaAnterior() throws Exception {
		return null;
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
				ToastMessage.msgBox(getActivity(), "Debe tener Chip en el tablet",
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
