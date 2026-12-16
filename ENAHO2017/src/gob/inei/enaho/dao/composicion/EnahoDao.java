package gob.inei.enaho.dao.composicion;

import gob.inei.dnce.components.EntityWithoutID;
import gob.inei.dnce.util.MensajeException;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.Contenedor;
import gob.inei.enaho.context.Aplicacion;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dao.Enaho01ADao;
import gob.inei.enaho.dao.Enaho01BDao;
import gob.inei.enaho.dao.Enaho01Dao;
import gob.inei.enaho.dao.Enaho02Dao;
import gob.inei.enaho.dao.Enaho04Dao;
import gob.inei.enaho.dao.HogarDao;
import gob.inei.enaho.dnce.dao.SQLiteWithoutIdDao;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.entity.AbstractVisitaEntity;
import gob.inei.enaho.model.entity.VisitaEncuestadorEntity;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;

import org.json.JSONException;
import org.json.JSONObject;

import util.StringUtil;
import util.android.sqlite.OnSaveOrUpdateListener;
import util.android.sqlite.SQLiteUtil;
import util.date.DateUtil;
import util.form.respuesta.Registro;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorListener;
import android.content.Context;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabase;

public class EnahoDao {
	
	private final SQLiteWithoutIdDao dao;
	private final HogarDao hogarDao;
	
	public EnahoDao(SQLiteWithoutIdDao dao, HogarDao hogarDao) {
		super();
		this.dao = dao;
		this.hogarDao = hogarDao;		
	}
	
	public boolean saveOrUpdateConVisita(
			final String nombreTabla, 
			final EntityWithoutID bean,			
			String[] columnasUpdate,
			final boolean validarVisita
			) throws SQLException {
		
		return dao.saveOrUpdate(nombreTabla,bean,columnasUpdate, false,new OnSaveOrUpdateListener() {
			
			@Override
			public void onAntesUpdate(SQLiteDatabase db, Registro reg)
					throws SQLException {
				
			}
			
			@Override
			public void onAntesInsert(SQLiteDatabase db, Registro reg)
					throws SQLException {
				onAntesInsertarRegistro(db,nombreTabla,reg,validarVisita);				
			}
		});
	}
	
	public void saveOrUpdateConVisita(			
			final String nombreTabla, 
			RegistroImpl reg,
			final boolean validarVisita
			) throws SQLException {
		
		final Contenedor<Integer> cont = new Contenedor<Integer>();
		cont.objeto = -1;
		dao.saveOrUpdate(nombreTabla, reg, new OnSaveOrUpdateListener() {
			
			@Override
			public void onAntesUpdate(SQLiteDatabase db, Registro reg) throws SQLException {
				
			}
			
			@Override
			public void onAntesInsert(SQLiteDatabase db, Registro reg) throws SQLException {
				cont.objeto = onAntesInsertarRegistro(db,nombreTabla,reg,validarVisita);
			}
		});
		
		if(cont.objeto==1) {
			String c = reg.getValorString("CONGLOME");
			String v = reg.getValorString("VIVIENDA");
			String h = reg.getValorString("HOGAR");
			try {
				Context context = Aplicacion.getAplicacion().getBaseContext();
				hogarDao.actualizarResultadoFinalHogar(context,c,v,h);
			} catch (ParseException e) {
				throw new SQLException(e);
			}
		}
	}
	
