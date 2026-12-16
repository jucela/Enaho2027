package gob.inei.enaho.common;

import gob.inei.dnce.adapter.EntitySpinnerAdapter;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.model.domain.tiempo.MesEnum;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2500;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.MesEntity;
import gob.inei.enaho.model.entity.OdeiEntity;
import gob.inei.enaho.model.entity.PeriodoEntity;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.model.entity.UbigeoEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.UbigeoService;
import util.form.respuesta.Input1;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.support.v4.app.FragmentActivity;
import android.telephony.TelephonyManager;
import android.view.Display;

public class MyUtil {
	
	private static UbigeoEntity vacio = null;
	private MyUtil() {}
	
	public static String getNetworkClassx(Context context) {
	    TelephonyManager mTelephonyManager = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
	    try {
		    int networkType = mTelephonyManager.getNetworkType();
		    switch (networkType) {
		        case TelephonyManager.NETWORK_TYPE_GPRS:
		        case TelephonyManager.NETWORK_TYPE_EDGE:
		        case TelephonyManager.NETWORK_TYPE_CDMA:
		        case TelephonyManager.NETWORK_TYPE_1xRTT:
		        case TelephonyManager.NETWORK_TYPE_IDEN:
		            return "2G";
		        case TelephonyManager.NETWORK_TYPE_UMTS:
		        case TelephonyManager.NETWORK_TYPE_EVDO_0:
		        case TelephonyManager.NETWORK_TYPE_EVDO_A:
		        case TelephonyManager.NETWORK_TYPE_HSDPA:
		        case TelephonyManager.NETWORK_TYPE_HSUPA:
		        case TelephonyManager.NETWORK_TYPE_HSPA:
		        case TelephonyManager.NETWORK_TYPE_EVDO_B:
		        case TelephonyManager.NETWORK_TYPE_EHRPD:
		        case TelephonyManager.NETWORK_TYPE_HSPAP:
		            return "3G";
		        case TelephonyManager.NETWORK_TYPE_LTE:
		            return "4G";
		        case 20:
		            return "5G";    
		        default:
		            return "Wifi";
		    } 
	    } catch (Exception e) {
	    	return "Sin Señal";
		}	    
	}
	
	public static String getNetworkClass(Context context) {
	    ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
	    NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
	    
	    if (activeNetwork == null || !activeNetwork.isConnected()) {
	        return "No Red";
	    }
	    
	    if (activeNetwork.getType() == ConnectivityManager.TYPE_WIFI) {
	        return "Wifi";
	    }
	    
	    if (activeNetwork.getType() == ConnectivityManager.TYPE_MOBILE) {
	        TelephonyManager tm = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
	        int networkType = tm.getNetworkType();
	        switch (networkType) {
	            case TelephonyManager.NETWORK_TYPE_GPRS:
	            case TelephonyManager.NETWORK_TYPE_EDGE:
	                return "2G";
	            case TelephonyManager.NETWORK_TYPE_CDMA:
	            case TelephonyManager.NETWORK_TYPE_1xRTT:
	            case TelephonyManager.NETWORK_TYPE_IDEN:
	                return "2G";
	            case TelephonyManager.NETWORK_TYPE_UMTS:
	            case TelephonyManager.NETWORK_TYPE_EVDO_0:
	            case TelephonyManager.NETWORK_TYPE_EVDO_A:
	            case TelephonyManager.NETWORK_TYPE_HSDPA:
	            case TelephonyManager.NETWORK_TYPE_HSUPA:
	            case TelephonyManager.NETWORK_TYPE_HSPA:
	            case TelephonyManager.NETWORK_TYPE_EVDO_B:
	            case TelephonyManager.NETWORK_TYPE_EHRPD:
	            case TelephonyManager.NETWORK_TYPE_HSPAP:
	                return "3G";
	            case TelephonyManager.NETWORK_TYPE_LTE:
	                return "4G";
	            case 20:  // NETWORK_TYPE_NR (5G)
	                return "5G";
	            default:
	                return "Movil";
	        }
	    }
	    
	    return "Otro";
	}
	
