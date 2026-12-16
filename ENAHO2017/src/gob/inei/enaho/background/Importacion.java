package gob.inei.enaho.background;

import gob.inei.dnce.components.DialogComponent;
import gob.inei.dnce.components.Entity;
import gob.inei.dnce.dao.xml.XMLObject;
import gob.inei.dnce.dao.xml.XMLObject.BeansProcesados;
import gob.inei.dnce.dao.xml.XMLReader;
import gob.inei.dnce.interfaces.Respondible;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dao.Enaho01Dao;
import gob.inei.enaho.dao.HogarDao;
import gob.inei.enaho.dao.MarcoDAO;
import gob.inei.enaho.dao.ParameterDAO;
import gob.inei.enaho.dao.SegmentacionDAO;
import gob.inei.enaho.dao.UbigeoDAO;
import gob.inei.enaho.dao.UsuarioDAO;
import gob.inei.enaho.dao.mapping.EnahoHogar;
import gob.inei.enaho.dao.mapping.EnahoHogar01;
import gob.inei.enaho.dao.mapping.EnahoHogar01A;
import gob.inei.enaho.dao.mapping.EnahoHogar01B;
import gob.inei.enaho.dao.mapping.EnahoHogar02;
import gob.inei.enaho.dao.mapping.EnahoHogar04;
import gob.inei.enaho.dao.mapping.EnahoVivienda;
import gob.inei.enaho.model.entity.Cap100PanelEntity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.DistEntity;
import gob.inei.enaho.model.entity.DptoEntity;
import gob.inei.enaho.model.entity.ParameterEntity;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.model.entity.PersonalEntity;
import gob.inei.enaho.model.entity.PrecioExtremoEntity;
import gob.inei.enaho.model.entity.ProvEntity;
import gob.inei.enaho.model.entity.UbigeoEntity;
import gob.inei.enaho.model.entity.UsuarioEntity;
import gob.inei.enaho.model.entity.ViviendaMarcoEntity;
import gob.inei.enaho.model.entity.ViviendaReemplazoEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.ParameterService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho.service.UsuarioService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

import org.xmlpull.v1.XmlPullParserException;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.res.Resources.NotFoundException;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.AsyncTask;
import android.util.Log;

