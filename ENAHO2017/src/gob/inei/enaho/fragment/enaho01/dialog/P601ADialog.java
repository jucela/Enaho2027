package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.consistencia.Cap601RelacionPreciosDialog;
import gob.inei.enaho.fragment.consistencia.ConsistenciaConsumoPerCapitaFragment;
import gob.inei.enaho.fragment.enaho01.Cap601ConsumoPercapitaFragment;
import gob.inei.enaho.fragment.enaho01.Cap601RecuperacionFragment;
import gob.inei.enaho.fragment.enaho02.AbstractCap2800BFragment;
import gob.inei.enaho.fragment.enaho02.Cap2800BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.AnexoEntity;
import gob.inei.enaho.model.entity.CAMPOENA02_REPORTE;
import gob.inei.enaho.model.entity.Cap600Entity;
import gob.inei.enaho.model.entity.Cap601Entity;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.model.entity.UnidadMedidaEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.math.BigDecimal;
import java.util.List;

import util.StringUtil;
import util.android.ViewBuilder;
import util.android.form.ContenedorGoneView;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

public class P601ADialog
extends DialogFragmentComponentItem
{
	public TextField txtPRODREC;
	private Input1 inPRODREC;
		
	public CheckBoxField cbPeriodoReferencia;
	private Input1 inPeriodoReferencia;
	
	public TextField txtCodigoENAPROM;
	private Input1 inCodigoENAPROM;
	
	LinearLayout ly601a;
	LinearLayout ly601b;
	LinearLayout ly601c;
	LinearLayout ly601d;
	public CheckGroupOtherField cg601a;
//	@FieldAnnotation(orderIndex = 1)
	public CheckBoxField cb601a1;
	public Input1 in601a;
	ButtonComponent btnObs;
	
	GrupoInputImpl g601b;
	GridComponentEnaho grid601b;
	TextView txt601b_frecuencia;
	@FieldAnnotation(orderIndex = 1)
	public SpinnerField spn601b_frecuencia;
	@FieldAnnotation(orderIndex = 2)
	public DecimalField txt601b_cantidad;
	Input1 in601b_cantidad;
	@FieldAnnotation(orderIndex = 3)
	public SpinnerField spn601b_unidad;	
	@FieldAnnotation(orderIndex = 4)
	public SpinnerField spn601b_lugar;
	
	SpinnerFieldInput in601b4;
	@FieldAnnotation(orderIndex = 5)
	public TextField txt601b4;
	
	@FieldAnnotation(orderIndex = 6)
	public DecimalField txt601c;
	Input1 in601c;
	
	GrupoInputImpl g601d;
	GridComponentEnaho grid601d;
	TextView txt601d_frecuencia;
	@FieldAnnotation(orderIndex = 7)
	public SpinnerField spn601d_frecuencia;
	@FieldAnnotation(orderIndex = 8)
	public DecimalField txt601d_cantidad;
	Input1 in601d_cantidad;
	@FieldAnnotation(orderIndex = 9)
	public SpinnerField spn601d_unidad;

	
	private Formulario f;
	private Hogar hogar;
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	
	private String codigoTemp;	
	private Cap601ConsumoPercapitaFragment fragmento;
	@SuppressWarnings("rawtypes")
	private AbstractCap2800BFragment fragmento02;
	private Cap601RelacionPreciosDialog fragmento03;
	private ConsistenciaConsumoPerCapitaFragment fragmentoRe;
	private String capParent;
	private Boolean otro02;
	private String otroProducto02;
	private String codProd601; 
	
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
	}
	
	public P601ADialog() {
		super();
	}

	public P601ADialog(String codigoTemp, Cap601ConsumoPercapitaFragment fragmento) {
		super();
		if (codigoTemp != null) this.setCodigo(codigoTemp);
		this.codigoTemp = codigoTemp;
		this.fragmento = fragmento;
		this.setParent(fragmento);
		this.capParent = "601";
	}
	
	public P601ADialog(String codigoTemp, ConsistenciaConsumoPerCapitaFragment fragmentoRe) {
		super();
		if (codigoTemp != null) this.setCodigo(codigoTemp);
		this.codigoTemp = codigoTemp;
		this.fragmentoRe = fragmentoRe;
		this.setParent(fragmentoRe);
		this.capParent = "Percapita";
	}
	
	@SuppressWarnings("rawtypes")
	public P601ADialog(String codigoTemp, AbstractCap2800BFragment fragmento02, String descripcion, Boolean otro, String cod601) {
		super();
		if (codigoTemp != null) this.setCodigo(codigoTemp);
		this.codigoTemp = codigoTemp;
		this.fragmento02 = fragmento02;
		this.setParent(fragmento02);
		this.capParent = "02";
		this.otroProducto02 = descripcion;
		this.otro02 = otro;
		this.codProd601 = cod601;
	}
	
	public P601ADialog(String codigoTemp, Cap601RelacionPreciosDialog fragmento03) {
		super();
		if (codigoTemp != null) this.setCodigo(codigoTemp);
		this.codigoTemp = codigoTemp;
		this.fragmento03 = fragmento03;
		this.setParent(fragmento03);
		this.capParent = "600";
	}

	@Override
	protected void buildFields(final String codigo) throws Exception {		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				//@Observacion No se guarda P601B al cancelar.docx
				
				final CAMPOENA02_REPORTE reporte2800b = (getParent().getClass() == Cap2800BFragment.class) ? ((Cap2800BFragment)getParent()).getReporte() : null;
				
				if (codigoTemp != null) {				
					reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
					reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
					reg.agregar("HOGAR", hogar.getCodigoString());
					reg.agregar("P601A", codigo);
					reg.agregar("P601B", "1");
					reg.agregar("COMPLETO", "1");				
					enaho01Service.guardarCap601(reporte2800b,reg);
					if (capParent.equals("601")) 
						fragmento.llenarTabla(hogar.getVivienda().getConglomerado().getCodigo(), hogar.getVivienda().getCodigo(), hogar.getCodigoString());
					if (capParent.equals("02")) {
						if (otro02) {
							reg = new RegistroImpl();
							reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
							reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
							reg.agregar("HOGAR", hogar.getCodigoString());
							reg.agregar("P601A", codigo);
							reg.agregar("NOMBRE_OTRO", otroProducto02);
							enaho01Service.guardarOtroProducto(reporte2800b,reg);
						}						
						fragmento02.cargarTabla();
					}
					if (capParent.equals("600")) 
						fragmento03.cargarTabla(hogar.getVivienda().getConglomerado().getCodigo(), hogar.getVivienda().getCodigo(), hogar.getCodigoString());
					if (capParent.equals("Percapita")) 
						fragmentoRe.llenarTabla(hogar.getVivienda().getConglomerado().getCodigo(), hogar.getVivienda().getCodigo(), hogar.getCodigoString());
				} 
				else {
					enaho01Service.guardarCap601(reporte2800b,reg,getPregunta(), hogar, "1");
				}
			}
		});
		
		txtCodigoENAPROM = new TextField(getActivity()).size(altoComponente, 100).readOnly().alfanumerico();
		inCodigoENAPROM = new TextFieldInput(txtCodigoENAPROM).setRequerido(false);		
		f.agregar("PRODUC61",inCodigoENAPROM);
		
		txtPRODREC = new TextField(getActivity()).size(altoComponente, 100).readOnly().alfanumerico();
		inPRODREC = new TextFieldInput(txtPRODREC).setRequerido(false);		
		f.agregar("PRODREC",inPRODREC);
		
		cbPeriodoReferencia = new CheckBoxField(this.getActivity(), R.string.p601_periodo_referencia, "1:0").size(altoComponente, -1);
		inPeriodoReferencia = new CheckBoxFieldInput(cbPeriodoReferencia);
		f.agregar("PREF",inPeriodoReferencia);
		
		cg601a = new CheckGroupOtherField(getActivity(), "0", altoComponente, 760);
		in601a = new CheckGroupOtherFieldInput(cg601a)
		.agregar("1", "Comprado?", "P601A1")
		.agregar("2", "Autoconsumo?", "P601A2")
		.agregar("3", "Autosuministro?", "P601A3")
		.agregar("4", "Como parte de pago a un miembro del hogar?", "P601A4")
		.agregar("5", "Regalado o pagado por algún miembro de otro hogar?", "P601A5")
		.agregar("6", "Regalado o donado por algún programa social?", "P601A6")
		.agregarOtro("7", "Otro?", "P601A7", new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				String p601a = codigo;
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P601", p601a);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				String p601a = codigo;
				enaho01Service.guardarOtrosHogar(hogar, "P601", p601a, valor);				
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
//				in601a.requestFocus();
				if (valor.contains("1")) {					
					g601b.setRelevancia(true);
					in601c.setRelevancia(true);
//					spn601b_frecuencia.requestFocus();
				} else {
					g601b.setRelevancia(false);				
					in601c.setRelevancia(false);
				}
				
				if ((valor.contains("2")) || (valor.contains("3")) || (valor.contains("4")) || (valor.contains("5")) 
						|| (valor.contains("6")) || (valor.contains("7"))) 	{
					g601d.setRelevancia(true);
				} 
				else 
					g601d.setRelevancia(false);
			}
		})
		.setEtiquetaCorta("601-A")
		;
		
		
		f.agregar(in601a);
		cb601a1 = cg601a.getCheckBoxField("1");
		
		String cat = codigo.substring(0,2);
		String pro = codigo.substring(2,4);
		List<UnidadMedidaEntity> unidades = enaho01Service.findUnidadesByCategoriaProducto(cat,pro);		
		
		///////////////////////////////////
		
		ViewBuilder b = new ViewBuilder(getActivity());  
		
		g601b = new GrupoInputImpl(null);		
		
		grid601b = new GridComponentEnaho(getActivity(), 2);
		int anchoColumna2 = 350;
		//FILA 1
		txt601b_frecuencia = grid601b.agregarLabelComponent(R.string.p601b, altoComponente*2, 400);
		spn601b_frecuencia = new SpinnerField(getActivity()).size(altoComponente+20, anchoColumna2);
		g601b.agregar("P601B1", setearFrecuencia(spn601b_frecuencia));
		grid601b.addComponent( b.crearLinearLayoutVerticalAnchoHijo(spn601b_frecuencia) );	
		
		//FILA 2
		grid601b.agregarLabelComponent(R.string.p601b1, altoComponente+50, 400);
		txt601b_cantidad =EnahoUtil.getDecimalField(getActivity(), altoComponente).maxLength(7).alinearIzquierda();
		txt601b_cantidad.setDecimales(2);		
		in601b_cantidad = new DecimalFieldInput(txt601b_cantidad)
		.setOmitible(true,Input.MISSING_7_2);	
		grid601b.addComponent( b.crearLinearLayoutVerticalAnchoHijo(txt601b_cantidad) );
		g601b.agregar("P601B2", in601b_cantidad);
		
		//FILA 3
		grid601b.agregarLabelComponent(R.string.unidad_medida, altoComponente+50, 400);		
		spn601b_unidad = new SpinnerField(getActivity()).size(altoComponente+20, anchoColumna2);		
		grid601b.addComponent(b.crearLinearLayoutVerticalAnchoHijo(spn601b_unidad));		
		g601b.agregar("P601B3", setearUnidades(spn601b_unidad, unidades,in601b_cantidad));
		
		//FILA 4
		grid601b.agregarLabelComponent(R.string.p601b2, altoComponente, 400);		
		spn601b_lugar = new SpinnerField(getActivity()).size(altoComponente+50, anchoColumna2);
		
		Input1Listener list = new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				String p601a = codigo;
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P601B", p601a);
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				String p601a = codigo;
				enaho01Service.guardarOtrosHogar(hogar, "P601B", p601a, valor);
			}
		};
			
		in601b4 = setearLugarCompra(spn601b_lugar,list);
		txt601b4 = in601b4.getTxtOTRO();
		
		
		g601b.agregar("P601B4", in601b4);
		grid601b.addComponent( in601b4.getComponente() );
