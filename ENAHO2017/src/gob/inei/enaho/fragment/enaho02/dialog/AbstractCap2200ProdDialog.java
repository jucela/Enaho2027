package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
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
import gob.inei.enaho.fragment.enaho02.AbstractCap2200Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2200;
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
import android.view.Gravity;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;

public abstract class AbstractCap2200ProdDialog
extends DialogFragmentComponentWithoutXML
{
	protected String codperso;
	protected String activid;
	protected String norden;
	protected String modulo;

	public int ancho_label = 150;
	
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

	@FieldAnnotation(orderIndex=3)
	public DecimalField txtP1C;
	protected DecimalFieldInput inP1C;
	
	public TextField txtOtroUnidad;
	public TextFieldInput inOtroUnidad;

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
	public DecimalField txtP2B2;
	public DecimalFieldInput inP2B2;
	
	@FieldAnnotation(orderIndex=9)
	public IntegerField txtP2C2;
	public Input1 inP2C2;
	
	@FieldAnnotation(orderIndex=10)
	public DecimalField txtP2A3;
	public DecimalFieldInput inP2A3;
	
	@FieldAnnotation(orderIndex=11)
	public IntegerField txtP2C3;
	public Input1 inP2C3;
	
	@FieldAnnotation(orderIndex=12)
	public DecimalField txtP2A4;
	public DecimalFieldInput inP2A4;
	
	@FieldAnnotation(orderIndex=13)
	public IntegerField txtP2C4;
	public Input1 inP2C4;
	
	public TextField txtOtro;
	public TextFieldInput inOtro;

	public Formulario f;
	public Hogar hogar;
	public Cap200Entity miembro;

	public ButtonComponent botonVenta;
	
	public String p2200a;

	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	public AbstractCap2200ProdDialog(AbstractCap2200Fragment fragmento) {
		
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
				reg.agregar("P2200A", p2200a);
				reg.agregar("COMPLETO", "1");
				
				if(inP1B.getValor().equals("Otro")) {
					/*RegistroImpl r = new RegistroImpl();
					r.agregar("P26001B",inOtro.getValor());
					*/
					reg.getValor("P22001B").setObjeto(inOtroUnidad.getValor());
				}
				
				enaho02Service.guardarOtrosProducto(miembro, "2200", p2200a, inOtro.getValor());
				enaho02Service.guardarCap2200(reg);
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
				
				Double dP2A1,dP2A2,dP2A3;
				int iP2C1,iP2C2,iP2C3;
				
				Double totalCantidad = 0.0;
				int totalvalor = 0;
				
				if((!P2A1.isEmpty() && !P2C1.isEmpty()) || (!P2A1.equals("") && !P2C1.equals(""))) {
					dP2A1 = Double.parseDouble(P2A1);
					iP2C1 = StringUtil.StringtoInt(P2C1);
					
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
						inP2B2.setValor("0");
						inP2C2.setValor("0");
					}else {
						totalCantidad = totalCantidad+dP2A2;
						totalvalor    = totalvalor+iP2C2;
					}
				}
				
				if((!P2A2.isEmpty() && !P2A2.equals("") && ( P2C2.equals("") || P2C2.isEmpty()))) {
					dP2A2 = Double.parseDouble(P2A2);
					
					if (dP2A2==0) {
						inP2B2.setValor("0");
						inP2C2.setValor("0");
					}
				}
				
				if((!P2A3.isEmpty() && !P2C3.isEmpty()) || (!P2A3.equals("") && !P2C3.equals(""))) {
					dP2A3 = Double.parseDouble(P2A3);
					iP2C3 = StringUtil.StringtoInt(P2C3);
					
					if (dP2A3==0 && iP2C3>0) {
						inP2C3.setValor("0");
						inOtro.setValor("");
					}else {
						totalCantidad = totalCantidad+dP2A3;
						totalvalor    = totalvalor+iP2C3;
					}
				}
				
				if((!P2A3.isEmpty() && !P2A3.equals("") && ( P2C3.equals("") || P2C3.isEmpty()))) {
					dP2A3 = Double.parseDouble(P2A3);
					
					if (dP2A3==0) {
						inP2C3.setValor("0");
						inOtro.setValor("");
					}
				}
				
				inP2A4.setValor(String.valueOf(totalCantidad));
				inP2C4.setValor(String.valueOf(totalvalor));
				  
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
					if (dP2A1>0 && dP2B1>0 ) {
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
				
				String P2A2 = inP2A2.getValor();  if(P2A2==null) P2A2="";
				String P2B2 = inP2B2.getValor();  if(P2B2==null) P2B2="";
				
				Double dP2A2, dP2B2;
				
				if((!P2A2.isEmpty() && !P2B2.isEmpty() && !P2A2.equals("") && !P2B2.equals(""))) {
					dP2A2 = Double.parseDouble(P2A2);
					dP2B2 = Double.parseDouble(P2B2);
					if (dP2A2>0 && dP2B2>0) {
						int valTotalVenta = (int) Math.round(dP2A2*dP2B2);
						String svalTotalVenta = String.valueOf(valTotalVenta);
						inP2C2.setValor(svalTotalVenta);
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
					if (dP2A1>0 && dP2B1>0 ) {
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
				
				String P2A2 = inP2A2.getValor();  if(P2A2==null) P2A2="";
				String P2B2 = inP2B2.getValor();  if(P2B2==null) P2B2="";
				
				Double dP2A2, dP2B2;
				
				if((!P2A2.isEmpty() && !P2B2.isEmpty() && !P2A2.equals("") && !P2B2.equals(""))) {
					dP2A2 = Double.parseDouble(P2A2);
					dP2B2 = Double.parseDouble(P2B2);
					if (dP2A2==0) {
						inP2B2.setValor("0");
					}else {
						int valTotalVenta = (int) Math.round(dP2A2*dP2B2);
						String svalTotalVenta = String.valueOf(valTotalVenta);
						inP2C2.setValor(svalTotalVenta);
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
				Double dCantidad = 0.0;
				if(!valor.isEmpty()) {
					dCantidad =Double.parseDouble(valor);
					if(dCantidad<=0) {
						return "La cantidad debe ser mayor a 0";
					}
				}								
				return null;
			}
		})
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P22001A", inP1A);
		gP1.agregar(inP1A);
		//P1B
		spP1B = new SpinnerField(getActivity()).size(altoComponente+8, 350);
		inP1B = new SpinnerFieldInput(spP1B);
		inP1B.setMostrarSoloEtiqueta();
		String[] valores = CAMPOENA02_CAP_2200.unidad;
		
		for(int i=0;i<valores.length;i++) {
		inP1B.agregar(valores[i], valores[i]);
		}
		
		inP1B.setRequerido(true);
		f.agregar("P22001B", inP1B);
		
		inP1B.setOnCambioValorListener(new OnCambioValor1Listener() {
			
			@Override
			public void onCambioValor(String valor) throws Exception {
				// TODO Auto-generated method stub
				if(!valor.isEmpty()) {
					if(valor.equalsIgnoreCase("Otro")){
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
		f.agregar("P22001C", inP1C);
		gP1.agregar(inP1C);

		//P2A1
		txtP2A1 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A1 = new DecimalFieldInput(txtP2A1);
		inP2A1
		.setOnCambioTextoListener(listener4);
		f.agregar("P22002A", inP2A1);
		gP1.agregar(inP2A1);
		
		//P2B1
		txtP2B1 = new  DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2B1 = new DecimalFieldInput(txtP2B1);
		inP2B1.setOnCambioTextoListener(listener2);
		f.agregar("P22002A1", inP2B1);
		gP1.agregar(inP2B1);
		
		//P2C1
		txtP2C1 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C1 = new IntegerFieldInput(txtP2C1)
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P22002B", inP2C1);
		gP1.agregar(inP2C1);

		
		//P2A2
		txtP2A2 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A2 = new DecimalFieldInput(txtP2A2);
		inP2A2
		.setOnCambioTextoListener(listener5)
		;
		f.agregar("P22002C", inP2A2);
		gP1.agregar(inP2A2);
		
		//P2B2
		txtP2B2 = new  DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2B2 = new DecimalFieldInput(txtP2B2);
		inP2B2.setOnCambioTextoListener(listener3);
		f.agregar("P22002C1", inP2B2);
		gP1.agregar(inP2B2);
		
		//P2C2
		txtP2C2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C2 = new IntegerFieldInput(txtP2C2)
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P22002D", inP2C2);
		gP1.agregar(inP2C2);

		
		//P2A3
		txtP2A3 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A3 = new DecimalFieldInput(txtP2A3);

		inP2A3.setOnCambioTextoListener(listener)
		;
		f.agregar("P22002E", inP2A3);
		gP1.agregar(inP2A3);
		
		//P2C6
		txtP2C3 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C3 = new IntegerFieldInput(txtP2C3)
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P22002F", inP2C3);
		gP1.agregar(inP2C3);
		
		//P2A7
		txtP2A4 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2).readOnly();
		inP2A4 = new DecimalFieldInput(txtP2A4);
		inP2A4.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				Double dCantidad = 0.0;
				if(!valor.isEmpty()) {
					dCantidad =Double.parseDouble(valor);
					if(dCantidad<=0) {
						return "La cantidad debe ser mayor a 0";
					}
				}								
				return null;
			}
		})
		;
		f.agregar("P22002G", inP2A4);
		gP1.agregar(inP2A4);
		
		//P2C7
		txtP2C4 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420).readOnly();
		inP2C4 = new IntegerFieldInput(txtP2C4)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int cantidad = StringUtil.StringtoInt(valor);
				
				if(!valor.isEmpty()) {
					if(cantidad<=0) {
						return "La cantidad debe ser mayor a 0";
					}
				}
				
				Double dP2A4 = (inP2A4==null)?Double.parseDouble("0.0"):Double.parseDouble(inP2A4.getValor());
				Double dP1A = (inP1A==null)?Double.parseDouble("0.0"):Double.parseDouble(inP1A.getValor());
				
				if(dP2A4.doubleValue() != dP1A.doubleValue()) {
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), (CuestionarioContext) getActivity());
					d.setTitle("Actualizar cantidad?");
					d.setMensaje("La cantidad total = "+inP2A4.getValor()+", no coincide con la cantidad declarada en P1 = "+inP1A.getValor()+ " ,desea cambiarlo?");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}
						@Override
						public void onCancelar() throws Exception {
						}
						@Override
						public boolean onAceptar() throws Exception {
							
							inP1A.setValor(inP2A4.getValor());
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
		f.agregar("P22002H", inP2C4);
		gP1.agregar(inP2C4);
		//Otro
		txtOtro = new TextField(getActivity()).size(altoComponente, 137).soloTexto();
		txtOtro.setHint("Especifique");
		inOtro = new TextFieldInput(txtOtro);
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
		/////
		grid1 = new GridComponentEnaho(this.getActivity(),2);
		
		grid1.agregarLabelComponent(R.string.campoena02_cap_2200p1a, altoComponente, ancho_label+5);
		grid1.addComponent(txtP1A.size(altoComponente, 300));
		//grid1.addComponent(botoncantTotal);
		grid1.agregarLabelComponent(R.string.campoena02_cap_2200p1b, altoComponente+25, ancho_label+5);
		grid1.addComponent(spP1B.size(altoComponente, 300));
		
		grid1.agregarLabelComponent(R.string.campoena02_cap_2200p1c, altoComponente+25, ancho_label+5);
		grid1.addComponent(txtP1C.size(altoComponente, 300));
		
		grid1.agregarLabelComponent(R.string.campoena02_cap_2200p1_especifique, altoComponente+25, 250);
		grid1.addComponent(txtOtroUnidad);	

		grid2 = new GridComponentEnaho(this.getActivity(),5);

		grid2.agregarLabelComponent(R.string.campoena02_cap_2200p2a0, altoComponente+10, ancho_label+85);
		grid2.agregarLabelComponent(R.string.campoena02_cap_2200p2b0, altoComponente+10, ancho_label-2);
		grid2.agregarLabelComponent(R.string.campoena02_cap_2200p2c0, altoComponente+25, ancho_label-2);
		grid2.agregarLabelComponent(R.string.campoena02_cap_2200p2d0, altoComponente+10, ancho_label-2);
		grid2.agregarLabelComponent(0, altoComponente+10, 50);
		
		grid2.agregarLabelComponent(R.string.campoena02_cap_2200p2a1, altoComponente, ancho_label+85);
		grid2.addComponent(txtP2A1.size(altoComponente, 95));
		grid2.addComponent(txtP2B1.size(altoComponente, 95));
		grid2.addComponent(txtP2C1.size(altoComponente, 95));
		grid2.addComponent(botonVenta);
		
		grid2.agregarLabelComponent(R.string.campoena02_cap_2200p2a3, altoComponente+25, ancho_label+85);
		grid2.addComponent(txtP2A2.size(altoComponente, 95));
		grid2.addComponent(txtP2B2.size(altoComponente, 95));
		grid2.addComponent(txtP2C2.size(altoComponente, 95));
		grid2.agregarLabelComponent(0, altoComponente, 20);
		
		//grid2.agregarLabelComponent(R.string.campoena02_cap_2200p2a6, altoComponente+10, ancho_label+5);
		
		LabelComponent lbl = new LabelComponent(getActivity());
		lbl.size(altoComponente, 90);
		lbl.textSize(20).negrita();
		lbl.setText(R.string.campoena02_cap_2200p2a6);
		LinearLayout ly = createLy(LinearLayout.HORIZONTAL, Gravity.LEFT, lbl, txtOtro);
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		ly.setLayoutParams(params);
		grid2.addComponent(ly);

		grid2.addComponent(txtP2A3.size(altoComponente, 95));
		grid2.agregarLabelComponent(0, altoComponente, ancho_label);
		grid2.addComponent(txtP2C3.size(altoComponente, 95));
		grid2.agregarLabelComponent(0, altoComponente, 20);
		
		grid2.agregarLabelComponent(R.string.campoena02_cap_2200p2a7, altoComponente+10, ancho_label+85);
		grid2.addComponent(txtP2A4.size(altoComponente, 95));
		grid2.agregarLabelComponent(0, altoComponente, ancho_label);
		grid2.addComponent(txtP2C4.size(altoComponente, 95));
		grid2.agregarLabelComponent(0, altoComponente, 20);
		
	}
	
	public void abrirCantTotalDialog(Input1 input1) {

		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDialog(input1);
		dialogo.setParent(this);		
		dialogo.setTitulo("Calcular");
		dialogo.show(fm, "dialogTag");
	}
	
	public void abrirDestinoDialog(Integer pregunta, Input1 input1, Input1 input2, Input1 input3) {

		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDestinoDialog(miembro, p2200a, pregunta, input1, input2, input3);
		dialogo.setParent(this);
		dialogo.setTitulo("Calcular");
		
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentWithoutXML crearDialog(Input1 input1) {
		Cap2200P1SumaDialog d = new Cap2200P1SumaDialog((AbstractCap2200ProdDialog)this,input1);
	    return d;
	}
	
	protected DialogFragmentComponentWithoutXML crearDestinoDialog(Cap200Entity miembro, String codProd, Integer pregunta,Input1 input1, Input1 input2, Input1 input3) {
		Cap2200P2SumaDialog d = new Cap2200P2SumaDialog((AbstractCap2200ProdDialog)this, miembro, codProd, pregunta, input1,input2, input3);
	    return d;
	}

	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((AbstractCap2200Fragment)getParent()).cargarTabla();
		super.onCerrar();
	}
	
	public String getP2200A() {
		return p2200a;
	}
	
	public void setP2200A(String p2200a) {
		this.p2200a = p2200a;
	}
	
	public boolean enArray(String valor) {
		boolean retorno=false;
		String[] valores = CAMPOENA02_CAP_2200.unidad;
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