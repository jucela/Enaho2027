package gob.inei.enaho.fragment.enaho02;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.enaho02.dialog.Cap2100Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2100;
import gob.inei.enaho.model.entity.CAMPOENA02_REPORTE;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.form.respuesta.RegistroImpl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import android.widget.LinearLayout;

public class Cap2800BFragment
extends AbstractCap2800BFragment<CAMPOENA02_CAP_2100>
{
	private static final String FRAGMENTO = "02_2800B";
	private RegistroImpl rlt;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	protected Cap2000Entity cap2000;
//	private String p20001a;
//	private String p20001b;
//	private String p20001c;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - REPORTE DE AUTOCONSUMO";
	}

	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
	}	

	@Override
	protected List<CAMPOENA02_REPORTE> findCapReporteEntity(Hogar hogar) {
		List<CAMPOENA02_REPORTE> lista = new ArrayList<CAMPOENA02_REPORTE>();
		try {
			lista = enaho02Service.findCapReporteEntity(hogar, miembro.p201); 
			return lista;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lista;
	}
	
	@Override
	protected void eliminarCapPersona(Hogar hogar, String codigoPersona, String codigo) throws Exception {  //, String grupo
		
		enaho02Service.eliminarCap2100PersonaHogar(hogar, codigoPersona, codigo);
		enaho02Service.deleteCalculos(hogar, codigoPersona, "2100", codigo);
		
		Integer maxCod = enaho02Service.findMaxNumeroPersonaCap2100(hogar, codigoPersona);
		Integer icambio = Integer.valueOf(codigo);
		
		for (int i = icambio+1; i <= maxCod; i++) {
			enaho02Service.updateOrdenarCap2100PersonaHogar(hogar, codigoPersona, i);
			enaho02Service.updateOrdenCalculos(hogar, codigoPersona, "2100", i);
		}
	}

	@Override
	protected DialogFragmentComponentWithoutXML crearP1ADialog(String codigoRenglon) {
		Cap2100Dialog dialogo = new Cap2100Dialog();
		dialogo.setP2100A(codigoRenglon);
		return dialogo;
	}	
	
		
	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		super.cargarDatosOrThrow();

	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		
		LinearLayout ly2100_subtit;
		ly2100_subtit = new LinearLayout(getActivity()) ;
		ly2100_subtit.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena02_cap_rep_subtit));
		contenedor.addView(ly2100_subtit);		
		
		contenedor.addView(createQuestionSection(0, tabla.getTableView()));
	}
	
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho02(miembro, "2100", "01", this);
	}

	@Override
	protected DialogFragmentComponentWithoutXML crearCap2100ProdDialog(
			String codigoRenglon) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected List<CAMPOENA02_CAP_2100> findCap2100PersonaEntity(Hogar hogar) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Integer getPaginaSiguiente() throws Exception {
		return FragmentoEnaho.C02_CARATULA.ordinal();
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {		
		boolean b = super.grabarOrThrow();
		if(b) {
			hogarService.guadarLogTiempo(rlt);
		}
		return b;
		
	}

	@Override
	public boolean grabarSinValidar() throws Exception {
		boolean b = super.grabarSinValidar();
		if(b) {
			hogarService.guadarLogTiempo(rlt);
		}
		return b;
	}
	
	
}