package gob.inei.enaho.fragment.enaho01b.dialog;


import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01B_A_221;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.android.form.ContenedorGoneView;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;

public class P221Dialog
extends DialogFragmentComponentItem
{


	Formulario f;
//	private Cap200Entity miembro;
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();

	CheckGroupOtherField cgP22A1;//En base a 550
	CheckGroupOtherFieldInput inCgP22A1;
	public Hogar hogar;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();

		final String p2 = "P22A1_"+codigo;
			
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P221N", codigo);	
				enaho01BService.guardarCap1BA221(reg);
			}
		});
		
		cgP22A1 = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		inCgP22A1 = new CheckGroupOtherFieldInput(cgP22A1)
		.agregar("1", getResources().getString(R.string.campoena01b_cap_10p22a1_1), "P22A1_1")
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p22a1_2), "P22A1_2")
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p22a1_3), "P22A1_3")
		.agregar("4", getResources().getString(R.string.campoena01b_cap_10p22a1_4), "P22A1_4")
		.agregar("5", getResources().getString(R.string.campoena01b_cap_10p22a1_5), "P22A1_5")
		.agregar("6", getResources().getString(R.string.campoena01b_cap_10p22a1_6), "P22A1_6")
		.agregar("7", getResources().getString(R.string.campoena01b_cap_10p22a1_7), "P22A1_7")
		.agregar("8", getResources().getString(R.string.campoena01b_cap_10p22a1_8), "P22A1_8")
		.agregar("9", getResources().getString(R.string.campoena01b_cap_10p22a1_9), "P22A1_9")
		.agregar("10", getResources().getString(R.string.campoena01b_cap_10p22a1_10), "P22A1_10")
		.agregarOtro("11", getResources().getString(R.string.campoena01b_cap_10p22a1_11),"P22A1_11", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, p2, "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, p2, "1", valor);
			}
		})
		;
		f.agregar(inCgP22A1);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {		
		LinearLayout ly;		
//		contenedor.addView(ly = createQuestionSection(R.string.campoena01b_cap_10p22a1_esp));
		contenedor.addView(ly = createQuestionSection(R.string.campoena01b_cap_10p22a1,Gravity.LEFT, cgP22A1));
		inCgP22A1.setContenedor(new ContenedorGoneView(ly));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
//		miembro = ((Enaho01BFragment) this.getParent()).getMiembro();
		CAMPOENA01B_A_221 cap = enaho01BService.findCap01BA221Entity(hogar,codigo);
		UtilDNCE.entityToFormulario(cap, f);
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
	
}
