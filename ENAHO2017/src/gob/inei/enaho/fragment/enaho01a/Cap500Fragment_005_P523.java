package gob.inei.enaho.fragment.enaho01a;


import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01a.saltos.CuadroE;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInput;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.AdvertenciaListener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;

public class Cap500Fragment_005_P523 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_5";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	
	LinearLayout ly24;
	LinearLayout ly529;
	
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rg523;
	RadioGroupOtherFieldInput in523;
	
	GridComponent2 grid524;
	
	@FieldAnnotation(orderIndex=2)
	public IntegerField txt524a1;
	Input1 in524a1;
	
	@FieldAnnotation(orderIndex=3)
	public CheckBoxField cb524a2;
	Input1 in524a2;
	
	@FieldAnnotation(orderIndex=4)
	public IntegerField txt524b1;
	Input1 in524b1;
	
	@FieldAnnotation(orderIndex=5)
	public CheckBoxField cb524b2;
	Input1 in524b2;
	
	@FieldAnnotation(orderIndex=6)
	public IntegerField txt524c1;
	Input1 in524c1;
	
	@FieldAnnotation(orderIndex=7)
	public CheckBoxField cb524c2;
	Input1 in524c2;
	
	@FieldAnnotation(orderIndex=8)
	public IntegerField txt524d1;
	Input1 in524d1;
	
	@FieldAnnotation(orderIndex=9)
	public CheckBoxField cb524d2;
	Input1 in524d2;
	
	@FieldAnnotation(orderIndex=10)
	public IntegerField txt524e1;
	Input1 in524e1;
	
	@FieldAnnotation(orderIndex=11)
	public CheckBoxField cb524e2;
	Input1 in524e2;
	
	ButtonComponent btn524;
	
	@FieldAnnotation(orderIndex=12)
	public RadioGroupOtherField rg528;
	Input1 in528;
	
	GridComponent2 grid529;
	GrupoInput g529;
	GrupoInput g524;
	
	@FieldAnnotation(orderIndex=13)
	public SpinnerField spn5291A;
	SpinnerFieldInput in5291A;
	
	@FieldAnnotation(orderIndex=14)
	public IntegerField txt5291B;
	Input1 in5291B;
	
	@FieldAnnotation(orderIndex=15)
	public CheckBoxField cb5291C;
	Input1 in5291C;
	
	@FieldAnnotation(orderIndex=16)
	public SpinnerField spn5292A;
	SpinnerFieldInput in5292A;
	
	@FieldAnnotation(orderIndex=17)
	public IntegerField txt5292B;
	Input1 in5292B;
	
	@FieldAnnotation(orderIndex=18)
	public CheckBoxField cb5292C;
	Input1 in5292C;
	
	@FieldAnnotation(orderIndex=19)
	public SpinnerField spn5293A;
	SpinnerFieldInput in5293A;
	
	@FieldAnnotation(orderIndex=20)
	public IntegerField txt5293B;
	Input1 in5293B;
	
	@FieldAnnotation(orderIndex=21)
	public CheckBoxField cb5293C;
	Input1 in5293C;
	
	@FieldAnnotation(orderIndex=22)
	public SpinnerField spn5294A;
	SpinnerFieldInput in5294A;
	
	@FieldAnnotation(orderIndex=23)
	public IntegerField txt5294B;
	Input1 in5294B;
	
	@FieldAnnotation(orderIndex=24)
	public CheckBoxField cb5294C;
	Input1 in5294C;
	
	@FieldAnnotation(orderIndex=25)
	public SpinnerField spn5295A;
	SpinnerFieldInput in5295A;
	
	@FieldAnnotation(orderIndex=26)
	public IntegerField txt5295B;
	Input1 in5295B;
	
	@FieldAnnotation(orderIndex=27)
	public CheckBoxField cb5295C;
	Input1 in5295C;
	
	@FieldAnnotation(orderIndex=28)
	public SpinnerField spn5296A;
	SpinnerFieldInput in5296A;
	
	@FieldAnnotation(orderIndex=29)
	public IntegerField txt5296B;
	Input1 in5296B;
	
	@FieldAnnotation(orderIndex=30)
	public CheckBoxField cb5296C;
	Input1 in5296C;
		
	public TextField txtOtro;
	public TextFieldInput inOtro;
	
	
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Cap200Entity miembro;
	public Boolean iniciar;
	
	private CAMPOENA01A_CAP_500 cap500;
	private CAMPOENA01A_CAP_500A cap;
	private CuadroE cuadroE;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
	}
	
	@Override
	protected void buildFields() throws Exception {
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				
				enaho01AService.guardarOtrosPersona(miembro, "P529", "1", inOtro.getValor());
				
				enaho01AService.guardarCap500A(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
			
		// TODO Inicializar componentes aquí
		rg523 = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p523_1,R.string.campoena01a_cap_500p523_2,R.string.campoena01a_cap_500p523_3,R.string.campoena01a_cap_500p523_4).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);		
		in523 = new RadioGroupOtherFieldInput(rg523);
		in523.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
