package gob.inei.enaho.fragment.enaho01a;


import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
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
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

//COPIA DE FRAGMENTO 005
public class Cap500Fragment_008_P538 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_8";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	GridComponent2 grid538;//Parecido a 524
	
	@FieldAnnotation(orderIndex=1)
	public IntegerField txt538a1;
	Input1 in538a1;
	
	@FieldAnnotation(orderIndex=2)
	public CheckBoxField cb538a2;
	Input1 in538a2;
	
	@FieldAnnotation(orderIndex=3)
	public IntegerField txt538b1;
	Input1 in538b1;
	
	@FieldAnnotation(orderIndex=4)
	public CheckBoxField cb538b2;
	Input1 in538b2;
	
	@FieldAnnotation(orderIndex=5)
	public IntegerField txt538c1;
	Input1 in538c1;
	
	@FieldAnnotation(orderIndex=6)
	public CheckBoxField cb538c2;
	Input1 in538c2;
	
	@FieldAnnotation(orderIndex=7)
	public IntegerField txt538d1;
	Input1 in538d1;
	
	@FieldAnnotation(orderIndex=8)
	public CheckBoxField cb538d2;
	Input1 in538d2;
	
	@FieldAnnotation(orderIndex=9)
	public IntegerField txt538e1;
	Input1 in538e1;
	
	@FieldAnnotation(orderIndex=10)
	public CheckBoxField cb538e2;
	Input1 in538e2;
	
	ButtonComponent btn538;
	
	//////////
	
	@FieldAnnotation(orderIndex=11)
	public RadioGroupOtherField rg539;
	Input1 in539;
	
	////////
	
	GridComponent2 grid540;//Parecido a 529
	GrupoInput g540;
	
	@FieldAnnotation(orderIndex=12)
	public SpinnerField spn5401A;
	Input1 in5401A;
	
	@FieldAnnotation(orderIndex=13)
	public IntegerField txt5401B;
	Input1 in5401B;
	
	@FieldAnnotation(orderIndex=14)
	public CheckBoxField cb5401C;
	Input1 in5401C;
	
	@FieldAnnotation(orderIndex=15)
	public SpinnerField spn5402A;
	Input1 in5402A;
	
	@FieldAnnotation(orderIndex=16)
	public IntegerField txt5402B;
	Input1 in5402B;
	
	@FieldAnnotation(orderIndex=17)
	public CheckBoxField cb5402C;
	Input1 in5402C;
	
	@FieldAnnotation(orderIndex=18)
	public SpinnerField spn5403A;
	Input1 in5403A;
	
	@FieldAnnotation(orderIndex=19)
	public IntegerField txt5403B;
	Input1 in5403B;
	
	@FieldAnnotation(orderIndex=20)
	public CheckBoxField cb5403C;
	Input1 in5403C;
	
	@FieldAnnotation(orderIndex=21)
	public SpinnerField spn5404A;
	Input1 in5404A;
	
	@FieldAnnotation(orderIndex=22)
	public IntegerField txt5404B;
	Input1 in5404B;
	
	@FieldAnnotation(orderIndex=23)
	public CheckBoxField cb5404C;
	Input1 in5404C;
	
	@FieldAnnotation(orderIndex=24)
	public SpinnerField spn5405A;
	Input1 in5405A;
	
	@FieldAnnotation(orderIndex=25)
	public IntegerField txt5405B;
	Input1 in5405B;
	
	@FieldAnnotation(orderIndex=26)
	public CheckBoxField cb5405C;
	Input1 in5405C;
	
	@FieldAnnotation(orderIndex=27)
	public SpinnerField spn5406A;
	Input1 in5406A;
	
	@FieldAnnotation(orderIndex=28)
	public IntegerField txt5406B;
	Input1 in5406B;
	
	@FieldAnnotation(orderIndex=29)
	public CheckBoxField cb5406C;
	Input1 in5406C;
	
	@FieldAnnotation(orderIndex=30)
	public TextField txtOtro;
	public TextFieldInput inOtro;
	//////////
		
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	private Formulario f;
	private Cap200Entity miembro;
