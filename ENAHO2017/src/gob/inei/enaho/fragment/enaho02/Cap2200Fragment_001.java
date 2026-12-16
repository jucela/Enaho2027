package gob.inei.enaho.fragment.enaho02;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.enaho02.dialog.Cap2200Dialog;
import gob.inei.enaho.fragment.enaho02.dialog.Cap2200ProdDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2200;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.form.respuesta.RegistroImpl;

import java.sql.SQLException;
import java.util.List;

import android.view.Gravity;
import android.widget.LinearLayout;

public class Cap2200Fragment_001
extends AbstractCap2200Fragment<CAMPOENA02_CAP_2200>
{
	
	private static final String FRAGMENTO = "02_2200_1";
	private RegistroImpl rlt;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	protected Cap2000Entity cap2000;
	private String p20001a;
	private String p20001b;
	private String p20001c;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 2200";
	}

	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
	}

	@Override
	protected String findSiguienteNumeroPersonaCap2200(Hogar hogar, String codperso) throws SQLException {
		return enaho02Service.findSiguienteNumeroPersonaCap2200(hogar, codperso);
	}

	@Override
	protected List<CAMPOENA02_CAP_2200> findCap2200PersonaEntity(Hogar hogar) {
		return enaho02Service.findCap2200PersonaEntity(hogar, miembro.p201);
	}
	
	@Override
	protected void eliminarCapPersona(Hogar hogar, String codigoPersona, String codigo) throws Exception {
		enaho02Service.eliminarCap2200PersonaHogar(hogar, codigoPersona, codigo);
		enaho02Service.deleteCalculos(hogar, codigoPersona, "2200", codigo);
		enaho02Service.deleteOtros(hogar, codigoPersona, "2200", codigo);
		
		Integer maxCod = enaho02Service.findMaxNumeroPersonaCap2200(hogar, codigoPersona);
		Integer icambio = Integer.valueOf(codigo);
		
		for (int i = icambio+1; i <= maxCod; i++) {
			enaho02Service.updateOrdenarCap2200PersonaHogar(hogar, codigoPersona, i);
			enaho02Service.updateOrdenCalculos(hogar, codigoPersona, "2200", i);
			enaho02Service.updateOrdenOtros(hogar, codigoPersona, "2200", i);
		}
	}

	@Override
	protected DialogFragmentComponentWithoutXML crearP1ADialog(String codigoRenglon) {
		
		Cap2200Dialog dialogo = new Cap2200Dialog();
		dialogo.setP2200A(codigoRenglon);
		return dialogo;
	}
	
	@Override
	protected DialogFragmentComponentWithoutXML crearCap2200ProdDialog(String codigoRenglon) {
		
		@SuppressWarnings("rawtypes")
		Cap2200ProdDialog dialogo = new Cap2200ProdDialog((AbstractCap2200Fragment)this);
		dialogo.setP2200A(codigoRenglon);
		return dialogo;
	}
	
	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		super.cargarDatosOrThrow();
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		miembro = getActivityParent().getMiembro();
		cap2000 = enaho02Service.findCap2000Entity(miembro);
		p20001a  = cap2000.p20001a;  if (p20001a==null) p20001a="";
		p20001b  = cap2000.p20001b;  if (p20001b==null) p20001b="";
		p20001c  = cap2000.p20001c;  if (p20001c==null) p20001c="";	
		
		if(adelantar) {
			if(p20001a.equals("1")) {
				return true;
			}
			if(!p20001a.equals("1") && p20001c.equals("3")) {
				enaho02Service.limpiar2200(miembro);
				getActivityParent().nextFragment(FragmentoEnaho.CAP2300_1.ordinal());
			}
			if(!p20001a.equals("1") && !p20001c.equals("3") && p20001b.equals("2")) {
				enaho02Service.limpiar2200(miembro);
				enaho02Service.limpiar2300(miembro);
				enaho02Service.limpiar2400(miembro);
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2200");
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2300");
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2400");
				getActivityParent().nextFragment(FragmentoEnaho.CAP2500_1.ordinal());
			}
		}
		else {
			if(!p20001a.equals("1")) {
				enaho02Service.limpiar2200(miembro);
				enaho02Service.limpiar2100(miembro);
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2200");
				enaho02Service.limpiarDetalleCalculoxCap(miembro, "2100");
				getActivityParent().nextFragment(FragmentoEnaho.CAP2000_2.ordinal());
				return true;
			}
		}
		
		return true;//para que continue con cargarDatosOrThrow()
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(lblTitulo));
		
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2200p0,Gravity.START|Gravity.CENTER_VERTICAL,rgP0));
		
		LabelComponent lbl = new LabelComponent(getActivity()).size(altoComponente, 480).negrita().centrar().colorFondo(R.color.celesteclarito);
		lbl.setText("Total SubProductos Agrícola S/. : ");
		LinearLayout ly = createLy(LinearLayout.HORIZONTAL,Gravity.CENTER, lbl,lblTotalProductos);
		
		contenedor.addView(ly2200_tabla = createQuestionSection(R.string.campoena02_cap_2200p0a, grid2003B.component(), btnAgregar, tabla.getTableView(),ly));
	}

	@Override
	protected void abrirP1ADialog(String codigo) {
		
		super.abrirP1ADialog(codigo);
	}
	
	@Override
	protected void abrirP1BDialog(String codigo, String subproducto) {
		
		super.abrirP1BDialog(codigo, subproducto);
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho02(miembro, "2200", "01", this);
	}
	
	@Override
	protected void onDespuesGuardar() throws SQLException {
		hogarService.guadarLogTiempo(rlt);
	}
}