	private static UbigeoEntity getVacio() {
		if (vacio == null) {
			vacio = new UbigeoEntity();
			vacio.ubigeo = null;
			vacio.ccdd = null;
			vacio.ccpp = null;
			vacio.ccdi = null;
			//vacio.departamento = "-- DEPARTAMENTO --";
			//vacio.provincia = "-- PROVINCIA --";
			//vacio.distrito = "-- DISTRITO --";
			vacio.departamento = "-- SELECCIONE --";
			vacio.provincia = "-- SELECCIONE --";
			vacio.distrito = "-- SELECCIONE --";
		}
		return vacio;
	}
	
	public static void llenarPersonasPanel(Activity activity, HogarService service, SpinnerField spinner, String conglomerado, String vivienda, String hogar) throws SQLException {
		List<PersonaPanelEntity> lista = service.findPersonasPanel(conglomerado, vivienda);
		
		PersonaPanelEntity p = new PersonaPanelEntity();
		p.p201 = null;
		p.p202a = "-- SELECCIONE --";
		lista.add(0, p);
				
		EntitySpinnerAdapter<PersonaPanelEntity> adapter = new EntitySpinnerAdapter<PersonaPanelEntity>( 
				activity, android.R.layout.simple_spinner_item, lista);
		
		List<Object> keysAdapter = new ArrayList<Object>();
		for (int i = 0; i < lista.size(); i++) {
			String d = lista.get(i).p201;
			keysAdapter.add(d);
		}
		spinner.setAdapterWithKey(adapter, keysAdapter);
	}
	
	public static void llenarPeriodo(Activity activity, SegmentacionService service, SpinnerField spinner) {
		List<PeriodoEntity> lista = service.getPeriodos();
		EntitySpinnerAdapter<PeriodoEntity> spinnerAdapter = new EntitySpinnerAdapter<PeriodoEntity>(
				activity, android.R.layout.simple_spinner_item, lista);
		List<Object> keysAdapter = new ArrayList<Object>();
		for (int i = 0; i < lista.size(); i++) {
			PeriodoEntity d = (PeriodoEntity) lista.get(i);
			keysAdapter.add(d.periodo);
		}
		spinner.setAdapterWithKey(spinnerAdapter, keysAdapter);
	}
	
	public static void llenarConglomerado(Activity activity, SegmentacionService service, SpinnerField spinner, String odei, String mes, String periodo) throws SQLException {
		List<ConglomeradoEntity> lista = service.getConglomerados(odei,mes,periodo);
		
		ConglomeradoEntity c = new ConglomeradoEntity();
		c.conglome = null;
		lista.add(0, c);
		
		EntitySpinnerAdapter<ConglomeradoEntity> adapter = new EntitySpinnerAdapter<ConglomeradoEntity>( 
				activity, android.R.layout.simple_spinner_item, lista);
		
		List<Object> keysAdapter = new ArrayList<Object>();
		for (int i = 0; i < lista.size(); i++) {
			String d = lista.get(i).conglome;
			keysAdapter.add(d);
		}
		spinner.setAdapterWithKey(adapter, keysAdapter);
	}
	
	public static void llenarViviendas(Activity activity, SegmentacionService service, SpinnerField spinner, String conglomerado) throws SQLException {
		List<ViviendaEntity> lista = service.getViviendas(conglomerado);		
		EntitySpinnerAdapter<ViviendaEntity> adapter = new EntitySpinnerAdapter<ViviendaEntity>( 
				activity, android.R.layout.simple_spinner_item, lista);		
		List<Object> keysAdapter = new ArrayList<Object>();
		for (int i = 0; i < lista.size(); i++) {
			String d = lista.get(i).vivienda;
			keysAdapter.add(d);
		}
		spinner.setAdapterWithKey(adapter, keysAdapter);
	}
	
