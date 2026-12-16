package gob.inei.enaho.fragment.enaho01;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.GridFormComponentListener;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.util.OnItemSetValue;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap613Entity;
import gob.inei.enaho.model.entity.Cap613HEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap613Dialog
extends DialogFragmentComponentWithoutXML
{
	
	private static final String FRAGMENTO = "613";
	private RegistroImpl rlt;
	private final Cap602Fragment fragmento;
	
	
	@FieldAnnotation(orderIndex=1) 
	public SpinnerField spnInformante;
	SpinnerFieldInput inInformante;	
	
	@FieldAnnotation(orderIndex=2) 
	public RadioGroupOtherField rg613a; 
	Input1 in613a;
	LinearLayout ly613a;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rg613b; 
	Input1 in613b;
	LinearLayout ly613b;
	
	@FieldAnnotation(orderIndex=4)
	public TextAreaField txt613c;
	public Input1 in613c;
	
	@FieldAnnotation(orderIndex=5) 
	public CheckBoxField cb613d1;
	public CheckGroupOtherField cg613d;	
	Input1 in613d;
	
	@FieldAnnotation(orderIndex=6)
	public CheckBoxField cb613e1;
	public CheckGroupOtherField cg613e; 
	Input1 in613e;
	
	@FieldAnnotation(orderIndex=7)
	public CheckBoxField cb613f1;
	public CheckGroupOtherField cg613f; 
	CheckGroupOtherFieldInput in613f;
	LinearLayout ly613f;
	Periodo interv613f;
	
	@FieldAnnotation(orderIndex=8)
	public CheckBoxField cb613g1;
	public CheckGroupOtherField cg613g; 
	Input1 in613g;
	
	GridFormComponent gf613h;
	LinearLayout ly613h;
	
	@FieldAnnotation(orderIndex=9)
	public CheckBoxField cb613i1;
	public CheckGroupOtherField cg613i; 
	Input1 in613i;	
		
	ButtonComponent btnObs;	
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
//	private SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	public Hogar hogar;
	private Formulario f;
	private Cap613Entity cap;
	
	public Cap613Dialog(Cap602Fragment fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 613G";
	}
			
	@Override
	protected void buildFields() throws Exception {
		hogar = fragmento.getActivityParent().getHogar();
//		ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
//		int mes = StringUtil.StringtoInt(c.mes);
		
		f = new Formulario(fragmento.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				
				if(in613f.isRelevante()) {
					reg.agregar("P613F12M", DateUtil.DateToMesString(interv613f.getFin()) );
					reg.agregar("P613F12A", DateUtil.DateToAnhoString(interv613f.getFin()) );
				}
				else {
					reg.agregar("P613F12M", null);
					reg.agregar("P613F12A", null);
				}				
				enaho01Service.guardarCap602G(reg);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("CODINFOR", inInformante.getValor());				
				hogarService.guardarLogTiempo(rlt,map);
			}
		});	
		spnInformante = EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		spnInformante.size(altoComponente + 50, 600);
		inInformante = new SpinnerFieldInput(spnInformante);
		inInformante.setEtiquetaCorta("Informante");
		inInformante.setMostrarSoloEtiqueta();
		f.agregar("CODINFOR",inInformante);
		
		rg613a = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		in613a = new RadioGroupOtherFieldInput(rg613a)
		.agregar("1", "Si")
		.agregar("2", "No")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = "1".equals(valor);
				in613b.setRelevancia(r);
				in613c.setRelevancia(r);
				in613d.setRelevancia(r);
				in613e.setRelevancia(r);
				in613f.setRelevancia(r);
				in613g.setRelevancia(r);
				gf613h.setRelevancia(r);
				in613i.setRelevancia(r);
			}
		})
		;
		f.agregar("P613A",in613a);
	
		rg613b = new RadioGroupOtherField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
		in613b = new RadioGroupOtherFieldInput(rg613b)
		.agregar("1", "Si")
		.agregar("2", "No")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {	
				boolean r = valor.equals("1");
				in613c.setRelevancia(r);
				in613d.setRelevancia(valor.equals("2"));
				
				in613e.setRelevancia(r);
				in613f.setRelevancia(r);
				in613g.setRelevancia(r);
				gf613h.setRelevancia(r);
				in613i.setRelevancia(r);
			}
		})
		;
		f.agregar("P613B",in613b);
				
		txt613c = new TextAreaField(getActivity()).size(altoComponente*3, 400).maxLength(100).soloTexto();
		in613c = new TextAreaFieldInput(txt613c);		
		f.agregar("P613C",in613c);
		
		cg613d = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);		
		in613d = new CheckGroupOtherFieldInput(cg613d)
		.agregar("1", "Tengo suficientes ingresos/no necesito?","P613D1")
		.agregar("2", "Recibo alimentos preparados regalados por miembros de otro hogar","P613D2")
		.agregar("3", "Recibo alimentos crudos regalados por miembros de otro hogar","P613D3")
		.agregar("4", "Su vivienda no pertenece a la jurisdicción donde está ubicada la olla","P613D4")
		.agregar("5", "No cumple con los requisitos","P613D5")
		.agregarOtro("6","Otro","P613D6", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P613D", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P613D", "1", valor);
			}
		})
		;
		cb613d1 = cg613d.getCheckBoxField("1");
		f.agregar(in613d);
				
		cg613e = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		in613e = new CheckGroupOtherFieldInput(cg613e)
		.agregar("1", "No tenía trabajo","P613E1")
		.agregar("2", "Sus ingresos no le alcanzaban","P613E2")
		.agregar("3", "Vendían a precio económico","P613E3")
		.agregar("4", "Por falta de tiempo para cocinar","P613E4")
		.agregarOtro("5", "Otra razón(Especifique)","P613E5", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P613E", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P613E", "1", valor);
			}
		})
		;
		cb613e1 = cg613e.getCheckBoxField("1");
		//f.agregar("P613E",in613e);
		f.agregar(in613e);
		
		cg613f = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		in613f = new CheckGroupOtherFieldInput(cg613f);
		for(int i=1;i<=3;i++) {
			in613f.agregar(""+i,"","P613F"+i);
		}
		in613f.setOnCambioValorAlternoListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				TextView tv = (TextView)ly613h.getChildAt(0);
				tv.setText(getResources().getString(R.string.p613h));
				String ultimoMes = null;
				for(int i=1;i<=3;i++) {
					CheckBoxField cbi = cg613f.getCheckBoxField(""+i);
					if(cbi.isChecked()) {
						ultimoMes = cbi.getText().toString().substring(3);
					}
				}
				if(ultimoMes!=null)
					replaceText(ly613h, Util.getListHashMap("$", ultimoMes));				
			}
		});
		cb613f1 = cg613f.getCheckBoxField("1");
		f.agregar(in613f);
		
		
		cg613g = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		in613g = new CheckGroupOtherFieldInput(cg613g)
		.agregar("1", "¿Preparados?","P613G1")
		.agregar("2", "¿Crudos?","P613G2")
		.setOnCambioValorAlternoListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !valor.equals("2");
				gf613h.setRelevancia(r);
				in613i.setRelevancia(r);
			}
		})
		;
		cb613g1 = cg613g.getCheckBoxField("1");
		f.agregar(in613g);
		
		gf613h = new GridFormComponent(this, altoComponente, 400, Cap613HDialog.class, false,0);
		gf613h.agregar("1", "Desayuno?");
		gf613h.agregar("2", "Almuerzo?");
		gf613h.agregar("3", "Cena?");		
		gf613h.setRequerido(true);
		gf613h.setOmitible(false);
		
		gf613h.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public List<Cap613HEntity> onAntesGuardar() throws Exception {
				return enaho01Service.findCap613HEntity(hogar);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {				
				//if(item.isEspecifique()) {
				//	enaho01Service.guardarOtrosHogar(hogar, "P602", item.getCodigo(), item.getEspecifique());
				//}
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {	
				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P613HN", item.getCodigo());
				reg.agregar("P613H", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				
				reg.agregar("P613H1", null);
				reg.agregar("P613H2", null);
				reg.agregar("P613H3", null);
				reg.agregar("P613H4", null);
				reg.agregar("P613H5", null);				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				
				enaho01Service.guardarCap613H(reg);				
			}
		});
		
		gf613h.setListener(new GridFormComponentListener() {
			
			@Override
			public void onTodosNo() throws Exception {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void onCambioValor(String codigo, String subcodigo, boolean si) throws Exception {
							
			}
		});
		
		cg613i = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		in613i = new CheckGroupOtherFieldInput(cg613i)
		.agregar("1", "Conseguí trabajo/ya no necesita","P613I1")
		.agregar("2", "Subió de precio","P613I2")
		.agregar("3", "Sirven poco","P613I3")
		.agregar("4", "Dispongo de tiempo para cocinar","P613I4")
		.agregarOtro("5", "Otra razón(Especifique)","P613I5", new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P613I", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P613I", "1", valor);
			}
		})
		;
		cb613i1 = cg613i.getCheckBoxField("1");
		f.agregar(in613i);
						
		btnObs = new ButtonComponent(getActivity());
		btnObs.setSize(300, altoComponente);
		btnObs.setText("Observaciones");
		btnObs.setOnClickListener(new View.OnClickListener() {		
			@Override
			public void onClick(View v) {
				((CuestionarioFragmentActivity)fragmento.getActivity()).abrirObservacionesEnaho01(hogar, "613", "1", (FragmentForm) fragmento);
			}
		});
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c613tit));
		contenedor.addView(createQuestionSection(R.string.informante, spnInformante));
		
		contenedor.addView(ly613a=createQuestionSection(R.string.p613a,rg613a));
				
		contenedor.addView(ly613b=createQuestionSection(R.string.p613b,rg613b));
		in613b.setContenedor(new ContenedorGoneView(ly613b));
		
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.p613c,txt613c));
		in613c.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.p613d,cg613d));
		in613d.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly=createQuestionSection(R.string.p613e,cg613e));
		in613e.setContenedor(new ContenedorGoneView(ly));
			
		contenedor.addView(ly613f=createQuestionSection(R.string.p613f,cg613f));
		in613f.setContenedor(new ContenedorGoneView(ly613f));
		
		contenedor.addView(ly=createQuestionSection(R.string.p613g,cg613g));
		in613g.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly613h = createQuestionSection(R.string.p613h, gf613h.component()));	
		gf613h.setContenedor(ly613h);
		
		contenedor.addView(ly=createQuestionSection(R.string.p613i,cg613i));
		in613i.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(createQuestionSection(btnObs));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(fragmento.getActivityParent().getHogar(),null,null,FRAGMENTO);
		inInformante.limpiarItems();
		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantes(hogar);
		inInformante.agregar("00", "Omisión de datos");		
		//inInformante.agregar("","");
		inInformante.setMostrarSoloEtiqueta();
		for(Cap200Entity c : lista) {
			inInformante.agregar(c.p201,c.getOrdenNombresApellidosYMas());
		}
		
		Date fecha = enaho01Service.findFecha602_612(getActivity(),hogar);	
		
		Periodo interv = DateUtil.getUltimosMeses(3,fecha);
		//Periodo interv = DateUtil.getUltimosMeses(11,fecha,true);
		String a = DateUtil.DateToNombreMes_Anho(interv.getInicio());
		String b = DateUtil.DateToNombreMes_Anho(interv.getFin());
		replaceText(ly613a, Util.getListHashMap("$", a+" a "+b));
		replaceText(ly613b, Util.getListHashMap("$", a+" a "+b));
		
		//interv613f = DateUtil.getUltimosMeses(11,fecha,true);
		interv613f = DateUtil.getUltimosMeses(3,fecha);
		a = DateUtil.DateToNombreMes_Anho(interv613f.getInicio());
		b = DateUtil.DateToNombreMes_Anho(interv613f.getFin());
		replaceText(ly613f, Util.getListHashMap("$", a+" a "+b));
		Calendar cal = Calendar.getInstance();
		cal.setTime(interv613f.getInicio());
		for(int i=1;i<=3;i++) {	
			String anhomes = DateUtil.DateToNombreMes_Anho(cal.getTime());
			cg613f.getCheckBoxField(i+"").setText(i+". "+anhomes);
			cal.add(Calendar.MONTH, 1);
		}		
		
		//replaceText(ly613h, Util.getListHashMap("$", DateUtil.DateToNombreMes_Anho(interv.getFin())));
		gf613h.setValue(new OnItemSetValue(enaho01Service.findCap613HEntity(hogar)) {				
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				//return enaho01Service.findDescripcionOtrosHogarById(hogar, "P602", it.getCodigo());
				return null;
			}
		});
		
		cap = enaho01Service.findCap613Entity(hogar);
		UtilDNCE.entityToFormulario(cap, f);	
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return gf613h.guardar() && f.guardar();
	}	

}
