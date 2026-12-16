package gob.inei.enaho.controller;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.widgets.QuestionSection;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.sql.SQLException;
import java.util.List;

import org.json.JSONException;

import util.form.CuestionarioContext;
import util.form.respuesta.RegistroImpl;
import android.view.View;

//CAP 200: MIEMBROS DEL HOGAR
public class Cap200Controller 
extends AbstractController<Cap200Entity>
{

	Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
	
	Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	
	HogarService hogarService = AppContext.getServices().getHogarService();
	Hogar hogar;
	CuestionarioFragmentActivity activity;
	SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	public Cap200Controller(FragmentForm fragmento,
			CuestionarioContext cuestionarioContext) {
		super(fragmento, cuestionarioContext);
	}
	
	protected void adicionarBotones(QuestionSection lyBotones) {
		ButtonComponent btnNuevo = new ButtonComponent(lyBotones.getContext(),
				gob.inei.dnce.R.style.btnStyleButtonGreen).text(
				R.string.btn_cap200b).size(200, 60);				
		
		btnNuevo.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				verCap200B(enaho01Service.findCap200EntityByOrden(hogar, "01"));
			}
		});
		
		lyBotones.addComponent(btnNuevo);
	}

	@Override
	protected TableComponentEnaho1 crearTabla() throws Exception {
		TableComponentEnaho1 tabla = (TableComponentEnaho1) 
			new TableComponentEnaho1(getContext(), getFragmento(),false).size(800, 2500).headerTextSize(16);
		tabla.addHeaderProperty(R.string.m_n_orden, 1.5f, "P201_ORDEN");
		tabla.addHeaderProperty(R.string.m_codigo, 2.5f, "P201P");
		tabla.addHeaderProperty(R.string.m_nombres, 3, "P202A");
		tabla.addHeaderProperty(R.string.m_apellidos, 3.5f, "getApellidos");
		tabla.addHeaderProperty(R.string.m_203, 1, "P203");
		tabla.addHeaderProperty(R.string.m_203a, 1.5f, "P203A");
		tabla.addHeaderProperty(R.string.m_203b, 1.5f, "P203B");
		tabla.addHeaderProperty(R.string.m_204, 1, "P204");
		tabla.addHeaderProperty(R.string.m_205, 1, "P205");
		tabla.addHeaderProperty(R.string.m_206, 1, "P206");
		tabla.addHeaderProperty(R.string.m_207, 1, "P207");
		tabla.addHeaderProperty(R.string.m_208a, 1.5f, "P208A");
		tabla.addHeaderProperty(R.string.m_208b, 1.5f, "P208B");
		tabla.addHeaderProperty(R.string.m_208a1, 1.5f, "P208A1");
		tabla.addHeaderProperty(R.string.m_208a2, 1.5f, "P208A2");
		tabla.addHeaderProperty(R.string.m_209, 1, "P209");
		tabla.addHeaderProperty(R.string.m_210, 1, "P210");
		tabla.addHeaderProperty(R.string.m_211a, 1.5f, "P211A");
		tabla.addHeaderProperty(R.string.m_211c, 1.5f, "P211C");
		tabla.addHeaderProperty(R.string.m_211d, 1.5f, "P211D");
		tabla.addHeaderProperty(R.string.m_212, 1, "P212");
		tabla.addHeaderProperty(R.string.m_213, 1, "P213");
		tabla.addHeaderProperty(R.string.m_214, 1, "P214");
		tabla.addHeaderProperty(R.string.m_215, 1, "P215");
		tabla.addHeaderProperty(R.string.m_216, 1, "P216");
		tabla.addHeaderProperty(R.string.m_217, 1, "P217");
		
		activity = ((CuestionarioFragmentActivity)getFragmento().getActivity());
		hogar = activity.getHogar();		
				
		return tabla;
	}

	@Override
	protected void verNuevo() {
		
		verCap200A(null);
	}

	public void buscar() throws SQLException {
		List<Cap200Entity> lista = enaho01Service.findCap200ByHogar(hogar); 
		
		if(lista.isEmpty()) {
			enaho01Service.crearModificarJefeHogar(hogar, null, activity);
			lista = enaho01Service.findCap200ByHogar(hogar);
		}
		
		getTabla().setData(lista);
		getFragmento().registerForContextMenu(getTabla().getListView());
	}
	
	
	
	@Override
	protected void eliminar(Cap200Entity cap) throws Exception {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", cap.conglome);
		r.agregar("VIVIENDA", cap.vivienda);
		r.agregar("HOGAR", cap.hogar);
		r.agregar("P201", cap.p201);
		r.agregar("P201_ORDEN", cap.p201_orden);				
		enaho01Service.eliminarCap200(r);
		enaho01Service.limpiarOtrosHogar(cap);
		
		RegistroImpl reg2 = new RegistroImpl();
		reg2.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
		reg2.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
		reg2.agregar("HOGAR", hogar.getCodigoString());
		reg2.agregar("CODPERSO", cap.p201);
		
		enaho01AService.eliminarOtrosPersona(cap, "TELEFONO1", "0");
		enaho01AService.eliminarOtrosPersona(cap, "TELEFONO2", "0");
		enaho01Service.eliminarTelefonos(cap);
		
		enaho01BService.eliminarCap01BPersona(reg2);		
		
		enaho01AService.EliminarCap300(cap);
		enaho01AService.EliminarCap300A(cap);
		enaho01AService.EliminarCap300_A(cap);
		enaho01AService.EliminarObservacionesPersona(cap, "300");
		enaho01AService.eliminarOtrosPersonaModuloCompleto(cap, "300");
				
		enaho01AService.EliminarCap400(cap);
		enaho01AService.EliminarCap400A(cap);
		enaho01AService.EliminarObservacionesPersona(cap, "400");
		enaho01AService.eliminarOtrosPersonaModuloCompleto(cap, "400");
		
		enaho01AService.EliminarCap500(cap);
		enaho01AService.EliminarCap500A(cap);
		enaho01AService.EliminarCap500B(cap);
//		enaho01AService.EliminarCap556(cap);
//		enaho01AService.EliminarCap557(cap);
//		enaho01AService.EliminarCap558(cap);
		enaho01AService.EliminarCap500C(cap);
		enaho01AService.EliminarCap500D(cap);
		enaho01AService.EliminarCap500E(cap);		
		enaho01AService.EliminarObservacionesPersona(cap, "500");
		enaho01AService.eliminarOtrosPersonaModuloCompleto(cap, "500");		
		
		enaho02Service.limpiar2000(cap);
		enaho02Service.limpiar2000A(cap);
		enaho02Service.limpiar2100(cap);
		enaho02Service.limpiar2200(cap);
		enaho02Service.limpiar2300(cap);
		enaho02Service.limpiar2400(cap);
		enaho02Service.limpiar2500(cap);
		enaho02Service.limpiar2600(cap);
		enaho02Service.limpiar2700(cap);
		enaho02Service.limpiarFechaVisita(cap);
		enaho02Service.limpiarObservacion(cap);
		enaho02Service.limpiarDetalleCalculo(cap);
		enaho02Service.limpiarOtros(cap);
		
		enaho04Service.EliminarCap10(cap, "1");		
		enaho04Service.EliminarCap20(cap, "1");
		enaho04Service.deleteCalculosModulo(cap, "1", "14");
		enaho04Service.deleteCalculosModulo(cap, "1", "15");
		enaho04Service.deleteCalculosModulo(cap, "1", "16");		
		enaho04Service.EliminarCap30(cap, "1");
		enaho04Service.deleteCalculosModulo(cap, "1", "17");
		enaho04Service.deleteCalculosModulo(cap, "1", "18");
		enaho04Service.deleteCalculosModulo(cap, "1", "19");
		enaho04Service.EliminarCap40(cap, "1");		
		enaho04Service.deleteCalculosModulo(cap, "1", "20");
		enaho04Service.deleteCalculosModulo(cap, "1", "21");
		enaho04Service.deleteCalculosModulo(cap, "1", "22");		
		enaho04Service.limpiarOtros(cap, "1");							
		enaho04Service.limpiarObservacion(cap, "1");		
		enaho04Service.eliminarFechaVisita(cap, "1");		
		
		enaho04Service.EliminarCap10(cap, "2");		
		enaho04Service.EliminarCap20(cap, "2");
		enaho04Service.deleteCalculosModulo(cap, "2", "14");
		enaho04Service.deleteCalculosModulo(cap, "2", "15");
		enaho04Service.deleteCalculosModulo(cap, "2", "16");		
		enaho04Service.EliminarCap30(cap, "2");
		enaho04Service.deleteCalculosModulo(cap, "2", "17");
		enaho04Service.deleteCalculosModulo(cap, "2", "18");
		enaho04Service.deleteCalculosModulo(cap, "2", "19");
		enaho04Service.EliminarCap40(cap, "2");		
		enaho04Service.deleteCalculosModulo(cap, "2", "20");
		enaho04Service.deleteCalculosModulo(cap, "2", "21");
		enaho04Service.deleteCalculosModulo(cap, "2", "22");		
		enaho04Service.limpiarOtros(cap, "2");							
		enaho04Service.limpiarObservacion(cap, "2");		
		enaho04Service.eliminarFechaVisita(cap, "2");
		
		List<Cap200Entity> lista = enaho01Service.findCap200ByHogar(hogar);
		getTabla().setData(lista);
	}
	
	@Override
	protected void insertar(Cap200Entity cap) throws Exception {
		RegistroImpl r = new RegistroImpl();
		r.agregar("CONGLOME", cap.conglome);
		r.agregar("VIVIENDA", cap.vivienda);
		r.agregar("HOGAR", cap.hogar);
		r.agregar("P201", cap.p201);
		r.agregar("P201_ORDEN", cap.p201_orden);
		enaho01Service.insertarCap200(r, hogar);		
		List<Cap200Entity> lista = enaho01Service.findCap200ByHogar(hogar);
		getTabla().setData(lista);
	}	

	@Override
	protected String getNombre(Cap200Entity bean) {
		return "Miembro "+bean.p201_orden;
	}


	public void verCap200A(Cap200Entity cap200) {
		activity.setMiembro(cap200);
		activity.nextFragment(FragmentoEnaho.CAP200_A.ordinal());
	}
	
	/*
	public void verCap200B(Cap200Entity cap200, String p201) {
		Cap200Entity e = enaho01Service.findCap200Entity(
				cap200.conglome,
				cap200.vivienda,
				cap200.hogar, 
				p201);
		verCap200B(e);
	}
	*/
	
	public void verCap200B(Cap200Entity cap200) {
		try {
			if(validarAntesIrCap200B()) {
				activity.setMiembro(cap200);
				activity.nextFragment(FragmentoEnaho.CAP200_B.ordinal());
			}
		} catch (SQLException e) {
			getCuestionarioContext().manejarExcepcion(e);
		} catch (JSONException e) {
			getCuestionarioContext().manejarExcepcion(e);
		}
	}
	
	public final boolean validarAntesIrCap200B() throws SQLException, JSONException {
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getContext()
				,hogar.getVivienda().getConglomerado().getCodigo()
				,hogar.getVivienda().getCodigo()
				) 
			|| EnahoUtil.aplicarSubsistemaReentrevista(getContext())
				)
			return true;
		
		List<Cap200Entity> miembros = enaho01Service.findCap200ByHogar(hogar);
		for(Cap200Entity m : miembros) {
			if(m.debeTenerNucleoFamiliar()) {
				getCuestionarioContext().mostrarMensaje("Miembro "+m.p201_orden+": Falta indicar su nucleo familiar");
				return false;
			}
		}
		
		List<Integer> nucleos = enaho01Service.findNucleosByHogar(hogar);
		for(int n: nucleos) {
			List<Cap200Entity> listaNuclear = enaho01Service.findCap200EntityByHogarNucleoFamiliar(hogar, n);			
			if(listaNuclear.size()==1) {
				if(n!=0) {
					Cap200Entity c = listaNuclear.get(0);
					getCuestionarioContext().mostrarMensaje("Miembro "+c.p201_orden+": Una persona sola que no forma núcleo con nadie debe tener nucleo 0");
					return false;
				}
			}			
		}	
		
		return true;
	}
	
	

	
}