//	private CAMPOENA01A_CAP_500 cap500;
	private CAMPOENA01A_CAP_500A cap;
	
	GrupoInput g538;
	LinearLayout ly540;
	Boolean iniciar;
	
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
				
//				String a  = in5401A.getValor();
				
				enaho01AService.guardarOtrosPersona(miembro, "P540", "1", inOtro.getValor());
				
				enaho01AService.guardarCap500A(reg);
				
				hogarService.guadarLogTiempo(rlt);
			}
		});
			
		// TODO Inicializar componentes aquí
		
		///////////////////////////////////////////////////////
		g538 = new GrupoInputImpl(null);
		
		int ancho538_a = 400;
		int ancho538_b = 200;
		grid538 = new GridComponent2(getActivity(), 3);		
		grid538.addComponent(new LabelComponent(getActivity()).size(altoComponente, ancho538_a).text(R.string.campoena01a_cap_500p538_t1).colorFondo(R.color.gris) );
		grid538.addComponent(new LabelComponent(getActivity()).size(altoComponente, ancho538_b).text(R.string.campoena01a_cap_500p538_t2).colorFondo(R.color.gris) );
		grid538.addComponent(new LabelComponent(getActivity()).size(altoComponente, 100).text(R.string.campoena01a_cap_500p538_t3).colorFondo(R.color.gris) );
						
		Fila538 f538;	
		
		f538 = crear538(grid538,"P538A1","P538A2",R.string.campoena01a_cap_500p538_A);
		in538a1 = f538.txt;
		txt538a1 = f538.txt.getView().size(altoComponente+20, ancho538_a);
		cb538a2 = f538.chb.getView();
		
		f538 = crear538(grid538,"P538B1","P538B2",R.string.campoena01a_cap_500p538_B);
		in538b1 = f538.txt;
		txt538b1 = f538.txt.getView().size(altoComponente+20, ancho538_a);
		cb538b2 = f538.chb.getView();
		
		f538 = crear538(grid538,"P538C1","P538C2",R.string.campoena01a_cap_500p538_C);
		in538c1 = f538.txt;
		txt538c1 = f538.txt.getView().size(altoComponente+20, ancho538_a);
		cb538c2 = f538.chb.getView();
		
		f538 = crear538(grid538,"P538D1","P538D2",R.string.campoena01a_cap_500p538_D);
		in538d1 = f538.txt;
		txt538d1 = f538.txt.getView().size(altoComponente+40, ancho538_a);
		cb538d2 = f538.chb.getView();
		
		f538 = crear538(grid538,"P538E1","P538E2",R.string.campoena01a_cap_500p538_E);
		in538e1 = f538.txt;
		in538e1	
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
						if(in538e1.isMissing()) {
							return "Desactive la omisión en el ingreso líquido";
						}
						else {
							int e = Integer.parseInt(in538e1.getValor());
							if(calcularIngresoLiquido()!=e)
								return "El ingreso líquido no es correcto, pique en el botón CALCULAR INGRESO LIQUIDO";
						}
					}						
					else {
						if(!in538e1.isMissing())
							return "Si el ingreso total o los descuentos/impuestos son desconocidos, el ingreso líquido debe omitirse";
					}
					
					if(!ingresoTotalMayor()) {
						return "El Ingreso total debe ser mayor que los descuentos/impuestos";
					}
					
					/*
			        Dim Ok As Integer = 0

	                If (c538a1 <> Missing_6 And c538a1 > 0) And (c538b1 <> Missing_6 And c538b1 >= 0) And (c538c1 <> Missing_6 And c538c1 >= 0) And (c538d1 <> Missing_6 And c538d1 >= 0) And (c538e1 <> Missing_6 And c538e1 > 0) Then
	                    Ok = 1
	                End If

	                If (c538a1 <> Missing_6 And c538a1 > 0) And (c538b1 = Missing_6) And (c538c1 <> Missing_6 And c538c1 >= 0) And (c538d1 <> Missing_6 And c538d1 >= 0) And (c538e1 = Missing_6) Then
	                    Ok = 1
	                End If

	                If (c538a1 <> Missing_6 And c538a1 > 0) And (c538b1 <> Missing_6 And c538b1 >= 0) And (c538c1 <> Missing_6 And c538c1 >= 0) And (c538d1 = Missing_6) And (c538e1 = Missing_6) Then
	                    Ok = 1
	                End If

	                If (c538a1 <> Missing_6 And c538a1 > 0) And (c538b1 = Missing_6) And (c538c1 = Missing_6) And (c538d1 = Missing_6) And (c538e1 = Missing_6) Then
	                    Ok = 1
	                End If

	                If (c538a1 = Missing_6) And (c538b1 = Missing_6) And (c538c1 <> Missing_6 And c538c1 >= 0) And (c538d1 <> Missing_6 And c538d1 >= 0) And (c538e1 <> Missing_6 And c538e1 > 0) Then
	                    Ok = 1
	                End If

	                If (c538a1 = Missing_6) And (c538b1 <> Missing_6 And c538b1 >= 0) And (c538c1 <> Missing_6 And c538c1 >= 0) And (c538d1 = Missing_6) And (c538e1 <> Missing_6 And c538e1 > 0) Then
	                    Ok = 1
	                End If

	                If (c538a1 = Missing_6) And (c538b1 = Missing_6) And (c538c1 = Missing_6) And (c538d1 = Missing_6) And (c538e1 <> Missing_6 And c538e1 > 0) Then
	                    Ok = 1
	                End If

	                If (c538a1 = Missing_6) And (c538b1 = Missing_6) And (c538c1 = Missing_6) And (c538d1 = Missing_6) And (c538e1 = Missing_6) Then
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
		txt538e1 = f538.txt.getView();
		cb538e2 = f538.chb.getView();
		
		btn538 = new ButtonComponent(getActivity()).size(500,altoComponente);
		btn538.setText("Calcular ingreso líquido");
		btn538.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View arg0) {
				try {
					if(!debeCalcularIngresoLiquido()) {
						getCuestionarioContext().mostrarMensaje("Debe usarse cuando el Ingreso total y los descuentos/impuestos sean todos mayores o iguales a cero");
						return ;
					}
					
					if(in538e1.isMissing()) {
						getCuestionarioContext().mostrarMensaje("Desactive la omisión en el ingreso líquido");
						return ;
					}

					
					if(!ingresoTotalMayor()) {
						getCuestionarioContext().mostrarMensaje("El Ingreso total debe ser mayor que los descuentos/impuestos");
						return ;
					}

					
					in538e1.setValor(String.valueOf(calcularIngresoLiquido()));
					
				} catch (Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});
		
		///////////////////////////////////
		
		rg539 = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no);
		in539 = new RadioGroupOtherFieldInput(rg539)
		.addAdvertencia(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				if(!valor.isEmpty()) {
					
//					String c5371 = cap.p5371 == null ? "" : cap.p5371;
//					String c5372 = cap.p5372 == null ? "" : cap.p5372;
//					String c5373 = cap.p5373 == null ? "" : cap.p5373;
//					String c5374 = cap.p5374 == null ? "" : cap.p5374;
//					String c5375 = cap.p5375 == null ? "" : cap.p5375;
//					String c5376 = cap.p5376 == null ? "" : cap.p5376;	
					String c53710 = cap.p53710 == null ? "" : cap.p53710;
					String c53711 = cap.p53711 == null ? "" : cap.p53711;
					String c539 = valor;
					
					if(c539.equals("1")) {
						if(c53711.equals("11")) {
							in539.setValor("");
							return "No puede responder 1 Si, ya que en la Pregunta 537 no declaró Pago en Especie";
						}
					}
					
					if(c539.equals("2")) {
					/* @Observacion Revision - Observaciones Vers.1.4 - */	
