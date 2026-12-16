package gob.inei.enaho.fragment.enaho02;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.enaho02.dialog.Cap2000AP5Dialog;
import gob.inei.enaho.fragment.enaho02.dialog.Cap2000AP5PecuarioDialog;
import gob.inei.enaho.fragment.enaho02.dialog.Cap2000P2CDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2000A;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.form.respuesta.RegistroImpl;

import java.sql.SQLException;
import java.util.List;

import android.widget.LinearLayout;

public class Cap2000Fragment_002
extends AbstractCap2000Fragment<CAMPOENA02_CAP_2000A>{
	
	private static final String FRAGMENTO = "02_2000_2";
	private RegistroImpl rlt;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	protected Cap2000Entity cap2000;
	private String p20001a;
	private String p20001b;
	private String p20001c;

	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 2000";
	}

	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
		
	}

	@Override
	protected String findSiguienteNumeroPersonaCap2000A(Hogar hogar, String codperso) throws SQLException {
		return enaho02Service.findSiguienteNumeroPersonaCap2000A(hogar, codperso);
	}

	@Override
	protected List<CAMPOENA02_CAP_2000A> findCap2000APersonaEntity(Hogar hogar) {
		return enaho02Service.findCap2000APersonaEntity(hogar, miembro.p201);
	}
	
	@Override
	protected void eliminarCapPersona(Hogar hogar, String codigoPersona, String codigo) throws Exception {
		enaho02Service.eliminarCap2000APersonaHogar(hogar, codigoPersona, codigo);
		
		Integer maxCod = enaho02Service.findMaxNumeroPersonaCap2000A(hogar, codigoPersona);
		Integer icambio = Integer.valueOf(codigo);
		//Integer ifinal = Integer.valueOf(maxCod);
		
		for (int i = icambio+1; i <= maxCod; i++) {
			enaho02Service.updateOrdenarDeletePersonaCap2000A(hogar, miembro.p201, i);
		}
	}

	@Override
	protected DialogFragmentComponentWithoutXML crearP5ADialog(String codigoRenglon, String p2c) {
		Cap2000P2CDialog dialogo = new Cap2000P2CDialog();
		dialogo.setP2005A(codigoRenglon);
		dialogo.setP2c(p2c);
		return dialogo;
	}
	
	@Override
	protected DialogFragmentComponentWithoutXML crearP5BDialog(String codigoRenglon) {
		miembro = getActivityParent().getMiembro();
		
		cap2000 = enaho02Service.findCap2000Entity(miembro);
		p20001a  = cap2000.p20001a;  if (p20001a==null) p20001a="";
		p20001b  = cap2000.p20001b;  if (p20001b==null) p20001b="";
		p20001c  = cap2000.p20001c;  if (p20001c==null) p20001c="";
		
		String p2B1  = cap2000.p20002a1;  if (p2B1==null) p2B1="";
		String p2B2  = cap2000.p20002a2;  if (p2B2==null) p2B2="";
		String p2B3  = cap2000.p20002a3;  if (p2B3==null) p2B3="";

		if(!p20001a.equals("1") && p20001b.equals("2") && !p20001c.equals("3")) {			
			Cap2000AP5PecuarioDialog dialogo = new Cap2000AP5PecuarioDialog();
			dialogo.setP2005A(codigoRenglon);
			dialogo.setP2B1(p2B1);
			dialogo.setP2B2(p2B2);
			dialogo.setP2B3(p2B3);
			return dialogo;
		}else {
			Cap2000AP5Dialog dialogo = new Cap2000AP5Dialog();
			dialogo.setP2005A(codigoRenglon);
			dialogo.setP2B1(p2B1);
			dialogo.setP2B2(p2B2);
			dialogo.setP2B3(p2B3);
			return dialogo;
		}
	}

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {

		miembro = getActivityParent().getMiembro();
		Integer count2000A = enaho02Service.CountPersonaCap2000A(miembro);
		
		if (!adelantar && count2000A == 0) {
			getActivityParent().nextFragment(FragmentoEnaho.CAP2000_1.ordinal());
		}
		/*cap2000 = enaho02Service.findCap2000Entity(miembro);
		p20001a  = cap2000.p20001a;  if (p20001a==null) p20001a="";
		p20001b  = cap2000.p20001b;  if (p20001b==null) p20001b="";
		p20001c  = cap2000.p20001c;  if (p20001c==null) p20001c="";

		if(!p20001a.equals("1") && p20001b.equals("2") && !p20001c.equals("3")) {

			//enaho02Service.limpiar2000(miembro);
			enaho02Service.limpiar2000A(miembro);
			if(adelantar)
				getActivityParent().nextFragment(FragmentoEnaho.CAP2500_1.ordinal());
			else
				getActivityParent().nextFragment(FragmentoEnaho.CAP2000_1.ordinal());

		}else {
			return true;
		}*/
		return true;//para que continue con cargarDatosOrThrow()
	}
		
	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		super.cargarDatosOrThrow();
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2000p2c,txt2c,btnAgregarParcela));
		
		LinearLayout q12 = new LinearLayout(getActivity());
		q12.addView(EnahoUtil.getAviso(getActivity(), R.string.campoena02_cap_2000p5_msj));
		contenedor.addView(q12);

		LinearLayout q1 = new LinearLayout(getActivity()) ;
		q1.addView(createQuestionLabel(R.string.campoena02a_cap_2000p5_1));
		q1.addView(txtP51);
		
		LinearLayout q2 = new LinearLayout(getActivity()) ;
		q2.addView(createQuestionLabel(R.string.campoena02a_cap_2000p5_2));
		q2.addView(txtP52);
		
		LinearLayout q3 = new LinearLayout(getActivity()) ;
		q3.addView(createQuestionLabel(R.string.campoena02a_cap_2000p5_3));
		q3.addView(txtP53);
		
		LinearLayout q4 = new LinearLayout(getActivity()) ;
		q4.addView(createQuestionLabel(R.string.campoena02a_cap_2000p5_4));
		q4.addView(txtP54);
		
		contenedor.addView(ly318 = createQuestionSection(0,q1,q2,tabla.getTableView(),q3,q4));
	}
	
	@Override
	protected void abrirP5ADialog(String codigo, String p2c) {		
		super.abrirP5ADialog(codigo, p2c);
	}
	
	@Override
	protected void abrirP5BDialog(String codigo, Double extension) {
		
		super.abrirP5BDialog(codigo, extension);
	}

	@Override
	protected void onDespuesGuardar() throws SQLException {
		hogarService.guadarLogTiempo(rlt);
	}
}