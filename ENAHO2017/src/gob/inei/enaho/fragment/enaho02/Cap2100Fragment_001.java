package gob.inei.enaho.fragment.enaho02;

import java.sql.SQLException;
import java.util.List;

import android.view.Gravity;
import android.widget.LinearLayout;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.enaho02.dialog.Cap2100Dialog;
import gob.inei.enaho.fragment.enaho02.dialog.Cap2100ProdDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2100;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.form.respuesta.RegistroImpl;

public class Cap2100Fragment_001
extends AbstractCap2100Fragment<CAMPOENA02_CAP_2100>
{
	
	private static final String FRAGMENTO = "02_2100_1";
	private RegistroImpl rlt;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	protected Cap2000Entity cap2000;
	private String p20001a;
	private String p20001b;
	private String p20001c;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 2100";
	}

	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
	}

	@Override
	protected String findSiguienteNumeroPersonaCap2100(Hogar hogar, String codperso) throws SQLException {
		return enaho02Service.findSiguienteNumeroPersonaCap2100(hogar, codperso);
	}

	@Override
	protected List<CAMPOENA02_CAP_2100> findCap2100PersonaEntity(Hogar hogar) {
		return enaho02Service.findCap2100PersonaEntity(hogar, miembro.p201);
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
	protected DialogFragmentComponentWithoutXML crearCap2100ProdDialog(String codigoRenglon) {		
		@SuppressWarnings("rawtypes")
		Cap2100ProdDialog dialogo = new Cap2100ProdDialog((AbstractCap2100Fragment)this);
		dialogo.setP2100A(codigoRenglon);
		return dialogo;
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(adelantar) {
			miembro = getActivityParent().getMiembro();
			cap2000 = enaho02Service.findCap2000Entity(miembro);
			p20001a  = cap2000.p20001a;  if (p20001a==null) p20001a="";
			p20001b  = cap2000.p20001b;  if (p20001b==null) p20001b="";
			p20001c  = cap2000.p20001c;  if (p20001c==null) p20001c="";	
			
			if(p20001a.equals("1")) {
				return true;
			}
			if(!p20001a.equals("1") && p20001c.equals("3")) {
				enaho02Service.limpiar2100(miembro);
				enaho02Service.limpiar2200(miembro);
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2100");
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2200");
				getActivityParent().nextFragment(FragmentoEnaho.CAP2300_1.ordinal());
			}
			if(!p20001a.equals("1") && !p20001c.equals("3") && p20001b.equals("2")) {
				enaho02Service.limpiar2100(miembro);
				enaho02Service.limpiar2200(miembro);
				enaho02Service.limpiar2300(miembro);
				enaho02Service.limpiar2400(miembro);
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2100");
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2200");
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2300");
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2400");
				getActivityParent().nextFragment(FragmentoEnaho.CAP2500_1.ordinal());
			}
		}
		return true;//para que continue con cargarDatosOrThrow()
	}
	
	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		super.cargarDatosOrThrow();

	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		
		contenedor.addView(createQuestionSection(lblTitulo));
		
		LinearLayout ly2100_subtit;
		ly2100_subtit = new LinearLayout(getActivity()) ;
		ly2100_subtit.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena02_cap_2100_subtit));
		contenedor.addView(ly2100_subtit);
		
		LabelComponent lbl = new LabelComponent(getActivity()).size(altoComponente, 480).negrita().centrar().colorFondo(R.color.celesteclarito);
		lbl.setText("Total Producción Agrícola S/. : ");
		LinearLayout ly = createLy(LinearLayout.HORIZONTAL,Gravity.CENTER, lbl,lblTotalProductos);
		
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2100p0, grid2003B.component(), btnAgregar, tabla.getTableView(),ly));
	}

	@Override
	protected void abrirP1ADialog(String codigo) {
		
		super.abrirP1ADialog(codigo);
	}
	
	@Override
	protected void abrirP1BDialog(String codigo, String producto) {
		
		super.abrirP1BDialog(codigo, producto);
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho02(miembro, "2100", "01", this);
	}

	@Override
	protected void onDespuesGuardar() throws SQLException {
		hogarService.guadarLogTiempo(rlt);
	}
}