//				String c523 = valor;
				String frecuencia = in523.getEtiqueta(valor);
				return "Ha seleccionado la frecuencia '" + frecuencia + "' ¿Es correcto?";
			}
			
			
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				if(!valor.isEmpty()) {
				int frec = Integer.parseInt(valor);
				etiquetaPregunta524(frec);
				}
			}
		})
		;
		f.agregar("P523",in523);
		
		f.setAdvertenciaListener(new AdvertenciaListener() {			
			@Override
			public void onAceptarAdvertencia() throws Exception {
				getActivityParent().continuar();				
			}
		});
		
		txtOtro = new TextField(getActivity()).size(altoComponente, 320).soloTexto();
		txtOtro.setHint("Especifique");
		inOtro = new TextFieldInput(txtOtro);
		f.agregar(null,inOtro);
		
				
		int ancho524_a = 480;
		int ancho524_b = 150;
		grid524 = new GridComponent2(getActivity(), 3);		
		grid524.addComponent(new LabelComponent(getActivity()).size(altoComponente, ancho524_a).text(R.string.campoena01a_cap_500p524_t1).colorFondo(R.color.gris) );
		grid524.addComponent(new LabelComponent(getActivity()).size(altoComponente, ancho524_b).text(R.string.campoena01a_cap_500p524_t2).colorFondo(R.color.gris) );
		grid524.addComponent(new LabelComponent(getActivity()).size(altoComponente, 100).text(R.string.campoena01a_cap_500p524_t3).colorFondo(R.color.gris) );
						
		g524 = new GrupoInputImpl(null);
		
		Fila524 f524;	
		
		f524 = crear524(grid524,"P524A1","P524A2",R.string.campoena01a_cap_500p524_A);
		in524a1 = f524.txt;
		txt524a1 = f524.txt.getView().size(altoComponente+20, ancho524_a);
		cb524a2 = f524.chb.getView();
		in524a2 = f524.chb;
		
		f524 = crear524(grid524,"P524B1","P524B2",R.string.campoena01a_cap_500p524_B);
		in524b1 = f524.txt;
		txt524b1 = f524.txt.getView().size(altoComponente+20, ancho524_a);
		cb524b2 = f524.chb.getView();
		in524b2 = f524.chb;
		
		f524 = crear524(grid524,"P524C1","P524C2",R.string.campoena01a_cap_500p524_C);
		in524c1 = f524.txt;
		txt524c1 = f524.txt.getView().size(altoComponente+20, ancho524_a);
		cb524c2 = f524.chb.getView();
		in524c2 = f524.chb;
		
		miembro = getActivityParent().getMiembro();
