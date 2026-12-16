package gob.inei.enaho.fragment.agua;


import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.IntegerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CapAguaEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.StringUtil;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

@Deprecated
public class Agua02Dialog
//extends DialogFragmentComponentItem
{
	/*
	Formulario f;
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	
	@FieldAnnotation(orderIndex = 1)
	public IntegerField txt03a;
	public Input1 in03a;	
	
	@FieldAnnotation(orderIndex=2)
	public CheckGroupOtherField cg03b;
	CheckGroupOtherFieldInput in03b;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		final String p3a = "AGUA3"+codigo+"2";
		final String p3b = "AGUA3"+codigo+"3";
		final String p3c = "AGUA3"+codigo+"4";
		final String p3d = "AGUA3"+codigo+"5";
			
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("AGUA3"+codigo+"1", "1");
				enaho01Service.guardarCapAgua(reg);
			}
		});
		
		txt03a = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in03a = new IntegerFieldInput(txt03a)
		.setLongitudMaxima(2)
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if(valor!=null && !valor.isEmpty() ) {
					Integer n01a = StringUtil.StringtoInt(valor);
				    if (n01a>24) return "NO PUEDE INGRESAR UN VALOR MAYOR A 24";
				}
				return null;
			}
		})		
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				Integer n01a = StringUtil.StringtoInt(valor);
			    if (n01a==0) return "DEBE INGRESAR UN VALOR MAYOR A CERO";
				return null;
			}
		})
		;
		f.agregar(p3a,in03a);
		
		cg03b = new CheckGroupOtherField(getActivity(), "0", altoComponente+15, 640);
		in03b = new CheckGroupOtherFieldInput(cg03b);
		in03b.agregar("1", getResources().getString(R.string.agua_p3_c), p3b)
		.agregar("2", getResources().getString(R.string.agua_p3_d), p3c)
		.agregar("3", getResources().getString(R.string.agua_p3_e), p3d)
		;		
		f.agregar(in03b);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		contenedor.addView(createQuestionSection(R.string.agua_p3_a,txt03a));
		contenedor.addView(createQuestionSection(R.string.agua_p3_b,cg03b));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		CapAguaEntity e = enaho01Service.findCapAguaEntity(hogar);
		UtilDNCE.entityToFormulario(e, f);
		txt03a.requestFocus(); 
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
		
	*/
}
