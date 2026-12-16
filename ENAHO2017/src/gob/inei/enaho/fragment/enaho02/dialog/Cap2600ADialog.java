package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.components.ToastMessage;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho02.Cap2600Fragment_001;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2500;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2600;
import gob.inei.enaho.model.entity.CAMPOENA02_PRODSUBPRO;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.graphics.Typeface;
import android.support.v4.app.FragmentManager;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;

public class Cap2600ADialog extends DialogFragmentComponentWithoutXML
{
	private String p2600a;	
		
	@FieldAnnotation(orderIndex=1)
	public DecimalField txtcantidad;
	DecimalFieldInput incantidad;
	
	@FieldAnnotation(orderIndex=2)
	public SpinnerField spnunidad;
	SpinnerFieldInput inunidad;
	
	@FieldAnnotation(orderIndex=3)
	public DecimalField txtequivalencia;
	DecimalFieldInput inequivalencia;
	
	@FieldAnnotation(orderIndex=4)
	public DecimalField txt26002a;
	DecimalFieldInput inP26002a;
	
	@FieldAnnotation(orderIndex=5)
	public IntegerField txt26002b;
	IntegerFieldInput inP26002b;
	
	@FieldAnnotation(orderIndex=6)
	public DecimalField txt26002c;
	DecimalFieldInput inP26002c;
	
	@FieldAnnotation(orderIndex=7)
	public IntegerField txt26002d;
	IntegerFieldInput inP26002d;
	
	@FieldAnnotation(orderIndex=8)
	public DecimalField txt26002e;
	DecimalFieldInput inP26002e;
	
	@FieldAnnotation(orderIndex=9)
	public IntegerField txt26002f;
	IntegerFieldInput inP26002f;
	
	public DecimalField txt26002g;
	DecimalFieldInput inP26002g;
	
	public IntegerField txt26002h;
	IntegerFieldInput inP26002h;
	
	public TextField txtOtro;
	public TextFieldInput inOtro;
	
	public GridComponentEnaho gridsubproducto1;
	public GridComponentEnaho gridsubproducto2;
	
	public TextView tvproductopadre;	
	
	public boolean ventana;
	
	public ButtonComponent boton;
	public ButtonComponent boton1;
	public ButtonComponent boton2;
	public ButtonComponent boton3;
	
	public ProductoEntity prodqueso;
	public ProductoEntity prodmantequilla;
	
	public CAMPOENA02_CAP_2600 cap2600;
	public Cap2600Fragment_001 fragmento;
		
