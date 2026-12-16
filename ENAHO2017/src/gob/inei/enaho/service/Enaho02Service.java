package gob.inei.enaho.service;

import gob.inei.enaho.common.FechaCapituloUtil;
import gob.inei.enaho.dao.Enaho02Dao;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2000;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2000A;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2100;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2200;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2300;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2400;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2500;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2600;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2700;
import gob.inei.enaho.model.entity.CAMPOENA02_DETALLECALCULO;
import gob.inei.enaho.model.entity.CAMPOENA02_FECHAVISITA;
import gob.inei.enaho.model.entity.CAMPOENA02_OBSERVACION;
import gob.inei.enaho.model.entity.CAMPOENA02_OTROS;
import gob.inei.enaho.model.entity.CAMPOENA02_PRODSUBPRO;
import gob.inei.enaho.model.entity.CAMPOENA02_PRODUCTO;
import gob.inei.enaho.model.entity.CAMPOENA02_REPORTE;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap601Entity;
import gob.inei.enaho.model.entity.HojaControl2000;
import gob.inei.enaho.model.entity.ProductoE02_601;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.model.entity.ProductoForestal;
import gob.inei.enaho.model.entity.ProductoPecuario;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.model.entity.CAMPOENA01_FECHAVISITA;  // se agrega 06/07/2024
import android.content.Context;   // se agrega 06/07/2024
import org.json.JSONException;    // se agrega 06/07/2024

import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;
import java.util.List;

import util.StringUtil;
import util.form.respuesta.RegistroImpl;

