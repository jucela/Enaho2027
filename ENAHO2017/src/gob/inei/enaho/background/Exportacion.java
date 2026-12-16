package gob.inei.enaho.background;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

import android.app.Activity;
import android.app.ProgressDialog;
import android.database.SQLException;
import android.os.AsyncTask;
import android.util.Log;
import gob.inei.dnce.components.DialogComponent;
import gob.inei.dnce.components.Entity;
import gob.inei.dnce.dao.xml.XMLObject;
import gob.inei.dnce.dao.xml.XMLObject.BeansProcesados;
import gob.inei.dnce.dao.xml.XMLWriter;
import gob.inei.dnce.dao.xml.XMLWriter.Atributo;
import gob.inei.dnce.interfaces.Respondible;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.App;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dao.mapping.EnahoHogar;
import gob.inei.enaho.dao.mapping.EnahoHogar01;
import gob.inei.enaho.dao.mapping.EnahoHogar01A;
import gob.inei.enaho.dao.mapping.EnahoHogar01B;
import gob.inei.enaho.dao.mapping.EnahoHogar02;
import gob.inei.enaho.dao.mapping.EnahoHogar04;
import gob.inei.enaho.dao.mapping.EnahoVivienda;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;

public class Exportacion extends AsyncTask<String, String, String> implements Respondible, Observer {
	
	private Activity activity;
	private ProgressDialog pDialog;		
	private String rutaArchivo;
	private String opcion;
	private int cantidadEscribir = 0;
	private int cantidadEscrito = 0;	
	private String msg;
	private String titulo;
	
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
//	private  viviendaService = AppContext.getServices().getViviendaService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	private final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
//	private final MarcoService marcoService = AppContext.getServices().getMarcoService();
	
	private List<ViviendaEntity> viviendas;
	public List<String> archivosEportados;
	
	private boolean ok;
	private ExportacionListener listener;
	
	public Exportacion(Activity activity, String rutaArchivo, String titulo, List<String> listaExportar, String opcion) {
		super();
		this.activity = activity;
		this.rutaArchivo = rutaArchivo;
		this.titulo = titulo;
		this.archivosEportados = listaExportar;
		this.opcion = opcion;
		this.ok = false;
	}

//	public List<Local> getLocales() {
//		return locales;
//	}
//
//	public void setRegistros(List<Local> registrosCab) {
//		this.locales = registrosCab;
//	}

	protected void onPreExecute() {
		super.onPreExecute();
		pDialog = new ProgressDialog(this.activity);
		pDialog.setMessage(titulo+" Por favor espere...");
		pDialog.setIndeterminate(false);
		pDialog.setCancelable(false);
        pDialog.setMax(100);
        pDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        pDialog.setCancelable(false);
		pDialog.show();
	}

	protected String doInBackground(String... args) {
		ok = false;
		try {
			escribirXML();
			msg = "Exportación completada correctamente: ";
			if(viviendas.size()==1) {
				ViviendaEntity v = viviendas.get(0);
				msg += " Vivienda "+v.conglome+"-"+v.vivienda;
			}
			else if(viviendas.size()>1) {
				msg += (viviendas.size()+" viviendas exportadas.");
			}
			ok = true;
		} catch (NullPointerException e) {
        	Log.e(this.getClass().toString(),e.getMessage(), e);
			msg = "Error de ausencia de datos.";
		} catch (SQLException e) {
        	Log.e(this.getClass().toString(),e.getMessage(), e);
			msg = e.getMessage();
		} catch (Exception e) {
        	Log.e(this.getClass().toString(),e.getMessage(), e);
			msg = e.getMessage();
		} finally {
		}
		return null;
	}
	
	@Override
	protected void onProgressUpdate(String... progress) {
		pDialog.setProgress(Integer.parseInt(progress[0]));
	}

	protected void onPostExecute(String file_url) {
	    if(pDialog != null && pDialog.isShowing()) {
	        try { pDialog.dismiss(); } catch(Exception e) {}
	    }
		//pDialog.dismiss();
	    if(activity != null && !activity.isFinishing()) {
			this.activity.runOnUiThread(new Runnable() {
				public void run() {
					DialogComponent dlg = new DialogComponent(activity, Exportacion.this, 
							DialogComponent.TIPO_DIALOGO.NEUTRAL, titulo, msg);
					dlg.showDialog();
					if(ok) {
						if(listener!=null)
							listener.onExportadoCorrectamente();
					}
				}
			});
	    }
	}
	
