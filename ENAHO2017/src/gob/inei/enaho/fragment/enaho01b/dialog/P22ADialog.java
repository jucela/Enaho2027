package gob.inei.enaho.fragment.enaho01b.dialog;


import gob.inei.dnce.components.DialogFragmentComponentItem;
import android.widget.LinearLayout;

public class P22ADialog
extends DialogFragmentComponentItem
{

	@Override
	protected void buildFields(String codigo) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addComponents(LinearLayout contenedor, String codigo)
			throws Exception {
		// TODO Auto-generated method stub
		
	}
	/*
	Formulario f;
	private Cap200Entity miembro;
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();

	public RadioGroupOtherField cg22a;
	Input1 in22a;
	public Hogar hogar;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		final String p1 = "P22A_"+codigo;
		final String p2 = "P22_"+codigo;
			
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				//reg.agregar(p1, codigo);
				reg.agregar(p2, "1");
				enaho01BService.guardarCap1BA(reg);
			}
		});
		
		cg22a = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		in22a = new RadioGroupOtherFieldInput(cg22a)		 
		.agregar("1", getResources().getString(R.string.campoena01b_cap_10p22a_1))
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p22a_2))
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p22a_3))
		.agregar("4", getResources().getString(R.string.campoena01b_cap_10p22a_4))
		.agregar("5", getResources().getString(R.string.campoena01b_cap_10p22a_5))
		.agregar("6", getResources().getString(R.string.campoena01b_cap_10p22a_6))
		.agregar("7", getResources().getString(R.string.campoena01b_cap_10p22a_7))
		.agregar("8", getResources().getString(R.string.campoena01b_cap_10p22a_8))
		.agregar("9", getResources().getString(R.string.campoena01b_cap_10p22a_9))
		.agregar("10", getResources().getString(R.string.campoena01b_cap_10p22a_10))
		.agregarOtro("11", getResources().getString(R.string.campoena01b_cap_10p22a_11),new Input1Listener() {			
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
		f.agregar(p1, in22a);	
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {		
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10p22a,cg22a));		
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro = ((Enaho01BFragment) this.getParent()).getMiembro();
		CAMPOENA01B_A cap = enaho01BService.findCap01BAEntity(hogar);
		UtilDNCE.entityToFormulario(cap, f);
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
		
	*/
}