//		if(!EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			f524 = crear524(grid524,"P524D1","P524D2",R.string.campoena01a_cap_500p524_D);
			in524d1 = f524.txt;
			txt524d1 = f524.txt.getView().size(altoComponente+40, ancho524_a);
			cb524d2 = f524.chb.getView();
			in524d2 = f524.chb;
			
			f524 = crear524(grid524,"P524E1","P524E2",R.string.campoena01a_cap_500p524_E);
			in524e1 = f524.txt;
			in524e1	
			.addRestriccion(new Restriccion1() {			
				@Override
				public String validar(String valor) throws Exception {
					boolean debeCalcular = debeCalcularIngresoLiquido(); 
					if(valor.isEmpty()) {
						if(debeCalcular)
							return "Debe calcular el ingreso líquido";
					}
					else {
						int v = Integer.parseInt(valor);
						if(v==0)
							return "El ingreso líquido no puede ser cero";
						
						if(debeCalcular) {
							if(in524e1.isMissing()) {
								return "Desactive la omisión en el ingreso líquido";
							}
							else {
								int e = Integer.parseInt(in524e1.getValor());
								if(calcularIngresoLiquido()!=e)
									return "El ingreso líquido no es correcto, pique en el botón CALCULAR INGRESO LIQUIDO";
							}
						}						
						else {
							if(!in524e1.isMissing())
								return "Si el ingreso total o los descuentos/impuestos son desconocidos, el ingreso líquido debe omitirse";
						}
						
						if(!ingresoTotalMayor()) {
							return "El Ingreso total debe ser mayor que los descuentos/impuestos";
						}
						
						/*
				        Dim Ok As Integer = 0
	
		                If (c524a1 <> Missing_6 And c524a1 > 0) And (c524b1 <> Missing_6 And c524b1 >= 0) And (c524c1 <> Missing_6 And c524c1 >= 0) And (c524d1 <> Missing_6 And c524d1 >= 0) And (c524e1 <> Missing_6 And c524e1 > 0) Then
		                    Ok = 1
		                End If
	
		                If (c524a1 <> Missing_6 And c524a1 > 0) And (c524b1 = Missing_6) And (c524c1 <> Missing_6 And c524c1 >= 0) And (c524d1 <> Missing_6 And c524d1 >= 0) And (c524e1 = Missing_6) Then
		                    Ok = 1
		                End If
	
		                If (c524a1 <> Missing_6 And c524a1 > 0) And (c524b1 <> Missing_6 And c524b1 >= 0) And (c524c1 <> Missing_6 And c524c1 >= 0) And (c524d1 = Missing_6) And (c524e1 = Missing_6) Then
		                    Ok = 1
		                End If
	
		                If (c524a1 <> Missing_6 And c524a1 > 0) And (c524b1 = Missing_6) And (c524c1 = Missing_6) And (c524d1 = Missing_6) And (c524e1 = Missing_6) Then
		                    Ok = 1
		                End If
	
		                If (c524a1 = Missing_6) And (c524b1 = Missing_6) And (c524c1 <> Missing_6 And c524c1 >= 0) And (c524d1 <> Missing_6 And c524d1 >= 0) And (c524e1 <> Missing_6 And c524e1 > 0) Then
		                    Ok = 1
		                End If
	
		                If (c524a1 = Missing_6) And (c524b1 <> Missing_6 And c524b1 >= 0) And (c524c1 <> Missing_6 And c524c1 >= 0) And (c524d1 = Missing_6) And (c524e1 <> Missing_6 And c524e1 > 0) Then
		                    Ok = 1
		                End If
	
		                If (c524a1 = Missing_6) And (c524b1 = Missing_6) And (c524c1 = Missing_6) And (c524d1 = Missing_6) And (c524e1 <> Missing_6 And c524e1 > 0) Then
		                    Ok = 1
		                End If
	
		                If (c524a1 = Missing_6) And (c524b1 = Missing_6) And (c524c1 = Missing_6) And (c524d1 = Missing_6) And (c524e1 = Missing_6) Then
		                    Ok = 1
		                End If
	
		                If Ok = 0 Then
		                    Mensaje = "Revise los ingresos, descuentos o impuestos"
		                    Mensaje_Usuario(Mensaje)
		                    F_Asigna = False
		                    Exit Function
		                End If
		                */
					}	
						
					return null;
				}
			})
			.setRequeridoInicial(false)
			;
			txt524e1 = f524.txt.getView();
			cb524e2 = f524.chb.getView();
