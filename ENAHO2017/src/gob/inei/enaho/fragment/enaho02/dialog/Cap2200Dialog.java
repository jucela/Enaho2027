package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.fragment.enaho02.Cap2200Fragment_001;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2200;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class Cap2200Dialog extends DialogFragmentComponentWithoutXML
{
	private String p2200a;

	public TextField txt5B;
	public TextFieldInput inP5B;

	Formulario f;
	private Hogar hogar;
	protected Cap200Entity miembro;
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();

	@Override
	protected void buildFields() throws Exception {

        CuestionarioContext cc = (CuestionarioContext) getActivity();
		f = new Formulario(cc);
				
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("P2200A", p2200a);
				enaho02Service.guardarCap2200(reg);
			}
		});
		txt5B = new TextField(this.getActivity()).size(altoComponente, 400).alfanumerico();
		inP5B= new TextFieldInput(txt5B);
		f.agregar("PRODUCTO", inP5B);
	}

	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2200p01,txt5B));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro =  ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();

		CAMPOENA02_CAP_2200 e = enaho02Service.findCap2200PersonaEntityById(hogar,miembro.p201,p2200a);
		UtilDNCE.entityToFormulario(e, f);
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((Cap2200Fragment_001)getParent()).cargarTabla();
		super.onCerrar();
	}

	public String getP2200A() {
		return p2200a;
	}
	
	public void setP2200A(String p2200a) {
		this.p2200a = p2200a;
	}
}