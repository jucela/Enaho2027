package gob.inei.enaho.fragment.enaho02.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.support.v4.app.FragmentManager;
import android.view.View;
import android.view.View.OnClickListener;

public abstract class AbstractCap2100ProdOtrosDialog
extends DialogFragmentComponentWithoutXML
{
	protected String codperso;
	protected String activid;
	protected String norden;
	protected String modulo;

	public int ancho_label = 319;
	
	protected GrupoInputImpl gP1;
	protected GridComponentEnaho grid1;

	@FieldAnnotation(orderIndex=1)
	public DecimalField txtP2A1;
	public DecimalFieldInput inP2A1;
	
	@FieldAnnotation(orderIndex=2)
	public IntegerField txtP2C1;
	public Input1 inP2C1;

	@FieldAnnotation(orderIndex=3)
	public DecimalField txtP2A2;
	public DecimalFieldInput inP2A2;
	
	@FieldAnnotation(orderIndex=4)
	public IntegerField txtP2C2;
	public Input1 inP2C2;
	
	@FieldAnnotation(orderIndex=5)
	public DecimalField txtP2A3;
	public DecimalFieldInput inP2A3;
	
	@FieldAnnotation(orderIndex=6)
	public IntegerField txtP2C3;
	public Input1 inP2C3;
	
	@FieldAnnotation(orderIndex=7)
	public DecimalField txtP2A4;
	public DecimalFieldInput inP2A4;
	
	@FieldAnnotation(orderIndex=8)
	public IntegerField txtP2C4;
	public Input1 inP2C4;
	
	@FieldAnnotation(orderIndex=9)
	public DecimalField txtP2A5;
	public DecimalFieldInput inP2A5;
	
	@FieldAnnotation(orderIndex=10)
	public IntegerField txtP2C5;
	public Input1 inP2C5;
	
	@FieldAnnotation(orderIndex=11)
	public DecimalField txtP2A7;
	public DecimalFieldInput inP2A7;
	
	@FieldAnnotation(orderIndex=12)
	public IntegerField txtP2C7;
	public Input1 inP2C7;
	
	/*public TextField txtOtro;
	public TextFieldInput inOtro;*/

	public Formulario f;
	public Hogar hogar;
	public Cap200Entity miembro;

	public ButtonComponent botonAlimentoAnimales;
	public ButtonComponent botonPagoEspeciePeon;
	public ButtonComponent botonPagoEspecieTierra;
	public ButtonComponent botonRegalo;
	public ButtonComponent botonOtros;
	
	public Input1 inExterno1;
	public Input1 inExterno2;
	
	public String p2100a;

	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	public AbstractCap2100ProdOtrosDialog(AbstractCap2100ProdDialog fragmento,Input1 inex1, Input1 inex2) {
		
		this.setParent(fragmento);
		this.inExterno1 = inex1;
		this.inExterno2 = inex2;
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
				//enaho02Service.guardarOtrosProducto(miembro, "2100", p2100a, inOtro.getValor());
				enaho02Service.guardarCap2100(reg);
			}
		});

		gP1 = new GrupoInputImpl(null);
		gP1 = new GrupoInputImpl(null);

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
				
				Double dP2A1,dP2A2,dP2A3,dP2A4,dP2A5;
				int iP2C1,iP2C2,iP2C3,iP2C4,iP2C5;
				
				Double totalCantidad = 0.0;
				int totalvalor = 0;
				
				if((!P2A1.isEmpty() && !P2C1.isEmpty()) || (!P2A1.equals("") && !P2C1.equals(""))) {
					dP2A1 = Double.parseDouble(P2A1);
					iP2C1 = StringUtil.StringtoInt(P2C1);
					
					if (dP2A1==0 && iP2C1>0) {
						inP2C1.setValor("0");
					}else {
						totalCantidad = totalCantidad+dP2A1;
						totalvalor    = totalvalor+iP2C1;
					}
					
				}
				
				if((!P2A1.isEmpty() && !P2A1.equals("") && ( P2C1.equals("") || P2C1.isEmpty()))) {
					dP2A1 = Double.parseDouble(P2A1);
					
					if (dP2A1==0) {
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
					}else {
						totalCantidad = totalCantidad+dP2A3;
						totalvalor    = totalvalor+iP2C3;
					}
				}
				
				if((!P2A3.isEmpty() && !P2A3.equals("") && ( P2C3.equals("") || P2C3.isEmpty()))) {
					dP2A3 = Double.parseDouble(P2A3);
					
					if (dP2A3==0) {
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
						//inOtro.setValor("");
						inP2C5.setValor("0");
					}else {
						totalCantidad = totalCantidad+dP2A5;
						totalvalor    = totalvalor+iP2C5;
					}
				}
				
				if((!P2A5.isEmpty() && !P2A5.equals("") && ( P2C5.equals("") || P2C5.isEmpty()))) {
					dP2A5 = Double.parseDouble(P2A5);
					
					if (dP2A5==0) {
						//inOtro.setValor("");
						inP2C5.setValor("0");
					}
				}
				
				inP2A7.setValor(String.valueOf(totalCantidad));
				inP2C7.setValor(String.valueOf(totalvalor));

				  
			}
		};

		//P2A1
		txtP2A1 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A1 = new DecimalFieldInput(txtP2A1);

		inP2A1.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002K1", inP2A1);
		gP1.agregar(inP2A1);
		
		//P2C1
		txtP2C1 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C1 = new IntegerFieldInput(txtP2C1)
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002L1", inP2C1);
		gP1.agregar(inP2C1);
		
		//P2A2
		txtP2A2 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A2 = new DecimalFieldInput(txtP2A2);
		inP2A2.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002K2", inP2A2);
		gP1.agregar(inP2A2);
		
		//P2C2
		txtP2C2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C2 = new IntegerFieldInput(txtP2C2)
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002L2", inP2C2);
		gP1.agregar(inP2C2);
		
		//P2A3
		txtP2A3 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A3 = new DecimalFieldInput(txtP2A3);
		inP2A3.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002K3", inP2A3);
		gP1.agregar(inP2A3);
		
		//P2C3
		txtP2C3 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C3 = new IntegerFieldInput(txtP2C3)
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002L3", inP2C3);
		gP1.agregar(inP2C3);
		
		//P2A4
		txtP2A4 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A4 = new DecimalFieldInput(txtP2A4);
		inP2A4
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002K4", inP2A4);
		gP1.agregar(inP2A4);
		
		//P2C4
		txtP2C4 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C4 = new IntegerFieldInput(txtP2C4)
		.setOnCambioTextoListener(listener)
		;
		f.agregar("P21002L4", inP2C4);
		gP1.agregar(inP2C4);
		
		//P2A5
		txtP2A5 = new DecimalField(this.getActivity()).size(altoComponente, 1000).numeric(8, 2);
		inP2A5 = new DecimalFieldInput(txtP2A5);
		inP2A5
		.setOnCambioTextoListener(listener);
		/*inP2A5.addRestriccionInmediata(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				
				String txtotro = inOtro==null?"":inOtro.getValor();
				String msj = "Especifique";
				
				if(!valor.equals("0") && txtotro.equals("")) {
					return msj;
				}
				return null;
			}
		});*/
		
		f.agregar("P21002K5", inP2A5);
		gP1.agregar(inP2A4);
		
		//P2C5
		txtP2C5 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 420);
		inP2C5 = new IntegerFieldInput(txtP2C5)
		.setOnCambioTextoListener(listener);
		f.agregar("P21002L5", inP2C5);
		gP1.agregar(inP2C5);
		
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
				return null;
			}
		});

		f.agregar("P21002K", inP2A7);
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
		f.agregar("P21002L", inP2C7);
		gP1.agregar(inP2C7);
		//Otro
		/*txtOtro = new TextField(getActivity()).size(altoComponente, 180).soloTexto();
		txtOtro.setHint("Especifique");
		inOtro = new TextFieldInput(txtOtro);*/
		///////////
		botonAlimentoAnimales = new ButtonComponent(getActivity());
		botonAlimentoAnimales.setText("+");
		botonAlimentoAnimales.setSize(60, altoComponente);
		botonAlimentoAnimales.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirDestinoDialog(3, inP2A1,inP2C1);
			}
		});
		//
		botonPagoEspeciePeon = new ButtonComponent(getActivity());
		botonPagoEspeciePeon.setText("+");
		botonPagoEspeciePeon.setSize(60, altoComponente);
		botonPagoEspeciePeon.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirDestinoDialog(4, inP2A2,inP2C2);
			}
		});
		//
		botonPagoEspecieTierra = new ButtonComponent(getActivity());
		botonPagoEspecieTierra.setText("+");
		botonPagoEspecieTierra.setSize(60, altoComponente);
		botonPagoEspecieTierra.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirDestinoDialog(5, inP2A3,inP2C3);
			}
		});		
		//
		botonRegalo = new ButtonComponent(getActivity());
		botonRegalo.setText("+");
		botonRegalo.setSize(60, altoComponente);
		botonRegalo.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				abrirDestinoDialog(6, inP2A4,inP2C4);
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
				abrirDestinoDialog(7, inP2A5,inP2C5);
			}
		});

		grid1 = new GridComponentEnaho(this.getActivity(),4);

		grid1.agregarLabelComponent(R.string.campoena02_cap_2100p2a0, altoComponente, ancho_label);
		grid1.agregarLabelComponent(R.string.campoena02_cap_2100p2b0, altoComponente, ancho_label-135);
		grid1.agregarLabelComponent(R.string.campoena02_cap_2100p2d0, altoComponente, ancho_label-135);
		grid1.agregarLabelComponent(0, altoComponente+10, 20);
		
		grid1.agregarLabelComponent(R.string.campoena02_cap_2100p2_otros_1, altoComponente+4, ancho_label);
		grid1.addComponent(txtP2A1.size(altoComponente, 95));
		grid1.addComponent(txtP2C1.size(altoComponente, 95));
		grid1.addComponent(botonAlimentoAnimales);
		
		grid1.agregarLabelComponent(R.string.campoena02_cap_2100p2_otros_2, altoComponente+12, ancho_label);
		grid1.addComponent(txtP2A2.size(altoComponente, 95));
		grid1.addComponent(txtP2C2.size(altoComponente, 95));
		grid1.addComponent(botonPagoEspeciePeon);
		
		grid1.agregarLabelComponent(R.string.campoena02_cap_2100p2_otros_3, altoComponente+12, ancho_label);
		grid1.addComponent(txtP2A3.size(altoComponente, 95));
		grid1.addComponent(txtP2C3.size(altoComponente, 95));
		grid1.addComponent(botonPagoEspecieTierra);
		
		grid1.agregarLabelComponent(R.string.campoena02_cap_2100p2_otros_4, altoComponente+12, ancho_label);
		grid1.addComponent(txtP2A4.size(altoComponente, 95));
		grid1.addComponent(txtP2C4.size(altoComponente, 95));
		grid1.addComponent(botonRegalo);

		/*LabelComponent lbl = new LabelComponent(getActivity());
		lbl.size(altoComponente+8, 90);
		lbl.textSize(20).negrita();
		lbl.setText(R.string.campoena02_cap_2100p2_otros_5);
		LinearLayout ly = createLy(LinearLayout.HORIZONTAL, Gravity.LEFT, lbl, txtOtro);
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		ly.setLayoutParams(params);
		grid1.addComponent(ly);*/
		grid1.agregarLabelComponent(R.string.campoena02_cap_2100p2_otros_5, altoComponente+12, ancho_label);
		grid1.addComponent(txtP2A5.size(altoComponente, 95));
		grid1.addComponent(txtP2C5.size(altoComponente, 95));
		grid1.addComponent(botonOtros);
		
		grid1.agregarLabelComponent(R.string.campoena02_cap_2100p2a7, altoComponente+4, ancho_label);
		grid1.addComponent(txtP2A7.size(altoComponente, 95));
		grid1.addComponent(txtP2C7.size(altoComponente, 95));
		grid1.agregarLabelComponent(0, altoComponente, 20);
		
		f.setRequeridoInicial(true);
		
	}
	
	public void abrirDestinoDialog(Integer pregunta, Input1 input1, Input1 input2) {

		FragmentManager fm = getFragmentManager();
		
		DialogFragmentComponentWithoutXML dialogo = crearDestinoDialog(miembro, p2100a, pregunta, input1, input2);
		dialogo.setParent(this);
		dialogo.setTitulo("Calcular");
		dialogo.show(fm, "dialogTag");
	}
	
	
	protected DialogFragmentComponentWithoutXML crearDestinoDialog(Cap200Entity miembro, String codProd, Integer pregunta, Input1 input1, Input1 input2) {
		Cap2100P2OtrosSumaDialog d = new Cap2100P2OtrosSumaDialog((AbstractCap2100ProdOtrosDialog)this, miembro, codProd, pregunta, input1,input2);
	    return d;
	}

	@Override
	protected boolean onAceptar() throws Exception {
		String sP2A7 = ((inP2A7.getValor()==null || inP2A7.getValor().equals(""))?"0":inP2A7.getValor());
		String sP2C7 = ((inP2C7.getValor()==null || inP2A7.getValor().equals(""))?"0":inP2C7.getValor());
		
		double iP2A7 = Double.parseDouble(sP2A7);
		int iP2C7 = StringUtil.StringtoInt(sP2C7);
		if (iP2A7>0) {
			inExterno1.setValor(""+inP2A7.getValor());
		}
		if (iP2C7>0) {
			inExterno2.setValor(""+inP2C7.getValor());
		}
		
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		
		super.onCerrar();
	}
	
	
	public String getP2100A() {
		return p2100a;
	}
	
	public void setP2100A(String p2100a) {
		this.p2100a = p2100a;
	}
}