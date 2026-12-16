package gob.inei.enaho.fragment.enaho01.dialog;

import java.util.Date;

import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap612Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class P612Dialog
extends DialogFragmentComponentItem
{	
	Formulario f;
	Formulario f2;
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	@FieldAnnotation(orderIndex=1)
	public IntegerField txt612a;

	public ButtonComponent btnAgregar;	
	public CheckBoxField cb604a_1;
	public CheckBoxField cb604a_2;
	public CheckBoxField cb604a_3;
	public CheckBoxField cb604a_4;
	public CheckBoxField cb604a_5;
	public CheckBoxField cb604a_6;
	public CheckBoxField cb604a_7;
	public CheckBoxField cb604a_8;
	Input1 in612a;
	
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rg612b;
	Input1 in612b;
	
	@FieldAnnotation(orderIndex=3)
	public IntegerField txt612c;
	Input1 in612c;	
	
	@FieldAnnotation(orderIndex=4)
	public IntegerField txt612c1;
	Input1 in612c1;	
	TextView ly612c1;
	
	LinearLayout ly612g_tit;
	LinearLayout ly612g;
	LinearLayout ly612h;
	LinearLayout ly612c1All;
	
	@FieldAnnotation(orderIndex=5)
	public IntegerField txt612g;
	Input1 in612g;	
	
	@FieldAnnotation(orderIndex=6)
	public IntegerField txt612h;
	Input1 in612h;	
	
	int anhoEncuesta;
	int anhoEntrevista;
	int mesEntrevista;
	int anhoArticulos;
	public Boolean inicio;
	
	public static final String SUBCODIGO = "01";

	@Override
	protected void buildFields(final String codigo) throws Exception {	
		setSubCodigo(SUBCODIGO);
		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
			
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P612N", codigo);
				reg.agregar("P612N1", getSubCodigo());
				reg.agregar("P612", "1");				
				reg.agregar("COMPLETO", "1");				
				enaho01Service.guardarCap612(reg);
			}
		});
		
		txt612a = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in612a = new IntegerFieldInput(txt612a).setLongitudMaxima(2);
		f.agregar("P612A",in612a);
		
		rg612b = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		//rg612b.sizeText(20);
		in612b = new RadioGroupOtherFieldInput(rg612b)
		.agregar("1", "Hogar")
		.agregar("2", "Trabajo")
		.agregar("3", "Para trabajo y hogar")
		;
		f.agregar("P612B",in612b);
		
		txt612c = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in612c = new IntegerFieldInput(txt612c)
		.setOmitible(true, Input.MISSING_4).setLongitudMaxima(4)
		
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(valor.trim().isEmpty())
					return ;
				
				int n612c = Integer.parseInt(valor);
				//PREGUNTA: P612-C1 EN QUÉ MES LO ADQUIRIÓ:
				boolean r1 = (n612c==anhoEncuesta-1 || n612c==anhoEncuesta);
				in612c1.setRelevancia(r1);
				
				//PREGUNTA: P612-G a P612-H
				boolean r2 = (n612c>=anhoArticulos); 
				in612g.setRelevancia(r2);
				in612h.setRelevancia(r2);
				
			}
		})
		
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!inicio) {
				int n612c = StringUtil.StringtoInt(valor);
				if(n612c>DateUtil.getAnhoActual())
					return "Revise el año ingresado";
				
				}
				return null;
			}
		})
		
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int n612c = StringUtil.StringtoInt(valor);
				if(n612c<1950)
					return "Revise el año ingresado";
				if(!(n612c>0))
					return "Debe ingresar un año mayor que cero";	
				if(n612c > anhoEncuesta)
					return "Si el año de la encuesta es " + anhoEncuesta + ", no puede modificar el año de adquisición a " + n612c;
				return null;
			}
		})		
		;		
		f.agregar("P612C",in612c);
		
		txt612c1 = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in612c1 = new IntegerFieldInput(txt612c1)
		.setOmitible(true, Input.MISSING_2).setLongitudMaxima(2)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				
				int n612c1 = Integer.parseInt(valor);				
				if(!(n612c1>0))
					return "Debe ingresar un mes mayor que cero";
				
				if(!in612c.isVacio()) {
					int n612c = Integer.parseInt(in612c.getValor());
					if(n612c==anhoEntrevista && n612c1>mesEntrevista)
						return "Para el año actual " + anhoEntrevista + ", el mes supera al mes actual " + mesEntrevista;
				}
				
				if(!(n612c1>=1 && n612c1<=12)) {
					return "Revise el mes ingresado";
				}
			
				return null;
			}
		})
		;
		f.agregar("P612C1",in612c1);
		
		txt612g = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in612g = new IntegerFieldInput(txt612g)
		.setOmitible(true, Input.MISSING_6)
		.setLongitudMaxima(6)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int n612g = Integer.parseInt(valor);
				if(!(n612g>0))
					return "Debe ingresar un monto mayor que cero";
				return null;
			}
		})
		.setOnCambioTextoListener(new OnCambioValor1Listener() {	
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(in612g.isMissing())
					in612h.setRelevancia(false);
			}
		})
		;
		f.agregar("P612G",in612g);
		
		txt612h = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in612h = new IntegerFieldInput(txt612h)
		//PREGUNTA: P612-G a P612-H
		.excluir((IntegerFieldInput)in612g)
		.setLongitudMaxima(6)
		.setOmitible(true, Input.MISSING_6)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int n612h = Integer.parseInt(valor);
				
				if(!(n612h>0))
					return "Debe ingresar un monto mayor que cero";
				
				return null;
			}
		})
		
		;
		f.agregar("P612H",in612h);
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
	
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.p612a,txt612a));
		in612a.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(ly=createQuestionSection(R.string.p612b,rg612b));
		in612b.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(createQuestionSection(R.string.p612c,createQuestionLabel(R.string.p612c_hint),txt612c));
		
		contenedor.addView(ly612c1All = createQuestionSection(R.string.p612c1,ly612c1 = createQuestionLabel(R.string.p612c1_hint),txt612c1));
		in612c1.setContenedor(new ContenedorGoneView(ly612c1All));
		
		contenedor.addView(ly612g_tit = createQuestionSection(R.string.p612g_tit));
		
		contenedor.addView(ly612g = createQuestionSection(R.string.p612g,createQuestionLabel(R.string.p612g_hint),txt612g));
		in612g.setContenedor(new ContenedorGoneView(ly612g,ly612g_tit));
		
		contenedor.addView(ly612h = createQuestionSection(R.string.p612h,txt612h));
		in612h.setContenedor(new ContenedorGoneView(ly612h));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {		
		inicio=true;
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		Date fecha = enaho01Service.findFecha602_612(getActivity(),hogar);
		anhoEncuesta = Configuracion.nANHO;
		anhoEntrevista = DateUtil.DateToAnho(fecha);
		mesEntrevista = DateUtil.DateToMes(fecha);
		anhoArticulos = anhoEncuesta - 9;
		
		Cap612Entity e = enaho01Service.findCap612Entity(hogar, codigo, getSubCodigo());
		UtilDNCE.entityToFormulario(e, f);
		
		//Date fecha = hogarService.getFechaEntrevista(hogar);
		
		
		String item = getNombreItem().replace("¿","").replace("?","");		
		replaceText(ly612c1, Util.getListHashMap("$", (anhoEncuesta-1)+"", "#", anhoEncuesta+""));
		replaceText(ly612g_tit, Util.getListHashMap("$", anhoArticulos+""));
		replaceText(ly612g, Util.getListHashMap("$", item));
		inicio=false;
		
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(this.getParentActivity(),hogar);
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.getParentActivity(),hogar)) {
			in612a.setRelevanciaFija(false);
			
			if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL) {
				//in612b.setRelevanciaFija(false);		
				in612c1.setRelevanciaFija(false);			
				in612g.setRelevanciaFija(false);
				in612h.setRelevanciaFija(false);
			}
		}
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}

	
}