public class Importacion extends AsyncTask<String, String, String> implements
		Respondible, Observer {

	private final String TAG = getClass().getSimpleName();
	private Activity activity;
	private ProgressDialog pDialog;
	private List<UsuarioEntity> usuarios;
	private List<UbigeoEntity> ubigeos;
	//private ArrayList<SegmentacionEntity> segmentaciones;
	private List<ParameterEntity> parameters;
	private List<ConglomeradoEntity> conglomerados;
	private List<ViviendaMarcoEntity> viviendasMarco;
	private List<PersonaPanelEntity> personasPanel;
	private List<Cap100PanelEntity> caps100Panel;
	private String extensionArchivo;
	private List<String> hogares;
	//private MarcoService marcoService;
	//private ParameterService parameterService;
	//private UsuarioService usuarioService;
	//private SegmentacionService segmentacionService;
	private String msg;
	private String titulo;
	private List<File> archivos;
	private int cantidadCargar;
	private int cantidadCargado;
	
	private boolean recargarComboConglomerado;
	
	private UbigeoService ubigeoService = AppContext.getServices().getUbigeoService();	
	public HogarService hogarService = AppContext.getServices().getHogarService();

	public Importacion(Activity activity, String titulo) {
		super();
		this.activity = activity;
		this.titulo = titulo;
		this.recargarComboConglomerado = true;
	}

	public List<File> getArchivos() {
		return archivos;
	}

	public void setArchivos(List<File> archivos) {
		this.archivos = archivos;
	}

	protected void onPreExecute() {
		super.onPreExecute();
		pDialog = new ProgressDialog(this.activity);
		pDialog.setMessage(titulo + " Por favor espere...");
		pDialog.setIndeterminate(false);
		pDialog.setCancelable(false);
		pDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
		pDialog.setCancelable(false);
		pDialog.show();
	}

	protected String doInBackground(String... args) {
		try {
			procesarXML();
			msg = "Importación completada correctamente.";
		} catch (NullPointerException e) {
			Log.e(this.getClass().toString(), e.getMessage(), e);
//			e.printStackTrace();
			msg = "Error de ausencia de datos.";
		} catch (SQLException e) {
			Log.e(this.getClass().toString(), e.getMessage(), e);
			msg = e.getMessage();
		} catch (Exception e) {
			Log.e(this.getClass().toString(), e.getMessage(), e);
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
//		pDialog.dismiss();
//		this.activity.runOnUiThread(new Runnable() {
//			public void run() {
//				DialogComponent dlg = new DialogComponent(activity,
//						Importacion.this, DialogComponent.TIPO_DIALOGO.NEUTRAL,
//						titulo, msg);
//				dlg.showDialog();
//			}
//		});
		
	    if(pDialog != null && pDialog.isShowing()) {
	        try { pDialog.dismiss(); } catch(Exception e) {}
	    }
	    if(activity != null && !activity.isFinishing()) {
	        this.activity.runOnUiThread(new Runnable() {
	            public void run() {
	                DialogComponent dlg = new DialogComponent(activity,
	                        Importacion.this, DialogComponent.TIPO_DIALOGO.NEUTRAL,
	                        titulo, msg);
	                dlg.showDialog();
	            }
	        });
	    }
	}

	private void grabarObjetos(Importador imp) throws SQLException {
		boolean flag = true;
		SQLiteDatabase dbTX = getMarcoService().startTX();
		try {
//			if (viviendas != null) {
//				if ("cfg".equals(extensionArchivo)) {
//					for (Vivienda b : viviendas) {
//						if (!getMarcoService().save(b, dbTX)) {
//							flag = false;
//							break;
//						}
//						cantidadCargado += 1;
//						calcularPorcentajeProcesado();
//					}
//				}
//			}		
						
			if(conglomerados!=null && !conglomerados.isEmpty()) {
				//@Observacion Se descartó porque César Lara explicó que para realizar una traslado se necesita cargar la muestra nueva y antigua al mismo tiempo			
				//LIMPIANDO las tablas Conglomerado, Vivienda_Marco y Vivienda_Reemplazo antes de importar
				//getMarcoService().eliminarMarco(dbTX);
				
				String nombreArchivo = imp.getXml().getName();
				
				String buscar = "Mes_";
				int  i = nombreArchivo.indexOf(buscar) + buscar.length();
				String mes = (String) nombreArchivo.subSequence(i,i+2);
				
				buscar = "Odei_";
				i = nombreArchivo.indexOf(buscar) + buscar.length();
				String odei = (String) nombreArchivo.subSequence(i,i+2);
				
				getMarcoService().desactivarMarco(dbTX,odei,mes);
			}					
			
			if (flag) {
				if (conglomerados != null) {
					Log.d(TAG, "Grabando ConglomeradoEntity");
					for (ConglomeradoEntity b : conglomerados) {
						if (!getSegmentacionService().saveOrUpdate(dbTX, b)) {
							flag = false;
							break;
						}
						cantidadCargado += 1;
						calcularPorcentajeProcesado();
					}
				}
			}			
			if (flag) {
				if (viviendasMarco != null) {
					Log.d(TAG, "Grabando ViviendaMarcoEntity");										
					for (ViviendaMarcoEntity b : viviendasMarco) {
						if(b.activo==null)
							b.activo = 1;
							
						if (!getMarcoService().saveOrUpdate(dbTX, b)) {
							flag = false;
							break;
						}
						cantidadCargado += 1;
						calcularPorcentajeProcesado();
					}
				}
			}			
			if (flag) {
				if (parameters != null) {
					Log.d(TAG, "Grabando ParameterEntity");
					for (ParameterEntity b : parameters) {
						if (!getParameterService().saveOrUpdate(b, dbTX)) {
							flag = false;
							break;
						}
						cantidadCargado += 1;
						calcularPorcentajeProcesado();
					}
				}
			}
			if (flag) {
				if (usuarios != null) {
					Log.d(TAG, "Grabando UsuarioEntity");
					for (UsuarioEntity b : usuarios) {
						if (!getUsuarioService().saveOrUpdate(b, dbTX)) {
							flag = false;
							break;
						}
						cantidadCargado += 1;
						calcularPorcentajeProcesado();
					}
				}
			}
			if (flag) {
				if (personasPanel != null) {
					Log.d(TAG, "Grabando PersonaPanelEntity");
					for (PersonaPanelEntity p : personasPanel) {
						if (!hogarService.saveOrUpdate(p, dbTX)) {
							flag = false;
							break;
						}
						cantidadCargado += 1;
						calcularPorcentajeProcesado();
					}
				}
			}
			if (flag) {
				if (caps100Panel != null) {
					Log.d(TAG, "Grabando Cap100PanelEntity");
					for (Cap100PanelEntity c : caps100Panel) {
						if (!hogarService.saveOrUpdate(c, dbTX)) {
							flag = false;
							break;
						}
						cantidadCargado += 1;
						calcularPorcentajeProcesado();
					}
				}
			}
			if (flag) {
				if (ubigeos != null) {
					Log.d(TAG, "Grabando UbigeoEntity");
					for (UbigeoEntity b : ubigeos) {
						if (!getUbigeoService().saveOrUpdate(b, dbTX)) {
							flag = false;
							break;
						}
						cantidadCargado += 1;
						calcularPorcentajeProcesado();
					}
				}
			}
			/*
			if (flag) {
				if (segmentaciones != null) {
					for (SegmentacionEntity b : segmentaciones) {
						if (!getSegmentacionService().saveOrUpdate(b, dbTX)) {
							flag = false;
							break;
						}
						cantidadCargado += 1;
						calcularPorcentajeProcesado();
					}
				}
			}*/
			
			if(flag)
				flag = imp.grabarObjetos(dbTX);

			if (flag) {
				getMarcoService().commitTX(dbTX);
			}
		} catch (SQLException e) {
			throw new SQLException(e.getMessage());
		} 
		catch (NullPointerException e) {
			//Cae
			//throw new SQLException("Error de ausencia de datos");
			throw e;
		} 
		catch (Exception e) {
			throw new SQLException(e.getMessage());
		} 
		finally {
			getMarcoService().endTX(dbTX);
			if (parameters != null && flag) {
				for (ParameterEntity b : parameters) {
					if (b.parameter.startsWith("V_")) {
						getParameterService().executeQuery(b.value1);
						getParameterService().executeQuery(b.value2);
						getParameterService().executeQuery(b.value3);
					}
				}
			}
		}
	}

	@SuppressLint("DefaultLocale")
	private void procesarXML() throws Exception {
		try {
			File carpetaTemporal = null;
			for (File archivo : archivos) {
//				extensionArchivo = archivo.getName().substring(
//						archivo.getName().length() - 3,
//						archivo.getName().length());
				File xml;
				extensionArchivo = archivo.getName().substring(archivo.getName().length()-3, archivo.getName().length());
				if (extensionArchivo.equals("zip")) {
					extensionArchivo = "xml";
					String rutaCarpeta = archivo.getAbsolutePath().replace(archivo.getName(), "");
					carpetaTemporal = new File(rutaCarpeta+"tmp");
					if (!carpetaTemporal.exists()) {
						carpetaTemporal.mkdirs();
					}
					
					String nombre = archivo.getName().toLowerCase();
					if(nombre.contains("personal")) {
						//ver si se puede descomprimir con clave: usando zip4j del escritorio
						EnahoUtil.unzip4j(archivo.getAbsolutePath(), carpetaTemporal.getAbsolutePath(), "enahotablet");
						//Util.unzip(archivo.getAbsolutePath(), carpetaTemporal.getAbsolutePath());
					}
					else {
//						Util.unzip(archivo.getAbsolutePath(), carpetaTemporal.getAbsolutePath(), "Rena2014-159753-superClave");
						Util.unzip(archivo.getAbsolutePath(), carpetaTemporal.getAbsolutePath());
					}
					
					String rutaXML = carpetaTemporal.getAbsolutePath() + File.separator + archivo.getName().replace("zip", "xml");
					xml = new File(rutaXML);
					if (!xml.exists()) {
						extensionArchivo = "cfg";
						rutaXML = carpetaTemporal.getAbsolutePath() + File.separator + archivo.getName().replace("zip", "cfg");
						xml = new File(rutaXML);
						if (!xml.exists()) {
							throw new Exception("Error al descomprimir archivo.");
						}
					}
				} else {
					xml = archivo;
				}
				
				XMLReader.getInstance().deleteObservers();
				XMLReader.getInstance().addObserver(this);
				
				//////////// FORMA NUEVA //////////////////////////////////
				//ENAHO01
				Importador imp = new Importador(xml);	
				
				//forma larga
//				imp.agregar(ViviendaEntity.class, ViviendaDao.T_VIVIENDA, new Guardar<ViviendaEntity>() {
//					@Override
//					public boolean guardar(ViviendaEntity entity, SQLiteDatabase dbTX) throws Exception {
//							return hogarService.getDao().saveOrUpdate(dbTX, ViviendaDao.T_VIVIENDA, entity, true, null);
//					}
//				},hogares);
				
				//forma corta
				imp.agregar(PersonalEntity.class, "PERSONAL",hogares);
								
				imp.agregar(ViviendaReemplazoEntity.class, HogarDao.T_VIVIENDA_REEMPLAZO,hogares)
				/*
				.setFiltro(new FiltroXML(new String[]{"CONGLOME"}) {
					@Override
					public boolean filtrar(Map<String, String> valores) {
						String c = valores.get("CONGLOME");
						if(c.equals("005015"))
							return true;
						return false;
					}
				})
				*/
				;
				
				imp.agregar(PrecioExtremoEntity.class, HogarDao.T_PRECIO_EXTREMO,hogares);
				
				for(EnahoVivienda e : EnahoVivienda.values()) {
					imp.agregar(e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(),hogares);
				}
				
				for(EnahoHogar e : EnahoHogar.values()) {
					imp.agregar(e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(),hogares);
				}
				
				//ENAHO01
				for(EnahoHogar01 e : EnahoHogar01.values()) {
					imp.agregar(e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(),hogares);
				}				
				
				//ENAHO01A
				for(EnahoHogar01A e : EnahoHogar01A.values()) {
					imp.agregar(e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(),hogares);
				}
					
								
				//ENAHO01B
				for(EnahoHogar01B e : EnahoHogar01B.values()) {
					imp.agregar(e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(),hogares);
				}
				
				//ENAHO02
				for(EnahoHogar02 e : EnahoHogar02.values()) {
					imp.agregar(e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(),hogares);
				}
								
				//ENAHO04
				for(EnahoHogar04 e : EnahoHogar04.values()) {
					imp.agregar(e.getTabla().getEntityClass(), e.getTabla().getNombreTabla(),hogares);
				}
								
				//LOG CANTURA GPS
//				imp.agregar(LOG_CAPTURA_GPS.class, HogarDao.T_CAPTURA_GPS,hogares);

				
				imp.agregar(DptoEntity.class, UbigeoDAO.T_DPTO, new Guardar<DptoEntity>() {
					@Override
					public boolean guardar(DptoEntity entity, SQLiteDatabase dbTX)
							throws Exception {						
						return ubigeoService.saveOrUpdate(entity, dbTX);
					}
				},hogares);
				imp.agregar(ProvEntity.class, UbigeoDAO.T_PROV, new Guardar<ProvEntity>() {
					@Override
					public boolean guardar(ProvEntity entity, SQLiteDatabase dbTX)
							throws Exception {						
						return ubigeoService.saveOrUpdate(entity, dbTX);
					}
				},hogares);
				imp.agregar(DistEntity.class, UbigeoDAO.T_DIST, new Guardar<DistEntity>() {
					@Override
					public boolean guardar(DistEntity entity, SQLiteDatabase dbTX)
							throws Exception {						
						return ubigeoService.saveOrUpdate(entity, dbTX);
					}
				},hogares);
				
				//////////// FORMA ANTIGUA //////////////////////////////////
				crearlistas();				
				XMLReader.getInstance().getBeans(xml, this.activity.getResources().getString(R.string.app_name)
					,new XMLObject(SegmentacionDAO.T_CONGLOMERADO, ConglomeradoEntity.class, conglomerados)
					,new XMLObject(MarcoDAO.T_VIVIENDA_MARCO, ViviendaMarcoEntity.class, viviendasMarco)	
					,new XMLObject(UsuarioDAO.TABLA, UsuarioEntity.class, usuarios)
					//,new XMLObject(UbigeoDAO.T_UBIGEO, UbigeoEntity.class, ubigeos)
					,new XMLObject(ParameterDAO.TABLA, ParameterEntity.class, parameters)
					,new XMLObject(HogarDao.T_PERSONA_PANEL, PersonaPanelEntity.class, personasPanel)
					,new XMLObject(Enaho01Dao.T_CAP100PANEL, Cap100PanelEntity.class, caps100Panel)							
				);
				grabarObjetos(imp);
				limpiarlistas();
							
//				/////////////////////////////////////////////
				
				
			}	
			if (carpetaTemporal != null) {
				if (carpetaTemporal.exists()) {
					Util.deleteRecursive(carpetaTemporal);
				}
			}
		} catch (FileNotFoundException e) {
			Log.e(this.getClass().toString(), e.getMessage(), e);
			throw new Exception("El archivo no pudo ser encontrado.");
		} catch (XmlPullParserException e) {
			Log.e(this.getClass().toString(), e.getMessage(), e);
			throw new Exception("El archivo no pudo ser cargado.");
		} catch (IOException e) {
			throw new Exception("El archivo no pudo ser leido.");
		} catch (IllegalArgumentException e) {
			Log.e(this.getClass().toString(), e.getMessage(), e);
			throw new Exception(
					"No se pudo cargar los datos en la Base de Datos.");
		} catch (IllegalAccessException e) {
			Log.e(this.getClass().toString(), e.getMessage(), e);
		} finally {
		}
	}

	private void crearlistas() {
		usuarios = new ArrayList<UsuarioEntity>();
		ubigeos = new ArrayList<UbigeoEntity>();
		//segmentaciones = new ArrayList<SegmentacionEntity>();
		parameters = new ArrayList<ParameterEntity>();
		conglomerados = new ArrayList<ConglomeradoEntity>();
		viviendasMarco= new ArrayList<ViviendaMarcoEntity>();
		personasPanel= new ArrayList<PersonaPanelEntity>();
		caps100Panel = new ArrayList<Cap100PanelEntity>();
	}

	private void limpiarlistas() {
		usuarios = null;
		ubigeos = null;
		//segmentaciones = null;
		parameters = null;
		conglomerados = null;
		viviendasMarco = null;
	}

	private void calcularPorcentajeProcesado() {
		pDialog.incrementProgressBy(1);		
		publishProgress(String.valueOf(cantidadCargado));		
	}

	@Override
	public void update(Observable observable, Object data) {
		if (data == null) {
			return;
		}
		XMLObject.BeansProcesados procesado = (BeansProcesados) data;
		this.cantidadCargar = procesado.getTotal();
		this.cantidadCargado = procesado.getProcesado();
		calcularPorcentajeProcesado();
		pDialog.setMax(this.cantidadCargar);
		// Log.e(getClass().getSimpleName(), "Beans a leer: [" +
		// this.cantidadCargar + "] " + "[" + this.cantidadCargado + "]");
	}

	
	private MarcoService getMarcoService() {
		return AppContext.getServices().getMarcoService();
	}

	private ParameterService getParameterService() {
		return AppContext.getServices().getParameterService();
	}

	private UsuarioService getUsuarioService() {
		return AppContext.getServices().getUsuarioService();
	}

	private UbigeoService getUbigeoService() {
		return AppContext.getServices().getUbigeoService();
	}

	private SegmentacionService getSegmentacionService() {
		return AppContext.getServices().getSegmentacionService();
	}
	

	@Override
	public void onCancel() {
		// TODO Auto-generated method stub

	}

	//Al aceptar el mensaje luego de la importacion
	@Override
	public void onAccept() {
		if(activity instanceof CuestionarioFragmentActivity) {
			CuestionarioFragmentActivity cfa = (CuestionarioFragmentActivity) activity;
			try {
				cfa.recargarFragmentoMarco(recargarComboConglomerado);
			} catch (java.sql.SQLException e) {
				cfa.manejarExcepcion(e);
			}
		}
	}
	
	public interface Guardar<T extends Entity> {
		boolean guardar(T entity, SQLiteDatabase dbTX) throws Exception;
	}
	
	public class XmlImportar<T extends Entity> 
	implements Guardar<T>
	{
		private List<T> lista;
		private XMLObject xmlobject;
		private Guardar<T> guardar;
		private List<String> hogares;
				
		public XmlImportar(Class<T> clase, String nombreTabla, Guardar<T> guardar,List<String> hogares) {
			this.lista = new ArrayList<T>();
			this.xmlobject = new XMLObject(nombreTabla, clase, lista);
			this.guardar = guardar;
			this.hogares = hogares;
		}
		
		public boolean grabarObjetos(SQLiteDatabase dbTX) throws Exception {
			Guardar<T> guardarLocal = guardar;
			if(guardarLocal==null)
				guardarLocal = this;
			
			Log.d(TAG, "Grabando "+xmlobject.getClase().getName());
			for (T e : lista) {
				if (!guardarLocal.guardar(e, dbTX)) {
					return false;
				}
				cantidadCargado += 1;
				calcularPorcentajeProcesado();
			}			
			return true;
		}

		@Override
		public boolean guardar(T entity, SQLiteDatabase dbTX) throws Exception {
			if(hogares!=null && hogares.size()>0)
				return guardarHogar(entity, dbTX, hogares.toArray(new String[hogares.size()]));
			else
			return guardarHogar(entity,dbTX, null);
			//return guardarHogar(entity,dbTX, new String[]{"4"});
			//return guardarHogar(entity,dbTX, new String[]{"1","2"});
		}
		
		public boolean guardarHogar(T entity, SQLiteDatabase dbTX, String hogares[]) throws Exception {
			if(hogares==null) {
				//GUARDANDO todos los hogares
				return hogarService.getDao().saveOrUpdate(dbTX, xmlobject.getTableName(), entity, true, null);
			}
			else {
				//GUARDANDO solo los hogares indicados
				Field field = entity.getAllFields("hogar");
				if(field!=null) {
					Object valueField = field.get(entity);
					String hog = valueField.toString();
					for(String h : hogares) {
						if(h.equalsIgnoreCase(hog)) {
							return hogarService.getDao().saveOrUpdate(dbTX, xmlobject.getTableName(), entity, true, null);
						}
					}				
				}
			}
			return true;
		}
		
		public void setHogares(List<String> hogares) {
			this.hogares = hogares;			
		}
		
	}
	
	public class Importador {		
		private List<XmlImportar<?>> xmls;
		private final File xml;
		
		public Importador(File xml) {
			this.xmls = new ArrayList<XmlImportar<?>>();
			this.xml = xml;
		}
		
		public File getXml() {
			return xml;
		}
		
		public <T extends Entity> XMLObject agregar(Class<T> clase, String nombreTabla, List<String> hogares) {
			return agregar(clase, nombreTabla, null, hogares);
		}
		
		public <T extends Entity> XMLObject agregar(Class<T> clase, String nombreTabla, Guardar<T> guardar,List<String> hogares) {
			XmlImportar<T> xmlImportar = new XmlImportar<T>(clase, nombreTabla, guardar, hogares); 
			xmls.add(xmlImportar);
			//return this;
			return xmlImportar.xmlobject;
		}
		
		private void cargarListas() throws NotFoundException, Exception {
			int n = xmls.size();
			if(n>0) {
				XMLObject xmlobjects[] = new XMLObject[n];
				int i = 0;
				for (XmlImportar<?> imp : xmls) {
					xmlobjects[i++] = imp.xmlobject;
				}
				
				XMLReader.getInstance().getBeans(
						xml, 
						Importacion.this.activity.getResources().getString(R.string.app_name),
						xmlobjects);
			}
		}
		
		public boolean grabarObjetos(SQLiteDatabase dbTX) throws NotFoundException, Exception {
			cargarListas();
			
			for (XmlImportar<?> imp : xmls) {
				//System.out.println(imp.xmlobject.getTableName());
				//ver
				if(!imp.grabarObjetos(dbTX))
					return false;
			}
			return true;
		}
		
	}

	public List<String> getHogares() {
		return hogares;
	}

	public void setHogares(List<String> hogares) {
		this.hogares = hogares;
	}

	public boolean isRecargarComboConglomerado() {
		return recargarComboConglomerado;
	}

	public void setRecargarComboConglomerado(boolean recargarComboConglomerado) {
		this.recargarComboConglomerado = recargarComboConglomerado;
	}
	
	
	
}