	Formulario f;
	private Hogar hogar;
	protected Cap200Entity miembro;
	//private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	@Override
	protected void buildFields() throws Exception {
		
        CuestionarioContext cc = (CuestionarioContext) getActivity();
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", cap2600.conglome);
				reg.agregar("VIVIENDA", cap2600.vivienda);
				reg.agregar("HOGAR", cap2600.hogar);
				reg.agregar("CODPERSO", cap2600.codperso);
				reg.agregar("P2600A", cap2600.p2600a);
				reg.agregar("COMPLETO", "1");
				
				if(inunidad.getValor().equals("Otro")) {
					/*RegistroImpl r = new RegistroImpl();
					r.agregar("P26001B",inOtro.getValor());
					*/
					reg.getValor("P26001B").setObjeto(inOtro.getValor());
				}
				enaho02Service.guardarCap2600(reg);
			}
		});
		
		
		tvproductopadre = new TextView(getActivity());
		tvproductopadre.setTextSize(18);
		tvproductopadre.setPadding(5, 8, 5, 8);
		tvproductopadre.setGravity(Gravity.CENTER);
		tvproductopadre.setTypeface(null, Typeface.BOLD);
		

		txtcantidad = new DecimalField(getActivity()).size(altoComponente, 290).decimales(2);
		incantidad = new DecimalFieldInput(txtcantidad);
		incantidad.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				Double cantidad = Double.parseDouble(valor);
				
				if(cantidad<=0) {
					return "Ingrese una cantidad mayor que cero";
				}
				
				return null;
			}
		});
		incantidad.setRequerido(true);
		f.agregar("P26001A", incantidad);
		
		spnunidad = new SpinnerField(getActivity()).size(altoComponente+8, 350);
		inunidad = new SpinnerFieldInput(spnunidad);
		inunidad.setMostrarSoloEtiqueta();
		String[] valores = CAMPOENA02_CAP_2600.unidad;
		
		for(int i=0;i<valores.length;i++) {
		inunidad.agregar(valores[i], valores[i]);
		}
		
		inunidad.setRequerido(true);
		f.agregar("P26001B", inunidad);
		
		inunidad.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				if(!valor.isEmpty()) {
					if(valor.equalsIgnoreCase("Otro")){
						inOtro.setRelevancia(true);	
						inOtro.setRequerido(true);
						gridsubproducto1.getFila(3).setVisibility(View.VISIBLE);
						//f.update(r);
						//f.  agregar("P26001B", inunidad);
					}
					else {
						inOtro.setRelevancia(false);
						inOtro.setRequerido(false);
						gridsubproducto1.getFila(3).setVisibility(View.GONE);
					}
				}
			}
		});
		
		txtequivalencia = new DecimalField(this.getActivity()).size(altoComponente, 350).numeric(6, 2);
		inequivalencia = new DecimalFieldInput(txtequivalencia)
		;
		f.agregar("P26001C", inequivalencia);
		
		txtOtro = new TextField(getActivity()).size(altoComponente, 350);
		inOtro = new TextFieldInput(txtOtro);
		
		inOtro.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				
				if(!valor.isEmpty() && enArray(valor)) {
					return "el valor ingresado no es permitido";
				}
				
				return null;
			}
		});
		f.agregar(null,inOtro);
		
		boton = new ButtonComponent(getActivity());
		boton.setText("+");
		boton.setSize(60, altoComponente);
		boton.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				String c2600b = cap2600.p2600b == null ? "": cap2600.p2600b;
				
				if(c2600b.equals("4116")) {
					if(!ventana) {
					abrirDialog(1);
					}
				}
				else if(c2600b.equals("4125")) {
					if(!ventana) {
						abrirDialog(3);
						}
				}
				else if(c2600b.equals("4119")) {
					if(!ventana) {
						abrirDialog(4);
						}
				}
				else {
					if(!ventana) {
					abrirDialog(2);
					}
				}
				
				
			
			}
		});

		gridsubproducto1 = new GridComponentEnaho(this.getActivity(),3);
		
		gridsubproducto1.agregarLabelComponent(R.string.campoena02_cap_2600p1_cantidad, altoComponente, 250);
		gridsubproducto1.addComponent(txtcantidad);
		gridsubproducto1.addComponent(boton);
		gridsubproducto1.agregarLabelComponent(R.string.campoena02_cap_2600p1_unidad_medida, altoComponente, 250);
		gridsubproducto1.addComponent(2,spnunidad);
		gridsubproducto1.agregarLabelComponent(R.string.campoena02_cap_2600p1_equivalencia, altoComponente, 250);
		gridsubproducto1.addComponent(2,txtequivalencia);	
		gridsubproducto1.agregarLabelComponent(R.string.campoena02_cap_2600p1_especifique, altoComponente, 250);
		gridsubproducto1.addComponent(2,txtOtro);	
		
		
		
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				Double cantidad_venta=0.0,cantidad_consumo=0.0,cantidad_otros=0.0,total_cantidad = 0.0;

				String c26002a = inP26002a.getValor();
				String c26002c = inP26002c.getValor();
				String c26002e = inP26002e.getValor();
								
				if(!c26002a.isEmpty() && !c26002a.equals(".")) {
					cantidad_venta = Double.parseDouble(c26002a);	
					if(cantidad_venta==0) {
						inP26002b.setValor("0");
					}
				}
		
				if(!c26002c.isEmpty() && !c26002c.equals(".")) {
					cantidad_consumo = Double.parseDouble(c26002c);	
					if(cantidad_consumo==0) {
						inP26002d.setValor("0");
					}
				}
	
				
				if(!c26002e.isEmpty() && !c26002e.equals(".")) {
					cantidad_otros = Double.parseDouble(c26002e);	
					if(cantidad_otros==0) {
						inP26002f.setValor("0");
					}
				}
						
				total_cantidad = cantidad_venta + cantidad_consumo + cantidad_otros;				
				inP26002g.setValor(""+total_cantidad);
			}
		};
		
		OnCambioValor1Listener listener2 = new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
			
				int valor_venta=0,valor_consumo=0,valor_otros=0;
				int  total_valor=0;
				String c26002b = inP26002b.getValor();
				String c26002d = inP26002d.getValor();
				String c26002f = inP26002f.getValor();
								
				if(!c26002b.isEmpty()) {
					valor_venta = Integer.parseInt(c26002b);					
				}
				
				if(!c26002d.isEmpty()) {
					valor_consumo = Integer.parseInt(c26002d);					
				}
				
				if(!c26002f.isEmpty()) {
					valor_otros = Integer.parseInt(c26002f);					
				}
				
				total_valor = valor_venta + valor_consumo + valor_otros;
				
				inP26002h.setValor(""+total_valor);
			}
		};
		
		Restriccion0 restriccion =	new Restriccion0() {
			
			@Override
			public String validar() throws Exception {

				String sP26002a = inP26002a.getValor() == null ? "" : inP26002a.getValor() ;
				String sP26002b = inP26002b.getValor() == null ? "" : inP26002b.getValor() ;
				String sP26002c = inP26002c.getValor() == null ? "" : inP26002c.getValor() ;
				String sP26002d = inP26002d.getValor() == null ? "" : inP26002d.getValor() ;
				String sP26002e = inP26002e.getValor() == null ? "" : inP26002e.getValor() ;
				String sP26002f = inP26002f.getValor() == null ? "" : inP26002f.getValor() ;
				String sP26001c = inequivalencia.getValor() == null ? "" : inequivalencia.getValor() ;
				
				if(sP26001c.isEmpty()){
						inequivalencia.requestFocus();
							return "Complete el valor de Equivalencia en Kg.";
						} else if (Double.parseDouble(sP26001c)==0.0) {
							return "El valor de Equivalencia en Kg. no puede ser igual a cero";
						}

				
				Double iP26002a =0.0, iP26002c=0.0, iP26002e=0.0; 
				int iP26002b=0,  iP26002d=0,   iP26002f=0;
								
				if(sP26002a.isEmpty() && sP26002b.isEmpty() && sP26002c.isEmpty() && 
				   sP26002d.isEmpty() && sP26002e.isEmpty() && sP26002f.isEmpty()){
					inP26002a.requestFocus();
					return "Complete los datos solicitados";
				}
				else if(!sP26002a.isEmpty() && sP26002b.isEmpty()) {
					inP26002b.requestFocus();
					return "Si declara cantidad, debe ingresar valor";					
				}				
				else if(sP26002a.isEmpty() && !sP26002b.isEmpty()) {
					inP26002a.requestFocus();
					return "Si declara valor, debe ingresar cantidad";					
				}				
				
				else if(!sP26002c.isEmpty() && sP26002d.isEmpty()) {
					inP26002d.requestFocus();
					return "Si declara cantidad, debe ingresar valor";					
				}				
				else if(sP26002c.isEmpty() && !sP26002d.isEmpty()) {
					inP26002c.requestFocus();
					return "Si declara valor, debe ingresar cantidad";					
				}				
				
				else if(!sP26002e.isEmpty() && sP26002f.isEmpty()) {
					inP26002f.requestFocus();
					return "Si declara cantidad, debe ingresar valor";					
				}				
				else if(sP26002e.isEmpty() && !sP26002f.isEmpty()) {
					inP26002e.requestFocus();
					return "Si declara valor, debe ingresar cantidad";					
				}
				
				else  {
				
					if(!sP26002a.isEmpty() && !sP26002a.equals(".") ) 
						iP26002a = Double.parseDouble(sP26002a);
					if(!sP26002c.isEmpty() && !sP26002c.equals(".")) 
						iP26002c = Double.parseDouble(sP26002c);  
					if(!sP26002e.isEmpty() && !sP26002e.equals(".")) 
						iP26002e = Double.parseDouble(sP26002e); 					
											
					Double total = iP26002a + iP26002c + iP26002e;
					if(total == 0) {						
						return "Por lo menos una de las cantidades debería ser mayor que cero";
					}					
					
					if(!sP26002b.isEmpty()) 
						iP26002b = Integer.parseInt(sP26002b);
					if(!sP26002d.isEmpty()) 
						iP26002d = Integer.parseInt(sP26002d);  
					if(!sP26002f.isEmpty()) 
						iP26002f = Integer.parseInt(sP26002f); 					
											
					int total2 = iP26002b + iP26002d + iP26002f;
					if(total2 == 0) {						
						return "Por lo menos una de los Valores en S/. debería ser mayor que cero";
					}
					
				}
				
				if(!sP26002a.isEmpty() && !sP26002b.isEmpty() && !sP26002a.equals(".")) {
					iP26002a =Double.parseDouble(sP26002a);
					iP26002b =Integer.parseInt(sP26002b);
					
					if(iP26002a != 0 && iP26002b == 0)
						return "Si declara cantidad, el Valor S/. debe ser mayor que cero";		
					else if(iP26002a == 0 && iP26002b != 0)
						return "Si la cantidad es cero, el Valor S/. también debe ser cero";		
			
				}
				
				
				if(!sP26002c.isEmpty() && !sP26002d.isEmpty() && !sP26002c.equals(".")) {
					iP26002c =Double.parseDouble(sP26002c);
					iP26002d =Integer.parseInt(sP26002d);
					
					if(iP26002c != 0 && iP26002d == 0)
						return "Si declara cantidad, el Valor S/. debe ser mayor que cero";		
					else if(iP26002c == 0 && iP26002d != 0)
						return "Si la cantidad es cero, el Valor S/. también debe ser cero";		
			
				}
				
				if(!sP26002e.isEmpty() && !sP26002f.isEmpty() && !sP26002e.equals(".")) {
					iP26002e =Double.parseDouble(sP26002e);
					iP26002f =Integer.parseInt(sP26002f);
					
					if(iP26002e != 0 && iP26002f == 0)
						return "Si declara cantidad, el Valor S/. debe ser mayor que cero";		
					else if(iP26002e == 0 && iP26002f != 0)
						return "Si la cantidad es cero, el Valor S/. también debe ser cero";		
				}				
				
				return null;
			}
			
		};
		
		txt26002a = new DecimalField(getActivity()).size(altoComponente, 150).decimales(2);
		inP26002a = new DecimalFieldInput(txt26002a);
		inP26002a.setOnCambioTextoListener(listener);
		f.agregar("P26002A", inP26002a);
		
		txt26002b = new IntegerField(getActivity()).size(altoComponente, 150);
		inP26002b = new IntegerFieldInput(txt26002b);
		inP26002b.setOnCambioTextoListener(listener2);
		f.agregar("P26002B", inP26002b);
		
		txt26002c = new DecimalField(getActivity()).size(altoComponente, 150).decimales(2);
		inP26002c = new DecimalFieldInput(txt26002c);
		inP26002c.setOnCambioTextoListener(listener);
		f.agregar("P26002C", inP26002c);
		
		txt26002d = new IntegerField(getActivity()).size(altoComponente, 150);
		inP26002d = new IntegerFieldInput(txt26002d);
		inP26002d.setOnCambioTextoListener(listener2);
		f.agregar("P26002D", inP26002d);
		
		txt26002e = new DecimalField(getActivity()).size(altoComponente, 150).decimales(2);
		inP26002e = new DecimalFieldInput(txt26002e);
		inP26002e.setOnCambioTextoListener(listener);
		f.agregar("P26002E", inP26002e);
		
		txt26002f = new IntegerField(getActivity()).size(altoComponente, 150);
		inP26002f = new IntegerFieldInput(txt26002f);
		inP26002f.setOnCambioTextoListener(listener2);
		f.agregar("P26002F", inP26002f);
				
		txt26002g = new DecimalField(getActivity()).size(altoComponente, 150).decimales(2);
		inP26002g = new DecimalFieldInput(txt26002g);
		f.agregar("P26002G", inP26002g);
		
		txt26002h = new IntegerField(getActivity()).size(altoComponente, 150);
		inP26002h = new IntegerFieldInput(txt26002h);
		f.agregar("P26002H", inP26002h);
		
		boton1 = new ButtonComponent(getActivity());
		boton1.setText("+");
		boton1.setSize(60, altoComponente);
		boton1.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirDestinoDialog(2, inP26002a,inP26002b);
			}
		});
		
		boton2 = new ButtonComponent(getActivity());
		boton2.setText("+");
		boton2.setSize(60, altoComponente);
		boton2.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirDestinoDialog(3, inP26002c,inP26002d);
			}
		});
		
		boton3 = new ButtonComponent(getActivity());
		boton3.setText("+");
		boton3.setSize(60, altoComponente);
		boton3.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirDestinoDialog(4, inP26002e,inP26002f);
			}
		});
		
		/*lbltotal_cantidad = new LabelComponent(getActivity()).size(altoComponente, 150);
		lbltotal_valor = new LabelComponent(getActivity()).size(altoComponente, 150);
		*/
		gridsubproducto2 = new GridComponentEnaho(this.getActivity(),4);
				
		gridsubproducto2.addComponent(new LabelComponent(getActivity()).text(R.string.campoena02_cap_2600p2_destino).colorFondo(R.color.gris));
		gridsubproducto2.addComponent(new LabelComponent(getActivity()).text(R.string.campoena02_cap_2600p2_cantidad).colorFondo(R.color.gris) );
		gridsubproducto2.addComponent(2,new LabelComponent(getActivity()).text(R.string.campoena02_cap_2600p2_valor).colorFondo(R.color.gris));
	
		
		gridsubproducto2.agregarLabelComponent(R.string.campoena02_cap_2600p2_venta, altoComponente, 300);
		gridsubproducto2.addComponent(txt26002a);
		gridsubproducto2.addComponent(txt26002b);
		gridsubproducto2.addComponent(boton1);
		gridsubproducto2.agregarLabelComponent(R.string.campoena02_cap_2600p2_consumo_hogar, altoComponente, 300);
		gridsubproducto2.addComponent(txt26002c);
		gridsubproducto2.addComponent(txt26002d);
		gridsubproducto2.addComponent(boton2);
		gridsubproducto2.agregarLabelComponent(R.string.campoena02_cap_2600p2_otros, altoComponente, 300);
		gridsubproducto2.addComponent(txt26002e);
		gridsubproducto2.addComponent(txt26002f);
		gridsubproducto2.addComponent(boton3);
		gridsubproducto2.agregarLabelComponent(R.string.campoena02_cap_2600p2_total, altoComponente, 300);
		gridsubproducto2.addComponent(txt26002g);
		gridsubproducto2.addComponent(txt26002h);
		
		f.addRestriccion(restriccion);
		f.addRestriccion(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				// TODO Auto-generated method stub
				
				//Val(c26001a) <> Val(c26002g)
				String sP26001a = incantidad.getValor() == null ? "" : incantidad.getValor() ;
				String sP26002g = inP26002g.getValor() == null ? "" : inP26002g.getValor() ;
				
				Double iP26001a = 0.0,iP26002g = 0.0;
								
				if(!sP26001a.isEmpty() && !sP26002g.isEmpty()) {
					iP26001a =Double.parseDouble(sP26001a);
					iP26002g =Double.parseDouble(sP26002g);
				}
				
				
					if(iP26001a.doubleValue() != iP26002g.doubleValue()) {
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(),  fragmento.getCuestionarioContext());
					d.setMensaje("La cantidad total "+iP26001a+" es diferente a la suma de todas las cantidades "+iP26002g+ "\n¿Desea actualizar la cantidad total?");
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
							 incantidad.setValor(inP26002g.getValor());						
							return true;
						}

						
					});
					d.show();
					return "";						
					}
				
				return null;
			}
		});
		
	}
	
	public void abrirDestinoDialog(Integer pregunta, Input1 input1, Input1 input2) {

		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDestinoDialog(miembro, cap2600.p2600a, pregunta, input1, input2);
		dialogo.setParent(this);
		dialogo.setTitulo("Calcular");
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentWithoutXML crearDestinoDialog(Cap200Entity miembro, String codProd, Integer pregunta, Input1 input1, Input1 input2) {
		Cap2600SumaDialog d = new Cap2600SumaDialog((Cap2600ADialog)this, miembro, codProd, pregunta, input1,input2);
	    return d;
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT );
		params.gravity = Gravity.CENTER;

		LinearLayout ly6 = new LinearLayout(getActivity());
		ly6.setBackgroundColor(getResources().getColor(R.color.amarillo));
		ly6.addView(tvproductopadre);
		ly6.setLayoutParams(params);
		tvproductopadre.setLayoutParams(params);
		contenedor.addView(ly6);
		
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2600p1,gridsubproducto1.component())) ;
		gridsubproducto1.getFila(3).setVisibility(View.GONE);
				
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2600p2,gridsubproducto2.component())) ;
	}

	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		miembro =  ((CuestionarioFragmentActivity)this.getActivity()).getMiembro();
		
		/*if(prodqueso!=null && prodqueso.cantidad!=null ) 
			incantidad.setValor(prodqueso.cantidad);
	
		if(prodmantequilla!=null && prodmantequilla.cantidad!=null ) 
			incantidad.setValor(prodmantequilla.cantidad);
		*/
		Cap2000Entity cap2000 = enaho02Service.findCap2000(miembro);
		
		CAMPOENA02_PRODSUBPRO capsubpro= enaho02Service.findCap2600SubproductoEntityById(cap2000, p2600a);
		//enaho02Service.findCap2500PersonaEntityById(hogar, miembro.p201, cap2600.pro);
		CAMPOENA02_CAP_2500 cap2500 = enaho02Service.findCap2500ProductoEntityByIdProducto(cap2000, capsubpro.producto);
		String s25001a = cap2500.p25001a == null ? "" : cap2500.p25001a;
		tvproductopadre.setText("Producto :"+cap2500.producto.trim() +"\n cantidad : " + s25001a.trim());	
		//cap2600 = enaho02Service.findCap2600PersonaEntityById(hogar,miembro.p201,p2600a);
		//e.p2600b codigo subproducto
		UtilDNCE.entityToFormulario(cap2600, f);
		
		
		String s26001b = cap2600.p26001b == null ? "" : cap2600.p26001b;
		if(!s26001b.isEmpty() && !enArray(s26001b) && !s26001b.equalsIgnoreCase("Otro") ) {		
			inunidad.setValor("Otro");
			inOtro.setValor(s26001b);
		}	
		
	}
	
	public boolean enArray(String valor) {
		boolean retorno=false;
		String[] valores = CAMPOENA02_CAP_2600.unidad;
		for(int i=0;i<valores.length;i++) {
		   if(!(i==(valores.length-1))) {Log.d("mensaje","igual q");	
			if(valor.equals(valores[i])) {
			   retorno=true;
			   break;
		   } 
			}
		}
		
		return retorno;
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		boolean a = f.guardar();
		if(a) {
			ToastMessage.msgBox(getActivity(), "GUARDADO",
					ToastMessage.MESSAGE_INFO,
					ToastMessage.DURATION_SHORT);//ToastMessage.DURATION_LONG);	
		}
		return a;		
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((Cap2600Fragment_001)getParent()).cargarTabla();
		super.onCerrar();
	}
	
	
