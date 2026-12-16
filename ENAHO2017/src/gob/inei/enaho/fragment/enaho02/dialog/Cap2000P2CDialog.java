package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.fragment.enaho02.Cap2000Fragment_002;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2000A;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class Cap2000P2CDialog
extends DialogFragmentComponentWithoutXML
{
	private String p2005a;
    
	public DecimalField txt2C;
	Input1 inP2C;
	
	Formulario f;
	private Hogar hogar;
	protected Cap200Entity miembro;
	protected Cap2000Entity cap2000;
	private String p2c;


	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	
	@Override
	protected void buildFields() throws Exception {
		
        final CuestionarioContext cc = (CuestionarioContext) getActivity();
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("P2005A", p2005a);
				enaho02Service.guardarCap2000A(reg);
			}
		});
		
		txt2C = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(3, 3).size(48, 130);
		inP2C= new DecimalFieldInput(txt2C);
		inP2C
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {

				if (valor!=null && !valor.isEmpty()) {
					Double dValor = (valor==null?0:Double.parseDouble(valor));
					if (dValor==0) {
						return "No se puede ingresar extensión 0";
					}
				}

				return null;
			}
		});
		f.agregar("P2005B", inP2C);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena02a_cap_2000p5b,txt2C));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro =  ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();

		cap2000 = enaho02Service.findCap2000Entity(miembro) ;
		
		CAMPOENA02_CAP_2000A e = enaho02Service.findCap2000APersonaEntityById(hogar,miembro.p201,p2005a);
		UtilDNCE.entityToFormulario(e, f);
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		String parcela = inP2C==null?"0":inP2C.getValor();
		String cambio = enaho02Service.findNumeroCambioPersonaCap2000A(hogar, miembro.p201, parcela);
		if (!cambio.equals("0")) {
			Integer icambio = Integer.valueOf(cambio);
			Integer ifinal = Integer.valueOf(p2005a);
			
			for (int i = ifinal-1; i >= icambio; i--) {
				enaho02Service.updateOrdenarPersonaCap2000A(hogar, miembro.p201, i);
			}
			p2005a=cambio;
			
		}
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((Cap2000Fragment_002)getParent()).cargarTabla();
		super.onCerrar();
	}

	public String getP2005A() {
		return p2005a;
	}
	
	public void setP2005A(String p2005a) {
		this.p2005a = p2005a;
	}

	public String getP2c() {
		return p2c;
	}

	public void setP2c(String p2c) {
		this.p2c = p2c;
	}
}