	public void crearDirectorio(String directorio){
		String ruta = directorio;
		File dir = new File(ruta);
		if (!dir.exists()) {
			dir.mkdirs();
		}		
	}
	
	/*
	private String rutaSdExt() {
		String ruta="";
		
		try {
            File mountFile = new File("/proc/mounts");
            
            if(mountFile.exists())
             {
                Scanner usbscanner = new Scanner(mountFile);
                while (usbscanner.hasNext()) {
                    String line = usbscanner.nextLine();
                    if (line.startsWith("/dev/fuse /storage/usbcard1")) {
                    	ruta = "/storage/usbcard1";
                    }
                    if (line.startsWith("/dev/fuse /storage/sdcard1")) {
                    	ruta = "/storage/sdcard1";
                    }
                    if (line.startsWith("/dev/fuse /storage/extSdCard")) {
                    	ruta = "/storage/extSdCard";                       
                    }
                }
             }
  
//            if(mountFile.exists()){
//                Scanner sdcardscanner = new Scanner(mountFile);
//                while (sdcardscanner.hasNext()) {
//                    String line = sdcardscanner.nextLine();
//                    if (line.startsWith("/dev/fuse /storage/sdcard1")) {
//                    	ruta = "/storage/sdcard1";
//                    }
//                }
//            }
//            
//            if(mountFile.exists()){
//                Scanner extcardscanner = new Scanner(mountFile);
//                while (extcardscanner.hasNext()) {
//                    String line = extcardscanner.nextLine();
//                    if (line.startsWith("/dev/fuse /storage/extSdCard")) {
//                    	ruta = "/storage/extSdCard";                       
//                    }
//                }
//            }                                
           
        }catch (Exception e) {
            e.printStackTrace();
        } 
		return ruta;			
	} 
	*/
	
