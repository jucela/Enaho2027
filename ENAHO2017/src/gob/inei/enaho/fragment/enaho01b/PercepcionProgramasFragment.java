package gob.inei.enaho.fragment.enaho01b;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import android.view.Gravity;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho01BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01B_B;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap700AEntity;
import gob.inei.enaho.model.entity.Cap700CEntity;
import gob.inei.enaho.model.entity.ProblemaPrincipal;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.android.form.ContenedorGoneView;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class PercepcionProgramasFragment
	extends Enaho01BFragment {
	
	private static final String FRAGMENTO = "01B_PERC_PROG";
	private RegistroImpl rlt;
	
	Formulario f;
	public Hogar hogar;
	
	protected Cap200Entity miembro;	
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgP034a;
	Input1 inP034a;
	
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rgP034b;
	Input1 inP034b;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rgP034c;
	Input1 inP034c;
	
	@FieldAnnotation(orderIndex=4)
	public RadioGroupOtherField rgP034d;
	Input1 inP034d;
	
	@FieldAnnotation(orderIndex=5)
	public RadioGroupOtherField rgP0037;
	Input1 inP0037;
	
	@FieldAnnotation(orderIndex=6)
	public IntegerField txtP038A1;
	Input1 inP038A1;
	
	@FieldAnnotation(orderIndex=7)
	public RadioGroupOtherField rgP038A;
	Input1 inP038A;	
	
	@FieldAnnotation(orderIndex=8)
	public SpinnerField spnP039B;
	Input1 inP039B;
	
	@FieldAnnotation(orderIndex=9) 
	public CheckBoxField cbP039B1;
	Input1 inP039B1;
	
	GrupoInputImpl g030;
	List<ProblemaPrincipal> programas = new ArrayList<ProblemaPrincipal>();
	List<ProblemaPrincipal> programas701 = new ArrayList<ProblemaPrincipal>();
	public TableComponentEnaho1 tabla;
	public TableComponentEnaho1 tabla2;
	public TableComponentEnaho1 tablac;
	public TableComponentEnaho1 tablad;
	public Cap700CEntity cap700;
	public Cap700AEntity cap700A;
	public ImageView imgDrawer;
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
//	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	@Override
	protected void buildFields() throws Exception {
		
		f = new Formulario(getCuestionarioContext());		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				//reg.agregar("COMPLETO", "1");
				enaho01BService.guardarCap1BB(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		g030 = new GrupoInputImpl(null);
		rgP034a = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_30p34a_1,R.string.campoena01b_cap_30p34a_2,R.string.campoena01b_cap_30p34a_3,R.string.campoena01b_cap_30p34a_4,R.string.campoena01b_cap_30p34a_5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP034a = new RadioGroupOtherFieldInput(rgP034a);
		g030.agregar(inP034a);
		f.agregar("P34A", inP034a);

		rgP034b = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_30p34a_1,R.string.campoena01b_cap_30p34a_2,R.string.campoena01b_cap_30p34a_3,R.string.campoena01b_cap_30p34a_4,R.string.campoena01b_cap_30p34a_5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP034b = new RadioGroupOtherFieldInput(rgP034b);
		g030.agregar(inP034b);
		f.agregar("P34B", inP034b);		
		
		rgP034c = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_30p34a_1,R.string.campoena01b_cap_30p34a_2,R.string.campoena01b_cap_30p34a_3,R.string.campoena01b_cap_30p34a_4,R.string.campoena01b_cap_30p34a_5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP034c = new RadioGroupOtherFieldInput(rgP034c);
		g030.agregar(inP034c);
		//f.agregar("P34C", inP034c);
		
		rgP034d = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_30p34a_1,R.string.campoena01b_cap_30p34a_2,R.string.campoena01b_cap_30p34a_3,R.string.campoena01b_cap_30p34a_4,R.string.campoena01b_cap_30p34a_5).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP034d = new RadioGroupOtherFieldInput(rgP034d);
		g030.agregar(inP034d);
		//f.agregar("P34D", inP034d);
		
		 
				f.agregar("P34C",inP034c);
				f.agregar("P34D",inP034d);
		
		
		tabla = new TableComponentEnaho1(getActivity(), this, false)
		.addHeaderProperty(R.string.campoena01b_cap_30p34_id, 1, "id")
		.addHeaderProperty(R.string.campoena01b_cap_30p34_programa, 4, "problema")
		;
		tabla.size(300, 720);
		
		tabla2 = new TableComponentEnaho1(getActivity(), this, false)
		.addHeaderProperty(R.string.campoena01b_cap_30p34_id, 1, "id")
		.addHeaderProperty(R.string.campoena01b_cap_30p34_programa, 4, "problema")
		;
		tabla2.size(300, 720);
		
		tablac = new TableComponentEnaho1(getActivity(), this, false)
		.addHeaderProperty(R.string.campoena01b_cap_30p34_id, 1, "id")
		.addHeaderProperty(R.string.campoena01b_cap_30p34_programa, 4, "problema")
		;
		tablac.size(300, 720);
		
		tablad = new TableComponentEnaho1(getActivity(), this, false)
		.addHeaderProperty(R.string.campoena01b_cap_30p34_id, 1, "id")
		.addHeaderProperty(R.string.campoena01b_cap_30p34_programa, 4, "problema")
		;
		tablad.size(300, 720);
		
		rgP0037 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_30p37_1,R.string.campoena01b_cap_30p37_2,R.string.campoena01b_cap_30p37_3,R.string.campoena01b_cap_30p37_4).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP0037 = new RadioGroupOtherFieldInput(rgP0037);		
		g030.agregar(inP0037);
		f.agregar("P37", inP0037);
		
		txtP038A1 = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		txtP038A1.setHint("S/.");
		inP038A1 = new IntegerFieldInput(txtP038A1)		
		.setMinimo(1)
		.setLongitudMaxima(5)
		.setOmitible(true,Input.MISSING_5)
		.setPositivo()
		;
		f.agregar("P38A1",inP038A1);
		
		rgP038A = new RadioGroupOtherField(this.getActivity(),R.string.campoena01b_cap_30p38a_1,R.string.campoena01b_cap_30p38a_2,R.string.campoena01b_cap_30p38a_3).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP038A = new RadioGroupOtherFieldInput(rgP038A);		
		g030.agregar(inP038A);
		f.agregar("P38A", inP038A);	
		
		spnP039B = EnahoUtil.getSpinnerField(getActivity(), altoComponente);
		inP039B  = new SpinnerFieldInput(spnP039B).setMostrarSoloValor()				
		.agregar("", "")
		.agregar("1", "   1")
		.agregar("2", "  2")		
		.agregar("3", "  3")		
		.agregar("4", "  4")		
		.agregar("5", "  5")		
		.agregar("6", "  6")		
		.agregar("7", "  7")		
		.agregar("8", "  8")		
		.agregar("9", "  9")		
		.agregar("10", "  10")
		;
		
		f.agregar("P39B1", inP039B);
		
		cbP039B1 = new CheckBoxField(this.getActivity());
		cbP039B1.setTag("1:0");
		cbP039B1.setText("NO SABE / NO RECUERDA");
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		params.weight = 1.0f;
		cbP039B1.setLayoutParams(params);				
		inP039B1 = new CheckBoxFieldInput(cbP039B1)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !valor.equals("1");
				inP039B.setRelevancia(r);				
			}
			
		})
		;
		f.agregar("P39B2", inP039B1);	
		
		
		
		f.setRequeridoInicial(true);
		
		imgDrawer = new ImageView(getActivity());
		imgDrawer.setImageResource(R.drawable.tarjeta4);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException {		
		LinearLayout lytitulo;
		contenedor.addView(lytitulo = createQuestionSection(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.campoena01b_cap_34),EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_34_hint)));		
		LinearLayout lyp34a;
		contenedor.addView(lyp34a = createQuestionSection(R.string.campoena01b_cap_30p34a,Gravity.START|Gravity.CENTER_VERTICAL,tabla.getTableView(), rgP034a));
		LinearLayout lyp34b;
		contenedor.addView(lyp34b = createQuestionSection(R.string.campoena01b_cap_30p34b,Gravity.START|Gravity.CENTER_VERTICAL,tabla2.getTableView(),rgP034b));
		inP034a.setContenedor(new ContenedorGoneView(lyp34a,lyp34b,lytitulo));

		
			LinearLayout lytituloc;
			contenedor.addView(lytituloc = createQuestionSection(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.campoena01b_cap_34c),EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_34c_hint)));		
			LinearLayout lyp34c;
			contenedor.addView(lyp34c = createQuestionSection(R.string.campoena01b_cap_30p34c,Gravity.START|Gravity.CENTER_VERTICAL,tablac.getTableView(), rgP034c));			LinearLayout lyp34d;
			contenedor.addView(lyp34d = createQuestionSection(R.string.campoena01b_cap_30p34d,Gravity.START|Gravity.CENTER_VERTICAL,tablad.getTableView(),rgP034d));
			inP034c.setContenedor(new ContenedorGoneView(lyp34c,lyp34d,lytituloc));
		
		LinearLayout ly;
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(this.getActivity(), R.string.campoena01b_cap_37));		
		contenedor.addView(ly=createQuestionSection(R.string.campoena01b_cap_30p37,Gravity.START|Gravity.CENTER_VERTICAL,rgP0037));
		inP0037.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(ly=createQuestionSection(R.string.campoena01b_cap_30p38a1,createQuestionLabel(R.string.campoena01b_cap_30p38a1_hint),txtP038A1));
		inP038A1.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(ly=createQuestionSection(R.string.campoena01b_cap_30p38a,Gravity.START|Gravity.CENTER_VERTICAL,rgP038A));
		inP038A.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(ly=createQuestionSection(R.string.campoena01b_cap_30p39b,createQuestionLabel(R.string.campoena01b_cap_39_hint4),spnP039B,cbP039B1));
		inP039B1.setContenedor(new ContenedorGoneView(ly));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		cap700 = enaho01Service.findCap700CEntity(hogar);
		cap700A = enaho01Service.findCap700AEntity(hogar);
		if (!(cap700 == null)) 
			cargarTabla();
		else {
			inP034a.setRelevancia(false);
			inP034b.setRelevancia(false);
		}
		
		if (!(cap700A == null)) 
			cargarTabla701();
		else {
			inP034c.setRelevancia(false);
			inP034d.setRelevancia(false);
		}
		
		CAMPOENA01B_B e = enaho01BService.findCap01BBEntity(hogar);
		entityToFormulario(e, f);
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), hogar)) {
			inP034a.setRelevanciaFija(false);
			inP034b.setRelevanciaFija(false);
			inP034c.setRelevanciaFija(false);
			inP034d.setRelevanciaFija(false);
			inP0037.setRelevanciaFija(false);
			//inP038A1.setRelevanciaFija(false);
			inP038A.setRelevanciaFija(false);
			inP039B.setRelevanciaFija(false);
			inP039B1.setRelevanciaFija(false);
		}
	}
	
	public final void cargarTabla() throws Exception {
		programas = new ArrayList<ProblemaPrincipal>();
		Integer id=1;
		ProblemaPrincipal item;		
		ProblemaPrincipal item28;
		if (cap700.p71014.equals("14")) {//NO RECIBIO
			inP034a.setRelevancia(false);
			inP034b.setRelevancia(false);
		} else {
			int n = 15;
			if(EnahoUtil.aplicarCuestionario(getActivity(), hogar)==TipoCuestionario.COVID19_COMPLETO) {
				n = 34;
			}
			for (int i=1;i<=n; i++){
				item = new ProblemaPrincipal();		
				if (String.valueOf(i).equals(cap700.getValorString("p710"+i))) {
					item.problema=findProblemaByCodigo(i);
					item.prioridad="";
					item.id=id;
					programas.add(item);
					++id;
				}
			}				
//			item28 = new ProblemaPrincipal();		
//			item28.problema=findProblemaByCodigo(28);
//			item28.prioridad="";
//			item28.id=28;
//			programas.add(item28);			
		}
		tabla.setData(programas);
		tabla2.setData(programas);
	}
	
	protected final String findProblemaByCodigo(Integer codigo) throws SQLException {
		String resultado = "";
		switch (codigo) {		
		case 11: resultado = enaho01Service.findDescripcionOtrosHogarById(hogar, "P710", "11"); 
			break;
		case 12: resultado = enaho01Service.findDescripcionOtrosHogarById(hogar, "P710", "12");
			break;
		case 13: resultado = enaho01Service.findDescripcionOtrosHogarById(hogar, "P710", "13");
			break;
		default:
			String p = EnahoUtil.getMap710().get(codigo+"");
			if(p!=null)
				resultado = p;
		} 
		return resultado;
	}
	
	public final void cargarTabla701() throws Exception {
		programas701 = new ArrayList<ProblemaPrincipal>();
		Integer id=1;
		ProblemaPrincipal item;		
		if (cap700A.p7019.equals("9")) {
			inP034c.setRelevancia(false);
			inP034d.setRelevancia(false);
		} else {
			int n = 8;
			if(EnahoUtil.aplicarCuestionario(getActivity(), hogar)==TipoCuestionario.COVID19_COMPLETO) {
				n = 10;
			}
			for (int i=1;i<=n; i++){
				item = new ProblemaPrincipal();
				if (cap700A.getValorString("p701"+i).equals(String.valueOf(i))) {
					item.problema=findProblemaByCodigo701(i);
					item.prioridad="";
					item.id=id;
					programas701.add(item);
					++id;
				}
			}			
		}
		tablac.setData(programas701);
		tablad.setData(programas701);
	}
	
	protected final String findProblemaByCodigo701(Integer codigo) throws SQLException {
		String resultado = "";
		switch (codigo) {	
		case 6: resultado = enaho01Service.findDescripcionOtrosHogarById(hogar, "P701", "6"); 
			break;
		case 7: resultado = enaho01Service.findDescripcionOtrosHogarById(hogar, "P701", "7");
			break;
		case 8: resultado = enaho01Service.findDescripcionOtrosHogarById(hogar, "P701", "8");
			break;	
		default:
			String p = EnahoUtil.getMap701().get(codigo+"");
			if(p!=null)
				resultado = p;
			break;
		} 
		return resultado;
	}

	

	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - PERCEPCION DEL HOGAR";
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01B(miembro, "01B", "03", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

}
