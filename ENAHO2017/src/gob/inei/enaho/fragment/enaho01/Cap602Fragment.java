package gob.inei.enaho.fragment.enaho01;

import java.util.Date;
import java.util.List;

import android.support.v4.app.FragmentManager;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.TextAreaField;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.GridFormComponentListener;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.Restriccion;
import gob.inei.dnce.util.OnItemSetValue;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.TextAreaFieldInput;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.P602A1Dialog;
import gob.inei.enaho.fragment.enaho01.dialog.P602Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap600Entity;
import gob.inei.enaho.model.entity.Cap602AEntity;
import gob.inei.enaho.model.entity.Cap602Entity;
import gob.inei.enaho.model.entity.Cap613Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion0;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap602Fragment 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "602";
	private RegistroImpl rlt;

	GridFormComponent gf602;
	LinearLayout ly602;
	
	LabelComponent lyBeneficiariosOC;
	RadioButton rbBeneficiariosOC;
	
	//@FieldAnnotation(orderIndex=1)
	public TextAreaField txt602oc;
	public Input1 in602oc;
	
	public CheckGroupOtherField cg602e9; 
	Input1 in602e9;
	
	GridFormComponent gf602a1;
	LinearLayout ly602a1;
	
	LabelComponent ly602a1Titulo;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	public Hogar hogar;
	
	private Formulario f;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 602";
	}
	
	@SuppressWarnings("unused")
	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
		ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
		int mes = StringUtil.StringtoInt(c.mes);
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());						
				enaho01Service.guardarCap600(reg);
				
				if(rbBeneficiariosOC.getVisibility()!=View.VISIBLE) {
					enaho01Service.eliminarCap602G(hogar);
				}
				
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		gf602 = new GridFormComponent(this, altoComponente, 400, P602Dialog.class, false,1);		
		int ancho=200;		
		gf602.addComponent(crearLabelComponent("A. ¿Vaso de leche preparado?",ancho,2*altoComponente));
		gf602.agregarEspecifique("1", null);		
		gf602.addComponent(1,3,crearLabelComponent("B. ¿Comedor Popular?",ancho));
		gf602.agregar("2", "Desayuno?");
		gf602.agregar("3", "Almuerzo?");
		gf602.agregar("4", "Cena?");
		if(Configuracion.nANHO<2022 || (Configuracion.nANHO==2022 && mes<4)) {
			gf602.addComponent(1,3,crearLabelComponent("C. ¿Club de madres, cocina popular y otros?",ancho));
			gf602.agregarEspecifique("5", "Desayuno?");
			gf602.agregarEspecifique("6", "Almuerzo?");
			gf602.agregarEspecifique("7", "Cena?");
		}
		else {
			if((Configuracion.nANHO==2022 && mes>=8) || Configuracion.nANHO>2022) {
				gf602.addComponent(1,4,crearLabelComponent("C3. ¿Olla común?",ancho));
				gf602.agregar("14", "Desayuno?");
				gf602.agregar("15", "Almuerzo?");
				gf602.agregar("16", "Cena?");
				
				lyBeneficiariosOC = crearLabelComponent("Beneficiarios",50);
				gf602.addComponent(1,1,lyBeneficiariosOC);
				rbBeneficiariosOC = new RadioButton(getActivity());
				rbBeneficiariosOC.setText("Abrir");
				rbBeneficiariosOC.setOnClickListener(new View.OnClickListener() {					
					@Override
					public void onClick(View arg0) {
						abrir613();
					}
					
				});
				rbBeneficiariosOC.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, altoComponente));
				gf602.addComponent(1,1,rbBeneficiariosOC);
			}
			gf602.addComponent(1,3,crearLabelComponent("C1. ¿Club de madres?",ancho));
			gf602.agregar("8", "Desayuno?");
			gf602.agregar("9", "Almuerzo?");
			gf602.agregar("10", "Cena?");
			gf602.addComponent(1,3,crearLabelComponent("C2. ¿Cocina popular?",ancho));
			gf602.agregar("11", "Desayuno?");
			gf602.agregar("12", "Almuerzo?");
			gf602.agregar("13", "Cena?");
			if(Configuracion.nANHO==2022 && mes>=4 && mes<=7) {
				gf602.addComponent(1,3,crearLabelComponent("C3. ¿Olla común?",ancho));
				gf602.agregar("14", "Desayuno?");
				gf602.agregar("15", "Almuerzo?");
				gf602.agregar("16", "Cena?");				
			}
			gf602.addComponent(1,3,crearLabelComponent("C. ¿Otros?",ancho));
			gf602.agregarEspecifique("5", "Desayuno?");
			gf602.agregarEspecifique("6", "Almuerzo?");
			gf602.agregarEspecifique("7", "Cena?");
		}
		
		gf602.setRequerido(true);
		gf602.setOmitible(false);
		
		gf602.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public List<Cap602Entity> onAntesGuardar() throws Exception {
				return enaho01Service.findCap602Entity(hogar);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {				
				if(item.isEspecifique()) {
					enaho01Service.guardarOtrosHogar(hogar, "P602", item.getCodigo(), item.getEspecifique());
				}
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {						
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P602N", item.getCodigo());
				reg.agregar("P602", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				
				reg.agregar("P602A", null);
				reg.agregar("P602B", null);
				reg.agregar("P602C", null);
				reg.agregar("P602D1", null);
				reg.agregar("P602D2", null);
				reg.agregar("P602D3", null);
				reg.agregar("P602E1", null);
				reg.agregar("P602E2", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				
				enaho01Service.guardarCap602(reg);
			}
		});
		
		gf602.setListener(new GridFormComponentListener() {
			
			@Override
			public void onTodosNo() throws Exception {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void onCambioValor(String codigo, String subcodigo, boolean si) throws Exception {
				String p602_14 = gf602.getValor("14");
				String p602_15 = gf602.getValor("15");
				String p602_16 = gf602.getValor("16");
				
				boolean r1 = "1".equals(p602_14) || "1".equals(p602_15) || "1".equals(p602_16);
				in602oc.setRelevancia(r1);
				in602e9.setRelevancia(r1);
				
				boolean r2 = "2".equals(p602_14) && "2".equals(p602_15) & "2".equals(p602_16);				
				lyBeneficiariosOC.setVisibility(r2?View.VISIBLE:View.GONE);
				rbBeneficiariosOC.setVisibility(r2?View.VISIBLE:View.GONE);
				
				if(!isCargaInicial()) {
					if(r2 && (codigo.equals("14") || codigo.equals("15") || codigo.equals("16"))) {
						abrir613();
					}
				}
			}
		});
		
		///////////////////////////
		
		txt602oc = new TextAreaField(getActivity()).size(altoComponente*3, 400).maxLength(100).soloTexto();
		in602oc = new TextAreaFieldInput(txt602oc);		
		f.agregar("P602OC",in602oc);
		
		cg602e9 = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		in602e9 = new CheckGroupOtherFieldInput(cg602e9)
		.agregar("1", "No tengo/tenía trabajo","P602E9_1")
		.agregar("2", "Sus ingresos no le alcanzan/alcanzaba","P602E9_2")
		.agregar("3", "Venden/Vendían a precio económico","P602E9_3")
		.agregar("4", "Por falta de tiempo para cocinar","P602E9_4")
		.agregarOtro("5","Otro","P602E9_5",new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P602E9", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01Service.guardarOtrosHogar(hogar, "P602E9", "1", valor);
			}
		})
		;
		//f.agregar("P602E9",in602e9);
		f.agregar(in602e9);
		
		///////////////////////////
		
		gf602a1 = new GridFormComponent(this, altoComponente, 500, P602A1Dialog.class);
		gf602a1.setMostrarSoloEtiqueta();
		gf602a1.agregar("1", "D. Desayuno Escolar?");
		gf602a1.agregar("2", "E. Almuerzo Escolar?");
		gf602a1.agregarEspecifique("3","F.");
		gf602a1.agregarEspecifique("4","G.");
		gf602a1.agregarEspecifique("5","H.");
		
		gf602a1.setRequerido(true);
		//gf602a1.setOmitible(true);
		gf602a1.setOmitible(false);
		
		gf602a1.setRestriccion(new Restriccion() {			
			@Override
			public String validar() throws Exception {
				String f = gf602a1.getValor("3");
				String g = gf602a1.getValor("4");
				String h = gf602a1.getValor("5");
				
				if(f==null) f = "";
				if(g==null) g = "";
				if(h==null) h = "";
				
				if(
					(f.equals("1") && !g.equals("1") && !h.equals("1")) ||
					(f.equals("1") && g.equals("1") && !h.equals("1")) ||
					(f.equals("1") && g.equals("1") && h.equals("1"))  ||
					(f.equals("2") && g.equals("2") && h.equals("2"))
						)
					return null;
				
				return "P602A1: En F, G y H no puede existir una fila en blanco antes de un item especificado";
			}
		});
		
		gf602a1.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public List<Cap602AEntity> onAntesGuardar() throws Exception {
				return enaho01Service.findCap602AEntity(hogar);
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P602AN", item.getCodigo());
				reg.agregar("P602A1", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				
				reg.agregar("P602A2", null);
				reg.agregar("P602B2", null);
				reg.agregar("P602C2", null);
				reg.agregar("P602DA1", null);
				reg.agregar("P602DA2", null);
				reg.agregar("P602DA3", null);
				reg.agregar("P602E3", null);
				reg.agregar("P602E4", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				enaho01Service.guardarCap602A(reg);
			}
			
			@Override
			public void onGuardar(Pregunta pregunta) throws Exception {
				if(pregunta.isEspecifique()) {
					enaho01Service.guardarOtrosHogar(hogar, "P602A1", pregunta.getCodigo(), pregunta.getEspecifique());
				}				
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}			
			
		});
		
		f.addRestriccion(new Restriccion0() {			
			@Override
			public String validar() throws Exception {
				String p602_14 = gf602.getValor("14");
				String p602_15 = gf602.getValor("15");
				String p602_16 = gf602.getValor("16");				
				if(rbBeneficiariosOC.getVisibility()==View.VISIBLE) {
					Cap613Entity cap = enaho01Service.findCap613Entity(hogar);
					if(cap==null)
						return "Falta indicar beneficiarios de olla común";
				}
				return null;
			}
		});
		f.setRequeridoInicial(true);
		
	}
	
	private void abrir613() {
		Cap602Fragment f = Cap602Fragment.this;
		Cap613Dialog d = new Cap613Dialog(f);
		d.setParent(f);
		FragmentManager fm = f.getFragmentManager();
		d.show(fm, "dialogTag");
	}
	
	private LabelComponent crearLabelComponent(String texto, int ancho) {
		return crearLabelComponent(texto,ancho,altoComponente);
	}
	
	private LabelComponent crearLabelComponent(String texto, int ancho, int alto) {
		return new LabelComponent(this.getActivity())
		.textSize(20)	
		.size(alto, ancho)
		.centrar().negrita().colorFondo(R.color.griscabece)
		.text(texto)
		;		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.p602_tit));
		contenedor.addView(ly602 = createQuestionSection(R.string.p602, gf602.component()));
		contenedor.addView(EnahoUtil.getAviso(getActivity(), R.string.p602oc_tit));
		LinearLayout ly;
		contenedor.addView(ly = createQuestionSection(R.string.p602oc, txt602oc));	
		in602oc.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(ly=createQuestionSection(R.string.p602e9,cg602e9));
		in602e9.setContenedor(new ContenedorGoneView(ly));
		contenedor.addView(ly602a1Titulo = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.p602a1_tit));		
		contenedor.addView(ly602a1 = createQuestionSection(R.string.p602a1, gf602a1.component()));		
		gf602a1.setContenedor(ly602a1Titulo,ly602a1);
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		
		Date fecha = enaho01Service.findFecha602_612(getActivity(),hogar);		
		
		Periodo ult15 = DateUtil.getUltimosDias(15,fecha);		
		replaceText(ly602, Util.getListHashMap("$", ult15.getInicioFinString()));
		replaceText(ly602a1, Util.getListHashMap("$", ult15.getInicioFinString()));
		
		gf602.setValue(new OnItemSetValue(enaho01Service.findCap602Entity(hogar)) {				
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P602", it.getCodigo());
			}
		});
		
		/////////////////////////////////////////
		
		Cap600Entity c = enaho01Service.findCap600Entity(hogar);
		entityToFormulario(c, f);
		
		Cap613Entity cap = enaho01Service.findCap613Entity(hogar);
		rbBeneficiariosOC.setChecked(cap!=null);
				
		/////////////////////////////////////////
		
		List<Cap200Entity> lista14 = enaho01Service.findCap200Menores14ParaCap602ByHogar(hogar);
		if(lista14.isEmpty()) {
			gf602a1.setRelevancia(false);
		}
		
		gf602a1.setValue(new OnItemSetValue(enaho01Service.findCap602AEntity(hogar)) {			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P602A1", it.getCodigo());
			}
		});
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return f.guardar() && gf602.guardar() && gf602a1.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar() && gf602.guardarSinValidar() && gf602a1.guardarSinValidar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "602", "1", this);
	}
	
//  Comentado porque fecha600 solo se aplica para cap601	
//	@Override
//	public boolean preCargarDatos(boolean adelantar) throws Exception {
//		hogar = this.getActivityParent().getHogar();
//		if (enaho01Service.findFecha600(hogar)==null) {
//			getActivityParent().nextFragment(FragmentoEnaho.CAP600.ordinal());
//			return false;
//		}
//		return true;
//	}
	
	
}