//		}
		
		btn524 = new ButtonComponent(getActivity()).size(500,altoComponente);
		btn524.setText("Calcular ingreso líquido");
		btn524.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View arg0) {
				try {
					//if(in524a1.isVacioOMissing() || in524b1.isVacioOMissing() || in524c1.isVacioOMissing() || in524d1.isVacioOMissing()) {
					if(!debeCalcularIngresoLiquido()) {
						getCuestionarioContext().mostrarMensaje("Debe usarse cuando el Ingreso total y los descuentos/impuestos sean todos mayores o iguales a cero");
						return ;
					}
					
					if(in524e1!=null && in524e1.isMissing()) {
						getCuestionarioContext().mostrarMensaje("Desactive la omisión en el ingreso líquido");
						return ;
					}

					
					if(!ingresoTotalMayor()) {
						getCuestionarioContext().mostrarMensaje("El Ingreso total debe ser mayor que los descuentos/impuestos");
						return ;
					}

					if(in524e1!=null)
						in524e1.setValor(String.valueOf(calcularIngresoLiquido()));
					
				} catch (Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});
		
		///////////////////////////////////
		
		rg528 = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no);
		in528 = new RadioGroupOtherFieldInput(rg528)
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				String c528 = valor;
				String c51110 = cap500.p51110 == null ? "" : cap500.p51110;
				String c510 = cap500.p510 == null ? "" : cap500.p510;
				if (!c510.equals("1")) { // @observacion  P511 - Marisol 09-02-2016.docx
					if(cap500.p51110!=null) {
						if(c51110.equals("10") && !c528.equals("1")) 
							return "Si en la pregunta 511-10 responde pago en especie en la pregunta 528 debe responder 1=Si";
						if(!c51110.equals("10") && c528.equals("1")) { 
							in528.setValor("2");
							//return "Si no marco la opción en la pregunta 511-10 pago en especie en la pregunta 528 debe responder 2=No";
							
							String mensaje = "Si no marco la opción en la pregunta 511-10 pago en especie en la pregunta 528 debe responder 2=No ¿Desea actualizar pregunta 511-10 pago en especie?";
							
							AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(),getActivityParent());
							d.setMensaje(mensaje);
							
							d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
								
								@Override
								public void onCerrar() throws Exception {
									
								}
								
								@Override
								public void onCancelar() throws Exception {
									
								}
								
								@Override
								public boolean onAceptar() throws Exception {
									//Actualizando P208B, sin intervención del usuario
																
									//1. En la base de datos
									RegistroImpl reg = new RegistroImpl();
									
									reg.agregar("CONGLOME", miembro.conglome);
									reg.agregar("VIVIENDA", miembro.vivienda);
									reg.agregar("HOGAR", miembro.hogar);
									reg.agregar("CODPERSO", miembro.p201);							
									reg.agregar("P51110", "10");
									enaho01AService.guardarCap500(reg,true);
									cap500 = enaho01AService.findCap500Entity(miembro);	
									//2. En el objeto
									
									return true;
								}
							});
							d.show();
							
							return "";
							
							
						}
					}
				}
				return null;
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				//in5291A.setRelevancia(valor.equals("1"));
				g529.setRelevancia(valor.equals("1"));
				
				if(in5296A!=null && in5296A.getValor()!=null)  {
					inOtro.setRelevancia(valor.equals("1") && !in5296A.getValor().equals("0"));
				}
				
				if(!valor.equals("1")) {
					//ly529.setVisibility(View.GONE);
				}
				else {
					//ly529.setVisibility(View.VISIBLE);
					in5291A.requestFocus();
					}
			}
		})
		;
		f.agregar("P528",in528);
		
		/////////////////////////////////////////
		grid529 = new GridComponent2(getActivity(),4);
		grid529.addComponent(new LabelComponent(getActivity()).size(altoComponente+10, 210).text(R.string.campoena01a_cap_500p529_t1).colorFondo(R.color.gris) );
		grid529.addComponent(new LabelComponent(getActivity()).size(altoComponente+10, 300).text(R.string.campoena01a_cap_500p529_t2).colorFondo(R.color.gris) );
		grid529.addComponent(new LabelComponent(getActivity()).size(altoComponente+10, 100).text(R.string.campoena01a_cap_500p529_t3).colorFondo(R.color.gris) );
		grid529.addComponent(new LabelComponent(getActivity()).size(altoComponente+10, 100).text(R.string.campoena01a_cap_500p529_t4).colorFondo(R.color.gris) );
		
		g529 = new GrupoInputImpl(null);
		
		Fila529 f529[] = new Fila529[6];
		
				
		f529[0] = crear529(grid529,"P5291A","P5291B","P5291C",R.string.campoena01a_cap_500p529_1);
		spn5291A = f529[0].spn.getView();
		txt5291B = f529[0].txt.getView();
		cb5291C = f529[0].chb.getView();
		//in5291A = f529[0].spn;
		in5291A = f529[0].spn;
		in5291B = f529[0].txt;
		in5291C = f529[0].chb;
				
		
		f529[1] = crear529(grid529,"P5292A","P5292B","P5292C",R.string.campoena01a_cap_500p529_2);
		spn5292A = f529[1].spn.getView();
		txt5292B = f529[1].txt.getView();
		cb5292C = f529[1].chb.getView();
		in5292A = f529[1].spn;
		in5292B = f529[1].txt;
		in5292C = f529[1].chb;

		
		f529[2] = crear529(grid529,"P5293A","P5293B","P5293C",R.string.campoena01a_cap_500p529_3);
		spn5293A = f529[2].spn.getView();
		txt5293B = f529[2].txt.getView();
		cb5293C = f529[2].chb.getView();
		in5293A = f529[2].spn;
		in5293B = f529[2].txt;
		in5293C = f529[2].chb;
		
		f529[3] = crear529(grid529,"P5294A","P5294B","P5294C",R.string.campoena01a_cap_500p529_4);
		spn5294A = f529[3].spn.getView();
		txt5294B = f529[3].txt.getView();
		cb5294C = f529[3].chb.getView();
		in5294A = f529[3].spn;
		in5294B = f529[3].txt;
		in5295C = f529[3].chb;
		
		f529[4] = crear529(grid529,"P5295A","P5295B","P5295C",R.string.campoena01a_cap_500p529_5);
		spn5295A = f529[4].spn.getView();
		txt5295B = f529[4].txt.getView();
		cb5295C = f529[4].chb.getView();
		in5295A = f529[4].spn;
		in5295B = f529[4].txt;
		in5295C = f529[4].chb;
		
		f529[5] = crear529Otro(grid529,"P5296A","P5296B","P5296C",R.string.campoena01a_cap_500p529_6);
		spn5296A = f529[5].spn.getView();
		txt5296B = f529[5].txt.getView();
		cb5296C = f529[5].chb.getView();
		in5296A = f529[5].spn;
		in5296B = f529[5].txt;
		in5296C = f529[5].chb;
		
		///////////////////////////////////////////////
		
		f.setRequeridoInicial(true);
		
	}
	
	private int calcularIngresoLiquido() throws Exception {
		int a = Integer.parseInt(in524a1.getValor());
		int b = Integer.parseInt(in524b1.getValor());
		int c = Integer.parseInt(in524c1.getValor());
		int d = Integer.parseInt(in524d1.getValor());
		int suma = b+c+d;
		return a-suma;
	}
	
	private boolean debeCalcularIngresoLiquido() throws Exception {
		//return !(in524a1.isVacioOMissing() || in524b1.isVacioOMissing() || in524c1.isVacioOMissing() || in524d1.isVacioOMissing());
		return isNoVacioMissing_MayorQueCero(in524a1) && isNoVacioMissing(in524b1) 
				&& isNoVacioMissing(in524c1) && isNoVacioMissing(in524d1);
	}
	
	private boolean ingresoTotalMayor() throws Exception {
		int a=0,b,c,d;
		
		if(in524a1.isMissing())
			return true;
		else {
			a = Integer.parseInt(in524a1.getValor());
		
			b=a-1;					
			if(!in524b1.isMissing())
				b = Integer.parseInt(in524b1.getValor());
			
			c=a-1; 
			if(!in524c1.isMissing())
				c = Integer.parseInt(in524c1.getValor());
			
			d=a-1;
			if(!in524d1.isMissing())
				d = Integer.parseInt(in524d1.getValor());			
			return a>b && a>c && a>d;
		}
	}
	
	private boolean isNoVacioMissing_MayorQueCero(Input1 inConcepto) throws Exception {
		if(!inConcepto.isVacio()) {
			int v = Integer.parseInt( inConcepto.getValor() );
			return !inConcepto.isMissing() && v>0;
		}
		return false;
	}
	
	private boolean isNoVacioMissing(Input1 inConcepto) throws Exception {
		if(!inConcepto.isVacio()) {
//			int v = Integer.parseInt( inConcepto.getValor() );
			return !inConcepto.isMissing();
		}
		return false;
	}
	
	private Fila524 crear524(GridComponent2 grid, String nombreTxt, String nombreChb, int stringID) throws Exception {
		final Fila524 fila = new Fila524();
		grid.addComponent(new LabelComponent(getActivity()).size(altoComponente, -1).text(stringID) );
		
		fila.txt = new IntegerFieldInput(new IntegerField(getActivity()).size(altoComponente,-1));
		fila.txt.setLongitudMaxima(6).setOmitible(true, Input.MISSING_6);
		fila.chb = new CheckBoxFieldInput(new CheckBoxField(getActivity(),R.string.uno,"1:0").size(altoComponente, -1));
		fila.chb.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				if (!iniciar)
					if(valor.equals("1")) 
						fila.txt.setValor(Input.MISSING_6);
					else 
						fila.txt.setValor("");
			}
		});
		grid.addComponent(fila.txt.getView());
		grid.addComponent(fila.chb.getView());		
		f.agregar(nombreTxt, fila.txt);
		f.agregar(nombreChb, fila.chb);
		g524.agregar(fila.txt);
		g524.agregar(fila.chb);
		return fila;
	}
	
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		LinearLayout ly;
		View v1,v2,v3;
		contenedor.addView(v1=EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p523_tit1));
		contenedor.addView(v2=EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p523_tit2));
		contenedor.addView(v3=EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_500p523_tit2_hint));
		
		contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_500p523, rg523));
		in523.setContenedor(new ContenedorGoneView(v1,v2,v3,ly));
		
		contenedor.addView(ly24 = createQuestionSection(R.string.campoena01a_cap_500p524, grid524.component(), btn524));
		g524.setContenedor(new ContenedorGoneView(ly24));
		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p528_tit));
		contenedor.addView(EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_500p528_tit_hint));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p528, rg528));
	
		contenedor.addView(ly529 = createQuestionSection(R.string.campoena01a_cap_500p529, grid529.component()));
		g529.setContenedor(new ContenedorGoneView(ly529));
		//in5291A.setContenedor(new ContenedorGoneView(ly529));
	}
	
	

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
		
		miembro = getActivityParent().getMiembro();
		cap500 = enaho01AService.findCap500Entity(miembro);	
		cuadroE = cap500.getCuadroE(getActivity());
		
		if(adelantar) {
			iniciar = true;
			if(cuadroE!=null) {
				switch(cuadroE) {
					case P530:
						f.setRelevancia(false);
						getActivityParent().continuar();
						return false;
					case P528:
						break;
					case P523:
						break;
					case P556:
						break;
					default:
						break;
				}
			}			
		} 
		
		if(cuadroE!=null) {
			switch(cuadroE) {
				case P530:
					f.setRelevancia(false);
					getActivityParent().nextFragment(FragmentoEnaho.CAP500_4A.ordinal());
					return false;
				case P528:
					break;
				case P523:
					break;
				case P556:
					break;
				default:
					break;
			}
		}
		
		return true;
	}
		

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		
		iniciar = true;
					
		if(cuadroE!=null) {
			switch(cuadroE) {
			case P530:
				break;
			case P528:
				in523.setRelevanciaFija(false);
				g524.setRelevanciaFija(false);
				break;
			case P523:
				break;
			case P556:
				break;
			default:
				break;
			}
		}	
		
		cap = enaho01AService.findCap500AEntity(miembro);	
		
		if(cap != null) {
			
		entityToFormulario(cap, f);
				
		inOtro.setValor(enaho01AService.findDescripcionOtrosPersonaById(miembro, "P529", "1"));	
		
		String c523 = cap.p523 == null ? "" : cap.p523;
		if(!c523.isEmpty()) {
		int frec = Integer.parseInt(cap.p523);
		etiquetaPregunta524(frec);
		}
		}
		
		
		iniciar = false;
		
