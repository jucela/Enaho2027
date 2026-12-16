package gob.inei.enaho.fragment.enaho04;


import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.FechaCapituloUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho04Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOENA04_FECHAVISITA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap10Fragment_003 
extends Enaho04Fragment {
	
	private static final String FRAGMENTO = "04_10_3";
	private RegistroImpl rlt;
	
	private LabelComponent lblTitulo; 
//	private LabelComponent lblmensaje;
	public LinearLayout ly1a1;
	public LinearLayout ly9A;
	public LinearLayout ly6;
	public LinearLayout ly8;
	public LinearLayout ly13;
	public TextView tv6;
	public TextView tv8a;
	public TextView tv13;
	//arreglar el orden en que se ejecutan onCambioValor(). Debug a 301B0 
	
	public RadioGroupOtherField rgE10A; 
	Input1 inE10A;
	
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rgE5; 
	Input1 inE5;
	public TextField txtE5_O;
	GrupoInputImpl g6;
	GridComponentEnaho grid6;
	@FieldAnnotation(orderIndex=2)
	public IntegerField txtE6A;
	Input1 inE6A;
	@FieldAnnotation(orderIndex=3)
	public IntegerField txtE6B;
	Input1 inE6B;		
	GrupoInputImpl gE8A;
	GridComponentEnaho gridE8A;
	@FieldAnnotation(orderIndex=4)
	public IntegerField txtE8A;
	IntegerFieldInput inE8A;
	@FieldAnnotation(orderIndex=5)
	public IntegerField txtE8B;
	IntegerFieldInput inE8B;
	@FieldAnnotation(orderIndex=6)
	public IntegerField txtE8C;
	IntegerFieldInput inE8C;
	@FieldAnnotation(orderIndex=7)
	public IntegerField txtE8C1;
	IntegerFieldInput inE8C1;
//	
	GrupoInputImpl gE9A;
	GridComponentEnaho gridE9A;
	@FieldAnnotation(orderIndex=8)
	public IntegerField txtE9A;
	IntegerFieldInput inE9A;
	@FieldAnnotation(orderIndex=9) 
	public CheckBoxField chbE9A1;
	Input1 inE9A1;
	@FieldAnnotation(orderIndex=10)
	public CheckGroupOtherField cgE13;
	CheckGroupOtherFieldInput inE13;
	
	@FieldAnnotation(orderIndex=11)
	public CheckBoxField cbe13a;
	
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	
	HogarService hogarService = AppContext.getServices().getHogarService();
	
	
	private Formulario f;
	public Cap200Entity miembro;
	public Hogar hogar;
	public CAMPOENA04_CAP_1 cap;
	public CAMPOENA01A_CAP_500 cap500;
	public CAMPOENA01A_CAP_500A cap500a;
	//P301A r301;

	String retorno;
	String retorno2;
	String retorno3;
	String retorno4;
	
	boolean pass;
	boolean pass2;
	boolean pass3;
	boolean pass4;
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 10";
	}
	
	protected String getSubtitulo(String subtituloAnterior) {
		return subtituloAnterior+" Persona="+miembro.p201;
	}
	
	@Override
	protected void buildFields() throws Exception {
		
		hogar = getActivityParent().getHogar();
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				//getCuestionarioContext().mostrarMensaje(JsonUtil.toJSON(f));				
				enaho04Service.guardarCap10(reg);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("ACTIVID", inE10A.getValor());
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
			
		// TODO INICIALIZAR COMPONENTES AQUI
		//lblTitulo=new LabelComponent(this.getActivity()).size(MATCH_PARENT, MATCH_PARENT).text(R.string.campoena01a_cap_300).textSize(21).centrar().negrita().colorFondo(R.color.griscabece);
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena04_cap_10);
		tv6 = new TextView(getActivity());
		tv6.setTextSize(18);
		tv6.setPadding(5, 8, 5, 8);
		tv6.setGravity(Gravity.CENTER);
		tv6.setTypeface(null, Typeface.BOLD);
		
		tv8a = new TextView(getActivity());
		tv8a.setTextSize(18);
		tv8a.setPadding(5, 8, 5, 8);
		tv8a.setGravity(Gravity.CENTER);
		tv8a.setTypeface(null, Typeface.BOLD);
		
		tv13 = new TextView(getActivity());
		tv13.setTextSize(18);
		tv13.setPadding(5, 8, 5, 8);
		tv13.setGravity(Gravity.CENTER);
		tv13.setTypeface(null, Typeface.BOLD);
		
		
		rgE10A=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e10ac_1,R.string.campoena04_cap_10e10ac_2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE10A = new RadioGroupOtherFieldInput(rgE10A)
		//.setRequeridoInicial(false)
		;
		f.agregar("ACTIVID",inE10A);
		
		txtE5_O=new TextField(this.getActivity()).maxLength(70).size(altoComponente, 500); 
		rgE5=new RadioGroupOtherField(this.getActivity(),R.string.campoena04_cap_10e5A_1,R.string.campoena04_cap_10e5A_2,R.string.campoena04_cap_10e5A_3,R.string.campoena04_cap_10e5A_4,R.string.campoena04_cap_10e5A_5,R.string.campoena04_cap_10e5A_6).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inE5 = new RadioGroupOtherFieldInput(rgE5)
		.agregarOtro("6",txtE5_O, new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho04Service.findDescripcionOtrosIngresosById(cap, "E5", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho04Service.guardarOtrosIngresos(cap, "E5", "1", valor);
			}
		})
		;
		inE5.setRequerido(true);
		f.agregar("E5",inE5);
		
	    /////
		
		txtE6A = EnahoUtil
				.getIntegerField(getActivity(), altoComponente)
				.maxLength(2)
				;
				
		g6 = new GrupoInputImpl(null);
		
		Restriccion1 restriccion6 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
								
				String edad = inE6A.getValor();
				String meses = inE6B.getValor();
				
				if( (edad.equals("0") && meses.equals("0")) ||
						(edad.equals("") && meses.equals("0")) ||
						(edad.equals("0") && meses.equals("")) ||
						(edad.equals("") && meses.equals("")) ) {
						return "El año y el mes no pueden ser ceros al mismo tiempo";					
					}
				return null;
			}
		}; 		
					
		
		inE6A = new IntegerFieldInput(txtE6A)
		.setEtiquetaCorta("Años")		
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				Cap200Entity cap200 = enaho01Service.findCap200EntityByID(hogar,cap.codperso);
				String edad="";
				if(cap200!=null && !valor.isEmpty()) {
					edad = cap200.p208a;
					if(Integer.parseInt(valor)+ 10 > Integer.parseInt(edad) ) {
						mensaje = "Si tiene " + edad + " años, y trabaja hace " +  valor + " años?";
						return mensaje;
					}
				}
				return null;
			}
		})			
		.addRestriccion(restriccion6)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int edad = StringUtil.StringtoInt(valor);
				
				if(edad>98) {
					return "Ingrese una cantidad de años correcto";
				}
			
				return null;
			}
		})
		
		;
		f.agregar("E6A", inE6A);	
		g6.agregar(inE6A);
		
		txtE6B = EnahoUtil.getIntegerField(getActivity(), altoComponente)
				.maxLength(2);		
		inE6B = new IntegerFieldInput(txtE6B).setRequeridoInicial(true)
		//PREGUNTA: P208A  ¿QUE EDAD TIENE EN AÑOS CUMPLIDOS? 
		//VERIFICACION: Si P208A (años) > 0  -->  P208A (meses) = Blanco ó Saltar a P208A1

		.setEtiquetaCorta("Meses")
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int meses = StringUtil.StringtoInt(valor);				
				
				if(!valor.isEmpty()) {	
					if(!(meses>=0 && meses<=11)) {
						return "La edad debe estar entre 0 y 11 meses";
					}
				}		
				return null;
			}
		})
		;
		f.agregar("E6B", inE6B);
		g6.agregar(inE6B);
		
		grid6 = new GridComponentEnaho(this.getActivity(),2);		
		grid6.agregarLabelComponent(R.string.anhos, altoComponente, 200);
		grid6.addComponent(txtE6A);
		grid6.agregarLabelComponent(R.string.meses, altoComponente, 200);
		grid6.addComponent(txtE6B);
		
		
		//////	
		
		Restriccion1 restriccion8A = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				String total = inE8A.getValor();
				String trem = inE8B.getValor();
				String tfam = inE8C.getValor();
               
				if(!total.isEmpty() && !trem.isEmpty() && !tfam.isEmpty()) {				
					String tdue = inE8C1.getValor();
					
					int tot = Integer.parseInt(total);
					int tre = Integer.parseInt(trem);
					int tfa = Integer.parseInt(tfam);
					int tdu = Integer.parseInt(tdue);
					
//					String s5377 = cap500a.p5377 == null ? "":cap500a.p5377;
//					String s5378 = cap500a.p5378 == null ? "":cap500a.p5378;
					
					
						if(tot != (tre + tfa + tdu)) {
							return "Revise el Total de personas que trabaja en este negocio. Debe ser = " + (tre + tfa + tdu);
						}							
						
				}				
				return null;
			}
		};
		
		gE8A = new GrupoInputImpl(null);
	
		txtE8A=new IntegerField(this.getActivity()).size(altoComponente+10, 120).maxLength(4);
		TextFieldInput.cambiarColor(txtE8A);
		inE8A = new IntegerFieldInput(txtE8A);
		inE8A.addRestriccionInmediata(restriccion8A);
		/*inE8A.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int nval = StringUtil.StringtoInt(valor);				
				
				if(!valor.isEmpty()) {	
					if(!(nval>=0 && nval<=98)) {
						inE8A.setValor("");
						return "La cantidad es incorrecta";
					}
				}		
				return null;
			}
		});*/
		inE8A.setLongitudMaxima(2);
		inE8A.setRequerido(true);
		f.agregar("E8A",inE8A);
		gE8A.agregar(inE8A);
		
		txtE8B=new IntegerField(this.getActivity()).size(altoComponente+10, 120);
		TextFieldInput.cambiarColor(txtE8B);
		inE8B = new IntegerFieldInput(txtE8B);
		inE8B.addRestriccionInmediata(restriccion8A);
		/*inE8B.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int nval = StringUtil.StringtoInt(valor);				
				
				if(!valor.isEmpty()) {	
					if(!(nval>=0 && nval<=98)) {
						inE8B.setValor("");
						return "La cantidad es incorrecta";
					}
				}		
				return null;
			}
		});*/
		inE8B.setLongitudMaxima(2);
		inE8B.setRequerido(true);
		f.agregar("E8B",inE8B);
		gE8A.agregar(inE8B);
		
		txtE8C=new IntegerField(this.getActivity()).size(altoComponente+10, 120);
		TextFieldInput.cambiarColor(txtE8C);
		inE8C = new IntegerFieldInput(txtE8C);
		inE8C.addRestriccionInmediata(restriccion8A);
		/*inE8C.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int nval = StringUtil.StringtoInt(valor);				
				
				if(!valor.isEmpty()) {	
					if(!(nval>=0 && nval<=98)) {
						inE8C.setValor("");
						return "La cantidad es incorrecta";
					}
				}		
				return null;
			}
		});*/
		inE8C.setLongitudMaxima(2);
		inE8C.setRequerido(true);
		f.agregar("E8C",inE8C);
		gE8A.agregar(inE8C);
				
		txtE8C1=new IntegerField(this.getActivity()).size(altoComponente+10, 120);
		TextFieldInput.cambiarColor(txtE8C1);
		inE8C1 = new IntegerFieldInput(txtE8C1);
		f.agregar("E8C1",inE8C1);
		gE8A.agregar(inE8C1);
				
		gridE8A = new GridComponentEnaho(this.getActivity(),2);
		gridE8A.agregarLabelComponent(R.string.campoena04_cap_10e8A_total, altoComponente, 600);
		gridE8A.addComponent(txtE8A);
		gridE8A.agregarLabelComponent(R.string.campoena04_cap_10e8A_trabajadores_remunerados, altoComponente, 600);
		gridE8A.addComponent(txtE8B);
		gridE8A.agregarLabelComponent(R.string.campoena04_cap_10e8A_trabajadores_familiares, altoComponente + 30, 600);
		gridE8A.addComponent(txtE8C);
		gridE8A.agregarLabelComponent(R.string.campoena04_cap_10e8A_duenhos_negocio, altoComponente, 600);
		gridE8A.addComponent(txtE8C1);
		
		gE9A = new GrupoInputImpl(null);
		txtE9A=new IntegerField(this.getActivity()).size(altoComponente+10, 120);
		TextFieldInput.cambiarColor(txtE9A);
		inE9A = new IntegerFieldInput(txtE9A);
		inE9A.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if(valor != null && !valor.equals("") ) {
					
					int mval = Integer.parseInt(valor);
				    if(mval > 0) {
					
				    String vaE6a = inE6A.getValor().equals("") ? "0" : inE6A.getValor();
				    String vaE6b = inE6B.getValor().equals("") ? "0" : inE6B.getValor();
				    	
					int n6a = Integer.parseInt(vaE6a);
					int n6b = Integer.parseInt(vaE6b);
					
					int meses = 0;
					
					meses = (12 * n6a) + n6b ;
					
					if(!(meses >= mval)) {
						return 	"Pregunta Nº (6) debe ser mayor o igual a la Pregunta Nº(9)";					
					}
							
				    }
					
				}			
				
				return null;
			}
		});
		inE9A.addRestriccionInmediata(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int nval = StringUtil.StringtoInt(valor);				
				
				if(!valor.isEmpty() && valor.length()>1) {	
					if(!(nval>=0 && nval<=12)) {
						inE9A.setValor("");
						return "la cantidad de meses ingresado es incorrecto";
					}
				}		
				return null;
			}
		});
		inE9A.setLongitudMaxima(2);
		f.agregar("E9A",inE9A);
		gE9A.agregar(inE9A);
							
		gridE9A = new GridComponentEnaho(this.getActivity(),2);
		gridE9A.agregarLabelComponent(R.string.campoena04_cap_10e9A_meses, altoComponente, 300);
		gridE9A.addComponent(txtE9A);
		
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		
		chbE9A1 = new CheckBoxField(this.getActivity())
		.text(R.string.campoena04_cap_10e9A_recien_inicio)
		.sizeText(20);
		chbE9A1.setTag("1:0");
		chbE9A1.setLayoutParams(params);	
		
		inE9A1 = new CheckBoxFieldInput(chbE9A1);
		inE9A1.addRestriccion(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				if(valor != null && valor.equals("1")) {
				
				String vaE6a = inE6A.getValor().equals("") ? "0" : inE6A.getValor();
				String vaE6b = inE6B.getValor().equals("") ? "0" : inE6B.getValor();
				
				if(!(vaE6a.equals("0") && vaE6b.equals("1")) ) {
					inE9A1.setValor("0");
					return "No puede marcar la opción 1 Recién inició, ya que en la pregunta Nº(6) indica " + vaE6a + " año(s) y " + vaE6b + " mes(es) de trabajo";					
				}				
				}
				
				return null;
			}
		});
		f.agregar("E9A1", inE9A1);
		
		
		cgE13 = new CheckGroupOtherField(getActivity(),"0", altoComponente, LayoutParams.MATCH_PARENT);
		cgE13.setLayoutParams(params);
		inE13 = new CheckGroupOtherFieldInput(cgE13);		
		inE13
		.agregar("1",getResources().getString(R.string.campoena04_cap_10e13_1),"E13A")
		.agregar("2",getResources().getString(R.string.campoena04_cap_10e13_2),"E13B")
		.agregar("3",getResources().getString(R.string.campoena04_cap_10e13_3),"E13C")
		;
		cbe13a = inE13.getView().getCheckBoxField("E13A");
		inE13.addRestriccion(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
			   
				if(valor==null || valor.equals("")) {
			    	return "Ingrese una o dos alternativas en 13";			    	
			    } 
			    
			    else if(valor!=null && valor.matches("[1][2][3]")) {
			    	return "Ingrese una o dos alternativas en 13";			    	
			    }
					    
				return null;
			}
		});
		f.agregar(inE13);
		
		f.addRestriccion(new Restriccion0() {			
			@Override
			public String validar() throws Exception {
				String total = inE8A.getValor();
				String trem = inE8B.getValor();
				String tfam = inE8C.getValor();
								
				if(total.equals("0") && trem.equals("0") && tfam.equals("0")) {
					return "Todos los valores ingresados en 8A no pueden ser ceros";
				}	
																
				return null;
			}
		});
		f.addRestriccion(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				
				String total = inE8A.getValor();
				String trem = inE8B.getValor();
				String tfam = inE8C.getValor();
				
				String tdue = inE8C1.getValor();
				
				int tot = Integer.parseInt(total);
				int tre = Integer.parseInt(trem);
				int tfa = Integer.parseInt(tfam);
				int tdu = Integer.parseInt(tdue);
				
				if(tot != (tre + tfa + tdu)) {
					return "Revise el Total de personas que trabaja en este negocio. Debe ser = " + (tre + tfa + tdu);
				}
				
				return null;
			}
		});
		
		f.addRestriccion(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				
				String valE9a = inE9A.getValor();
				String valE9a1 = inE9A1.getValor();
				
				if(valE9a.equals("0") && valE9a1.equals("0") 
				|| (valE9a.equals("") && valE9a1.equals("0")) 
				|| (valE9a.equals("0") && valE9a1.equals(""))
				|| (valE9a.equals("") && valE9a1.equals("")) ) {
					return "Complete la información en 9A";
				}
				
				return null;
			}
		});
		
		f.addRestriccion(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				String ve13 = inE13.getValor(); 

				 if(ve13!=null && !ve13.contains("1")) {
					 retorno2 ="";
					boolean cap2modulos = enaho04Service.existeCap2Modulos(cap, "14","15","16");
				    	if(cap2modulos) {
				    		String mensaje = "Tiene datos en los Módulos 14 y/ó 15 y/ó 16, ¿Desea eliminar estos datos?";
				    		AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
							d.setMensaje(mensaje);
							d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
								
								@Override
								public void onCerrar() throws Exception {
									
								}
								
								@Override
								public void onCancelar() throws Exception {
									// TODO Auto-generated method stub								
								}
								
								@Override
								public boolean onAceptar() throws Exception {									
									enaho04Service.eliminarCap20Modulo(cap, "14","15","16");	
									enaho04Service. deleteCalculosModulo(miembro, cap.activid, "14");
									enaho04Service. deleteCalculosModulo(miembro, cap.activid, "15");
									enaho04Service. deleteCalculosModulo(miembro, cap.activid, "16");
									
									enaho04Service.actualizaCap10LimpiaCampos(cap,"e14ct","e14gt","e14ggt","e15","e15gg","e16ct","e16gt","e16ggt");
									
									return true;
								}
								
							});
							d.show();
				    	} 
				    	else {
				    		retorno2 = null;
				    	}
				    }
				 else {
					 retorno2 = null;					 
				 }
				 
				
			/*	 else if(ve13!=null && !ve13.matches("[2]")) {
					 boolean cap2modulos = enaho04Service.existeCap2Modulos(cap, "17","18","19");
				    	if(cap2modulos) {
				    		String mensaje = "Tiene datos en los Módulos 17 y/ó 18 y/ó 19, ¿Desea eliminar estos datos?";
				    		AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
							d.setMensaje(mensaje);
							d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
								
								@Override
								public void onCerrar() throws Exception {
									
								}
								
								@Override
								public void onCancelar() throws Exception {
									// TODO Auto-generated method stub						
								}
								
								@Override
								public boolean onAceptar() throws Exception {
									
									enaho04Service.eliminarCap20Modulo(cap, "17","18","19");									
									enaho04Service.actualizaCap10LimpiaCampos(cap,"e17ct","e17gt","e17ggt","e18","e18gg","e19ct","e19gt","e19ggt");
									
									return true;
								}
								
							});
							d.show();
				    	} 
				    	
				    }
				 else if(ve13!=null && !ve13.matches("[3]")) {
					 boolean cap2modulos = enaho04Service.existeCap2Modulos(cap, "20","21","22");
				    	if(cap2modulos) {
				    		String mensaje = "Tiene datos en los Módulos 20 y/ó 21 y/ó 22, ¿Desea eliminar estos datos?";
				    		AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
							d.setMensaje(mensaje);
							d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
								
								@Override
								public void onCerrar() throws Exception {
									
								}
								
								@Override
								public void onCancelar() throws Exception {
									// TODO Auto-generated method stub						
								}
								
								@Override
								public boolean onAceptar() throws Exception {
									
									enaho04Service.eliminarCap20Modulo(cap, "20","21","22");									
									enaho04Service.actualizaCap10LimpiaCampos(cap,"e20ct","e20gt","e20ggt","e21","e21gg","e22ct","e22gt","e22ggt");
									
									return true;
								}
								
							});
							d.show();
				    	} 
				    	
				    }*/
				return retorno2;
			}
		});
		
		f.addRestriccion(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				String ve13 = inE13.getValor(); 
							 
				 if(ve13!=null && !ve13.contains("2")) {
					 retorno3 = "";
					 boolean cap2modulos = enaho04Service.existeCap2Modulos(cap, "17","18","19");
				    	if(cap2modulos) {
				    		String mensaje = "Tiene datos en los Módulos 17 y/ó 18 y/ó 19, ¿Desea eliminar estos datos?";
				    		AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
							d.setMensaje(mensaje);
							d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
								
								@Override
								public void onCerrar() throws Exception {
									
								}
								
								@Override
								public void onCancelar() throws Exception {
									// TODO Auto-generated method stub										
								}
								
								@Override
								public boolean onAceptar() throws Exception {
									
									enaho04Service.eliminarCap20Modulo(cap, "17","18","19");
									enaho04Service. deleteCalculosModulo(miembro, cap.activid, "17");
									enaho04Service. deleteCalculosModulo(miembro, cap.activid, "18");
									enaho04Service. deleteCalculosModulo(miembro, cap.activid, "19");
									
									enaho04Service.actualizaCap10LimpiaCampos(cap,"e17ct","e17gt","e17ggt","e18","e18gg","e19ct","e19gt","e19ggt");
									
									return true;
								}
								
							});
							d.show();
				    	}
				    	else {
				    	retorno3 = null;	
				    	}
				    	
				    }
				 else {
					 retorno3 =null;
				 }
				
			
				return retorno3;
			}
		});
		
		f.addRestriccion(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				String ve13 = inE13.getValor(); 
			
					if(ve13!=null && !ve13.contains("3")) {
						retorno4 = "";
						 boolean cap2modulos = enaho04Service.existeCap2Modulos(cap, "20","21","22");
					    	if(cap2modulos) {
					    		String mensaje = "Tiene datos en los Módulos 20 y/ó 21 y/ó 22, ¿Desea eliminar estos datos?";
					    		AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
								d.setMensaje(mensaje);
								d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
									
									@Override
									public void onCerrar() throws Exception {
										
									}
									
									@Override
									public void onCancelar() throws Exception {
										// TODO Auto-generated method stub						
									}
									
									@Override
									public boolean onAceptar() throws Exception {
										
										enaho04Service.eliminarCap20Modulo(cap, "20","21","22");	
										enaho04Service. deleteCalculosModulo(miembro, cap.activid, "20");
										enaho04Service. deleteCalculosModulo(miembro, cap.activid, "21");
										enaho04Service. deleteCalculosModulo(miembro, cap.activid, "22");
										enaho04Service.actualizaCap10LimpiaCampos(cap,"e20ct","e20gt","e20ggt","e21","e21gg","e22ct","e22gt","e22ggt");
										
										return true;
									}
									
								});
								d.show();
					    	} 
					    	else {
					    	retorno4 = null;	
					    	}
					    } else {
				    	retorno4 = null;	
				    }
				
				
				return retorno4;
			}
		});
		
		
		f.addRestriccion(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
			
				cap500 = enaho01AService.findCap500Entity(miembro);
					if(!inE10A.getValor().equals("2")) {
						if(!inE6A.getValor().equals(cap500.p513a1) || !inE6B.getValor().equals(cap500.p513a2)) {
							retorno = "";
							//"El Total de Trabajadores Remunerados no coincide con lo declarado en la Pregunta 512=" & c512b.Trim & ", ¿Desea actualizar la Pregunta 512 a " & p8a.Trim & " ?"
							String mensaje = "El Total de años o meses no coincide\n con lo declarado en la Pregunta 513A,\n años=";
							mensaje = mensaje + cap500.p513a1 +" meses=" + cap500.p513a2; 
							mensaje = mensaje + "  \n¿Desea actualizar la Pregunta 513A a ";
							mensaje = mensaje + inE6A.getValor() + " año(s) y "+inE6B.getValor() +" mes(es)?";
												
							AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
							d.setMensaje(mensaje);
							d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
								
								@Override
								public void onCerrar() throws Exception {
									
								}
								
								@Override
								public void onCancelar() throws Exception {
									// TODO Auto-generated method stub	
								}
								
								@Override
								public boolean onAceptar() throws Exception {
									
									RegistroImpl reg = new RegistroImpl();
									reg.agregar("CONGLOME", miembro.conglome);
									reg.agregar("VIVIENDA", miembro.vivienda);
									reg.agregar("HOGAR", miembro.hogar);
									reg.agregar("CODPERSO", miembro.p201);
									reg.agregar("P513A1", inE6A.getValor());
									reg.agregar("P513A2", inE6B.getValor());
									enaho01AService.guardarCap500(reg,true);	
									return true;
								}
							});
							d.show();
						}						
						else {
							retorno=null;				
						}
					}
					else {
						retorno=null;
					}
				
				
				
				
				return retorno;
			}
		});
		
		
		f.addRestriccion(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
			
				cap500 = enaho01AService.findCap500Entity(miembro);
				String s5377 = cap500a.p5377 == null ? "":cap500a.p5377;
				String s5378 = cap500a.p5378 == null ? "":cap500a.p5378;
				
				if(inE10A.getValor().equals("1")) {
					if(cap500.p512a.equals("1")) {
						if(!inE8A.getValor().equals(cap500.p512b)) {
							retorno = "";
							//"El Total de Trabajadores Remunerados no coincide con lo declarado en la Pregunta 512=" & c512b.Trim & ", ¿Desea actualizar la Pregunta 512 a " & p8a.Trim & " ?"
							String mensaje = "El Total de Trabajadores Remunerados no coincide \n con lo declarado en la Pregunta 512=";
							mensaje = mensaje + cap500.p512b ; 
							mensaje = mensaje + "  \n¿Desea actualizar la Pregunta 512 a ";
							mensaje = mensaje + inE8A.getValor() + " ?";
												
							AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
							d.setMensaje(mensaje);
							d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
								
								@Override
								public void onCerrar() throws Exception {
									
								}
								
								@Override
								public void onCancelar() throws Exception {
									// TODO Auto-generated method stub	
								}
								
								@Override
								public boolean onAceptar() throws Exception {
									
									RegistroImpl reg = new RegistroImpl();
									reg.agregar("CONGLOME", miembro.conglome);
									reg.agregar("VIVIENDA", miembro.vivienda);
									reg.agregar("HOGAR", miembro.hogar);
									reg.agregar("CODPERSO", miembro.p201);
									reg.agregar("P512B", inE8A.getValor());
									
									enaho01AService.guardarCap500(reg,true);	
									return true;
								}

								
							});
							d.show();
						}
						
						else {
							retorno=null;				
						}
					}
					else {
						retorno=null;			
					}
				}
				else if(inE10A.getValor().equals("2") && !(s5377.equals("7") && s5378.equals("8"))){
					
					if(cap500.p517d1.equals("1")) {
					
						if(!inE8A.getValor().equals(cap500.p517d2)) {
							
							retorno = "";
							//"El Total de Trabajadores Remunerados no coincide con lo declarado en la Pregunta 512=" & c512b.Trim & ", ¿Desea actualizar la Pregunta 512 a " & p8a.Trim & " ?"
							String mensaje = "El Total de Trabajadores Remunerados no coincide \n con lo declarado en la Pregunta 517-D=";
							mensaje = mensaje + cap500.p517d2 ; 
							mensaje = mensaje + "  \n¿Desea actualizar la Pregunta 517-D a ";
							mensaje = mensaje + inE8A.getValor() + " ?";
												
							AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
							d.setMensaje(mensaje);
							d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
								
								@Override
								public void onCerrar() throws Exception {
									
								}
								
								@Override
								public void onCancelar() throws Exception {
									// TODO Auto-generated method stub
								}
								
								@Override
								public boolean onAceptar() throws Exception {
									cap500.p512b = inE8A.getValor();
									
									RegistroImpl reg = new RegistroImpl();
									reg.agregar("CONGLOME", miembro.conglome);
									reg.agregar("VIVIENDA", miembro.vivienda);
									reg.agregar("HOGAR", miembro.hogar);
									reg.agregar("CODPERSO", miembro.p201);
									reg.agregar("p517d2", inE8A.getValor());
									
									enaho01AService.guardarCap500(reg,true);							
									return true;
								}
								
							});
							d.show();
						}
						else {
							retorno = null;		
						}
					}
					else {
						retorno = null;			
					}
				}
				
				
				return retorno;
			}
		});
		
       
		//////////////////////////////////////
					
		//f.setRequeridoInicial(true);
	}
	

	@Override
	protected void addComponents(LinearLayout contenedor) {
		
		contenedor.addView(createQuestionSection(lblTitulo)); 
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e10ac,Gravity.CENTER_HORIZONTAL|Gravity.CENTER_VERTICAL,rgE10A));
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e5A,rgE5));
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT );
		params.gravity = Gravity.CENTER;
		ly6 = new LinearLayout(getActivity());
		ly6.setBackgroundColor(getResources().getColor(R.color.amarillo));
		ly6.addView(tv6);
		ly6.setLayoutParams(params);
		tv6.setLayoutParams(params);
		
		//contenedor.addView(createQuestionSection(0,ly6));
		contenedor.addView(ly6);
		ly6.setVisibility(View.GONE);
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e6,grid6.component()));
		
		ly8 = new LinearLayout(getActivity());
		ly8.setBackgroundColor(getResources().getColor(R.color.amarillo));
		ly8.addView(tv8a);
		ly8.setLayoutParams(params);
		tv8a.setLayoutParams(params);
		//contenedor.addView(createQuestionSection(0,ly8));
		contenedor.addView(ly8);
		ly8.setVisibility(View.GONE);
				
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e8A,gridE8A.component()));
		contenedor.addView(ly9A = createQuestionSection(R.string.campoena04_cap_10e9A,Gravity.CENTER,gridE9A.component(),chbE9A1));
		
		ly13 = new LinearLayout(getActivity());
		ly13.setBackgroundColor(getResources().getColor(R.color.amarillo));
		ly13.addView(tv13);
		ly13.setLayoutParams(params);
		tv13.setLayoutParams(params);
		//contenedor.addView(createQuestionSection(0,ly13));
		contenedor.addView(ly13);
		ly13.setVisibility(View.GONE);
		
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e13, Gravity.CENTER, cgE13));
		
		
		/*contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e15A,spnE5));
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e10ac,Gravity.CENTER_HORIZONTAL|Gravity.CENTER_VERTICAL,rgE10A));
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e1a,Gravity.CENTER_HORIZONTAL|Gravity.CENTER_VERTICAL,rgE1A)); 
				
		
		contenedor.addView(ly1a1 = createQuestionSection(R.string.campoena04_cap_10e1a1,rgE1A1));
		inE1A1.setContenedor(new ContenedorGoneView(ly1a1));	*/
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();		
	
		//	r301.correctoP301 = false;
		retorno = "";
		retorno2 = "";
		retorno3 = "";
		retorno4 = "";
		
		pass = false;
		pass2 = false;
		pass3 = false;
		pass4 = false;
		
	    inE8C1.setValor("1").setSoloLectura(true);				
	    
	    //Date fecha = hogarService.getFechaEntrevista(hogar);
	   // Date fecha = enaho04Service.getFechaEntrevista(miembro,miembro.activ);
	    
	    CAMPOENA04_FECHAVISITA cap04visita =  enaho04Service.findFechaVisita(miembro,miembro.activ);
	    //String sfecha = cap04visita.ddia+"/"+cap04visita.dmes+"/"+cap04visita.danio;
	    //Date fecha = DateUtil.StringToDate(sfecha);
	    Date fecha = FechaCapituloUtil.getFecha(cap04visita.fecha_visita);
	    
		Periodo ult_meses = DateUtil.getUltimosMeses(12,fecha);