	public static void llenarHogares(Activity activity, SegmentacionService service, SpinnerField spinner, String conglomerado, String vivienda) throws SQLException {
		List<HogarEntity> lista = service.getHogares(conglomerado, vivienda);		
		EntitySpinnerAdapter<HogarEntity> adapter = new EntitySpinnerAdapter<HogarEntity>( 
				activity, android.R.layout.simple_spinner_item, lista);		
		List<Object> keysAdapter = new ArrayList<Object>();
		for (int i = 0; i < lista.size(); i++) {
			String d = lista.get(i).hogar;
			keysAdapter.add(d);
		}
		spinner.setAdapterWithKey(adapter, keysAdapter);
	}
	
	public static void llenarDepartamento(Context context, UbigeoService service, SpinnerField spinner) {	
		List<UbigeoEntity> departamentos = new ArrayList<UbigeoEntity>();
		departamentos.add(getVacio());
		departamentos.addAll(service.getDepartamentos());
		EntitySpinnerAdapter<UbigeoEntity> spinnerAdapter = new EntitySpinnerAdapter<UbigeoEntity>(
				context, android.R.layout.simple_spinner_item, departamentos);
		List<Object> keysAdapter = new ArrayList<Object>();
		for (UbigeoEntity u : departamentos) {
			keysAdapter.add(u.ccdd);
		}
		spinner.setAdapterWithKey(spinnerAdapter, keysAdapter);
	}
	
	public static void llenarProvincia(Context context, UbigeoService service, SpinnerField spinner, String ccdd) {	
		if (ccdd == null) {
			return;
		}
		List<UbigeoEntity> provincias = new ArrayList<UbigeoEntity>();
		provincias.add(getVacio());
		provincias.addAll(service.getProvincias(ccdd));
		EntitySpinnerAdapter<UbigeoEntity> spinnerAdapter = new EntitySpinnerAdapter<UbigeoEntity>(
				context, android.R.layout.simple_spinner_item, provincias);
		List<Object> keysAdapter = new ArrayList<Object>();
		for (UbigeoEntity u : provincias) {
			keysAdapter.add(u.ccpp);
		}
		spinner.setAdapterWithKey(spinnerAdapter, keysAdapter);
	}
	
	public static void llenarOdeis(Activity activity, SegmentacionService service, SpinnerField spinner, String ccdd) {
		if (ccdd == null) {
			return;
		}
		List<OdeiEntity> odeis = new ArrayList<OdeiEntity>();
		//odeis.add(getVacio());
		OdeiEntity od = new OdeiEntity();
		od.cododei=null;
		od.nomodei="--ODEI/OZEI--";
		odeis.add(od);
		odeis.addAll(service.getOdeis());//ccdd
		EntitySpinnerAdapter<OdeiEntity> spinnerAdapter = new EntitySpinnerAdapter<OdeiEntity>(
				activity, android.R.layout.simple_spinner_item, odeis);
		List<Object> keysAdapter = new ArrayList<Object>();
		for (OdeiEntity u : odeis) {
			keysAdapter.add(u.cododei);
		}
		spinner.setAdapterWithKey(spinnerAdapter, keysAdapter);
	}
	
	public static void llenarDistrito(Context context, UbigeoService service, SpinnerField spinner, String ccdd, String ccpp) {
		if (ccdd == null || ccpp == null) {
			return;
		}
		List<UbigeoEntity> distritos = new ArrayList<UbigeoEntity>();
		distritos.add(getVacio());
		distritos.addAll(service.getDistritos(ccdd, ccpp));
		EntitySpinnerAdapter<UbigeoEntity> spinnerAdapter = new EntitySpinnerAdapter<UbigeoEntity>(
				context, android.R.layout.simple_spinner_item, distritos);
		List<Object> keysAdapter = new ArrayList<Object>();
		for (UbigeoEntity u : distritos) {
			keysAdapter.add(u.ccdi);
		}
		spinner.setAdapterWithKey(spinnerAdapter, keysAdapter);
	}
	