//		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
//			btn524.setVisibility(View.GONE);
//		}
	}		

	@Override
	public boolean grabarOrThrow() throws Exception {
//		if(!EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			if(debeCalcularIngresoLiquido())
				in524e1.setOmitible(false);
			else
				in524e1.setOmitible(true);
//		}
		
		if (((StringUtil.StringtoInt(in5291B.getValor())+StringUtil.StringtoInt(in5292B.getValor())+StringUtil.StringtoInt(in5293B.getValor()) // @Observacion (obs4 Yamile 26-01-2016(G).docx)
			+StringUtil.StringtoInt(in5294B.getValor())+StringUtil.StringtoInt(in5295B.getValor())+StringUtil.StringtoInt(in5296B.getValor()))==0)  // @Observacion (obs4 Yamile 26-01-2016(G).docx)
			&& (StringUtil.StringtoInt(in528.getValor())==1))
		{
			getCuestionarioContext().mostrarMensaje("Debe ingresar por lo menos un pago en especies en P529");
			return false;
		}
		
		return f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
		
	@Override
	public Integer getPaginaSiguiente() throws Exception {
		if(in5291A.isRelevante())
			enaho01AService.limpiar530_536(miembro);
		return FragmentoEnaho.CAP500_F.ordinal();
	}
	
	public void etiquetaPregunta524(int frecuencia) {
		String valfre =""; 
		
		switch(frecuencia) {
		 case 1 : 
			 valfre = "dia";
			 break;
		 case 2 : 
			 valfre = "semana";
			 break;
		 case 3 : 
			 valfre = "quincena";
			 break;
		 case 4 : 
			 valfre = "mes";
			 break;			 
		 }	
		
		String temp ="", tempPreg ="";
		TextView view = (TextView)ly24.getChildAt(0);
		temp = view.getText().toString();				
		tempPreg = getResources().getString(R.string.campoena01a_cap_500p524);
		replaceText(ly24, Util.getListHashMap(temp, tempPreg));
		replaceText(ly24, Util.getListHashMap(".....", valfre));
	}

	private Fila529 crear529(GridComponent2 grid, String nombreSpn, String nombreTxt, String nombreChb, int stringID) throws Exception {
		final Fila529 fila = new Fila529();
		grid.addComponent(new LabelComponent(getActivity()).size(altoComponente, -1).text(stringID) );
		fila.spn = new SpinnerFieldInput(new SpinnerField(getActivity()).size(altoComponente+20,-1) );
		fila.spn
		.agregar("0", "Pase")
		.agregar("1", "Diario")
		.agregar("2", "Semanal")
		.agregar("3", "Quincenal")
		.agregar("4", "Mensual")
		.agregar("5", "Bimestral")
		.agregar("6", "Trimestral")
		.agregar("7", "Semestral")
		.agregar("8", "Anual")
		;
		
		fila.spn.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				/*if(valor.equals("0")) {
					fila.txt.setRequerido(false);
					fila.txt.setOmitible(false);
				}
				else {
					fila.txt.setRequerido(true);
					fila.txt.setOmitible(true);
				}*/
				
				if(valor.equals("0")) { 
					fila.txt.setRelevancia(false);
					fila.chb.setRelevancia(false);
				}	
				
				else { 						
					fila.txt.setRelevancia(true);
					fila.chb.setRelevancia(true);
				}
				
			}
		});
				
		fila.txt = new IntegerFieldInput(new IntegerField(getActivity()).size(altoComponente,-1));		
		fila.txt
		.setLongitudMaxima(6)
		.setOmitible(true,Input.MISSING_6)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(!valor.isEmpty()) {
					int monto = Integer.parseInt(valor);
					if(monto==0)
						return "El monto en S/. no puede ser 0";
					
				}
				return null;
			}
		})
		;
		fila.chb = new CheckBoxFieldInput(new CheckBoxField(getActivity(),R.string.uno,"1:0").size(altoComponente, -1));
		fila.chb.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(fila.chb.isChecked()) {
					if(!fila.txt.isMissing())
						return "Si marcó no sabe, el valor estimado debe ser " + fila.txt.getMissing();
				}
				return null;
			}
		});
		fila.chb.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(valor.equals("1")) { 
					fila.txt.setValor(Input.MISSING_6);
					fila.spn.setRelevancia(false);
					ly529.setVisibility(View.VISIBLE);
				}						
				else if(valor.equals("0")) { 						
					fila.txt.setValor(fila.txt.getValor().equals(Input.MISSING_6) ? "": fila.txt.getValor());
					fila.spn.setRelevancia(true);
					ly529.setVisibility(View.VISIBLE);
				}
			}
		});
		grid.addComponent(fila.spn.getView());
		f.agregar(nombreSpn, fila.spn);
		g529.agregar(fila.spn);
		
		grid.addComponent(fila.txt.getView());
		f.agregar(nombreTxt, fila.txt);
		g529.agregar(fila.txt);
		
		grid.addComponent(fila.chb.getView());		
		f.agregar(nombreChb, fila.chb);
		g529.agregar(fila.chb);
		
		return fila;
	}
	
	private Fila529 crear529Otro(GridComponent2 grid, String nombreSpn, String nombreTxt, String nombreChb, int stringID) throws Exception {
		final Fila529 fila = new Fila529();
		
		LabelComponent lbl = new LabelComponent(getActivity());
		lbl.size(altoComponente-5, 100);
		lbl.textSize(18);
		lbl.setText(stringID);
		LinearLayout ly = createLy(LinearLayout.VERTICAL, Gravity.START, lbl, txtOtro);
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		ly.setLayoutParams(params);
		grid.addComponent(ly);
		//grid2700.addComponent(txtOtro);
		//grid.addComponent(txtP2700f,2);
		
		//grid.addComponent(new LabelComponent(getActivity()).size(altoComponente, -1).text(stringID) );
		
		
		
		fila.spn = new SpinnerFieldInput(new SpinnerField(getActivity()).size(altoComponente,-1) );
		fila.spn
		.agregar("0", "Pase")
		.agregar("1", "Diario")
		.agregar("2", "Semanal")
		.agregar("3", "Quincenal")
		.agregar("4", "Mensual")
		.agregar("5", "Bimestral")
		.agregar("6", "Trimestral")
		.agregar("7", "Semestral")
		.agregar("8", "Anual")
		;
		
		fila.spn.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				/*if(valor.equals("0")) {
					fila.txt.setRequerido(false);
					fila.txt.setOmitible(false);
				}
				else {
					fila.txt.setRequerido(true);
					fila.txt.setOmitible(true);
				}*/
				
				if(valor.equals("0")) { 
					fila.txt.setRelevancia(false);
					fila.chb.setRelevancia(false);
					inOtro.setRelevancia(false);
				}	
				
				else { 						
					fila.txt.setRelevancia(true);
					fila.chb.setRelevancia(true);
					inOtro.setRelevancia(true);
				}
				
			}
		});
				
		fila.txt = new IntegerFieldInput(new IntegerField(getActivity()).size(altoComponente+75,-1));		
		fila.txt
		.setLongitudMaxima(5)
		.setOmitible(true,Input.MISSING_5)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(!valor.isEmpty()) {
					int monto = Integer.parseInt(valor);
					if(monto==0)
						return "El monto en S/. no puede ser 0";
					
				}
				return null;
			}
		})
		;
		fila.chb = new CheckBoxFieldInput(new CheckBoxField(getActivity(),R.string.uno,"1:0").size(altoComponente, -1));
		fila.chb.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(fila.chb.isChecked()) {
					if(!fila.txt.isMissing())
						return "Si marcó no sabe, el valor estimado debe ser " + fila.txt.getMissing();
				}
				return null;
			}
		});
		fila.chb.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(valor.equals("1")) { 
					fila.txt.setValor(Input.MISSING_5);
					fila.spn.setRelevancia(false);
					ly529.setVisibility(View.VISIBLE);
				}						
				else if(valor.equals("0")) { 						
					fila.txt.setValor(fila.txt.getValor().equals(Input.MISSING_5) ? "": fila.txt.getValor());
					fila.spn.setRelevancia(true);
					ly529.setVisibility(View.VISIBLE);
				}
			}
		});
		grid.addComponent(fila.spn.getView());
		f.agregar(nombreSpn, fila.spn);
		g529.agregar(fila.spn);
		
		grid.addComponent(fila.txt.getView());
		f.agregar(nombreTxt, fila.txt);
		g529.agregar(fila.txt);
		
		grid.addComponent(fila.chb.getView());		
		f.agregar(nombreChb, fila.chb);
		g529.agregar(fila.chb);
		
		return fila;
	}
		
	private static class Fila524 {
		public IntegerFieldInput txt;
		public CheckBoxFieldInput chb;
	}
	
	private static class Fila529 {
		public SpinnerFieldInput spn;
		public IntegerFieldInput txt;
		public CheckBoxFieldInput chb;
	}
	
	
	
}