	private int onAntesInsertarRegistro(SQLiteDatabase db, final String nombreTabla, Registro reg, boolean validarVisita) throws SQLException {
		String c = reg.getValorString("CONGLOME");
		String v = reg.getValorString("VIVIENDA");
		String h = reg.getValorString("HOGAR");
		
		if (AppContext.geModoLogueo(Aplicacion.getAplicacion().getBaseContext())==ModoLogueoSistemaEntrevistas.ENCUESTADOR) {
			
			try {
				//Actualizando Columna Visita del Registro actual
				Integer nVis = hogarDao.getNumeroUltimaVisitaActiva(db,c,v,h);
				if(nVis!=null) {
					String codvis = nVis.toString();
					reg.agregar("VISITA", codvis);				
					
					AbstractVisitaEntity vis = hogarDao.findVisitaEntity(db,c,v,h,codvis);
					
					String tablaVisitas;
					if(Preferencias.getSubsistema(Aplicacion.getAplicacion().getBaseContext())==SubsistemaSistemaEntrevistas.SUPERVISION) {
						tablaVisitas = HogarDao.T_VISITA_SUP;
					}
					else {
						tablaVisitas = HogarDao.T_VISITA_ENC;
					}
								
					if(StringUtil.esVacioONulo(vis.horafin_entre)) {//si ultima visita está abierta
						Date dHoy = new Date();					
						Date dFechaHoraCierreAutomatico = hogarDao.getFechaCierreAutomatico(db, c, v, h, codvis);
											
						//long difMin = DateUtil.getDiferenciaMesesNominales(dFechaUltimoGuardadoDatosNuevos, dHoy);
						if(dHoy.compareTo(dFechaHoraCierreAutomatico)>0) {						
							//Cerrar la visita automaticamente e iniciar otra
													
							//CERRANDO VISITA
							RegistroImpl r = new RegistroImpl();
							r.agregar("CONGLOME", vis.conglome);
							r.agregar("VIVIENDA", vis.vivienda);
							r.agregar("HOGAR", vis.hogar);
							r.agregar("VISITA", vis.visita+"");
							
							r.agregar("CIERRE_AUTOMATICO","1");
							if(StringUtil.esVacioONulo(vis.resultado))
								r.agregar("RESULTADO","2");//resultado incompleto
							String horaCierreAutomatico = DateUtil.dateFormatHora.format(dFechaHoraCierreAutomatico);
							r.agregar("HORAFIN_ENTRE",horaCierreAutomatico);
							r.agregar("DIAFIN_ENTRE",VisitaEncuestadorEntity.calcularDiaFinEntre(vis.horaini_entre,horaCierreAutomatico)+"");
							r.agregar("ACTIVO","1");
							SQLiteUtil.saveOrUpdate(db, tablaVisitas, r, null);
							
							//INICIANDO NUEVA VISITA
							/*
							ve.visita = ve.visita.add(new BigDecimal(1));
							ve.visita_orden = ve.visita_orden.add(new BigDecimal(1));
							ve.cierre_automatico = null;
							ve.inicio_automatico = 1;
							ve.horafin_entre = null;
							ve.fecha_entre = DateUtil.dateFormatFecha.format(dFechaHoraCierreAutomatico);
							ve.horaini_entre = horaCierreAutomatico;
							
							String usuario = AppContext.getNombreUsuarioLogueado();
							String dni = hogarDao.findDNIByUsuarioActivo(db,usuario);
							ve.dni_enc = dni;
							hogarDao.saveOrUpdate(db,HogarDao.T_VISITA_ENC,ve,false,null);
							*/						
							return 1;//Actualizar resultado final de tabla Hogar
						}
						else {				
							RegistroImpl r = new RegistroImpl();
							r.agregar("CONGLOME", c);
							r.agregar("VIVIENDA", v);
							r.agregar("HOGAR", h);
							r.agregar("VISITA", codvis);	
							//Actualizando A_HORAFIN_ENTRE de Campo_Visita_Encuestador
							r.agregar("A_FECFIN_ENTRE", Util.formatoFechaEnaho.format(dHoy));
							
							SQLiteUtil.saveOrUpdate(db, tablaVisitas, r, null);
							//hogarDao.actualizarVisitaEncuestador(r);
						}				
					}
					else {//última visita está cerrada
						if(nombreTabla.equalsIgnoreCase(Enaho01Dao.T_OBSERVACIONES)
						|| nombreTabla.equalsIgnoreCase(Enaho01Dao.T_OTROS_HOGAR)
						|| nombreTabla.equalsIgnoreCase(Enaho01ADao.T_OBSERVACIONES)
						|| nombreTabla.equalsIgnoreCase(Enaho01ADao.T_OTROS_PERSONA)
						|| nombreTabla.equalsIgnoreCase(Enaho01BDao.T_OBSERVACIONES)
						|| nombreTabla.equalsIgnoreCase(Enaho01BDao.T_OTROS)
						|| nombreTabla.equalsIgnoreCase(Enaho02Dao.T_OBSERVACION)
						|| nombreTabla.equalsIgnoreCase(Enaho02Dao.T_OTROS)
						|| nombreTabla.equalsIgnoreCase(Enaho04Dao.T_OBSERVACIONES)
						|| nombreTabla.equalsIgnoreCase(Enaho04Dao.T_OTROS_INGRESOS)
						|| nombreTabla.equalsIgnoreCase(HogarDao.T_HOGAR)
						|| nombreTabla.equalsIgnoreCase(Enaho01Dao.T_TELEFONOS)
						|| hogarDao.existeUltimaVisitaSupervisionIniciada(db,c,v,h)
						|| (nombreTabla.equalsIgnoreCase(Enaho01BDao.T_01B_A) && !StringUtil.esVacioONulo(reg.getValorString("MO_BA")))
						|| (nombreTabla.equalsIgnoreCase(Enaho01BDao.T_01B_C) && !StringUtil.esVacioONulo(reg.getValorString("MO_BC")))
						) {
							
						}
						else {
							if(validarVisita)
								throw new MensajeException("Debe iniciar una visita para poder continuar.");
						}
					}
				}
			} catch (MensajeException e) {
				throw e;
			} catch (Exception e) {
				throw new SQLException(e);					
			}
		}
		else if (AppContext.geModoLogueo(Aplicacion.getAplicacion().getBaseContext())==ModoLogueoSistemaEntrevistas.DIGITADOR) {
			try {				
				guardarLogHogarDigitador(db,c,v,h,nombreTabla,reg);				
			} catch (Exception e) {
				throw new SQLException(e);
			}
		}
		
		return 0;
	}