public class Enaho02Service 
extends AbstractService<Enaho02Dao> {
	
	private HogarService hogarService; //se agrega 06/07/2024
	
	
	public CAMPOENA02_OBSERVACION findObservacionesEntityById(CAMPOENA02_OBSERVACION e) {
		return getDao().findObservacionesEntityById(e);
	}
	
	public void guardarObservaciones(CAMPOENA02_OBSERVACION obs) throws SQLException {
		getDao().guardarObservaciones(obs);
	}
	
	public void guardarCap2000(RegistroImpl reg) throws SQLException {
		getDao().guardarCap2000(reg);		
	}
	
	public void guardarCap2000A(RegistroImpl reg)  throws SQLException{
		// TODO Auto-generated method stub
		getDao().guardarCap2000A(reg);
	}
	
//	public void guardarOrderCap2000A(RegistroImpl reg)  throws SQLException{
//		// TODO Auto-generated method stub
//		getDao().guardarOrderCap2000A(reg);
//	}
	
	public void guardarCap2100(RegistroImpl reg) throws SQLException {
		getDao().guardarCap2100(reg);
	}
	
	public void insertarCalculos(Cap200Entity miembro, String capitulo, String codProd, Integer pregunta, Integer codOp, Double cant, Double valor) throws Exception {
		getDao().insertarCalculos(miembro, capitulo, codProd, pregunta, codOp, cant, valor);
	}
	
	public void insertarCalculos(Cap200Entity miembro, String capitulo, String codprod, Integer pregunta, Integer codOp, Double cantlechedia, Double cantlechemes,Double cantlechesem, Double cantquesodia, Double cantquesomes,Double cantquesosem, Double cantmanteqdia, Double cantmanteqmes,Double cantmanteqsem)   throws Exception {
		getDao().insertarCalculos(miembro, capitulo, codprod, pregunta, codOp, cantlechedia,cantlechemes,cantlechesem,cantquesodia,cantquesomes,cantquesosem,cantmanteqdia,cantmanteqmes,cantmanteqsem);
	}
	
	public void insertarCalculos(Cap200Entity miembro, String capitulo, String codprod, Integer pregunta, Integer codOp, Integer trab, Integer dia, Integer pagodia, Double pespecie)   throws Exception {
		getDao().insertarCalculos(miembro, capitulo, codprod, pregunta, codOp, trab,dia,pagodia,pespecie);
	}
	
	public void deleteCalculos(Cap200Entity miembro, String capitulo, String codProd, Integer pregunta) throws Exception {
		getDao().deleteCalculos(miembro, capitulo, codProd, pregunta);
	}
	
	public void deleteCalculos(Hogar hogar, String codigoPersona, String capitulo, String codProd) throws Exception {
		getDao().deleteCalculos(hogar, codigoPersona, capitulo, codProd);
	}
	
	public void deleteCalculos2600(Cap2000Entity cap2000, String codProd) throws Exception {
		getDao().deleteCalculos2600(cap2000, codProd);
	}
	
	public void updateOrdenCalculos(Hogar hogar, String codigoPersona, String capitulo, Integer icambio) throws Exception {
		getDao().updateOrdenCalculos(hogar, codigoPersona, capitulo, icambio);
	}
	
	public void updateOrdenCalculos2(Hogar hogar, String codigoPersona, String capitulo, Integer icambio) throws Exception {
		getDao().updateOrdenCalculos2(hogar, codigoPersona, capitulo, icambio);
	}
	
	public void updateOrdenCalculos(Hogar hogar, String codigoPersona, String capitulo, Integer nuevoValor, Integer valor) throws Exception {
		getDao().updateOrdenCalculos(hogar, codigoPersona, capitulo, nuevoValor, valor);
	}
	
	public void updateOrdenOtros(Hogar hogar, String codigoPersona, String capitulo, Integer icambio) throws Exception {
		getDao().updateOrdenOtros(hogar, codigoPersona, capitulo, icambio);
	}
	
	public void deleteOtros(Hogar hogar, String codigoPersona, String capitulo, String codProd) throws Exception {
		getDao().deleteOtros(hogar, codigoPersona, capitulo, codProd);
	}
	
	public void limpiarOtros(Cap200Entity miembro) throws Exception {
		getDao().limpiarOtros(miembro);
	}
	
	public List<CAMPOENA02_DETALLECALCULO> findDetalleCalculo(Cap200Entity miembro, String capitulo, String codProd, Integer pregunta) {
		return getDao().findDetalleCalculo(miembro, capitulo, codProd, pregunta);
	}
	
	public void guardarCap2200(RegistroImpl reg) throws SQLException {
		getDao().guardarCap2200(reg);
	}
	
	public void guardarCap2300(RegistroImpl reg) throws SQLException {
		getDao().guardarCap2300(reg);
	}
	
	public void guardarCap2400(RegistroImpl reg) throws SQLException {
		getDao().guardarCap2400(reg);
	}
	
	public void guardarCap2500(RegistroImpl reg) throws SQLException {
		getDao().guardarCap2500(reg);
	}
	
	public void guardarCap2600(RegistroImpl reg) throws SQLException {
		getDao().guardarCap2600(reg);
	}
	
	public void guardarCap2700(RegistroImpl reg) throws SQLException {
		getDao().guardarCap2700(reg);
	}
	
	public void guardarCap2600SubProd(RegistroImpl reg) throws SQLException {
		getDao().guardarCap2600SubProd(reg);
	}
	
	public String findInformanteCap2000(Cap200Entity miembro) throws SQLException {
		return getDao().findInformanteCap2000(miembro);
	}
	
		
	public Cap2000Entity findCap2000Entity(Cap200Entity miembro) {
		return getDao().findCap2000Entity(miembro);
	}
	
	public void limpiar2000(Cap200Entity miembro) throws Exception {
		getDao().limpiar2000(miembro);
	}
	
	public void actualizarP20002C(Cap200Entity miembro) throws Exception {
		getDao().actualizarP20002C(miembro);
	}
	
	public void limpiar2000A(Cap200Entity miembro) throws Exception {
		getDao().limpiar2000A(miembro);
	}
	
	public void limpiarDetalleCalculo(Cap200Entity miembro) throws Exception {
		getDao().limpiarDetalleCalculo(miembro);
	}
	
	public void limpiarFechaVisita(Cap200Entity miembro) throws Exception { 
		getDao().limpiarFechaVisita(miembro);
	}
	
	public void limpiarObservacion(Cap200Entity miembro) throws Exception {
		getDao().limpiarObservacion(miembro);
	}
	
	public void limpiarDetalleCalculoxCap(Cap200Entity miembro, String cap) throws Exception {
		getDao().limpiarDetalleCalculoxCap(miembro, cap);
	}
	
	public void limpiar2100(Cap200Entity miembro) throws Exception {
		getDao().limpiar2100(miembro);
	}
	
	public void limpiar2200(Cap200Entity miembro) throws Exception {
		getDao().limpiar2200(miembro);
	}
	
	public void limpiar2300(Cap200Entity miembro) throws Exception {
		getDao().limpiar2300(miembro);
	}
	
	public void limpiar2400(Cap200Entity miembro) throws Exception {
		getDao().limpiar2400(miembro);
	}
	
	public void limpiar2500(Cap200Entity miembro) throws Exception {
		getDao().limpiar2500(miembro);
	}
	
	public void limpiar2600(Cap200Entity miembro) throws Exception {
		getDao().limpiar2600(miembro);
	}
	
	public void limpiar2700(Cap200Entity miembro) throws Exception {
		getDao().limpiar2700(miembro);
	}
	
	public CAMPOENA02_CAP_2100 findCap2100Entity(Cap200Entity miembro) {
		return getDao().findCap2100Entity(miembro);
	}
	
	public CAMPOENA02_CAP_2200 findCap2200Entity(Cap200Entity miembro) {
		return getDao().findCap2200Entity(miembro);
	}
	
	public String findTotalAlimentoAnimalesCap2100(Cap200Entity miembro) throws SQLException  {
		return getDao().findTotalAlimentoAnimalesCap2100(miembro);
	}
	
	public CAMPOENA02_CAP_2700 findCap2700Entity(Cap200Entity miembro) {
		return getDao().findCap2700Entity(miembro);
	}
	
	
	public RegistroImpl findCap2000AByHogar(Hogar hogar, String p201, String p117, List<String> columnas) throws SQLException {
		return getDao().findCap2000AByHogar(hogar, p201, p117, columnas);
	}
	
	public String findDescripcionSuperficie1ById(Cap200Entity miembro,	String pregunta) throws SQLException {		
		return getDao().findDescripcionSuperficie1ById(miembro,pregunta);
	}
	
	public Cap2000Entity findCap2000(Hogar hogar, String p201) {
		return getDao().findCap2000(hogar,p201);
	}

	public Cap2000Entity findCap2000(Cap200Entity miembro) {
		return getDao().findCap2000(miembro);
	}
	
	public List<CAMPOENA02_FECHAVISITA> findFechaVisitaEntityByVivienda(
			ViviendaEntity v) {
		return getDao().findFechaVisitaEntityByVivienda(v);
	}

//	public List<CAMPOENA02_NOTA> findNotaEntityByVivienda(ViviendaEntity v) {		
//		return getDao().findNotaEntityByVivienda(v);
//	}

	public List<CAMPOENA02_OBSERVACION> findObservacionEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findObservacionEntityByVivienda(v);
	}
	
	public List<CAMPOENA02_DETALLECALCULO> findDetalleCalculoEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findDetalleCalculoEntityByVivienda(v);
	}
	
	public List<ProductoForestal> listaProdForestal(Hogar hogar, String codperso) throws SQLException {
		return getDao().listaProdForestal(hogar, codperso);
	}
	
	public List<ProductoPecuario> listaProdPecuario(Hogar hogar, String codperso) throws SQLException {
		return getDao().listaProdPecuario(hogar, codperso);
	}
	
	public String findSiguienteNumeroCap2300(Hogar hogar, String codperso) throws SQLException {
		return getDao().findSiguienteNumeroCap2300(hogar, codperso);
	}
	
	public String findSiguienteNumeroCap2100(Hogar hogar, String codperso) throws SQLException {
		return getDao().findSiguienteNumeroCap2100(hogar, codperso);
	}
	
	public String findSiguienteNumeroCap2200(Hogar hogar, String codperso) throws SQLException {
		return getDao().findSiguienteNumeroCap2200(hogar, codperso);
	}
	
	public String findSiguienteNumeroCap2500(Hogar hogar, String codperso) throws SQLException {
		return getDao().findSiguienteNumeroCap2500(hogar, codperso);
	}
	
	public List<CAMPOENA02_CAP_2300> findValorCap2300Producto(Hogar hogar, String codperso, String codigo) throws SQLException {
		return getDao().findValorCap2300Producto(hogar, codperso, codigo);
	}
	
	public List<CAMPOENA02_CAP_2100> findValorCap2100Producto(Hogar hogar, String codperso, String codigo) throws SQLException {
		return getDao().findValorCap2100Producto(hogar, codperso, codigo);
	}
	
	public List<CAMPOENA02_CAP_2200> findValorCap2200Producto(Hogar hogar, String codperso, String codigo) throws SQLException {
		return getDao().findValorCap2200Producto(hogar, codperso, codigo);
	}
	
	public List<CAMPOENA02_CAP_2500> findValorCap2500Producto(Hogar hogar, String codperso, String codigo) throws SQLException {
		return getDao().findValorCap2500Producto(hogar, codperso, codigo);
	}
	
	public List<CAMPOENA02_PRODUCTO> listaProductos() throws SQLException {
		return getDao().listaProductos();
	}
	
	public List<CAMPOENA02_PRODUCTO> listaProductosAgricola() throws SQLException {
		return getDao().listaProductosAgricola();
	}
	
	public List<CAMPOENA02_PRODUCTO> listaSubProductosAgricola() throws SQLException {
		return getDao().listaSubProductosAgricola();
	}
	
	public List<CAMPOENA02_PRODUCTO> listaProductosPecuario() throws SQLException {
		return getDao().listaProductosPecuario();
	}
	
	public List<CAMPOENA02_CAP_2500> listaProductosPecuarios2500(Cap2000Entity cap2000)  {
		return getDao().listaProductosPecuarios2500(cap2000);
	}
	
	public List<CAMPOENA02_PRODUCTO> listasubProductosPecuarios() throws SQLException  {
		return getDao().listasubProductosPecuarios();
	}
	
	

	public List<CAMPOENA02_CAP_2000> findCap2000EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap2000EntityByVivienda(v);
	}

	public List<CAMPOENA02_CAP_2000A> findCap2000AEntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap2000AEntityByVivienda(v);
	}

	public List<CAMPOENA02_CAP_2100> findCap2100EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap2100EntityByVivienda(v);
	}
	
	public List<CAMPOENA02_CAP_2200> findCap2200EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap2200EntityByVivienda(v);
	}

	public List<CAMPOENA02_CAP_2300> findCap2300EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap2300EntityByVivienda(v);
	}


	public List<CAMPOENA02_CAP_2400> findCap2400EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap2400EntityByVivienda(v);
	}

	public List<CAMPOENA02_CAP_2500> findCap2500EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap2500EntityByVivienda(v);
	}
	
	
	public List<CAMPOENA02_CAP_2700> findCap2700EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap2700EntityByVivienda(v);
	}

	public List<CAMPOENA02_CAP_2600> findCap2600EntityByVivienda(
			ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findCap2600EntityByVivienda(v);
	}
	
	public List<CAMPOENA02_PRODSUBPRO> findCap2600SubProductoEntityByVivienda(
			ViviendaEntity v) {
		return getDao().findCap2600SubProductoEntityByVivienda(v);
	}
	

	public List<CAMPOENA02_OTROS> findOtrosEntityByVivienda(ViviendaEntity v) {
		// TODO Auto-generated method stub
		return getDao().findOtrosEntityByVivienda(v);
	}
	
	public void EliminarCap2000(Cap200Entity miembro) throws Exception {
		getDao().EliminarCap2000(miembro);
	}
	
	public void EliminarCap2000APropia(Cap200Entity miembro) throws Exception {
		getDao().EliminarCap2000APropia(miembro);
	}
	
	public void EliminarCap2000ANoPropia(Cap200Entity miembro) throws Exception {
		getDao().EliminarCap2000ANoPropia(miembro);
	}

	public void eliminarCap2000APersonaHogar(Hogar hogar, String codigoPersona,	String p2005a)  throws Exception {
		// TODO Auto-generated method stub
		getDao().eliminarCap2000APersonaHogar(hogar,codigoPersona, p2005a);
	}
	public void eliminarCap2100PersonaHogar(Hogar hogar, String codigoPersona,	String p2005a)  throws Exception {
		// TODO Auto-generated method stub
		getDao().eliminarCap2100PersonaHogar(hogar,codigoPersona, p2005a);
	}
	
	public void updateOrdenarCap2100PersonaHogar(Hogar hogar, String codigoPersona, Integer cambio)  throws Exception {
		// TODO Auto-generated method stub
		getDao().updateOrdenarCap2100PersonaHogar(hogar,codigoPersona, cambio);
	}
	
	public void updateOrdenarCap2200PersonaHogar(Hogar hogar, String codigoPersona, Integer cambio)  throws Exception {
		// TODO Auto-generated method stub
		getDao().updateOrdenarCap2200PersonaHogar(hogar,codigoPersona, cambio);
	}
	
	public void updateOrdenarCap2300PersonaHogar(Hogar hogar, String codigoPersona, Integer cambio)  throws Exception {
		// TODO Auto-generated method stub
		getDao().updateOrdenarCap2300PersonaHogar(hogar,codigoPersona, cambio);
	}
	
	public void updateOrdenarCap2500PersonaHogar(Hogar hogar, String codigoPersona, Integer cambio)  throws Exception {
		// TODO Auto-generated method stub
		getDao().updateOrdenarCap2500PersonaHogar(hogar,codigoPersona, cambio);
	}
	
	
	
	public void updateOrdenarCap2600PersonaHogar(Hogar hogar, String codigoPersona, Integer cambio)  throws Exception {
		// TODO Auto-generated method stub
		getDao().updateOrdenarCap2600PersonaHogar(hogar,codigoPersona, cambio);
	}
	
	public void updateOrdenarCap2600PersonaHogar(Hogar hogar, String codigoPersona, Integer nuevoValor, Integer valor)  throws Exception {
		// TODO Auto-generated method stub
		getDao().updateOrdenarCap2600PersonaHogar(hogar,codigoPersona, nuevoValor, valor);
	}
	
	public void eliminarCap2600Producto(Cap2000Entity cap2000, String p2600a)  throws Exception {
		// TODO Auto-generated method stub
		getDao().eliminarCap2600Producto(cap2000,p2600a);
	}
	
	public void eliminarCap2600ProductoByPersona(Cap2000Entity cap2000)  throws Exception {
		// TODO Auto-generated method stub
		getDao().eliminarCap2600ProductoByPersona(cap2000);
	}
	
	public void eliminarCap2600ProductoByProducto(Cap2000Entity cap2000,String codprod)  throws Exception {
		// TODO Auto-generated method stub
		getDao().eliminarCap2600ProductoByProducto(cap2000,codprod);
	}
	
	public void eliminarCap2600SubProducto(Cap2000Entity cap2000)  throws Exception {
		// TODO Auto-generated method stub
		getDao().eliminarCap2600SubProducto(cap2000);
	}
	
	
	
	
	public void eliminarCap2200PersonaHogar(Hogar hogar, String codigoPersona,	String p2005a)  throws Exception {
		// TODO Auto-generated method stub
		getDao().eliminarCap2200PersonaHogar(hogar,codigoPersona, p2005a);
	}
	public void eliminarCap2300PersonaHogar(Hogar hogar, String codigoPersona,	String p2005a)  throws Exception {
		// TODO Auto-generated method stub
		getDao().eliminarCap2300PersonaHogar(hogar,codigoPersona, p2005a);
	}
	public void eliminarCap2500PersonaHogar(Hogar hogar, String codigoPersona,	String p2005a)  throws Exception {
		// TODO Auto-generated method stub
		getDao().eliminarCap2500PersonaHogar(hogar,codigoPersona, p2005a);
	}
	public void eliminarCap2600PersonaHogar(Hogar hogar, String codigoPersona,	String p2005a)  throws Exception {
		// TODO Auto-generated method stub
		getDao().eliminarCap2600PersonaHogar(hogar,codigoPersona, p2005a);
	}
	
	public String findSiguienteNumeroPersonaCap2000A(Hogar hogar, String codperso) throws SQLException {
		return getDao().findSiguienteNumeroPersonaCap2000A(hogar,codperso);
	}
	
	public Integer findMaxNumeroPersonaCap2000A(Hogar hogar, String codperso) throws SQLException {
		return getDao().findMaxNumeroPersonaCap2000A(hogar,codperso);
	}
	
	public Integer findMaxNumeroPersonaCap2100(Hogar hogar, String codperso) throws SQLException {
		return getDao().findMaxNumeroPersonaCap2100(hogar,codperso);
	}
	
	public Integer findMaxNumeroPersonaCap2200(Hogar hogar, String codperso) throws SQLException {
		return getDao().findMaxNumeroPersonaCap2200(hogar,codperso);
	}
	
	public Integer findMaxNumeroPersonaCap2300(Hogar hogar, String codperso) throws SQLException {
		return getDao().findMaxNumeroPersonaCap2300(hogar,codperso);
	}
	
	public Integer findMaxNumeroPersonaCap2500(Hogar hogar, String codperso) throws SQLException {
		return getDao().findMaxNumeroPersonaCap2500(hogar,codperso);
	}
	
	public Integer findMaxNumeroPersonaCap2600(Hogar hogar, String codperso) throws SQLException {
		return getDao().findMaxNumeroPersonaCap2600(hogar,codperso);
	}
	
	public Integer countPersonaCap2600(Hogar hogar, String codperso) throws SQLException {
		return getDao().countPersonaCap2600(hogar,codperso);
	}
	
	public Boolean findPersonaCap2600ById(Hogar hogar, String codperso, Integer id) throws SQLException {
		return getDao().findPersonaCap2600ById(hogar,codperso, id);
	}
	
	public Integer CountPersonaCap2000A(Cap200Entity miembro) throws SQLException {
		return getDao().CountPersonaCap2000A(miembro);
	}
	
	public String findNumeroCambioPersonaCap2000A(Hogar hogar,String codperso, String parcela) throws SQLException {
		return getDao().findNumeroCambioPersonaCap2000A(hogar, codperso, parcela);
	}
	
	public void updateOrdenarPersonaCap2000A(Hogar hogar, String codperso, Integer cambio) throws SQLException {
		getDao().updateOrdenarPersonaCap2000A(hogar, codperso, cambio);
	}
	
	public void updateOrdenarDeletePersonaCap2000A(Hogar hogar, String codperso, Integer cambio) throws SQLException {
		getDao().updateOrdenarDeletePersonaCap2000A(hogar, codperso, cambio);
	}
	
	
	public String findSiguienteNumeroPersonaCap2100(Hogar hogar, String codperso) throws SQLException {
		return getDao().findSiguienteNumeroPersonaCap2100(hogar,codperso);
	}
	
	public String findSiguienteNumeroPersonaCap2200(Hogar hogar, String codperso) throws SQLException {
		return getDao().findSiguienteNumeroPersonaCap2200(hogar,codperso);
	}
	
	public String findSiguienteNumeroProductoCap2600(Cap2000Entity cap2000) throws SQLException {
		return getDao().findSiguienteNumeroProductoCap2600(cap2000);
	}
	
	public List<CAMPOENA02_CAP_2000A> findCap2000APersonaEntity(Hogar hogar) {
		return getDao().findCap2000APersonaEntity(hogar);
	}
	
	public List<CAMPOENA02_CAP_2000A> findCap2000APersonaEntity(Hogar hogar,  String codPerso) {
		return getDao().findCap2000APersonaEntity(hogar, codPerso);
	}
	
	public double SumaHecPropiaCap2000APersonaEntity(Hogar hogar,  String codPerso) throws SQLException {
		return getDao().SumaHecPropiaCap2000APersonaEntity(hogar, codPerso);
	}
	
	public double SumaHecNoPropiaCap2000APersonaEntity(Hogar hogar,  String codPerso) throws SQLException {
		return getDao().SumaHecNoPropiaCap2000APersonaEntity(hogar, codPerso);
	}
	
	public Integer EstadoIncompletoCap2000APersonaEntity(Hogar hogar,  String codPerso) throws SQLException {
		return getDao().EstadoIncompletoCap2000APersonaEntity(hogar, codPerso);
	}
	
	public Integer EstadoIncompletoCap2100PersonaEntity(Hogar hogar,  String codPerso) throws SQLException {
		return getDao().EstadoIncompletoCap2100PersonaEntity(hogar, codPerso);
	}
	
	public Integer EstadoIncompletoCap2200PersonaEntity(Hogar hogar,  String codPerso) throws SQLException {
		return getDao().EstadoIncompletoCap2200PersonaEntity(hogar, codPerso);
	}
	
	public Integer EstadoIncompletoCap2300PersonaEntity(Hogar hogar,  String codPerso) throws SQLException {
		return getDao().EstadoIncompletoCap2300PersonaEntity(hogar, codPerso);
	}
	
	public Integer EstadoIncompletoCap2500PersonaEntity(Hogar hogar,  String codPerso) throws SQLException {
		return getDao().EstadoIncompletoCap2500PersonaEntity(hogar, codPerso);
	}
	
	public Integer EstadoIncompletoCap2600PersonaEntity(Hogar hogar,  String codPerso) throws SQLException {
		return getDao().EstadoIncompletoCap2600PersonaEntity(hogar, codPerso);
	}
	
	public List<CAMPOENA02_CAP_2100> findCap2100PersonaEntity(Hogar hogar, String codPerso) {
		return getDao().findCap2100PersonaEntity(hogar, codPerso);
	}
	
	public List<CAMPOENA02_REPORTE> findCapReporteEntity(Hogar hogar, String codPerso) throws SQLException {
		return getDao().findCapReporteEntity(hogar, codPerso);
	}
	
	public List<CAMPOENA02_CAP_2200> findCap2200PersonaEntity(Hogar hogar, String codPerso) {
		return getDao().findCap2200PersonaEntity(hogar, codPerso);
	}
	
	public List<CAMPOENA02_CAP_2300> findCap2300PersonaEntity(Hogar hogar) {
		return getDao().findCap2300PersonaEntity(hogar);
	}
	
	public List<CAMPOENA02_CAP_2500> findCap2500PersonaEntity(Hogar hogar) {
		return getDao().findCap2500PersonaEntity(hogar);
	}
	
	public List<CAMPOENA02_CAP_2500> findCap2500CodPerso(Hogar hogar, String codPerso) {
		return getDao().findCap2500CodPerso(hogar, codPerso);
	}
	
	public List<CAMPOENA02_CAP_2600> findCap2600ProductoEntity(Cap2000Entity cap2000) throws SQLException {
		return getDao().findCap2600ProductoEntity(cap2000);
	}
	
	public HojaControl2000 generaHojaControl2000(String conglome,String vivienda, String hogar, String codperso) throws SQLException {
		return getDao().generaHojaControl2000(conglome,vivienda,hogar, codperso);
	}
	
	public List<CAMPOENA02_PRODSUBPRO> findCap2600SubproductosByIdProducto(Cap2000Entity cap2000,  String codprod) {
		return getDao().findCap2600SubproductosByIdProducto(cap2000,codprod);
	}
		
	public CAMPOENA02_CAP_2000A findCap2000APersonaEntityById(Hogar hogar, String codigoPersona,	String p2005a) {
		return getDao().findCap2000APersonaEntityById(hogar,codigoPersona, p2005a);
	}
	
	public CAMPOENA02_CAP_2100 findCap2100PersonaEntityById(Hogar hogar, String codigoPersona,	String p2100a) {
		return getDao().findCap2100PersonaEntityById(hogar,codigoPersona, p2100a);
	}
	
	public CAMPOENA02_CAP_2200 findCap2200PersonaEntityById(Hogar hogar, String codigoPersona,	String p2200a) {
		return getDao().findCap2200PersonaEntityById(hogar,codigoPersona, p2200a);
	}
	
	public CAMPOENA02_CAP_2300 findCap2300PersonaEntityById(Hogar hogar, String codigoPersona,	String p2300a) {
		return getDao().findCap2300PersonaEntityById(hogar,codigoPersona, p2300a);
	}
	
	public List<CAMPOENA02_CAP_2300> findCap2300ByPersona(Hogar hogar, String codigoPersona) {
		return getDao().findCap2300ByPersona(hogar,codigoPersona);
	}
	
	public String sumaSemillaCap2100(Hogar hogar, String codigoPersona) throws SQLException {
		return getDao().sumaSemillaCap2100(hogar,codigoPersona);
	}
	
	public String sumaSubProductosCap2100(Hogar hogar, String codigoPersona) throws SQLException {
		return getDao().sumaSubProductosCap2100(hogar,codigoPersona);
	}
	
	public String sumaSubProductosCap2500(Hogar hogar, String codigoPersona) throws SQLException {
		return getDao().sumaSubProductosCap2500(hogar,codigoPersona);
	}
	
	public CAMPOENA02_CAP_2400 findCap2400ByPersona(Hogar hogar, String codigoPersona) {
		return getDao().findCap2400ByPersona(hogar,codigoPersona);
	}
	
	public CAMPOENA02_CAP_2500 findCap2500PersonaEntityById(Hogar hogar, String codigoPersona,	String p2500a) {
		return getDao().findCap2500PersonaEntityById(hogar,codigoPersona, p2500a);
	}
	
	public CAMPOENA02_CAP_2500 findCap2500ProductoEntityByIdProducto(Cap2000Entity cap2000, String p2500b) {
		return getDao().findCap2500ProductoEntityByIdProducto(cap2000, p2500b);
	}
	
	public CAMPOENA02_CAP_2600 findCap2600PersonaEntityById(Hogar hogar, String codigoPersona,	String p2600a) {
		return getDao().findCap2600PersonaEntityById(hogar,codigoPersona, p2600a);
	}
	
	public CAMPOENA02_PRODSUBPRO findCap2600SubproductoEntityById(Cap2000Entity cap2000,  String p2600a) {
		return getDao().findCap2600SubproductoEntityById(cap2000,  p2600a);
	}
	
	public CAMPOENA02_FECHAVISITA findFechaVisitaEntityByHogar(Cap200Entity miembro) throws SQLException {
		return getDao().findFechaVisitaEntityByHogar(miembro);
	}
	
	public boolean findExisteCap2600Subproducto(Cap2000Entity cap2000,  String producto, String subproducto) {
		return getDao().findExisteCap2600Subproducto(cap2000, producto, subproducto);
	}
	
	public String findDescripcionOtrosProductoById(Cap200Entity miembro,	String pregunta, String ocurrencia) throws SQLException {		
		return getDao().findDescripcionOtrosProductoById(miembro,pregunta,ocurrencia);
	}
	
	public void guardarOtrosProducto(Cap200Entity miembro, String pregunta, String ocurrencia, String descripcion) throws SQLException {
		boolean guardar = false;
		String d = findDescripcionOtrosProductoById(miembro,pregunta,ocurrencia);
		if(d==null) {
			if(descripcion!=null && !descripcion.trim().isEmpty())
				guardar = true;
		}
		else {
			guardar = true;
		}
			
		if(guardar)	
			getDao().guardarOtrosProducto(miembro,pregunta,ocurrencia,descripcion);	
	}
	
	public Integer countCap2000A(Hogar hogar, String codigoPersona) throws SQLException {
		return getDao().countCap2000A(hogar,codigoPersona);
	}
	
	public Integer countCap2000(Cap200Entity miembro) throws SQLException {
		return getDao().countCap2000(miembro);
	}
	
	public Integer countCap2200(Cap200Entity miembro) throws SQLException {
		return getDao().countCap2200(miembro);
	}


	public void guardarFechaVisita(Cap200Entity miembro, String valor) throws SQLException {
		getDao().guardarFechaVisita(miembro,valor);
	}

	public Date findFecha2000(Hogar hogar, Cap200Entity miembro) throws ParseException, SQLException {
		CAMPOENA02_FECHAVISITA e = findFechaVisitaEntityByHogar(miembro);
		if(e==null || StringUtil.esVacioONulo(e.fecha_visita)) {
			return FechaCapituloUtil.getFecha();
		}
		else {
			return FechaCapituloUtil.getFecha(e.fecha_visita);
		}
	}
	
	public Integer findProduct02in601(Hogar hogar, String codProducto) throws SQLException {
		return getDao().findProduct02in601(hogar,codProducto);
	}
	
	public Integer findProductos02in601(Hogar hogar, String codProducto) throws SQLException {
		return getDao().findProductos02in601(hogar,codProducto);
	}
	
	public ProductoE02_601 findProducto02Entity(String codProducto) throws SQLException {
		return getDao().findProducto02Entity(codProducto);
	}
	
	public Cap601Entity findCap601Entity(Hogar hogar, String p601A, String produc61) {
		return getDao().findCap601Entity(hogar, p601A, produc61);
	}
	
	public ProductoEntity findProducto601(String codProducto) {
		return getDao().findProducto601(codProducto);
	}
	
	public Integer findProductosOtrosin601(Hogar hogar, String codProducto) throws SQLException {
		return getDao().findProductosOtrosin601(hogar, codProducto);
	}
	
	public String findProductoinAnexo(String produc61) throws SQLException {
		return getDao().findProductoinAnexo(produc61);
	}
	
	public Integer findMaxIteminProducto(String categoria) throws SQLException {
		return getDao().findMaxIteminProducto(categoria);
	}
	
	public String findProducto61(String categoria, String codigo) throws SQLException {
		return getDao().findProducto61(categoria, codigo);
	}

	// Se agregan estas 3 funciones.  06/07/2024 
	
	public Date findFecha602_612(Context context, Hogar hogar) throws ParseException, SQLException, JSONException {
	Date f = findFecha100(context,hogar);
	if(f==null)
		f = hogarService.findFechaEntrevista(hogar);//si no hay, retorna fecha de visita
	return f;
    }

	public Date findFecha100(Context context, Hogar hogar) throws ParseException, SQLException, JSONException {
	CAMPOENA01_FECHAVISITA fv = findFechaVisitaEntityByHogar(hogar);	
	if(fv==null || StringUtil.esVacioONulo(fv.fecha100)) {
		return hogarService.getFechaReferenciaParaRecuperaciones(context,hogar);
		}
		else {
		return FechaCapituloUtil.getFecha(fv.fecha100);
		}
	}
	
	public CAMPOENA01_FECHAVISITA findFechaVisitaEntityByHogar(Hogar hogar) {
	return getDao().findFechaVisitaEntityByHogar(hogar);
	}
	
}
