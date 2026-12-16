package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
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
import gob.inei.enaho.model.entity.Cap118Entity;
import gob.inei.enaho.model.entity.Cap600Entity;
import gob.inei.enaho.model.entity.Cap601Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.model.entity.UnidadMedidaEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.math.BigDecimal;
import java.util.List;

import util.StringUtil;
import util.android.ViewBuilder;
import util.android.form.ContenedorGoneView;
import util.form.CuestionarioContext;
import util.form.pregunta.ItemsOtro;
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

public class P119a122Dialog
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
	
	LinearLayout ly120;
	LinearLayout ly122;
	LinearLayout ly123;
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
	
	GrupoInputImpl g119;
	GrupoInputImpl g119a1;
	GrupoInputImpl g120;
	GrupoInputImpl g121;
	
	GridComponentEnaho grid119;
	GridComponentEnaho grid119a1;
	GridComponentEnaho grid120;
	GridComponentEnaho grid121;
	public IntegerField txt119A;
	Input1 in119a;
	public IntegerField txt119B;
	Input1 in119b;
	public IntegerField txt119C;
	Input1 in119c;
	public IntegerField txt119A1;
	Input1 in119a1;
	public IntegerField txt120A;
	Input1 in120a;
	public IntegerField txt120B;
	Input1 in120b;
	public IntegerField txt120C;
	Input1 in120c;
	//public IntegerField txt121A1;
	//Input1 in121a1;
	public IntegerField txt121A;
	Input1 in121a;
	public IntegerField txt121B;
	Input1 in121b;
	public RadioGroupOtherField rg121A1;
	Input1 in121a1;
	//public SpinnerField spn122x;
	//SpinnerFieldInput in122x;
	
	public RadioGroupOtherField rg122;
	public RadioGroupOtherFieldInput in122;
	
	//public SpinnerField spn123;
	//SpinnerFieldInput in123;
	//ButtonComponent btnP123bservacion;
	public RadioGroupOtherField rg123;
	public RadioGroupOtherFieldInput in123;


	
	private Formulario f;
	private Hogar hogar;
	private final Enaho01Service enaho01Service    = AppContext.getServices().getEnaho01Service();
	private final HogarService hogarService        = AppContext.getServices().getHogarService();
	public SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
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
	
	
	private ConglomeradoEntity conglomerado;
	private int mes;
	
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
	}
	
	public P119a122Dialog() {
		super();
	}

	@Override
	protected void buildFields(final String codigo) throws Exception {	
		//hogar = getActivityParent().getHogar();
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		conglomerado = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
		mes = Integer.parseInt(conglomerado.mes);
		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				//@Observacion No se guarda P601B al cancelar.docx				
				final CAMPOENA02_REPORTE reporte2800b = (getParent().getClass() == Cap2800BFragment.class) ? ((Cap2800BFragment)getParent()).getReporte() : null;
				enaho01Service.guardarCap118(reg,getPregunta(), hogar, "1");
			}
		});
		
		//PREGUNTAS
		
		//119A
		txt119A = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(2);
		g119 = new GrupoInputImpl(null);
		
		in119a = new IntegerFieldInput(txt119A)
		.setEtiquetaCorta("Total")
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(codigo.equals("11801") || codigo.equals("11802")) {
					int total = StringUtil.StringtoInt(valor);
					//VALIDACION 1
					int p119b = StringUtil.StringtoInt(in119b.getValor());
					int p119c = StringUtil.StringtoInt(in119c.getValor());
					if(total!=(p119b+p119c)){
						return "El total de 119 no concuerda con machos y hembras";
					}
					//VALIDACION 2	
					if((Configuracion.nANHO>=2025 && mes>7)||(Configuracion.nANHO>=2026)){
					int tP119A1 = StringUtil.StringtoInt(in119a1.getValor());
						if(tP119A1>total){
							return "El total de 119A1 NO puede mayor que 119 TOTAL";
						}
				    }
				}				
				// TODO Auto-generated method stub
				return null;
			}
		});
		f.agregar("P119A", in119a);
		g119.agregar(in119a);
		
		grid119 = new GridComponentEnaho(this.getActivity(),2);	
		grid119.agregarLabelComponent(R.string.p119T, altoComponente, 200);
		grid119.addComponent(txt119A);
		
		// INICIO DE VALIDACION DE SOLO PERRO O GATO
		if(codigo.equals("11801") || codigo.equals("11802")) {
			    //119B Y 119C
				txt119B = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(2);
				txt119C = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(2);
				//g119 = new GrupoInputImpl(null);
				
		
				in119b = new IntegerFieldInput(txt119B)
				.setEtiquetaCorta("Machos");		
				f.agregar("P119B", in119b);
				g119.agregar(in119b);
				
				in119c = new IntegerFieldInput(txt119C)
				.setEtiquetaCorta("Hembras");		
				f.agregar("P119C", in119c);
				g119.agregar(in119c);
				
				grid119.agregarLabelComponent(R.string.p119M, altoComponente, 200);
				grid119.addComponent(txt119B);
				grid119.agregarLabelComponent(R.string.p119H, altoComponente, 200);
				grid119.addComponent(txt119C);	
				
				//120A
				txt120A = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(2);
				g120 = new GrupoInputImpl(null);
				
				in120a = new IntegerFieldInput(txt120A)
				.setEtiquetaCorta("Esterilizados")
				.addRestriccion(new Restriccion1() {			
					@Override
					public String validar(String valor) throws Exception {
						int p120a = StringUtil.StringtoInt(valor);
						int p119a = StringUtil.StringtoInt(in119a.getValor());
						if(p120a>p119a) {
							return "El N° de esterilizados NO puede ser MAYOR que el total de mascotas";
						}	
						return null;
					}
				})
				;		
				f.agregar("P120A", in120a);
				g120.agregar(in120a);
				
				grid120 = new GridComponentEnaho(this.getActivity(),2);	
				grid120.agregarLabelComponent(R.string.p120E, altoComponente, 260);
				grid120.addComponent(txt120A);
				
				
				//INICIO MES DE JULIO
				if(Configuracion.nANHO==2025 && mes==7){
					//P120B
					txt120B = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(2);
					in120b = new IntegerFieldInput(txt120B)
							.setEtiquetaCorta("Vacunados")
							.addRestriccion(new Restriccion1() {			
								@Override
								public String validar(String valor) throws Exception {
									int total = StringUtil.StringtoInt(valor);
									int p121a = StringUtil.StringtoInt(in121a.getValor());
									int p121b = StringUtil.StringtoInt(in121b.getValor());
									if(total!=(p121a+p121b)) {
										return "El total de vacunados (P120) no concuerda con la suma de la pregunta 121"
												+ "";
									}				
									// TODO Auto-generated method stub
									return null;
								}
							})
							.setOnCambioTextoListener(new OnCambioValor1Listener() {								
								@Override
								public void onCambioValor(String valor) throws Exception {
									int vacunados = StringUtil.StringtoInt(valor);
									in121a.setRelevancia(vacunados>=1);
									in121b.setRelevancia(vacunados>=1);	
									
								}
							});
					f.agregar("P120B", in120b);
					g120.agregar(in120b);
					
					grid120.agregarLabelComponent(R.string.p120V, altoComponente, 260);
					grid120.addComponent(txt120B);
					
					//P121
					txt121A = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(2);
					txt121B = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(2);
					g121 = new GrupoInputImpl(null);
					
					in121a = new IntegerFieldInput(txt121A)
					.setEtiquetaCorta("Ultimos 12m");		
					f.agregar("P121A", in121a);
					g121.agregar(in121a);
					
					in121b = new IntegerFieldInput(txt121B)
					.setEtiquetaCorta("Más de 1 año");		
					f.agregar("P121B", in121b);
					g121.agregar(in121b);
			
					grid121 = new GridComponentEnaho(this.getActivity(),2);	
					grid121.agregarLabelComponent(R.string.p121A, 80, 200);
					grid121.addComponent(txt121A);
					grid121.agregarLabelComponent(R.string.p121B, 80, 200);
					grid121.addComponent(txt121B);	
					
					//P122
					rg122 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
					rg122.setOrientation(RadioGroupOtherField.VERTICAL);
					in122 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg122)
					.agregar("1", "Dentro de la vivienda?")
					.agregar("2", "En la Azotea/Patio?")
					.agregarOtro("3", "Otro",new Input1Listener() {		
						@Override
						public String onSetValor() throws Exception {
							String newCodigo = codigo+"1";
							return enaho01Service.findDescripcionOtrosHogarById(hogar, "P122", newCodigo.substring(2,6));
						}
						
						@Override
						public void onGuardar(String valor) throws Exception {
							String newCodigo = codigo+"1";
							enaho01Service.guardarOtrosHogar(hogar, "P122", newCodigo.substring(2,6), valor);
						}
					}, 
					new ItemsOtro(this, new Input1Listener() {
						@Override
						public String onSetValor() throws Exception {		
							String newCodigo = codigo+"2";
							return enaho01Service.findDescripcionOtrosHogarById(hogar, "P122", newCodigo.substring(2,6));
						}
						
						@Override
						public void onGuardar(String valor) throws Exception {
							String newCodigo = codigo+"2";
							enaho01Service.guardarOtrosHogar(hogar, "P122", newCodigo.substring(2,6), valor);
						}
					})
					.agregar("3.1", "Lugar acondicionado?")
					.agregar("3.2", "")
					);				
					f.agregar("P122",in122);
				}
				//FIN MES DE JULIO
				
				//INICIO MES DE AGOSTO PARA DELANTE
				if((Configuracion.nANHO>=2025 && mes>7)||(Configuracion.nANHO>=2026)){
					//P120C
					txt120C = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(2);
					in120c = new IntegerFieldInput(txt120C)
							.setEtiquetaCorta("Desparasitados")
							.addRestriccion(new Restriccion1() {			
								@Override
								public String validar(String valor) throws Exception {
									int p120c = StringUtil.StringtoInt(valor);
									int p119a = StringUtil.StringtoInt(in119a.getValor());
									if(p120c>p119a) {
										return "El N° de Desparasitados NO puede ser MAYOR que el total de mascotas";
									}				
									// TODO Auto-generated method stub
									return null;
								}
							})
							;		
					f.agregar("P120C", in120c);
					g120.agregar(in120c);
					
					grid120.agregarLabelComponent(R.string.p120D, altoComponente, 260);
					grid120.addComponent(txt120C);
					
					//P119A1-NUEVO
					txt119A1 = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(2);
					g119a1 = new GrupoInputImpl(null);
					
					in119a1 = new IntegerFieldInput(txt119A1)
					.setEtiquetaCorta("N°");
					f.agregar("P119A1", in119a1);
					g119a1.agregar(in119a1);
					
					grid119a1 = new GridComponentEnaho(this.getActivity(),2);	
					grid119a1.agregarLabelComponent(R.string.p119A1N, altoComponente, 200);
					grid119a1.addComponent(txt119A1);
					
					//P121A1-NUEVO
					rg121A1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
					in121a1 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg121A1)
					.agregar("1", "SI")
					.agregar("2", "NO")
					.setOnCambioValorListener(new OnCambioValor1Listener() {				
						@Override
						public void onCambioValor(String valor) throws Exception {
						//boolean r = "1".equals(valor);
						}
					 });
					f.agregar("P121A1",in121a1);				
					
				}
				//FIN MES DE AGOSTO PARA DELANTE
								
				//123
				rg123 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
				in123 = (RadioGroupOtherFieldInput) new RadioGroupOtherFieldInput(rg123)
				.agregar("1", "De Compañia/Afecto")
				.agregar("2", "De Proteccion/Seguridad")
				.agregar("3", "Pastoreo,Campo")
				.agregarOtro("4", "Otro",new Input1Listener() {		
					@Override
					public String onSetValor() throws Exception {
						String newCodigo = codigo+"1";
						return enaho01Service.findDescripcionOtrosHogarById(hogar, "P123", newCodigo.substring(2,6));
					}
					
					@Override
					public void onGuardar(String valor) throws Exception {
						String newCodigo = codigo+"1";
						enaho01Service.guardarOtrosHogar(hogar, "P123", newCodigo.substring(2,6), valor);
					}
				}, 
				new ItemsOtro(this, new Input1Listener() {
					@Override
					public String onSetValor() throws Exception {			
						String newCodigo = codigo+"2";
						return enaho01Service.findDescripcionOtrosHogarById(hogar, "P123", newCodigo.substring(2,6));
					}
					
					@Override
					public void onGuardar(String valor) throws Exception {
						String newCodigo = codigo+"2";
						enaho01Service.guardarOtrosHogar(hogar, "P123", newCodigo.substring(2,6), valor);
					}
				})
				.agregar("4.1", "Apoyo emocional / terapéutico")
				.agregar("4.2", "")
				);				
				f.agregar("P123",in123);
						
		}
		// FIN DE VALIDACION DE SOLO PERRO O GATO
		f.setRequeridoInicial(true);
	}
		

	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		//LinearLayout ly;
		LinearLayout ly1;
		LinearLayout ly2;
		LinearLayout ly3;
		//P119
		contenedor.addView(ly1=createQuestionSection(R.string.p119,grid119.component()));
		g119.setContenedor(new ContenedorGoneView(ly1));
		
		if(codigo.equals("11801") || codigo.equals("11802")) {
				
				if((Configuracion.nANHO>=2025 && mes>7)||(Configuracion.nANHO>=2026)){
					//P119A1
					contenedor.addView(ly2=createQuestionSection(R.string.p119A1,grid119a1.component()));
					g119a1.setContenedor(new ContenedorGoneView(ly2));
					
					//P121A1
					//contenedor.addView(ly122=createQuestionSection(R.string.p121A1,rg121A1));
					//in121a1.setContenedor(new ContenedorGoneView(ly122));
					
				}
				//P120
				contenedor.addView(ly120=createQuestionSection(R.string.p120,grid120.component()));
				g120.setContenedor(new ContenedorGoneView(ly120));
				
				if((Configuracion.nANHO>=2025 && mes>7)||(Configuracion.nANHO>=2026)){
					//P119A1
					//contenedor.addView(ly2=createQuestionSection(R.string.p119A1,grid119a1.component()));
					//g119a1.setContenedor(new ContenedorGoneView(ly2));
					
					//P121A1
					contenedor.addView(ly122=createQuestionSection(R.string.p121A1,rg121A1));
					in121a1.setContenedor(new ContenedorGoneView(ly122));
					
				}
				
				if(Configuracion.nANHO==2025 && mes==7){
					//P121
					contenedor.addView(ly3=createQuestionSection(R.string.p121,grid121.component()));
					g121.setContenedor(new ContenedorGoneView(ly3));
					//P122
					contenedor.addView(ly122=createQuestionSection(R.string.p122,rg122));
					in122.setContenedor(new ContenedorGoneView(ly122));
					
				}		
				
				//122
//				contenedor.addView(ly122=createQuestionSection(R.string.p122,R.string.acepte_alternativas,in122x.getComponente()));		
//				in122x.setContenedor(new ContenedorGoneView(ly122));
				//contenedor.addView(ly122=createQuestionSection(R.string.p122,rg122));
				//in122.setContenedor(new ContenedorGoneView(ly122));				
//				contenedor.addView(ly123=createQuestionSection(R.string.p123,R.string.acepte_alternativas,in123.getComponente()));		
//				in122x.setContenedor(new ContenedorGoneView(ly123));
				
				//P123
				contenedor.addView(ly123=createQuestionSection(R.string.p123,rg123));
				in123.setContenedor(new ContenedorGoneView(ly123));
				
			}

		}
		

		

	
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {		
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		//Cap601Entity e = enaho01Service.findCap601Entity(hogar, codigo);
		Cap118Entity e = enaho01Service.findCap118Entity(hogar, codigo);
		
		UtilDNCE.entityToFormulario(e, f);
		if(codigo.equals("11801") || codigo.equals("11802")) {
			replaceText(ly120, Util.getListHashMap("$", getNombreItem()));
			replaceText(ly122, Util.getListHashMap("$", getNombreItem()));
			replaceText(ly123, Util.getListHashMap("$", getNombreItem()));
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
		
	public String cambiarCodigo(String codigo) {
		String extraerp = codigo.substring(0,1); // Extraigo laprimera letra
		String remplazado=codigo.replace(extraerp,"");
		return remplazado;
	}
	
}