	/*
	public static void llenarCentroPoblado(Activity activity, SegmentacionService service, SpinnerField spinner, Integer periodo, String ccdd, String ccpp, String ccdi) {
		if (ccdd == null || ccpp == null || ccdi == null) {
			return;
		}
		List<CentroPobladoEntity> centroPoblados = new ArrayList<CentroPobladoEntity>();
		CentroPobladoEntity vacio = new CentroPobladoEntity();
		vacio.ubigeo = null;
		vacio.cccp = null;
		vacio.centro_poblado = "-- SELECCIONE --";
		centroPoblados.add(vacio);
		centroPoblados.addAll(service.getCentrosPoblados(periodo, ccdd, ccpp, ccdi));
		EntitySpinnerAdapter<CentroPobladoEntity> spinnerAdapter = new EntitySpinnerAdapter<CentroPobladoEntity>(
				activity, android.R.layout.simple_spinner_item, centroPoblados);
		List<Object> keysAdapter = new ArrayList<Object>();
		for (CentroPobladoEntity cp : centroPoblados) {
			keysAdapter.add(cp.cccp);
		}
		spinner.setAdapterWithKey(spinnerAdapter, keysAdapter);
	}
	*/

	public static void llenarMeses(FragmentActivity activity,
			SegmentacionService service, SpinnerField spinner) {
		List<MesEntity> lista = new ArrayList<MesEntity>();
		MesEntity vacio = new MesEntity();
		vacio.codigo = null;
		vacio.nombre = "-- MES --";
		lista.add(vacio);
		
		for(MesEnum m : MesEnum.values()) {
			MesEntity mes = new MesEntity();
			mes.codigo = m.getCodigoString();
			mes.nombre = m.getNombre();
			lista.add(mes);
		}
		
		EntitySpinnerAdapter<MesEntity> spinnerAdapter = new EntitySpinnerAdapter<MesEntity>(
				activity, android.R.layout.simple_spinner_item, lista);
		List<Object> keysAdapter = new ArrayList<Object>();
		for (MesEntity m : lista) {
			keysAdapter.add(m.codigo);
		}
		spinner.setAdapterWithKey(spinnerAdapter, keysAdapter);
	}
	
	public static void llenarProductosPecuarios(Context context,Enaho02Service service, SpinnerField spinner,Cap2000Entity cap2000)  {
		List<CAMPOENA02_CAP_2500> productos = new ArrayList<CAMPOENA02_CAP_2500>();
		CAMPOENA02_CAP_2500 vacio = new CAMPOENA02_CAP_2500();
		vacio.p2500b = "";
		vacio.producto = "-- Producto --";
		productos.add(vacio);
			
		productos.addAll(service.listaProductosPecuarios2500(cap2000));
		EntitySpinnerAdapter<CAMPOENA02_CAP_2500> spinnerAdapter = new EntitySpinnerAdapter<CAMPOENA02_CAP_2500>(
				context, android.R.layout.simple_spinner_item, productos);
		List<Object> keysAdapter = new ArrayList<Object>();
		
		for (CAMPOENA02_CAP_2500 u : productos) {
			keysAdapter.add(u.p2500b);
		}
		spinner.setAdapterWithKey(spinnerAdapter, keysAdapter);
	}
	
	//x: mayor longitud
	//y: menor longitud
	public static Point getDimensionPantallaMayorMenor(Activity activity) {
		Display display = activity.getWindowManager().getDefaultDisplay();
		Point punto = new Point();
		display.getSize(punto);		
		if(punto.y > punto.x) {
			punto.set(punto.y, punto.x);
		}
		return punto;
	}

	public static void separarApellidos(Input1 inPaterno, Input1 inMaterno) throws Exception {
		if(inMaterno.isVacio()) {
			String[] cadenas = inPaterno.getValor().trim().split("[ ]");
			if(cadenas.length>1) {
				inPaterno.setValor(cadenas[0]);
				StringBuilder sb = new StringBuilder();
				for(int i=1;i<cadenas.length; i++) {
					sb.append(cadenas[i]).append(" ");
				}
				sb.deleteCharAt(sb.length()-1);
				inMaterno.setValor(sb.toString());
			}
		}
	}
	
	
}