//						if(c5371.equals("1") || c5372.equals("2") || c5373.equals("3") || c5374.equals("4") || c5375.equals("5")) {
//							in539.setValor("");
//							return "No puede responder 2 No";
//						}
//						
//						if(c5376.equals("6")) {	
//							in539.setValor("");
//							return "No puede responder 2 No";
//						}
						
						
						if(c53710.equals("10")) {
							in539.setValor("");
							return "No puede responder 2 No, ya que en la Pregunta 537 si declaró Pago en Especie";
						}
					}
					
					}
					
				return null;
			}
		})
		.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				String c53710 = cap.p53710;
				String c539 = valor;
				
				if(!c53710.equals("10") && c539.equals("1")) { 
				
					String mensaje = "Si no marco la opción en la pregunta 537-10 pago en especie en la pregunta 539 debe responder 2=No ¿Desea actualizar pregunta 537-10 pago en especie?";
					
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
							reg.agregar("P53710", "10");
							enaho01AService.guardarCap500A(reg);
							cap = enaho01AService.findCap500AEntity(miembro);	
							//2. En el objeto
							
							return true;
						}
					});
					d.show();
					
					return "";
				}
				
				return null;
//				
//				if(!valor.isEmpty()) {
//					
//				String c5371 = cap.p5371 == null ? "" : cap.p5371;
//				String c5372 = cap.p5372 == null ? "" : cap.p5372;
//				String c5373 = cap.p5373 == null ? "" : cap.p5373;
//				String c5374 = cap.p5374 == null ? "" : cap.p5374;
//				String c5375 = cap.p5375 == null ? "" : cap.p5375;
//				String c5376 = cap.p5376 == null ? "" : cap.p5376;	
//				String c53710 = cap.p53710 == null ? "" : cap.p53710;
//				String c53711 = cap.p53711 == null ? "" : cap.p53711;
//				String c539 = valor;
//				
//				if(c539.equals("1")) {
//					if(c53711.equals("11")) {
//						in539.setValor("");
//						return "No puede responder 1 Si, ya que en la Pregunta 537 no declaró Pago en Especie";
//					}
//				}
//				
//				if(c539.equals("2")) {
//					
//					if(c5371.equals("1") || c5372.equals("2") || c5373.equals("3") || c5374.equals("4") || c5375.equals("5")) {
//						in539.setValor("");
//						return "No puede responder 2 No";
//					}
//					
//					if(c5376.equals("6")) {
//						in539.setValor("");
//						return "No puede responder 2 No";
//					}
//					
//					
//					if(c53710.equals("10")) {
//						in539.setValor("");
//						return "No puede responder 2 No, ya que en la Pregunta 537 si declaró Pago en Especie";
//					}
//				}
//				
//				}
//				return null;
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				
				if(!valor.isEmpty()) { 
					g540.setRelevancia(valor.equals("1"));
					if(in5406A != null && in5406A.getValor()!=null) {
						inOtro.setRelevancia(valor.equals("1") && !in5406A.getValor().equals("0"));
					}
										
					in5401A.requestFocus();
				}				
				else {
					g540.setRelevancia(true);		
				}
			}
		})
		;
		f.agregar("P539",in539);
		
		txtOtro = new TextField(getActivity()).size(altoComponente, 320).soloTexto();
		txtOtro.setHint("Especifique");
		inOtro = new TextFieldInput(txtOtro);
		f.agregar(null,inOtro);
		
		/////////////////////////////////////////
		grid540 = new GridComponent2(getActivity(),4);
		grid540.addComponent(new LabelComponent(getActivity()).size(altoComponente+10, 210).text(R.string.campoena01a_cap_500p540_t1).colorFondo(R.color.gris) );
		grid540.addComponent(new LabelComponent(getActivity()).size(altoComponente+10, 300).text(R.string.campoena01a_cap_500p540_t2).colorFondo(R.color.gris) );
		grid540.addComponent(new LabelComponent(getActivity()).size(altoComponente+10, 100).text(R.string.campoena01a_cap_500p540_t3).colorFondo(R.color.gris) );
		grid540.addComponent(new LabelComponent(getActivity()).size(altoComponente+10, 100).text(R.string.campoena01a_cap_500p540_t4).colorFondo(R.color.gris) );
		
		g540 = new GrupoInputImpl(null);
		
		Fila540 f540;		
		
		f540 = crear540(grid540,"P5401A","P5401B","P5401C",R.string.campoena01a_cap_500p540_1);
		spn5401A = f540.spn.getView();
		txt5401B = f540.txt.getView();
		cb5401C = f540.chb.getView();
		in5401B = f540.txt;
		
		in5401A = f540.spn;
		
		f540 = crear540(grid540,"P5402A","P5402B","P5402C",R.string.campoena01a_cap_500p540_2);
		spn5402A = f540.spn.getView();
		txt5402B = f540.txt.getView();
		cb5402C = f540.chb.getView();
		in5402B = f540.txt;
		
		f540 = crear540(grid540,"P5403A","P5403B","P5403C",R.string.campoena01a_cap_500p540_3);
		spn5403A = f540.spn.getView();
		
		txt5403B = f540.txt.getView();
		cb5403C = f540.chb.getView();
		in5403B = f540.txt;
		
		f540 = crear540(grid540,"P5404A","P5404B","P5404C",R.string.campoena01a_cap_500p540_4);
		spn5404A = f540.spn.getView();
		txt5404B = f540.txt.getView();
		cb5404C = f540.chb.getView();
		in5404B = f540.txt;
		
		f540 = crear540(grid540,"P5405A","P5405B","P5405C",R.string.campoena01a_cap_500p540_5);
		spn5405A = f540.spn.getView();
		txt5405B = f540.txt.getView();
		cb5405C = f540.chb.getView();
		in5405B = f540.txt;
		
		f540 = crear540Otro(grid540,"P5406A","P5406B","P5406C",R.string.campoena01a_cap_500p540_6);
		spn5406A = f540.spn.getView();
		txt5406B = f540.txt.getView();
		cb5406C = f540.chb.getView();
		
		in5406A = f540.spn;
		in5406B = f540.txt;
		
		///////////////////////////////////////////////		
		
		f.setRequeridoInicial(true);
		
	}
	
	private int calcularIngresoLiquido() throws Exception {
		int a = Integer.parseInt(in538a1.getValor());
		int b = Integer.parseInt(in538b1.getValor());
		int c = Integer.parseInt(in538c1.getValor());
		int d = Integer.parseInt(in538d1.getValor());
		int suma = b+c+d;
		return a-suma;
	}
	
	private boolean debeCalcularIngresoLiquido() throws Exception {
		//return !(in538a1.isVacioOMissing() || in538b1.isVacioOMissing() || in538c1.isVacioOMissing() || in538d1.isVacioOMissing());
		return isNoVacioMissing_MayorQueCero(in538a1) && isNoVacioMissing(in538b1) 
				&& isNoVacioMissing(in538c1) && isNoVacioMissing(in538d1);
	}
	
	private boolean ingresoTotalMayor() throws Exception {
		int a=0,b,c,d;
		
		if(in538a1.isMissing())
			return true;
		else {
			a = Integer.parseInt(in538a1.getValor());
		
			b=a-1;					
			if(!in538b1.isMissing())
				b = Integer.parseInt(in538b1.getValor());
			
			c=a-1; 
			if(!in538c1.isMissing())
				c = Integer.parseInt(in538c1.getValor());
			
			d=a-1;
			if(!in538d1.isMissing())
				d = Integer.parseInt(in538d1.getValor());			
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
	
	private Fila538 crear538(GridComponent2 grid, String nombreTxt, String nombreChb, int stringID) throws Exception {
		final Fila538 fila = new Fila538();
		grid.addComponent(new LabelComponent(getActivity()).size(altoComponente, 480).text(stringID) );
		
		fila.txt = new IntegerFieldInput(new IntegerField(getActivity()).size(altoComponente,150));
		fila.txt.setLongitudMaxima(6).setOmitible(true, Input.MISSING_6);
		fila.chb = new CheckBoxFieldInput(new CheckBoxField(getActivity(),R.string.uno,"1:0").size(altoComponente, 100));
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
		
		g538.agregar(fila.txt);
		g538.agregar(fila.chb);
		
		return fila;
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p538_tit));
		LinearLayout ly538;
		contenedor.addView(ly538 = createQuestionSection(R.string.campoena01a_cap_500p538, grid538.component(), btn538 ));
		in538a1.setContenedor(new ContenedorGoneView(ly538));
		
		LinearLayout ly539t = new LinearLayout(getActivity());
		ly539t.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p539_tit));
		contenedor.addView(ly539t);
				
		LinearLayout ly539;
		contenedor.addView(ly539 = createQuestionSection(R.string.campoena01a_cap_500p539, rg539));
		in539.setContenedor(new ContenedorGoneView(ly539t, ly539));
				
		//LinearLayout ly540;
		contenedor.addView(ly540 = createQuestionSection(R.string.campoena01a_cap_500p540, grid540.component()));
		in5401A.setContenedor(new ContenedorGoneView(ly540));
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
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,miembro)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}		
		return super.preCargarDatos(adelantar);
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		iniciar=true;
		miembro = getActivityParent().getMiembro();
