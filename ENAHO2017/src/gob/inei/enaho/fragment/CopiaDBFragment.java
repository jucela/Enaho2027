package gob.inei.enaho.fragment;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.MasterActivity;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dao.MyDatabaseHelper;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.service.CopiaBDService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

import util.date.DateUtil;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;

public class CopiaDBFragment 
extends AbstractCopiaDBFragment {
	
	@FieldAnnotation(orderIndex = 1)
	public SpinnerField spnODEI;
	@FieldAnnotation(orderIndex = 2)
	public SpinnerField spnMES;
	@FieldAnnotation(orderIndex = 3)
	public SpinnerField spnPERIODO;
	@FieldAnnotation(orderIndex = 4)	
	public SpinnerField spnCONGLOMERADO;
	
	public OdeiEntity odei;
	public MesEntity mes;
	public enum Days {
	    LUNES,
	    MARTES,
	    MIÉRCOLES,
	    JUEVES,
	    VIERNES,
	    SÁBADO,
	    DOMINGO
	  }
	
	private LabelComponent lbEstrato;
	private LabelComponent lbTipoSeleccion;
	private LabelComponent lbSeleccionadasReemplazo;
	public ButtonComponent boton ;
	private TableComponentEnaho1 tcMarco;	
	private UbigeoService ubigeoService;
	private MarcoService service;	
	private HogarService hogarService = AppContext.getServices().getHogarService();
	private ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	private MarcoService marcoService = AppContext.getServices().getMarcoService();
	private CopiaBDService copiaBDService = AppContext.getServices().getCopiaBDService(); 
	
	//private HogarEntity hogarSeleccionado;
	
	private static final int COLOR_VIVIENDA_AGRUPADA1 = R.color.blanco;
	private static final int COLOR_VIVIENDA_AGRUPADA2 = R.color.celeste_claro;
	
	//private static final String NOMBRE_COLOR_VIVIENDA_SELECCIONADA = "Azul";
	private static final int COLOR_VIVIENDA_SELECCIONADA = R.color.blue;
	
	//private static final String NOMBRE_COLOR_VIVIENDA_REEMPLAZO = "Rojo";
	private static final int COLOR_VIVIENDA_REEMPLAZO = R.color.red;
	
	
	public CopiaDBFragment parent(MasterActivity parent) {
		this.parent = parent;
		return this;
	}
	


	protected void construirListado() {
		getLblTitulo().text("Copiar Base de datos");
		
		spnODEI = this.getSpnODEI();
		spnMES = this.getSpnMES();
		
		
		lbEstrato = new LabelComponent(this.getActivity())
		.negrita().textSize(17);
		
		lbTipoSeleccion = new LabelComponent(this.getActivity())
		.negrita().textSize(17);
		
		lbSeleccionadasReemplazo = new LabelComponent(this.getActivity())
		.negrita().textSize(17);
			
		boton = new ButtonComponent(getActivity());
		boton.setSize(300, altoComponente);
		boton.setText("Generar Copia");
		
		boton.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				odei = (OdeiEntity)spnODEI.getValue();
				mes = (MesEntity)spnMES.getValue();
				
				if(odei.cododei==null || mes.codigo==null)
				{					
					getCuestionarioContext().mostrarMensaje("Debe seleccionar la ODEI y el mes");	
				}
				else {
					copiaDB();	
				}
			}
		});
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

	/*	LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT);		
		LinearLayout lyLeyenda = new LinearLayout(getActivity());
		params.gravity = Gravity.CENTER;
		lyLeyenda.setLayoutParams(params);
		lyLeyenda.setBackgroundColor(getResources().getColor(R.color.blanco));*/
		
		/*lyLeyenda.addView(boton);*/
		form.setBackgroundColor(getResources().getColor(R.color.blanco));
	    form.addView(boton);
	}
	
	@Override
	protected void llenarListado(OdeiEntity odei, MesEntity mes,
			PeriodoEntity periodo, ConglomeradoEntity conglomerado) throws SQLException {
			
	}

	@Override
	public void cargarDatos() {		
		//((CuestionarioFragmentActivity) parent).setTitulo(null);
		//AndroidUtil.mostrarToast(getActivity().getBaseContext(), "CARGAR DATOS");			
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		a.setHogar(null);//Para que no recuerde el ultimo cuestionario seleccionado
				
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

	@Override
	public Integer getPaginaSiguiente() throws Exception {		
		return null;
	}

	public void copiaDB() {
		try {
			File f = Configuracion.DIRECTORIO_COPIABD;
			if (!f.exists()) {
				f.mkdirs();
			}
			
			File lunes = new File(f,"lunes");
			if (!lunes.exists()) {
				lunes.mkdirs();
			}
			
			File martes = new File(f,"martes");
			if (!martes.exists()) {
				martes.mkdirs();
			}
			
			File miercoles = new File(f,"miercoles");
			if (!miercoles.exists()) {
				miercoles.mkdirs();
			}
			
			File jueves = new File(f,"jueves");
			if (!jueves.exists()) {
				jueves.mkdirs();
			}
			
			File viernes = new File(f,"viernes");
			if (!viernes.exists()) {
				viernes.mkdirs();
			}
			
			File sabado = new File(f,"sabado");
			if (!sabado.exists()) {
				sabado.mkdirs();
			}
			
			File domingo = new File(f,"domingo");
			if (!domingo.exists()) {
				domingo.mkdirs();
			}
			
			File ultimo = new File(f,"ultimo");
			if (!ultimo.exists()) {
				ultimo.mkdirs();
			}			
			
			String hoy = DateUtil.getHoyString("EEEE");
			Days currentDay = Days.valueOf(hoy.toUpperCase());
			File dstDay = null;
			switch (currentDay) {
	          case LUNES:
	        	  dstDay = lunes;
	        	  break;
	          case MARTES:
	        	  dstDay = martes;
		        	  break;
	          case MIÉRCOLES:
	        	  dstDay = miercoles;
		        	  break;
	          case JUEVES:
	        	  dstDay = jueves;
		        	  break;
	          case VIERNES:
	        	  dstDay = viernes;
		        	  break;
	          case SÁBADO:
	        	  dstDay = sabado;
		        	  break;
	          case DOMINGO:
	        	  dstDay = domingo;
		        	  break;	              
			}
			String nombreBD = copiaBDService.crearNombreCopiaBDManual(getActivity(), odei.cododei, mes.codigo);
			dstDay = new File(dstDay,nombreBD);
			File dst = new File(ultimo,nombreBD);
			copiaBDService.generarEnMemoriaInterna(getActivity(), dst);
			copiaBDService.generarEnMemoriaInterna(getActivity(), dstDay);
						
			getCuestionarioContext().mostrarMensaje("La Base de datos se copió correctamente en la ruta \n"
					+ getRuta(dst) +" y en \n"
					+ getRuta(dstDay)
					);	
		} catch (IOException e) {
			Log.e(this.getClass().toString(), e.getMessage(), e);
			getCuestionarioContext().mostrarMensaje("Error \n"+e.getMessage());
		}
		//getActivity().finish();
		
		
		}
	
	//private void irVisitas() {
	//	parent.nextFragment(CuestionarioFragmentActivity.VISITA);
	//}
	
	private String getRuta(File file) {
		String ruta = file.toString();///storage/sdcard0/
		int i = ruta.indexOf("/");
		ruta = ruta.substring(i+1,ruta.length());
		i = ruta.indexOf("/");
		ruta = ruta.substring(i+1,ruta.length());
		i = ruta.indexOf("/");
		ruta = ruta.substring(i,ruta.length());
		return ruta;
	}
	
}