	private void crearArchivo(String ruta, List<ViviendaEntity> viviendas) throws Exception {		
		String fechaActual = Util.getFechaActualToString();
//		SubsistemaSistemaEntrevistas tipo = AppContext.getSubsistema(this.activity);
		for (ViviendaEntity v : viviendas) {
//			String newid=Util.completarCadena(marco.id.toString(), "0", 4, Util.COMPLETAR.IZQUIERDA);
			Conglomerado c = segmentacionService.findConglomeradoById(v.conglome);
			String nombreArchivo = c.getAnho()+"-"+c.getCodigo()+"-"+v.vivienda;
						
			//String storagestate = Environment.getExternalStorageState();
			//File folder = null;
			
			//String rutadirext="";
			//check for SD card
		    /*if (storagestate.equals(Environment.MEDIA_MOUNTED) && !storagestate.equals(Environment.MEDIA_MOUNTED_READ_ONLY)) {
		    	//rutadirext = rutaSdExt();
		    			    	
		    	//File[] externalFilesDirs = Android.App.Application.Context.GetExternalFilesDirs(null);
		    	
		    	//Array.ForEach( externalFilesDirs, efd => Log.Debug("ESH", "Path: {0} - Mount State: {1}", efd.AbsolutePath, Android.OS.Environment.GetStorageState(efd)));
		    	
		    	//crearDirectorio(rutadirext+ "/Android/data/test_enaho/");
		    	
		    	//folder = new File(rutadirext + "/","test_enaho");
		    }*/
			
			//odei mes periodo conglomerado
			String rutadir = null;
			if (opcion!=null && opcion.equals("200")) 
				rutadir = Configuracion.RUTA_BASE+"backups/0200parcial/";
			
			if (opcion!=null && opcion.equals("600")) 
				rutadir = Configuracion.RUTA_BASE+"backups/0600parcial/";
			
			if (opcion!=null && opcion.equals("01A")) 
				rutadir = Configuracion.RUTA_BASE+"backups/01Aparcial/";
			
			if (opcion!=null && opcion.equals("all")) {
				rutadir = Configuracion.RUTA_BASE+"backups/";
				rutadir+= c.getOdei().getCodigo()+ "/";
				crearDirectorio(rutadir);
				rutadir+= c.getMes().getCodigo()+ "/";
				crearDirectorio(rutadir);
				rutadir+= c.getPeriodo().getCodigo()+ "/";
				crearDirectorio(rutadir);
				rutadir+= c.getCodigo()+ "/";
				crearDirectorio(rutadir);			
			}
			//String carpeta = ruta + "/"+c.getAnho()+"_"+c.getMes()+"_"+c.getPeriodo();
			//String carpeta = ruta;
			String carpeta = rutadir;
			File xmlregistros = new File(carpeta+"/"+ nombreArchivo +".xml");			
			if (xmlregistros.exists()) {
				xmlregistros.delete();
			}
			xmlregistros.createNewFile();
			XMLWriter.getInstance().deleteObservers();
			XMLWriter.getInstance().addObserver(this);
			
			/////////////////////////////////////////////////////////////////////////////////////
			
			List<XMLObject> xmlobjects = new ArrayList<XMLObject>();
			
			//NOTA: Cada tabla exportada debe aparecer en DataXmlCampoService.cargarDataXML()
			
			//TABLA VIVIENDA
			v.fecenv = fechaActual;
				
			////////////  ENAHO01 ////////////////////////////			
			for(EnahoVivienda e : EnahoVivienda.values()) {
				registrarParaExportar2(xmlobjects, e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(), fechaActual, e.getTabla().getListaParaExportar(v,this));
			}
									
			for(EnahoHogar e : EnahoHogar.values()) {
				registrarParaExportar2(xmlobjects, e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(), fechaActual, e.getTabla().getListaParaExportar(v,this));
			}			
			
			//ENAHO01 (Hasta Cap200)
			for(EnahoHogar01 e : EnahoHogar01.values()) {
				registrarParaExportar2(xmlobjects, e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(), fechaActual, e.getTabla().getListaParaExportar(v,this));
				if(e==EnahoHogar01.CAP_200)
					break;
			}
	
			if (opcion.equals("all") || opcion.equals("600")) {
				
				//ENAHO01 (Después de Cap200)
				EnahoHogar01[] valores = EnahoHogar01.values();
				for(int i=EnahoHogar01.CAP_200.ordinal()+1; i<valores.length; i++) {
					EnahoHogar01 e = valores[i];
					registrarParaExportar2(xmlobjects, e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(), fechaActual, e.getTabla().getListaParaExportar(v,this));
				}
				
			}
			
			if (opcion.equals("all") || opcion.equals("01A")) {
				//ENAHO01A
				for(EnahoHogar01A e : EnahoHogar01A.values()) {
					registrarParaExportar2(xmlobjects, e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(), fechaActual, e.getTabla().getListaParaExportar(v,this));
				}
			}
			
			if (opcion.equals("all")) {
				//ENAHO01B
				for(EnahoHogar01B e : EnahoHogar01B.values()) {
					registrarParaExportar2(xmlobjects, e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(), fechaActual, e.getTabla().getListaParaExportar(v,this));
				}
			}
			
			if (opcion.equals("all")|| opcion.equals("01A")) {					
				//ENAHO02
				for(EnahoHogar02 e : EnahoHogar02.values()) {
					registrarParaExportar2(xmlobjects, e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(), fechaActual, e.getTabla().getListaParaExportar(v,this));
				}
							
				//ENAHO04
				for(EnahoHogar04 e : EnahoHogar04.values()) {
					registrarParaExportar2(xmlobjects, e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(), fechaActual, e.getTabla().getListaParaExportar(v,this));
				}
				
			//LOG CAPTURA GPS
//					registrarParaExportar(xmlobjects, LOG_CAPTURA_GPS.class, HogarDao.T_CAPTURA_GPS , fechaActual, hogarService.findCapturaGpsByVivienda(v));				
//					registrarParaExportar(xmlobjects, MensajesEntity.class, MarcoDAO.T_MENSAJES , fechaActual, marcoService.findMensajes() );
			}
			///////////////////////////////////////
						
			
			Atributo at1 = new Atributo("VERSION_APK", App.getInstance().getVersion(this.activity));			
			Atributo at2 = new Atributo("MODO", AppContext.geModoLogueo(this.activity).ordinal()+"");
			Atributo at3 = new Atributo("SUBSISTEMA", Preferencias.getSubsistema(this.activity).ordinal()+"");
			Atributo at4 = new Atributo("USUARIO", AppContext.getNombreUsuarioLogueado());
			
			XMLObject xmlObjectsArray[] = new XMLObject[xmlobjects.size()];
			xmlobjects.toArray(xmlObjectsArray);
					
			XMLWriter.getInstance().putBeans(xmlregistros, this.activity.getResources()
					.getString(R.string.app_name), new Atributo[]{at1,at2,at3,at4}					
					,xmlObjectsArray
			);
			String rutaZip = xmlregistros.getAbsolutePath().replace("xml", "zip");
			Boolean agregar = true;
			for(String item : archivosEportados) {
			   if(item.equals(rutaZip)) {
			      agregar = false;
				  break;
			   }
			}
			if (agregar) archivosEportados.add(rutaZip);
			Log.d("rutaZip : ", rutaZip);
			Util.zip(rutaZip, xmlregistros);
//			Util.zipEncriptado("CLAVEmuyDIFICIL123", rutaZip, xmlregistros);
			xmlregistros.delete();
		}
		
	}
	