	private void guardarLogHogarDigitador(SQLiteDatabase db, String c, String v, String h, String nombreTabla, Registro reg) throws Exception {
		final JSONObject json = new JSONObject();
		reg.iterar(new ValorListener() {			
			@Override
			public void onIterarValor(String columna, String valor) throws JSONException {
				if(columna.equalsIgnoreCase("CONGLOME") 
				|| columna.equalsIgnoreCase("VIVIENDA")
				|| columna.equalsIgnoreCase("HOGAR")
				|| columna.equalsIgnoreCase("USUCRE")
				|| columna.equalsIgnoreCase("FECCRE")
				|| columna.equalsIgnoreCase("USUREG")
				|| columna.equalsIgnoreCase("FECREG")
				) {
					
				}
				else {
					json.put(columna,valor);
				}						
			}
		});
		
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", c);
		r.agregar("VIVIENDA", v);
		r.agregar("HOGAR", h);
		r.agregar("TABLA", nombreTabla);
		String j = json.toString();
		r.agregar("JSON", j);
		
		r.agregar("USUCRE", AppContext.getNombreUsuarioLogueado());
		r.agregar("FECCRE", Util.getFechaActualToString());
		
//		r.agregar("USUREG", AppContext.getNombreUsuarioLogueado());			
//		r.agregar("FECREG", Util.getFechaActualToString());
		
		//SQLiteUtil.saveOrUpdate(db,HogarDao.T_LOG_HOGAR_DIGITADOR,r, null);
		try {
			SQLiteUtil.save(db, HogarDao.T_LOG_HOGAR_DIGITADOR, r, null);
		} catch(SQLiteConstraintException e) {
			//Captura Caused by: android.database.sqlite.SQLiteConstraintException: columns CONGLOME, VIVIENDA, HOGAR, TABLA, USUCRE, FECCRE are not unique (code 19)
		}
	}


}
