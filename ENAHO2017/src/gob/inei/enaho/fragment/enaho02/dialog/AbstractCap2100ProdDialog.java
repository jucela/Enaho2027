package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho02.AbstractCap2100Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2100;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.support.v4.app.FragmentManager;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;

public abstract class AbstractCap2100ProdDialog
extends DialogFragmentComponentWithoutXML
{
	protected String codperso;
	protected String activid;
	protected String norden;
	protected String modulo;

	public int ancho_label = 175;
	
	protected GrupoInputImpl gP1;
	protected GridComponentEnaho grid1;
	
	protected GrupoInputImpl gP2;
	protected GridComponentEnaho grid2;

	@FieldAnnotation(orderIndex=1)
	public DecimalField txtP1A;
	public DecimalFieldInput inP1A;

	@FieldAnnotation(orderIndex=2)
	public SpinnerField spP1B;
	protected SpinnerFieldInput inP1B;
	
	public TextField txtOtroUnidad;
	public TextFieldInput inOtroUnidad;

	@FieldAnnotation(orderIndex=3)
	public DecimalField txtP1C;
	protected DecimalFieldInput inP1C;

	@FieldAnnotation(orderIndex=4)
	public DecimalField txtP2A1;
	public DecimalFieldInput inP2A1;
	
	@FieldAnnotation(orderIndex=5)
	public DecimalField txtP2B1;
	public DecimalFieldInput inP2B1;
	
	@FieldAnnotation(orderIndex=6)
	public IntegerField txtP2C1;
	public Input1 inP2C1;

	@FieldAnnotation(orderIndex=7)
	public DecimalField txtP2A2;
	public DecimalFieldInput inP2A2;
	
	@FieldAnnotation(orderIndex=8)
	public IntegerField txtP2C2;
	public Input1 inP2C2;
	
	@FieldAnnotation(orderIndex=9)
	public DecimalField txtP2A3;
	public DecimalFieldInput inP2A3;
	
	@FieldAnnotation(orderIndex=10)
	public DecimalField txtP2B3;
	public DecimalFieldInput inP2B3;
	
	@FieldAnnotation(orderIndex=11)
	public IntegerField txtP2C3;
	public Input1 inP2C3;
	
	@FieldAnnotation(orderIndex=12)
	public DecimalField txtP2A4;
	public DecimalFieldInput inP2A4;
	
	@FieldAnnotation(orderIndex=13)
	public IntegerField txtP2C4;
	public Input1 inP2C4;
	
	@FieldAnnotation(orderIndex=14)
	public DecimalField txtP2A5;
	public DecimalFieldInput inP2A5;
	
	@FieldAnnotation(orderIndex=15)
	public IntegerField txtP2C5;
	public Input1 inP2C5;
	
	@FieldAnnotation(orderIndex=16)
	public DecimalField txtP2A6;
	public DecimalFieldInput inP2A6;
	
	@FieldAnnotation(orderIndex=17)
	public IntegerField txtP2C6;
	public Input1 inP2C6;
	
	@FieldAnnotation(orderIndex=18)
	public DecimalField txtP2A7;
	public DecimalFieldInput inP2A7;
	
	@FieldAnnotation(orderIndex=19)
	public IntegerField txtP2C7;
	public Input1 inP2C7;
	
	public TextField txtOtro;
	public TextFieldInput inOtro;

	public Formulario f;
	public Hogar hogar;
	public Cap200Entity miembro;

	//public ButtonComponent botoncantTotal;
	public ButtonComponent botonVenta;
	public ButtonComponent botonConsumo;
	public ButtonComponent botonOtros;
	
	public String p2100a;

	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	public AbstractCap2100ProdDialog(AbstractCap2100Fragment fragmento) {
		
		this.setParent(fragmento);
	}
	
	@Override
	protected void buildFields() throws Exception {

        CuestionarioContext cc = (CuestionarioContext) getActivity();
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("P2100A", p2100a);
				reg.agregar("COMPLETO", "1");
				
				if(inP1B.getValor().equals("Otro")) {
					/*RegistroImpl r = new RegistroImpl();
					r.agregar("P26001B",inOtro.getValor());
					*/
					reg.getValor("P21001B").setObjeto(inOtroUnidad.getValor());
				}
				
				enaho02Service.guardarOtrosProducto(miembro, "2100", p2100a, inOtro.getValor());
				enaho02Service.guardarCap2100(reg);
			}
		});

		gP1 = new GrupoInputImpl(null);
		gP2 = new GrupoInputImpl(null);

		OnCambioValor1Listener listener = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {

				String P2A1 = inP2A1.getValor();  if(P2A1==null) P2A1="";
				String P2C1 = inP2C1.getValor();  if(P2C1==null) P2C1="";
				String P2A2 = inP2A2.getValor();  if(P2A2==null) P2A2="";
				String P2C2 = inP2C2.getValor();  if(P2C2==null) P2C2="";
				String P2A3 = inP2A3.getValor();  if(P2A3==null) P2A3="";
				String P2C3 = inP2C3.getValor();  if(P2C3==null) P2C3="";
				String P2A4 = inP2A4.getValor();  if(P2A4==null) P2A4="";
				String P2C4 = inP2C4.getValor();  if(P2C4==null) P2C4="";
				String P2A5 = inP2A5.getValor();  if(P2A5==null) P2A5="";
				String P2C5 = inP2C5.getValor();  if(P2C5==null) P2C5="";
				String P2A6 = inP2A6.getValor();  if(P2A6==null) P2A6="";
				String P2C6 = inP2C6.getValor();  if(P2C6==null) P2C6="";
				
				Double dP2A1,dP2A2,dP2A3,dP2A4,dP2A5,dP2A6;
				int iP2C1,iP2C2,iP2C3,iP2C4,iP2C5,iP2C6;
				
				Double totalCantidad = 0.0;
				int totalvalor = 0;
				
				if((!P2A1.isEmpty() && !P2C1.isEmpty()) || (!P2A1.equals("") && !P2C1.equals(""))) {
					dP2A1 = Double.parseDouble(P2A1);
					iP2C1 = StringUtil.StringtoInt(P2C1);
					
					/*if (dP2A1>0 && iP2C1>0) {
						Double precioUnitario = iP2C1 / (Double) dP2A1;
						String valPrecioUbitario = String.valueOf(precioUnitario);
						inP2B1.setValor(valPrecioUbitario);
					}*/
					
					if (dP2A1==0 && iP2C1>0) {
						inP2B1.setValor("0");
						inP2C1.setValor("0");
					}else {
						totalCantidad = totalCantidad+dP2A1;
						totalvalor    = totalvalor+iP2C1;
					}
				}
				
				if((!P2A1.isEmpty() && !P2A1.equals("") && ( P2C1.equals("") || P2C1.isEmpty()))) {
					dP2A1 = Double.parseDouble(P2A1);
					
					if (dP2A1==0) {
						inP2B1.setValor("0");
						inP2C1.setValor("0");
					}
				}
				
				if((!P2A2.isEmpty() && !P2C2.isEmpty()) || (!P2A2.equals("") && !P2C2.equals(""))) {
					dP2A2 = Double.parseDouble(P2A2);
					iP2C2 = StringUtil.StringtoInt(P2C2);
					
					if (dP2A2==0 && iP2C2>0) {
						inP2C2.setValor("0");
					}else {
						totalCantidad = totalCantidad+dP2A2;
						totalvalor    = totalvalor+iP2C2;
					}
				}
				
				if((!P2A2.isEmpty() && !P2A2.equals("") && ( P2C2.equals("") || P2C2.isEmpty()))) {
					dP2A2 = Double.parseDouble(P2A2);
					
					if (dP2A2==0) {
						inP2C2.setValor("0");
					}
				}
				
				if((!P2A3.isEmpty() && !P2C3.isEmpty()) || (!P2A3.equals("") && !P2C3.equals(""))) {
					dP2A3 = Double.parseDouble(P2A3);
					iP2C3 = StringUtil.StringtoInt(P2C3);
					
					if (dP2A3==0 && iP2C3>0) {
						inP2C3.setValor("0");
						inP2B3.setValor("0");
					}else {
						totalCantidad = totalCantidad+dP2A3;
						totalvalor    = totalvalor+iP2C3;
					}
				}
				
				if((!P2A3.isEmpty() && !P2A3.equals("") && ( P2C3.equals("") || P2C3.isEmpty()))) {
					dP2A3 = Double.parseDouble(P2A3);
					
					if (dP2A3==0) {
						inP2B3.setValor("0");
						inP2C3.setValor("0");
					}
				}
				
				if((!P2A4.isEmpty() && !P2C4.isEmpty()) || (!P2A4.equals("") && !P2C4.equals(""))) {
					dP2A4 = Double.parseDouble(P2A4);
					iP2C4 = StringUtil.StringtoInt(P2C4);
					
					if (dP2A4==0 && iP2C4>0) {
						inP2C4.setValor("0");
					}else {
						totalCantidad = totalCantidad+dP2A4;
						totalvalor    = totalvalor+iP2C4;
					}
				}
				
				if((!P2A4.isEmpty() && !P2A4.equals("") && ( P2C4.equals("") || P2C4.isEmpty()))) {
					dP2A4 = Double.parseDouble(P2A4);
					
					if (dP2A4==0) {
						inP2C4.setValor("0");
					}
				}
				
				if((!P2A5.isEmpty() && !P2C5.isEmpty()) || (!P2A5.equals("") && !P2C5.equals(""))) {
					dP2A5 = Double.parseDouble(P2A5);
					iP2C5 = StringUtil.StringtoInt(P2C5);
					
					if (dP2A5==0 && iP2C5>0) {
						inP2C5.setValor("0");
					}else {
						totalCantidad = totalCantidad+dP2A5;
						totalvalor    = totalvalor+iP2C5;
					}
				}
				
				if((!P2A5.isEmpty() && !P2A5.equals("") && ( P2C5.equals("") || P2C5.isEmpty()))) {
					dP2A5 = Double.parseDouble(P2A5);
					
					if (dP2A5==0) {
						inP2C5.setValor("0");
					}
				}
				
				if((!P2A6.isEmpty() && !P2C6.isEmpty()) || (!P2A6.equals("") && !P2C6.equals(""))) {
					dP2A6 = Double.parseDouble(P2A6);
					iP2C6 = StringUtil.StringtoInt(P2C6);
					
					if (dP2A6==0 && iP2C6>0) {
						inP2C6.setValor("0");
					}else {
						totalCantidad = totalCantidad+dP2A6;
						totalvalor    = totalvalor+iP2C6;
					}
				}
				
				if((!P2A6.isEmpty() && !P2A6.equals("") && ( P2C6.equals("") || P2C6.isEmpty()))) {
					dP2A6 = Double.parseDouble(P2A6);
					
					if (dP2A6==0) {
						inP2C6.setValor("0");
					}
				}
				
				inP2A7.setValor(String.valueOf(totalCantidad));
				inP2C7.setValor(String.valueOf(totalvalor));
			}
		};
		////listener2
		OnCambioValor1Listener listener2 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {

				String P2A1 = inP2A1.getValor();  if(P2A1==null) P2A1="";
				String P2B1 = inP2B1.getValor();  if(P2B1==null) P2B1="";
				
				Double dP2A1, dP2B1;
				
				if((!P2A1.isEmpty() && !P2B1.isEmpty() && !P2A1.equals("") && !P2B1.equals(""))) {
					dP2A1 = Double.parseDouble(P2A1);
					dP2B1 = Double.parseDouble(P2B1);
					if (dP2A1>0 && dP2B1>0) {
						int valTotalVenta = (int) Math.round(dP2A1*dP2B1);
						String svalTotalVenta = String.valueOf(valTotalVenta);
						inP2C1.setValor(svalTotalVenta);
					}
					
				}
			}
		};
		////listener3
		OnCambioValor1Listener listener3 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				
				String P2A3 = inP2A3.getValor();  if(P2A3==null) P2A3="";
				String P2B3 = inP2B3.getValor();  if(P2B3==null) P2B3="";
				
				Double dP2A3, dP2B3;
				if((!P2A3.isEmpty() && !P2B3.isEmpty() && !P2A3.equals("") && !P2B3.equals(""))) {
					dP2A3 = Double.parseDouble(P2A3);
					dP2B3 = Double.parseDouble(P2B3);
					if (dP2A3>0 && dP2B3>0 ) {
						int valTotalVenta = (int) Math.round(dP2A3*dP2B3);
						String svalTotalVenta = String.valueOf(valTotalVenta);
						inP2C3.setValor(svalTotalVenta);
					}
				}
			}
		};
		////listener4
		OnCambioValor1Listener listener4 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				
				String P2A1 = inP2A1.getValor();  if(P2A1==null) P2A1="";
				String P2B1 = inP2B1.getValor();  if(P2B1==null) P2B1="";
				
				Double dP2A1, dP2B1;
				if((!P2A1.isEmpty() && !P2B1.isEmpty() && !P2A1.equals("") && !P2B1.equals(""))) {
					dP2A1 = Double.parseDouble(P2A1);
					dP2B1 = Double.parseDouble(P2B1);
					
					if (dP2B1==0) {
						inP2B1.setValor("0");
					}else {
						int valTotalVenta = (int) Math.round(dP2A1*dP2B1);
						String svalTotalVenta = String.valueOf(valTotalVenta);
						inP2C1.setValor(svalTotalVenta);
					}
				}
			}
		};
		////listener5
		OnCambioValor1Listener listener5 = new OnCambioValor1Listener() {

			@Override
			public void onCambioValor(String valor) throws Exception {
				
				String P2A3 = inP2A3.getValor();  if(P2A3==null) P2A3="";
				String P2B3 = inP2B3.getValor();  if(P2B3==null) P2B3="";
				
				Double dP2A3, dP2B3;
				if((!P2A3.isEmpty() && !P2B3.isEmpty() && !P2A3.equals("") && !P2B3.equals(""))) {
					dP2A3 = Double.parseDouble(P2A3);
					dP2B3 = Double.parseDouble(P2B3);
					if (dP2A3==0) {
						inP2B3.setValor("0");
					}else {
						int valTotalVenta = (int) Math.round(dP2A3*dP2B3);
						String svalTotalVenta = String.valueOf(valTotalVenta);
						inP2C3.setValor(svalTotalVenta);
					}
				}
			}
		};
		//P1A
		txtP1A = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP1A = new DecimalFieldInput(txtP1A);
		inP1A.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {

				if(!valor.isEmpty()) {
					Double cantidad = Double.valueOf(valor);
					if(cantidad<=0) {
						return "La cantidad debe ser mayor a 0";
					}
				}								
				return null;
			}
		})
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21001A", inP1A);
		gP1.agregar(inP1A);
		//P1B
		spP1B = new SpinnerField(getActivity()).size(altoComponente+8, 350);
		inP1B = new SpinnerFieldInput(spP1B);
		inP1B.setMostrarSoloEtiqueta();
		String[] valores = CAMPOENA02_CAP_2100.unidad;
		
		for(int i=0;i<valores.length;i++) {
		inP1B.agregar(valores[i], valores[i]);
		}
		
		inP1B.setRequerido(true);
		f.agregar("P21001B", inP1B);
		
		inP1B.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				if(!valor.isEmpty()) {
					if(valor.equalsIgnoreCase("Otro")){
						Log.d("Mensaje","otro");	
						inOtroUnidad.setRelevancia(true);	
						inOtroUnidad.setRequerido(true);
						grid1.getFila(3).setVisibility(View.VISIBLE);
						//f.update(r);
						//f.  agregar("P26001B", inunidad);
					}
					else {
						inOtroUnidad.setRelevancia(false);
						inOtroUnidad.setRequerido(false);
						grid1.getFila(3).setVisibility(View.GONE);
					}
				}
			}
		});
		
		txtOtroUnidad = new TextField(getActivity()).size(altoComponente, 350);
		inOtroUnidad = new TextFieldInput(txtOtroUnidad);
		
		inOtroUnidad.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				
				if(!valor.isEmpty() && enArray(valor)) {
					return "el valor ingresado no es permitido";
				}
				
				return null;
			}
		});
		f.agregar(null,inOtroUnidad);
		
		
		//P1C
		txtP1C = new  DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP1C = new DecimalFieldInput(txtP1C);
		f.agregar("P21001C", inP1C);
		gP1.agregar(inP1C);

		//P2A1
		txtP2A1 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A1 = new DecimalFieldInput(txtP2A1);

		inP2A1.setOnCambioTextoListener(listener4);
		f.agregar("P21002A", inP2A1);
		gP1.agregar(inP2A1);
		
		//P2B1
		txtP2B1 = new  DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2B1 = new DecimalFieldInput(txtP2B1);
		inP2B1.setOnCambioTextoListener(listener2);
		f.agregar("P21002A1", inP2B1);
		gP1.agregar(inP2B1);
		
		//P2C1
		txtP2C1 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C1 = new IntegerFieldInput(txtP2C1)
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002B", inP2C1);
		gP1.agregar(inP2C1);
		
		//P2A2
		txtP2A2 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A2 = new DecimalFieldInput(txtP2A2);
		inP2A2
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002C", inP2A2);
		gP1.agregar(inP2A2);
		
		//P2C2
		txtP2C2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C2 = new IntegerFieldInput(txtP2C2)
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002D", inP2C2);
		gP1.agregar(inP2C2);
		
		//P2A3
		txtP2A3 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A3 = new DecimalFieldInput(txtP2A3);
		inP2A3.setOnCambioTextoListener(listener5);
		//inP2A3.setOnCambioTextoListener(listener);
		f.agregar("P21002E", inP2A3);
		gP1.agregar(inP2A3);
		
		//P2B3
		txtP2B3 = new  DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2B3 = new DecimalFieldInput(txtP2B3);
		inP2B3.setOnCambioTextoListener(listener3);
		f.agregar("P21002E1", inP2B3);
		gP1.agregar(inP2B3);
		
		//P2C3
		txtP2C3 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C3 = new IntegerFieldInput(txtP2C3)
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002F", inP2C3);
		gP1.agregar(inP2C3);
		
		//P2A4
		txtP2A4 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A4 = new DecimalFieldInput(txtP2A4);
		inP2A4
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002G", inP2A4);
		gP1.agregar(inP2A4);
		
		//P2C4
		txtP2C4 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C4 = new IntegerFieldInput(txtP2C4)
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002H", inP2C4);
		gP1.agregar(inP2C4);

		//P2A5
		txtP2A5 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A5 = new DecimalFieldInput(txtP2A5);
		inP2A5
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002I", inP2A5);
		gP1.agregar(inP2A5);
		
		//P2C4
		txtP2C5 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C5 = new IntegerFieldInput(txtP2C5)
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002J", inP2C5);
		gP1.agregar(inP2C5);
		
		//P2A6
		txtP2A6 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A6 = new DecimalFieldInput(txtP2A6);
		inP2A6
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002K", inP2A6);
		gP1.agregar(inP2A6);
		
		//P2C6
		txtP2C6 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C6 = new IntegerFieldInput(txtP2C6)
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002L", inP2C6);
		gP1.agregar(inP2C6);
		
		//P2A7
		txtP2A7 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2).readOnly();
		inP2A7 = new DecimalFieldInput(txtP2A7);
		inP2A7.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				Double dCantidad = 0.0;
				if(!valor.isEmpty()) {
					dCantidad =Double.parseDouble(valor);
					if(dCantidad<=0) {
						return "La cantidad total debe ser mayor a 0";
					}
				}
				Double dP2A1 = (inP1A==null)?Double.parseDouble("0.0"):Double.parseDouble(inP1A.getValor());
				Double dP2A7 = (inP2A7==null)?Double.parseDouble("0.0"):Double.parseDouble(inP2A7.getValor());
				
				if(dP2A1.doubleValue() != dP2A7.doubleValue()) {

					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), (CuestionarioContext) getActivity());
					d.setTitle("Actualizar cantidad?");
					d.setMensaje("La cantidad total = "+inP2A7.getValor()+", no coincide con la cantidad declarada en P1 = "+inP1A.getValor()+ " ,desea cambiarlo?");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}
						@Override
						public void onCancelar() throws Exception {
						}
						@Override
						public boolean onAceptar() throws Exception {
							
							inP1A.setValor(inP2A7.getValor());
							return true;
						}
						});
					d.show();
					return "";
				}
				return null;
			}
		})
		;
		f.agregar("P21002M", inP2A7);
		gP1.agregar(inP2A7);
		
		//P2C7
		txtP2C7 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420).readOnly();
		inP2C7 = new IntegerFieldInput(txtP2C7);

		inP2C7.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				Double dCantidad = 0.0;
				if(!valor.isEmpty()) {
					dCantidad =Double.parseDouble(valor);
					if(dCantidad<=0) {
						return "El valor total debe ser mayor a 0";
					}
				}
				return null;
			}
		});
		f.agregar("P21002N", inP2C7);
		gP1.agregar(inP2C7);

		///////////
		/*botoncantTotal = new ButtonComponent(getActivity());
		botoncantTotal.setText("+");
		botoncantTotal.setSize(60, altoComponente);
		botoncantTotal.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirCantTotalDialog(inP1A);
			}
		});*/
		//otro
		//Otro
		txtOtro = new TextField(getActivity()).size(altoComponente, 180).soloTexto();
		txtOtro.setHint("Especifique");
		inOtro = new TextFieldInput(txtOtro);
		//
		botonVenta = new ButtonComponent(getActivity());
		botonVenta.setText("+");
		botonVenta.setSize(60, altoComponente);
		botonVenta.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirDestinoDialog(1, inP2A1,inP2B1,inP2C1);
			}
		});
		//
		botonConsumo = new ButtonComponent(getActivity());
		botonConsumo.setText("+");
		botonConsumo.setSize(60, altoComponente);
		botonConsumo.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirDestinoDialog(2, inP2A3,inP2B3,inP2C3);
			}
		});
		//
		botonOtros = new ButtonComponent(getActivity());
		botonOtros.setText("+");
		botonOtros.setSize(60, altoComponente);
		botonOtros.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirDestinoOtrosDialog(inP2A6,inP2C6);
			}
		});
		/////
		grid1 = new GridComponentEnaho(this.getActivity(),2);
		
		grid1.agregarLabelComponent(R.string.campoena02_cap_2100p1a, altoComponente, ancho_label+5);
		grid1.addComponent(txtP1A.size(altoComponente, 300));
		
		grid1.agregarLabelComponent(R.string.campoena02_cap_2100p1b, altoComponente+25, ancho_label+5);
		grid1.addComponent(spP1B.size(altoComponente, 300));
		
		grid1.agregarLabelComponent(R.string.campoena02_cap_2100p1c, altoComponente+25, ancho_label+5);
		grid1.addComponent(txtP1C.size(altoComponente, 300));
		
		grid1.agregarLabelComponent(R.string.campoena02_cap_2100p1_especifique, altoComponente+25, 250);
		grid1.addComponent(txtOtroUnidad);	
		

		grid2 = new GridComponentEnaho(this.getActivity(),5);

		grid2.agregarLabelComponent(R.string.campoena02_cap_2100p2a0, altoComponente+10, ancho_label+70);
		grid2.agregarLabelComponent(R.string.campoena02_cap_2100p2b0, altoComponente+10, ancho_label-20);
		grid2.agregarLabelComponent(R.string.campoena02_cap_2100p2c0, altoComponente+25, ancho_label-20);
		grid2.agregarLabelComponent(R.string.campoena02_cap_2100p2d0, altoComponente+10, ancho_label-20);
		grid2.agregarLabelComponent(0, altoComponente+10, 20);
		
		grid2.agregarLabelComponent(R.string.campoena02_cap_2100p2a1, altoComponente, ancho_label+70);
		grid2.addComponent(txtP2A1.size(altoComponente, 77));
		grid2.addComponent(txtP2B1.size(altoComponente, 77));
		grid2.addComponent(txtP2C1.size(altoComponente, 77));
		grid2.addComponent(botonVenta);
		
		grid2.agregarLabelComponent(R.string.campoena02_cap_2100p2a2, altoComponente+10, ancho_label+70);
		grid2.addComponent(txtP2A2.size(altoComponente, 77));
		grid2.agregarLabelComponent(0, altoComponente, ancho_label-20);
		grid2.addComponent(txtP2C2.size(altoComponente, 79));
		grid2.agregarLabelComponent(0, altoComponente, 77);
		
		grid2.agregarLabelComponent(R.string.campoena02_cap_2100p2a3, altoComponente+10, ancho_label+70);
		grid2.addComponent(txtP2A3.size(altoComponente, 77));
		grid2.addComponent(txtP2B3.size(altoComponente, 77));
		grid2.addComponent(txtP2C3.size(altoComponente, 77));
		grid2.addComponent(botonConsumo);
		
		grid2.agregarLabelComponent(R.string.campoena02_cap_2100p2a4, altoComponente+10, ancho_label+70);
		grid2.addComponent(txtP2A4.size(altoComponente, 77));
		grid2.agregarLabelComponent(0, altoComponente, ancho_label-20);
		grid2.addComponent(txtP2C4.size(altoComponente, 77));
		grid2.agregarLabelComponent(0, altoComponente, 20);
		
		grid2.agregarLabelComponent(R.string.campoena02_cap_2100p2a5, altoComponente+10, ancho_label+70);
		grid2.addComponent(txtP2A5.size(altoComponente, 77));
		grid2.agregarLabelComponent(0, altoComponente, ancho_label-20);
		grid2.addComponent(txtP2C5.size(altoComponente, 77));
		grid2.agregarLabelComponent(0, altoComponente, 20);
		
		grid2.agregarLabelComponent(R.string.campoena02_cap_2100p2a6, altoComponente+10, ancho_label+5);
		
		
		/*LabelComponent lbl = new LabelComponent(getActivity());
		lbl.size(altoComponente+8, 90);
		lbl.textSize(20).negrita();
		lbl.setText(R.string.campoena02_cap_2100p2a6);
		LinearLayout ly = createLy(LinearLayout.HORIZONTAL, Gravity.LEFT, lbl, txtOtro);
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		ly.setLayoutParams(params);
		grid2.addComponent(ly);*/
		
		
		grid2.addComponent(txtP2A6.size(altoComponente, 77));
		grid2.agregarLabelComponent(0, altoComponente, ancho_label-20);
		grid2.addComponent(txtP2C6.size(altoComponente, 77));
		grid2.addComponent(botonOtros);
		
		grid2.agregarLabelComponent(R.string.campoena02_cap_2100p2a7, altoComponente+10, ancho_label+70);
		grid2.addComponent(txtP2A7.size(altoComponente, 77));
		grid2.agregarLabelComponent(0, altoComponente, ancho_label-20);
		grid2.addComponent(txtP2C7.size(altoComponente, 77));
		grid2.agregarLabelComponent(0, altoComponente, 20);
		
		f.setRequeridoInicial(true);
		
	}
	
	public void abrirCantTotalDialog(Input1 input1) {

		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDialog(input1);
		dialogo.setParent(this);		
		dialogo.setTitulo("Suma la Producción");		
		dialogo.show(fm, "dialogTag");
	}
	
	public void abrirDestinoDialog(Integer pregunta, Input1 input1, Input1 input2, Input1 input3) {

		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDestinoDialog(miembro, p2100a, pregunta, input1, input2, input3);
		dialogo.setParent(this);
		dialogo.setTitulo("Calcular");
		dialogo.show(fm, "dialogTag");
	}
	
	public void abrirDestinoOtrosDialog(Input1 input1, Input1 input2) {

		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDestinoOtrosDialog(input1, input2);
		dialogo.setParent(this);
		dialogo.setTitulo("Otros");
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentWithoutXML crearDialog(Input1 input1) {
		Cap2100P1SumaDialog d = new Cap2100P1SumaDialog((AbstractCap2100ProdDialog)this,input1);
	    return d;
	}
	
	protected DialogFragmentComponentWithoutXML crearDestinoDialog(Cap200Entity miembro, String codProd, Integer pregunta, Input1 input1, Input1 input2, Input1 input3) {
		Cap2100P2SumaDialog d = new Cap2100P2SumaDialog((AbstractCap2100ProdDialog)this, miembro, codProd, pregunta, input1,input2,input3);
	    return d;
	}
	
	protected DialogFragmentComponentWithoutXML crearDestinoOtrosDialog(Input1 input1, Input1 input2) {
		Cap2100ProdOtrosDialog d = new Cap2100ProdOtrosDialog((AbstractCap2100ProdDialog)this,input1,input2);
		d.setP2100A(p2100a);
	    return d;
	}

	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		
		((AbstractCap2100Fragment)getParent()).cargarTabla();
		super.onCerrar();
	}
	
	
	public String getP2100A() {
		return p2100a;
	}
	
	public void setP2100A(String p2100a) {
		this.p2100a = p2100a;
	}
	
	public boolean enArray(String valor) {
		boolean retorno=false;
		String[] valores = CAMPOENA02_CAP_2100.unidad;
		for(int i=0;i<valores.length;i++) {
		   if(!(i==(valores.length-1))) {	
			if(valor.equals(valores[i])) {
			   retorno=true;
			   break;
		   } 
			}
		}
		
		return retorno;
	}
}