//		cap500 = enaho01AService.findCap500Entity(miembro);
		cap = enaho01AService.findCap500AEntity(miembro);
		
		restriccionPreguntas(); 		
		if(cap != null) {
		entityToFormulario(cap, f);
		inOtro.setValor(enaho01AService.findDescripcionOtrosPersonaById(miembro, "P540", "1"));	
		}
		iniciar=false;
		//salto541();		
	}
	
		
	private Fila540 crear540(GridComponent2 grid, String nombreSpn, String nombreTxt, String nombreChb, int stringID) throws Exception {
		final Fila540 fila = new Fila540();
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
					ly540.setVisibility(View.VISIBLE);
				}	
				
				if(valor.equals("0")) { 						
					fila.txt.setValor(fila.txt.getValor().equals(Input.MISSING_5) ? "": fila.txt.getValor());
					fila.spn.setRelevancia(true);
					ly540.setVisibility(View.VISIBLE);
				}
			}
		});
		
		grid.addComponent(fila.spn.getView());
		f.agregar(nombreSpn, fila.spn);
		g540.agregar(fila.spn);
		
		grid.addComponent(fila.txt.getView());
		f.agregar(nombreTxt, fila.txt);
		g540.agregar(fila.txt);
		
		grid.addComponent(fila.chb.getView());		
		f.agregar(nombreChb, fila.chb);
		g540.agregar(fila.chb);
		
		return fila;
	}
	
	private Fila540 crear540Otro(GridComponent2 grid, String nombreSpn, String nombreTxt, String nombreChb, int stringID) throws Exception {
		final Fila540 fila = new Fila540();
		
		//grid.addComponent(new LabelComponent(getActivity()).size(altoComponente, -1).text(stringID) );
		
		LabelComponent lbl = new LabelComponent(getActivity());
		lbl.size(altoComponente-5, 100);
		lbl.textSize(18);
		lbl.setText(stringID);
		LinearLayout ly = createLy(LinearLayout.VERTICAL, Gravity.START, lbl, txtOtro);
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		ly.setLayoutParams(params);
		grid.addComponent(ly);
				
		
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
					ly540.setVisibility(View.VISIBLE);
				}	
				
				if(valor.equals("0")) { 						
					fila.txt.setValor(fila.txt.getValor().equals(Input.MISSING_5) ? "": fila.txt.getValor());
					fila.spn.setRelevancia(true);
					ly540.setVisibility(View.VISIBLE);
				}
			}
		});
		
		grid.addComponent(fila.spn.getView());
		f.agregar(nombreSpn, fila.spn);
		g540.agregar(fila.spn);
		
		grid.addComponent(fila.txt.getView());
		f.agregar(nombreTxt, fila.txt);
		g540.agregar(fila.txt);
		
		grid.addComponent(fila.chb.getView());		
		f.agregar(nombreChb, fila.chb);
		g540.agregar(fila.chb);
		
		return fila;
	}
	
	@Override
	public boolean grabarOrThrow() throws Exception {

		if (((StringUtil.StringtoInt(in5401B.getValor())+StringUtil.StringtoInt(in5402B.getValor())+StringUtil.StringtoInt(in5403B.getValor()) 		// @Observacion (obs4 Yamile 26-01-2016(G).docx)
			+StringUtil.StringtoInt(in5404B.getValor())+StringUtil.StringtoInt(in5405B.getValor())+StringUtil.StringtoInt(in5406B.getValor()))==0)
			&& (StringUtil.StringtoInt(in539.getValor())==1))
			{
				getCuestionarioContext().mostrarMensaje("Debe ingresar por lo menos un pago en especies en P540");
				return false; 		// @Observacion (obs4 Yamile 26-01-2016(G).docx)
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

//	@Override
//	public Integer getPaginaAnterior() throws Exception {
//		return super.getPaginaAnterior();
//	}

	private static class Fila538 {
		public IntegerFieldInput txt;
		public CheckBoxFieldInput chb;
	}
	
	private static class Fila540 {
		public SpinnerFieldInput spn;
		public IntegerFieldInput txt;
		public CheckBoxFieldInput chb;
	}
	
	private void restriccionPreguntas() {
		boolean b538 =  cap.pase537_a538();
		boolean b539 =  cap.pase537_a539();
				
		in538a1.setRelevancia(b538);
		in538b1.setRelevancia(b538);
		in538c1.setRelevancia(b538);
		in538d1.setRelevancia(b538);
		in538e1.setRelevancia(b538);
		in539.setRelevancia(b539);
		
	}
	
	@SuppressWarnings("unused")
	private void salto541() {
		
		boolean b541 =  cap.pase537_a541();
		boolean b544 =  cap.pase537_a544();
	    if(b541) {
	    	getActivityParent().nextFragment(FragmentoEnaho.CAP500_9.ordinal());
	   }
	    
	    if(b544) {
	    	getActivityParent().nextFragment(FragmentoEnaho.CAP500_10.ordinal());
	   }
		
		//cap
		/*
		If c539 = "2" Then

	            If c5377 = "7" Or c5378 = "8" Then

	                Call Limpia_540()
	                Call Update_Preg_540()

	                AbreForm("Modulo_500_541")
	                Me.Dispose()
	                Exit Sub

	            Else

	                Dim Ok As Boolean = False

	                If c517 = 5 Or c517 = Blank Then
	                    If Not (c507 Like "[3467]" Or (c507 <> 5 And c517 Like "[346]")) Then
	                        Ok = True
	                    End If
	                End If

	                If (c5371 = 1 Or c5372 = 2 Or c5373 = 3 Or c5374 = 4 Or c5375 = 5 Or c53711 = 11) And c5376 = 0 And c5377 = 0 And c5378 = 0 And c53710 = 0 And c53712 = 0 Then
	                    If Not (c507 Like "[3467]" Or (c507 <> 5 And c517 Like "[346]")) Then
	                        Ok = True
	                    End If
	                End If

	                If c517 > 2 And c5371 = 0 And c5372 = 0 And c5373 = 0 And c5374 = 0 And c5375 = 0 And c5376 = 0 And c5377 = 0 And c5378 = 0 And c5379 = 0 And c53710 = 10 And c53711 = 0 And c53712 = 0 Then
	                    If Not (c507 Like "[3467]" Or (c507 <> 5 And c517 Like "[346]")) Then
	                        Ok = True
	                    End If
	                End If

	                If c517 > 2 And c5371 = 1 And c5372 = 0 And c5373 = 0 And c5374 = 0 And c5375 = 0 And c5376 = 0 And c5377 = 0 And c5378 = 0 And c5379 = 0 And c53710 = 10 And c53711 = 0 And c53712 = 0 Then
	                    If Not (c507 Like "[3467]" Or (c507 <> 5 And c517 Like "[346]")) Then
	                        Ok = True
	                    End If
	                End If

	                If c517 > 2 And c5371 = 0 And c5372 = 2 And c5373 = 0 And c5374 = 0 And c5375 = 0 And c5376 = 0 And c5377 = 0 And c5378 = 0 And c5379 = 0 And c53710 = 10 And c53711 = 0 And c53712 = 0 Then
	                    If Not (c507 Like "[3467]" Or (c507 <> 5 And c517 Like "[346]")) Then
	                        Ok = True
	                    End If
	                End If

	                If c517 > 2 And c5371 = 0 And c5372 = 0 And c5373 = 0 And c5374 = 4 And c5375 = 0 And c5376 = 0 And c5377 = 0 And c5378 = 0 And c5379 = 0 And c53710 = 10 And c53711 = 0 And c53712 = 0 Then
	                    If Not (c507 Like "[3467]" Or (c507 <> 5 And c517 Like "[346]")) Then
	                        Ok = True
	                    End If
	                End If

	                If c517 > 2 And c5371 = 0 And c5372 = 0 And c5373 = 0 And c5374 = 0 And c5375 = 0 And c5376 = 6 And c5377 = 0 And c5378 = 0 And c5379 = 0 And c53710 = 0 And c53711 = 0 And c53712 = 0 Then
	                    If Not (c507 Like "[3467]" Or (c507 <> 5 And c517 Like "[346]")) Then
	                        Ok = True
	                    End If
	                End If

	                If Ok Then

	                    If c507 = "5" Or c507 = "7" Then

	                        Call Limpia_540()
	                        Call Limpia_541()
	                        Call Limpia_542()
	                        Call Limpia_543()
	                        Call Limpia_544()

	                        Call Update_540_544()

	                        Dim Horas = Total_Horas_513()

	                        If Horas < 15 Then

	                            AbreForm("Modulo_500_545")
	                            Me.Dispose()
	                            Exit Sub

	                        Else

	                            Call Limpia_545()
	                            Call Limpia_546()
	                            Call Limpia_547()
	                            Call Limpia_548()
	                            Call Limpia_549()
	                            Call Limpia_550()
	                            Call Limpia_551()
	                            Call Limpia_552()
	                            Call Limpia_554()
	                            Call Limpia_555()

	                            Call Graba_Modulo_500B()

	                            Call Update_545_555()

	                            AbreForm("Modulo_500_556_1")
	                            Me.Dispose()
	                            Exit Sub

	                        End If

	                    Else

	                        Call Limpia_545()
	                        Call Limpia_546()
	                        Call Limpia_547()
	                        Call Limpia_548()
	                        Call Limpia_549()
	                        Call Limpia_550()
	                        Call Limpia_551()
	                        Call Limpia_552()
	                        Call Limpia_554()
	                        Call Limpia_555()

	                        Call Graba_Modulo_500B()

	                        Call Update_545_555()

	                        AbreForm("Modulo_500_556_1")
	                        Me.Dispose()
	                        Exit Sub

	                    End If

	                End If

	                Call Limpia_540()
	                Call Limpia_541()
	                Call Limpia_542()
	                Call Limpia_543()

	                Call Update_540_543()

	                AbreForm("Modulo_500_544_1")
	                Me.Dispose()
	                Exit Sub

	            End If

	        End If
	        */
	}
	
}