//	    String ult_meses_literal = ult_meses.getInicioFinStringNombreMes_Anho();//getInicioFinString();
	    //
		cap =  enaho04Service.findCap1Entity(miembro,miembro.activ);;
		cap500 = enaho01AService.findCap500Entity(miembro);	
		cap500a = enaho01AService.findCap500AEntity(miembro);	
		
		TextView view = (TextView)ly9A.getChildAt(0);
		String temp = view.getText().toString();				
		view.setText(temp
				.replace("{0}",DateUtil.DateToNombreMes_Anho(ult_meses.getInicio()))
				.replace("{1}",DateUtil.DateToNombreMes_Anho(ult_meses.getFin()))
				);
		
		if(cap.activid.equals("1")) {
			
			String anhos = cap500.p513a1 == null || cap500.p513a1.isEmpty() ? "" :  cap500.p513a1;
			String meses = cap500.p513a2 == null || cap500.p513a2.isEmpty() ? "" :  cap500.p513a2;
		    
			String p512b = cap500.p512b == null || cap500.p512b.isEmpty() ? "" :  cap500.p512b;
			String p508 = cap500.p508 == null || cap500.p508.isEmpty() ? "" :  cap500.p508;
			String p509 = cap500.p509 == null || cap500.p509.isEmpty() ? "" :  cap500.p509;
			
			ly6.setVisibility(View.VISIBLE);
			tv6.setText("513A. ¿CUÁNTO TIEMPO TRABAJA UD.,EN ESTA OCUPACIÓN PRINCIPAL? \n" +
					"años   : " + anhos + " \n" + "meses  : " + meses);	
			
			String p508m = p508.equals("1") ? "Si" : p508.equals("") ? "" : "No";
			String p509m = p509.equals("1") ? "Si" : p509.equals("") ? "" : "No";
			ly8.setVisibility(View.VISIBLE);
			tv8a.setText("512-NºPersonas: "+ p512b+ " \n 508: "+ p508m + "\n 509: " + p509m);
			
			String p506 = cap500.p506 == null || cap500.p506.isEmpty() ? "" :  cap500.p506;			
			
			ly13.setVisibility(View.VISIBLE);
			tv13.setText("506: "+ p506);			
			
		}
		else {
			//lblmensaje.setText("");	
			ly6.setVisibility(View.GONE);			
			String p517d2 = cap500.p517d2 == null || cap500.p517d2.isEmpty() ? "" :  cap500.p517d2;
			
			String s5377 = cap500a.p5377 == null ? "":cap500a.p5377;
			String s5378 = cap500a.p5378 == null ? "":cap500a.p5378;
				
			if(!(s5377.equals("7") && s5378.equals("8"))) {			
				ly8.setVisibility(View.VISIBLE);
				tv8a.setText("517D-NºPersonas: "+ p517d2);					
			}
			else {
				ly8.setVisibility(View.GONE);
			}
						
			
			String p516 = cap500.p516 == null || cap500.p516.isEmpty() ? "" :  cap500.p516;
			
			if(!(s5377.equals("7") && s5378.equals("8"))) {			
				ly13.setVisibility(View.VISIBLE);
				tv13.setText("516: "+ p516);				
			}
			else {
				ly13.setVisibility(View.GONE);
			}
		}		
		
		entityToFormulario(cap, f);
		if(inE9A.getValor() == null || inE9A.getValor().equals("")) {
			txtE9A.setValue("0");			
		}
		inE10A.setSoloLectura(true);
		//inE10I.requestFocus();
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {				
		return f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
//	@Override
//	public void abrirObservaciones() {
//		getActivityParent().abrirObservacionesEnaho04(miembro, "1", "1", this);
//	}
	
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
}