public void abrirDialog(int opc) {
		estadoVentana();
		FragmentManager fm = getFragmentManager();
		DialogFragmentComponentWithoutXML dialogo = crearDialog(opc);
		
		//dialogo.setParent(AbstractCap700800Fragment.this);
		dialogo.setParent(this);
		
		dialogo.setTitulo("Datos Producto - "+ cap2600.producto);		
		dialogo.show(fm, "dialogTag");
			
	}
	/*
public void abrirDialog2() {
		estadoVentana();
		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDialog2();
		//dialogo.setParent(AbstractCap700800Fragment.this);
		dialogo.setParent(this);		
		dialogo.setTitulo("Datos Producto - "+ cap2600.producto);		
		dialogo.show(fm, "dialogTag");
			
	}   */


	protected DialogFragmentComponentWithoutXML crearDialog(int opc) {
		DialogFragmentComponentWithoutXML d=null;
		if(opc==1) {
		//Cap2600BDialog 
		d = new Cap2600BDialog((Cap2600ADialog)this,incantidad);
		((Cap2600BDialog) d).setProductoqueso(prodqueso);
		((Cap2600BDialog) d).setProductomanteq(prodmantequilla);
	   // return d; 
		}
		else if(opc==2) {
			//Cap2600B2Dialog 
			d = new Cap2600B2Dialog((Cap2600ADialog)this,incantidad);
		    //return d;	
		}
		else if(opc==3 || opc==4) {
			//Cap2600BDialog 
			d = new Cap2600B3Dialog((Cap2600ADialog)this,incantidad);
				if(opc==3) 
					((Cap2600B3Dialog) d).setProductoqueso(prodqueso);
				else if(opc==4)
					((Cap2600B3Dialog) d).setProductomanteq(prodmantequilla);
		   // return d; 
			}
		return d;
	}	
/*
	protected DialogFragmentComponentWithoutXML crearDialog2() {		
		Cap2600B2Dialog d = new Cap2600B2Dialog((Cap2600ADialog)this,incantidad);
	    return d;
	}  */
	

	public String getP2600A() {
		return p2600a;
	}
	
	public void setP2600A(String p2600a) {
		this.p2600a = p2600a;
	}

	public CAMPOENA02_CAP_2600 getCap2600() {
		return cap2600;
	}

	public void setCap2600(CAMPOENA02_CAP_2600 cap2600) {
		this.cap2600 = cap2600;
	}

	public ProductoEntity getProdqueso() {
		return prodqueso;
	}

	public void setProdqueso(ProductoEntity prodqueso) {
		this.prodqueso = prodqueso;
	}

	public ProductoEntity getProdmantequilla() {
		return prodmantequilla;
	}

	public void setProdmantequilla(ProductoEntity prodmantequilla) {
		this.prodmantequilla = prodmantequilla;
	}

	public Cap2600Fragment_001 getFragmento() {
		return fragmento;
	}

	public void setFragmento(Cap2600Fragment_001 fragmento) {
		this.fragmento = fragmento;
	}
	
	public void estadoVentana() {
		ventana = !ventana;
	}
}