	/*	
	private <T extends Entity> void registrarParaExportar(List<XMLObject> xmlobjects, Class<T> clase, String nombreTabla, String fechaActual, List<T> lista) {
		for (T e: lista) {
			e.fecenv = fechaActual;
		}
		xmlobjects.add(new XMLObject(nombreTabla, clase, lista));
	}*/
	
	private void registrarParaExportar2(List<XMLObject> xmlobjects, Class<? extends Entity> clase, String nombreTabla, String fechaActual, List<? extends Entity> lista) {
		for (Entity e: lista) {
			e.fecenv = fechaActual;
		}
		xmlobjects.add(new XMLObject(nombreTabla, clase, lista));
	}


	private void escribirXML() throws Exception {
		try {			
          crearArchivo(this.rutaArchivo, viviendas);
      } catch (FileNotFoundException e) {
      	Log.e(this.getClass().toString(),e.getMessage(), e);
      	throw new Exception("El archivo no pudo ser encontrado.");
		} catch (IOException e) {
			throw new Exception("El archivo no pudo ser leido.");
		} catch (IllegalArgumentException e) {
			Log.e(this.getClass().toString(),e.getMessage(), e);
			throw new Exception("No se pudo cargar los datos en la Base de Datos.");
		} catch (IllegalAccessException e) {
			Log.e(this.getClass().toString(),e.getMessage(), e);
		} finally {
      }
	}		

	@Override
	public void onCancel() {
	}

	@Override
	public void onAccept() {
	}

	@Override
	public void update(Observable observable, Object data) {
		if (data == null) {
			return;
		}
		XMLObject.BeansProcesados procesado = (BeansProcesados) data;
		this.cantidadEscribir = procesado.getTotal();
		this.cantidadEscrito = procesado.getProcesado();
//		calcularPorcentajeProcesado();
		if(pDialog != null && pDialog.isShowing()) {
			pDialog.setMax(this.cantidadEscribir);
		}
		publishProgress(String.valueOf(this.cantidadEscrito));
	}
	
	/*
	private void calcularPorcentajeProcesado() {
		int cantidadProcesado = 0;
		if (cantidadEscribir == cantidadEscrito) {
			cantidadProcesado = 100;
		} else {
			cantidadProcesado += (cantidadEscrito*100)/cantidadEscribir;
		}		
		publishProgress(String.valueOf(cantidadProcesado));
	}
	 */
	
	public void setViviendas(List<ViviendaEntity> viviendas) {
		this.viviendas = viviendas;
	}

	public List<String> getArchivosEportados() {
		return archivosEportados;
	}

	public void setArchivosEportados(List<String> archivosEportados) {
		this.archivosEportados = archivosEportados;
	}

	public HogarService getHogarService() {
		return hogarService;
	}

	public ViviendaService getViviendaService() {
		return viviendaService;
	}

	public Enaho01Service getEnaho01Service() {
		return enaho01Service;
	}

	public Enaho01AService getEnaho01AService() {
		return enaho01AService;
	}
	public Enaho01BService getEnaho01BService() {
		return enaho01BService;
	}

	public Enaho02Service getEnaho02Service() {
		return enaho02Service;
	}

	public Enaho04Service getEnaho04Service() {
		return enaho04Service;
	}

	public ExportacionListener getListener() {
		return listener;
	}

	public void setListener(ExportacionListener listener) {
		this.listener = listener;
	}	
	
	
}