//		grid601b.addComponent( ViewUtil.crearLinearLayoutVerticalAnchoHijo(getActivity(), in601b4.getComponente()) );
		
		f.agregar(g601b);
		
		////////////////////////////////
		txt601c = new DecimalField(getActivity()).size(altoComponente, 250).maxLength(7);
		txt601c.setDecimales(1);//numeric(7,1)

		
		in601c = new DecimalFieldInput(txt601c)
		.setOmitible(true,Input.MISSING_7_1);
		f.agregar("P601c", in601c);
		
		////////////////////////////	
		
		g601d = new GrupoInputImpl(null);
		grid601d = new GridComponentEnaho(getActivity(), 2);

		//FILA 1
		txt601d_frecuencia = grid601d.agregarLabelComponent(R.string.p601d, altoComponente*2, 400);
		spn601d_frecuencia = new SpinnerField(getActivity()).size(altoComponente+20, anchoColumna2);
		g601d.agregar("P601d1", setearFrecuencia(spn601d_frecuencia));
		grid601d.addComponent(b.crearLinearLayoutVerticalAnchoHijo(spn601d_frecuencia));
		
		//FILA 2
		grid601d.agregarLabelComponent(R.string.p601d1, altoComponente*2, 400);
		txt601d_cantidad =EnahoUtil.getDecimalField(getActivity(), altoComponente).maxLength(7).alinearIzquierda();
		txt601d_cantidad.setDecimales(2);		
		in601d_cantidad = new DecimalFieldInput(txt601d_cantidad)
		.setOmitible(true,Input.MISSING_7_2);		
		grid601d.addComponent( b.crearLinearLayoutVerticalAnchoHijo(txt601d_cantidad));
		g601d.agregar("P601d2", in601d_cantidad);
		
		//FILA 3
		grid601d.agregarLabelComponent(R.string.unidad_medida, altoComponente+60, 400);		
		spn601d_unidad = new SpinnerField(getActivity()).size(altoComponente+20, anchoColumna2);
		g601d.agregar("P601d3", setearUnidades(spn601d_unidad, unidades, in601d_cantidad));
		grid601d.addComponent(b.crearLinearLayoutVerticalAnchoHijo(spn601d_unidad));
		f.agregar(g601d);
		////////////////////////////////
		
		btnObs = new ButtonComponent(getActivity());
		btnObs.setSize(300, altoComponente);
		btnObs.setText("Observaciones");
		btnObs.setOnClickListener(new View.OnClickListener() {		
			@Override
			public void onClick(View v) {
				if (capParent!=null && capParent.equals("600")) 
					((CuestionarioFragmentActivity) P601ADialog.this.getActivity()).abrirObservacionesEnaho01(hogar, "600", "1", (FragmentForm) fragmento03.getParent()); 
				else 
					((CuestionarioFragmentActivity) P601ADialog.this.getActivity()).abrirObservacionesEnaho01(hogar, "600", "1", (FragmentForm)getParent());				
			}
		});
		
		f.setRequeridoInicial(true);
	}
		
	private SpinnerFieldInput setearLugarCompra(SpinnerField spn, Input1Listener listenerOtro) throws Exception {
		return new SpinnerFieldInput(spn,true)
		.agregar("", "-- Lugar de Compra --")
		.agregar("1", "Ambulante (triciclo, etc.)")
		.agregar("2", "Bodega (por menor)")
		.agregar("3", "Bodega (por mayor)")
		.agregar("4", "Panadería")
		.agregar("5", "Mercado (por menor)")
		.agregar("6", "Mercado (por mayor)")
		.agregar("7", "Supermercado")
		.agregar("8", "Restaurantes y/o bares")
		.agregar("9", "Camioneta, camión")
		.agregar("10", "Feria")
		.agregarOtro("11", "Otro",listenerOtro)
		;
	}
	
	private SpinnerFieldInput setearUnidades(SpinnerField spn, List<UnidadMedidaEntity> unidades, Input1 inCantidad) {
		final SpinnerFieldInput inUnidad = new SpinnerFieldInput(spn)
		.agregar("", "-- Unidad de Medida --");
		for(UnidadMedidaEntity u : unidades) {
			inUnidad.agregar(u.unidad_codigo, u.descripcion);
		}		
		
		inCantidad.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int unidad = StringUtil.StringtoInt(inUnidad.getValor());
				BigDecimal cantidad = StringUtil.StringtoBigDecimal(valor);
				BigDecimal uno = new BigDecimal("1");				
				if(unidad==2 && !(cantidad.compareTo(uno)>=0)) {//cantidad>=1
					return "Cantidad comprada o consumida no corresponde";
				}
				return null;
			}
		});
		
		inCantidad.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int unidad = StringUtil.StringtoInt(inUnidad.getValor());
				BigDecimal cantidad = StringUtil.StringtoBigDecimal(valor);
				BigDecimal cien = new BigDecimal("100");				
				if(unidad==9 && !(cantidad.compareTo(cien)<0)) {//cantidad>=1
					return "Verificar Cantidad comprada o consumida";
				}
				return null;
			}
		});
		
		return inUnidad;
	}
	
	private SpinnerFieldInput setearFrecuencia(SpinnerField spn) {
		return new SpinnerFieldInput(spn)
		.agregar("", "-- Frecuencia --")
		.agregar("1", "Diario")
		.agregar("2", "Interdiario")
		.agregar("3", "Semanal")
		.agregar("4", "Quincenal")
		.agregar("5", "Mensual")
		.agregar("6", "Bimestral")
		.agregar("7", "Trimestral")
		.agregar("8", "Semestral")
		.agregar("9", "(2) veces x semana")
		.agregar("10","(3) veces x semana")
		.agregar("11","(4) veces x semana")
		.agregar("12", "Anual")
		;
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		LinearLayout ly;
		
		LinearLayout lyENAPROM = new LinearLayout(getActivity());
		lyENAPROM.addView(new LabelComponent(getActivity()).text(R.string.p601_cod_enaprom).textSize(20));
		lyENAPROM.addView(txtCodigoENAPROM);
		lyENAPROM.setGravity(Gravity.CENTER);
		contenedor.addView(ly=createQuestionSection(lyENAPROM));
		inCodigoENAPROM.setContenedor(new ContenedorGoneView(ly));
		
		LinearLayout lyPRODREC = new LinearLayout(getActivity());
		lyPRODREC.addView(new LabelComponent(getActivity()).text(R.string.p601_prodrec).textSize(20));
		lyPRODREC.addView(txtPRODREC);
		lyPRODREC.setGravity(Gravity.CENTER);
		contenedor.addView(ly=createQuestionSection(lyPRODREC));
		inPRODREC.setContenedor(new ContenedorGoneView(ly));
		
		contenedor.addView(ly601a = createQuestionSection(R.string.p601a,cg601a));
		contenedor.addView(ly601b =  createQuestionSection(grid601b.component()));
		in601b_cantidad.setContenedor(new ContenedorGoneView(ly601b));
		contenedor.addView(ly601c = createQuestionSection(R.string.p601c,txt601c));
		in601c.setContenedor(new ContenedorGoneView(ly601c));
		contenedor.addView(ly601d = createQuestionSection(grid601d.component()));
		in601d_cantidad.setContenedor(new ContenedorGoneView(ly601d));
		contenedor.addView(createQuestionSection(btnObs));
		
		contenedor.addView(ly=createQuestionSection(cbPeriodoReferencia));
		inPeriodoReferencia.setContenedor(new ContenedorGoneView(ly));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {		
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();		
		Cap601Entity e = enaho01Service.findCap601Entity(hogar, codigo);
		UtilDNCE.entityToFormulario(e, f);
		if (codigoTemp == null) {
			replaceText(ly601a, Util.getListHashMap("$", getNombreItem()));
			replaceText(txt601b_frecuencia, Util.getListHashMap("$", getNombreItem()));
			replaceText(txt601d_frecuencia, Util.getListHashMap("$", getNombreItem()));
		}
		
		if (capParent!=null && capParent.equals("02")) 
			inCodigoENAPROM.setValor(codProd601);
		if(inCodigoENAPROM.isVacio()) {			
			Item it = getItem();
			if(it==null) {
				ProductoEntity p = hogarService.findProductoByCategoriaCodigo(codigo);
				if(p!=null)
					inCodigoENAPROM.setValor(p.produc61);
			}
			else if(it instanceof AnexoEntity) {
				AnexoEntity anexo = (AnexoEntity) getItem();
				
				if(getNombreItem().trim().equalsIgnoreCase(anexo.descripcion.trim())) {//Si es que no han cambiado el literal del anexo
					inCodigoENAPROM.setValor(anexo.produc61);				
				}
				else {
					inCodigoENAPROM.setRelevancia(false);
				}
			}
			
			if(inCodigoENAPROM.isVacio())//si sigue siendo vacio, entonces esconderlo
				inCodigoENAPROM.setRelevancia(false);
		}
		
		if(getParent().getClass()==Cap601RecuperacionFragment.class) {	
			Cap600Entity c600 = enaho01Service.findCap600Entity(hogar);			
			inPRODREC.setValor(c600.p601_r1);
		}
		else {
			inPRODREC.setRelevancia(false);
			inPeriodoReferencia.setRelevancia(false);
		}
		
	}

	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}

	public String getCodigoTemp() {
		return codigoTemp;
	}

	public void setCodigoTemp(String codigoTemp) {
		this.codigoTemp = codigoTemp;
	}

	public Cap601ConsumoPercapitaFragment getFragmento() {
		return fragmento;
	}

	public void setFragmento(Cap601ConsumoPercapitaFragment fragmento) {
		this.fragmento = fragmento;
	}

	public ConsistenciaConsumoPerCapitaFragment getFragmentoRe() {
		return fragmentoRe;
	}

	public void setFragmentoRe(ConsistenciaConsumoPerCapitaFragment fragmentoRe) {
		this.fragmentoRe = fragmentoRe;
	}

	public String getCapParent() {
		return capParent;
	}

	public void setCapParent(String capParent) {
		this.capParent = capParent;
	}

	public Boolean getOtro02() {
		return otro02;
	}

	public void setOtro02(Boolean otro02) {
		this.otro02 = otro02;
	}

	public String getOtroProducto02() {
		return otroProducto02;
	}

	public void setOtroProducto02(String otroProducto02) {
		this.otroProducto02 = otroProducto02;
	}

	public String getCodProd601() {
		return codProd601;
	}

	public void setCodProd601(String codProd601) {
		this.codProd601 = codProd601;
	}
	
}
