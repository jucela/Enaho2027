package gob.inei.enaho.fragment.enaho02;

import gob.inei.dnce.annotations.FieldAnnotation;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.FechaCapituloUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.FechaCapituloInput;
import gob.inei.enaho.dnce.components.input.FechaReferenciaListener;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho02Fragment;
import gob.inei.enaho.fragment.enaho02.dialog.P2500Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA02_CAP_2500;
import gob.inei.enaho.model.entity.CAMPOENA02_FECHAVISITA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.math.BigDecimal;
import java.util.Date;

import util.StringUtil;
import util.android.form.respuesta.EditTextInput;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;

public class Cap2500Fragment_002 
extends Enaho02Fragment {
	
	private static final String FRAGMENTO = "02_2500_2";
	private RegistroImpl rlt;
	
	FechaCapituloInput inFechaCap;
	
	public Hogar hogar;
	
	GridComponentEnaho grid2500B;
	
	GridComponentEnaho grid2500;
	
	GridComponentEnaho grid25002;
	
	GridComponentEnaho grid25003;
	
	ButtonComponent btnP2500B;
	
	public TextField txtP2500A;
	public TextField txtP2500A1;
	Input1 inP2500A;
	Input1 inP2500A1;
	
	public TextField txtP2500B;
	Input1 inP2500B;
	
	@FieldAnnotation(orderIndex = 1)
	public TextField txtProducto;
	Input1 inProducto;
	
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txtP25001A;
	Input1 inP25001A;
	
	@FieldAnnotation(orderIndex = 3)
	public IntegerField txtP25001B;
	Input1 inP25001B;
	
	@FieldAnnotation(orderIndex = 4)
	public DecimalField txtP25002A1;
	Input1 inP25002A1;	
	
	@FieldAnnotation(orderIndex = 5)
	public IntegerField txtP25002A2;
	Input1 inP25002A2;
	
	@FieldAnnotation(orderIndex = 6)
	public DecimalField txtP25002B1;
	Input1 inP25002B1;	
	
	@FieldAnnotation(orderIndex = 7)
	public IntegerField txtP25002B2;
	Input1 inP25002B2;
	
	@FieldAnnotation(orderIndex = 8)
	public DecimalField txtP25002C1;
	Input1 inP25002C1;	
	
	@FieldAnnotation(orderIndex = 9)
	public IntegerField txtP25002C2;
	Input1 inP25002C2;
	
	@FieldAnnotation(orderIndex = 10)
	public DecimalField txtP25002D1;
	Input1 inP25002D1;	
	
	@FieldAnnotation(orderIndex = 11)
	public IntegerField txtP25002D2;
	Input1 inP25002D2;
	
	@FieldAnnotation(orderIndex = 12)
	public DecimalField txtP25002E1;
	Input1 inP25002E1;	
	
	@FieldAnnotation(orderIndex = 13)
	public IntegerField txtP25002E2;
	Input1 inP25002E2;
	
	public DecimalField txtP25002F1;
	Input1 inP25002F1;
	
	@FieldAnnotation(orderIndex = 14)
	public DecimalField txtP25002G1;
	Input1 inP25002G1;	
	
	@FieldAnnotation(orderIndex = 15)
	public IntegerField txtP25002G2;
	Input1 inP25002G2;
	
	@FieldAnnotation(orderIndex = 16)
	public DecimalField txtP25002H1;
	Input1 inP25002H1;	
	
	@FieldAnnotation(orderIndex = 17)
	public IntegerField txtP25002H2;
	Input1 inP25002H2;
	
	@FieldAnnotation(orderIndex = 18)
	public DecimalField txtP25002I1;
	Input1 inP25002I1;	
	
	@FieldAnnotation(orderIndex = 19)
	public IntegerField txtP25002I2;
	Input1 inP25002I2;
	
	@FieldAnnotation(orderIndex = 20)
	public DecimalField txtP25002J1;
	Input1 inP25002J1;	
	
	@FieldAnnotation(orderIndex = 21)
	public IntegerField txtP25002J2;
	Input1 inP25002J2;
	
	@FieldAnnotation(orderIndex = 22)
	public DecimalField txtP25002K1;
	Input1 inP25002K1;	
	
	@FieldAnnotation(orderIndex = 23)
	public IntegerField txtP25002K2;
	Input1 inP25002K2;
	
	@FieldAnnotation(orderIndex = 24)
	public DecimalField txtP25002L1;
	Input1 inP25002L1;	
	
	@FieldAnnotation(orderIndex = 25)
	public IntegerField txtP25002L2;
	Input1 inP25002L2;
	
	@FieldAnnotation(orderIndex = 26)
	public DecimalField txtP25002M1;
	Input1 inP25002M1;	
	
	@FieldAnnotation(orderIndex = 27)
	public IntegerField txtP25002M2;
	Input1 inP25002M2;
	
	@FieldAnnotation(orderIndex = 28)
	public DecimalField txtP25002N1;
	Input1 inP25002N1;	
	
	@FieldAnnotation(orderIndex = 29)
	public IntegerField txtP25002O1;
	Input1 inP25002O1;
	
	@FieldAnnotation(orderIndex = 30)
	public IntegerField txtP25002O2;
	Input1 inP25002O2;	
	
	@FieldAnnotation(orderIndex = 31)
	public TextField txtP25002O3;
	Input1 inP25002O3;

	public IntegerField txtP25002T;
	Input1 inP25002T;
	
	
	public String sP2500A1;
	protected Cap200Entity miembro;
	protected CAMPOENA02_CAP_2500 c2500;
	Formulario f;
	LinearLayout ly25001B;
	LinearLayout ly25002;
	
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	public ButtonComponent btnAgregar;
		
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 2500";
	}
	
	@Override
	protected void buildFields() throws Exception {
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				String c = hogar.getVivienda().getConglomerado().getCodigo();
				String v = hogar.getVivienda().getCodigo();
				String h = hogar.getCodigoString();				
				reg.agregar("CONGLOME", c);
				reg.agregar("VIVIENDA", v);
				reg.agregar("HOGAR", h);
				reg.agregar("COMPLETO", "1");
				reg.agregar("CODPERSO", miembro.p201);
				if (inP25002A1.getValor() == null || inP25002A1.isVacio()) reg.agregar("P25002A1", "0");
				if (inP25002A2.getValor() == null || inP25002A2.isVacio()) reg.agregar("P25002A2", "0");
				if (inP25002B1.getValor() == null || inP25002B1.isVacio()) reg.agregar("P25002B1", "0");
				if (inP25002B2.getValor() == null || inP25002B2.isVacio()) reg.agregar("P25002B2", "0");
				if (inP25002C1.getValor() == null || inP25002C1.isVacio()) reg.agregar("P25002C1", "0");
				if (inP25002C2.getValor() == null || inP25002C2.isVacio()) reg.agregar("P25002C2", "0");
				if (inP25002D1.getValor() == null || inP25002D1.isVacio()) reg.agregar("P25002D1", "0");
				if (inP25002D2.getValor() == null || inP25002D2.isVacio()) reg.agregar("P25002D2", "0");
				if (inP25002E1.getValor() == null || inP25002E1.isVacio()) reg.agregar("P25002E1", "0");
				if (inP25002E2.getValor() == null || inP25002E2.isVacio()) reg.agregar("P25002E2", "0");
				
				if (inP25002G1.getValor() == null || inP25002G1.isVacio()) reg.agregar("P25002G1", "0");
				if (inP25002G2.getValor() == null || inP25002G2.isVacio()) reg.agregar("P25002G2", "0");
				if (inP25002H1.getValor() == null || inP25002H1.isVacio()) reg.agregar("P25002H1", "0");
				if (inP25002H2.getValor() == null || inP25002H2.isVacio()) reg.agregar("P25002H2", "0");
				if (inP25002I1.getValor() == null || inP25002I1.isVacio()) reg.agregar("P25002I1", "0");
				if (inP25002I2.getValor() == null || inP25002I2.isVacio()) reg.agregar("P25002I2", "0");
				if (inP25002J1.getValor() == null || inP25002J1.isVacio()) reg.agregar("P25002J1", "0");
				if (inP25002J2.getValor() == null || inP25002J2.isVacio()) reg.agregar("P25002J2", "0");
				if (inP25002K1.getValor() == null || inP25002K1.isVacio()) reg.agregar("P25002K1", "0");
				if (inP25002K2.getValor() == null || inP25002K2.isVacio()) reg.agregar("P25002K2", "0");
				if (inP25002L1.getValor() == null || inP25002L1.isVacio()) reg.agregar("P25002L1", "0");
				if (inP25002L2.getValor() == null || inP25002L2.isVacio()) reg.agregar("P25002L2", "0");
				if (inP25002M1.getValor() == null || inP25002M1.isVacio()) reg.agregar("P25002M1", "0");
				if (inP25002M2.getValor() == null || inP25002M2.isVacio()) reg.agregar("P25002M2", "0");
				enaho02Service.guardarCap2500(reg);	
				
				enaho02Service.guardarFechaVisita(miembro,inFechaCap.getValor());
				
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		OnCambioValor1Listener listener = new OnCambioValor1Listener() {			
			@Override			
			public void onCambioValor(String valor) throws Exception {							
				Double n25002A1=0d,n25002B1=0d,n25002C1=0d,n25002D1=0d,n25002E1=0d;
				if (inP25002A1.getValor() != null && !inP25002A1.isVacio()) n25002A1 = Double.valueOf(inP25002A1.getValor());
				if (inP25002B1.getValor() != null && !inP25002B1.isVacio()) n25002B1 = Double.valueOf(inP25002B1.getValor());
				if (inP25002C1.getValor() != null && !inP25002C1.isVacio()) n25002C1 = Double.valueOf(inP25002C1.getValor());
				if (inP25002D1.getValor() != null && !inP25002D1.isVacio()) n25002D1 = Double.valueOf(inP25002D1.getValor());
				if (inP25002E1.getValor() != null && !inP25002E1.isVacio()) n25002E1 = Double.valueOf(inP25002E1.getValor());
				String val = String.valueOf((Double)(n25002A1+n25002B1+n25002C1+n25002D1+n25002E1));
				inP25002F1.setValor(val);
				
				Integer n25002B2=0,n25002D2=0;
				if (inP25002B2.getValor() != null && !inP25002B2.isVacio()) n25002B2 = Integer.valueOf(inP25002B2.getValor());				
				if (inP25002D2.getValor() != null && !inP25002D2.isVacio()) n25002D2 = Integer.valueOf(inP25002D2.getValor());
			    String val2 = String.valueOf((int)(n25002B2+n25002D2));
				inP25002O2.setValor(val2);
				
				Integer n25002O1=0,n25002O2=0;
				if (inP25002O1.getValor() != null && !inP25002O1.isVacio()) n25002O1 = Integer.valueOf(inP25002O1.getValor());				
				if (inP25002O2.getValor() != null && !inP25002O2.isVacio()) n25002O2 = Integer.valueOf(inP25002O2.getValor());
				String val4 = String.valueOf((int)(n25002O1-n25002O2));
				inP25002O3.setValor(val4);				    
			}
		};
		
		OnCambioValor1Listener listener2 = new OnCambioValor1Listener() {			
			@Override			
			public void onCambioValor(String valor) throws Exception {							
				Double n25002G1=0d,n25002H1=0d,n25002I1=0d,n25002J1=0d,n25002K1=0d,n25002L1=0d,n25002M1=0d;
				if (inP25002G1.getValor() != null && !inP25002G1.isVacio()) n25002G1 = Double.valueOf(inP25002G1.getValor());
				if (inP25002H1.getValor() != null && !inP25002H1.isVacio()) n25002H1 = Double.valueOf(inP25002H1.getValor());
				if (inP25002I1.getValor() != null && !inP25002I1.isVacio()) n25002I1 = Double.valueOf(inP25002I1.getValor());
				if (inP25002J1.getValor() != null && !inP25002J1.isVacio()) n25002J1 = Double.valueOf(inP25002J1.getValor());
				if (inP25002K1.getValor() != null && !inP25002K1.isVacio()) n25002K1 = Double.valueOf(inP25002K1.getValor());
				if (inP25002L1.getValor() != null && !inP25002L1.isVacio()) n25002L1 = Double.valueOf(inP25002L1.getValor());
				if (inP25002M1.getValor() != null && !inP25002M1.isVacio()) n25002M1 = Double.valueOf(inP25002M1.getValor());
				String val = String.valueOf((Double)(n25002G1+n25002H1+n25002I1+n25002J1+n25002K1+n25002L1+n25002M1));
				inP25002N1.setValor(val);
				
				Integer n25002G2=0,n25002H2=0,n25002I2=0;
				if (inP25002G2.getValor() != null && !inP25002G2.isVacio()) n25002G2 = Integer.valueOf(inP25002G2.getValor());				
				if (inP25002H2.getValor() != null && !inP25002H2.isVacio()) n25002H2 = Integer.valueOf(inP25002H2.getValor());
				if (inP25002I2.getValor() != null && !inP25002I2.isVacio()) n25002I2 = Integer.valueOf(inP25002I2.getValor());
			    String val3 = String.valueOf((int)(n25002G2+n25002H2+n25002I2));
			    inP25002O1.setValor(val3);
			    
			    Integer n25002O1=0,n25002O2=0;
				if (inP25002O1.getValor() != null && !inP25002O1.isVacio()) n25002O1 = Integer.valueOf(inP25002O1.getValor());				
				if (inP25002O2.getValor() != null && !inP25002O2.isVacio()) n25002O2 = Integer.valueOf(inP25002O2.getValor());
			    String val5 = String.valueOf((int)(n25002O1-n25002O2));
			    inP25002O3.setValor(val5);				    
			}
		};

		inFechaCap = new FechaCapituloInput(getActivity(),altoComponente);
		
		txtP2500A = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly().centrar();	
		txtP2500A1 = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly().centrar();
		inP2500A1 = new TextFieldInput(txtP2500A1);
		inP2500A = new TextFieldInput(txtP2500A);
		f.agregar("P2500A", inP2500A1);

		grid2500B = new GridComponentEnaho(this.getActivity(),2);
		
		grid2500B.agregarLabelComponent(R.string.campoena02_cap_2500b, altoComponente, 280);
		txtProducto = grid2500B.agregarTextField(altoComponente, 300).readOnly();
		inProducto = new EditTextInput(txtProducto);
		f.agregar("PRODUCTO", inProducto);
		
		
		txtP2500B = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly();  
		inP2500B = new EditTextInput(txtP2500B)	;
		f.agregar("P2500B", inP2500B);
		
		txtP25001A = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 260);  
		inP25001A = new EditTextInput(txtP25001A);
		inP25001A.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {				
				if(valor.isEmpty()) return "Debe ingresar una cantidad en la pregunta 1A";
				return null;
			}
		});
		
		f.agregar("P25001A", inP25001A);
		
		txtP25001B = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 260);  
		inP25001B = new EditTextInput(txtP25001B);
		inP25001B.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {				
				if(!valor.isEmpty()) {				
				Double incremento = Double.valueOf(inP25002F1.getValor());
				Double reduccion = Double.valueOf(inP25002N1.getValor());
				Integer cantidad = Integer.valueOf(inP25001A.getValor());
				Double total = cantidad-incremento+reduccion;
				if((Double.valueOf(valor) + incremento - reduccion) < cantidad ) {					
					if ((cantidad-incremento+reduccion) % 1  == 0 ){						
						inP25001B.setValor(String.valueOf(total.intValue()));
						return "El monto registrado en la pregunta 1B es diferente a lo calculado sera actualizado";
					}
						else return "Tiene que revisar los montos ingresados en incrementos";										
				}				
				if((Double.valueOf(valor) + incremento - reduccion) > cantidad ) {
					return "Tiene que revisar los montos ingresados en reducciones";					
					} 
				} else return "Debe ingresar una cantidad en la pregunta 1B";
				return null;
			}
		});		
		f.agregar("P25001B", inP25001B);
		
		grid2500 = new GridComponentEnaho(this.getActivity(),4);
		grid2500.addComponent(new LabelComponent(getActivity()).text("INCREMENTOS DE STOCK").colorFondo(R.color.gris).size(altoComponente+20, 250).centrar() );
		grid2500.addComponent(new LabelComponent(getActivity()).text("CANTIDAD").colorFondo(R.color.gris).size(altoComponente+20, 200).centrar() );
		grid2500.addComponent(2,new LabelComponent(getActivity()).text("VALOR S/. (Enteros)").colorFondo(R.color.gris).size(altoComponente+20, 260).centrar() );
		
		grid2500.agregarLabelComponent(R.string.campoena02_cap_2500p2a, altoComponente, 250);
		txtP25002A1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5);
		txtP25002A1.setDecimales(2);		
		inP25002A1 = new DecimalFieldInput(txtP25002A1)			
		.setOnCambioTextoListener(listener);
		grid2500.addComponent(1,txtP25002A1);
		f.agregar("P25002A1", inP25002A1); 		
		
		txtP25002A2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);		
		inP25002A2 = new IntegerFieldInput(txtP25002A2)
		.setOnCambioTextoListener(listener)
		.setMinimo(0)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!(valor == null && inP25002A1.getValor() == null )) {
					BigDecimal p25002a1;
					if (inP25002A1.getValor() == null || inP25002A1.isVacio() ) p25002a1 = BigDecimal.ZERO;  
						else p25002a1 = StringUtil.StringtoBigDecimal(inP25002A1.getValor());
					Integer p25002a2 = StringUtil.StringtoInt(valor);
					if((p25002a1.compareTo(BigDecimal.ZERO)==0 )&& (p25002a2!=0) ) {
						return "Si la cantidad es 0, el valor S/. también debe ser cero";
					}
					
					if(!(p25002a1.compareTo(BigDecimal.ZERO)==0) && (p25002a2==0) ) {
						return "Si declara cantidad, el valor S/. debe ser mayor que cero";
					}
				}
				return null;
			}
		});
		grid2500.addComponent(1,txtP25002A2);
		f.agregar("P25002A2", inP25002A2);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialog(sP2500A1, 1, inP25002A2, inP25002A1);
			}
		});
		grid2500.addComponent(btnAgregar);
		
		grid2500.agregarLabelComponent(R.string.campoena02_cap_2500p2b, altoComponente, 250);
		txtP25002B1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5);		
		txtP25002B1.setDecimales(2);
		inP25002B1 = new DecimalFieldInput(txtP25002B1)
		.setOnCambioTextoListener(listener);
		

		grid2500.addComponent(1,txtP25002B1);
		f.agregar("P25002B1", inP25002B1); 		
		
		txtP25002B2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);		
		inP25002B2 = new IntegerFieldInput(txtP25002B2)
		.setOnCambioTextoListener(listener)
		.setMinimo(0)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!(valor == null && inP25002B1.getValor() == null )) {
					BigDecimal p25002b1;
					if (inP25002B1.getValor() == null || inP25002B1.isVacio() ) p25002b1 = BigDecimal.ZERO;  
						else p25002b1 = StringUtil.StringtoBigDecimal(inP25002B1.getValor());
					Integer p25002b2 = StringUtil.StringtoInt(valor);
					if((p25002b1.compareTo(BigDecimal.ZERO)==0 )&& (p25002b2!=0) ) {
						return "Si la cantidad es 0, el valor S/. también debe ser cero";
					}
					
					if(!(p25002b1.compareTo(BigDecimal.ZERO)==0) && (p25002b2==0) ) {
						return "Si declara cantidad, el valor S/. debe ser mayor que cero";
					}
				}
				return null;
			}
		});
		grid2500.addComponent(1,txtP25002B2);
		f.agregar("P25002B2", inP25002B2);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialog(sP2500A1, 2, inP25002B2, inP25002B1);
			}
		});
		grid2500.addComponent(btnAgregar);
		
		grid2500.agregarLabelComponent(R.string.campoena02_cap_2500p2c, altoComponente, 250);
		txtP25002C1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5);		
		txtP25002C1.setDecimales(2);
		inP25002C1 = new DecimalFieldInput(txtP25002C1)
		.setOnCambioTextoListener(listener);
		grid2500.addComponent(1,txtP25002C1);
		f.agregar("P25002C1", inP25002C1); 		
		
		txtP25002C2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);		
		inP25002C2 = new IntegerFieldInput(txtP25002C2)
		.setOnCambioTextoListener(listener)
		.setMinimo(0)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!(valor == null && inP25002C1.getValor() == null )) {
					BigDecimal p25002c1;
					if (inP25002C1.getValor() == null || inP25002C1.isVacio() ) p25002c1 = BigDecimal.ZERO;  
						else p25002c1 = StringUtil.StringtoBigDecimal(inP25002C1.getValor());
					Integer p25002c2 = StringUtil.StringtoInt(valor);
					if((p25002c1.compareTo(BigDecimal.ZERO)==0 )&& (p25002c2!=0) ) {
						return "Si la cantidad es 0, el valor S/. también debe ser cero";
					}
					
					if(!(p25002c1.compareTo(BigDecimal.ZERO)==0) && (p25002c2==0) ) {
						return "Si declara cantidad, el valor S/. debe ser mayor que cero";
					}
				}
				return null;
			}
		});
		grid2500.addComponent(1,txtP25002C2);
		f.agregar("P25002C2", inP25002C2);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialog(sP2500A1, 3, inP25002C2, inP25002C1);
			}
		});
		grid2500.addComponent(btnAgregar);
		
		grid2500.agregarLabelComponent(R.string.campoena02_cap_2500p2d, altoComponente, 250);
		txtP25002D1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5);		
		txtP25002D1.setDecimales(2);
		inP25002D1 = new DecimalFieldInput(txtP25002D1)
		.setOnCambioTextoListener(listener);		
		grid2500.addComponent(1,txtP25002D1);
		f.agregar("P25002D1", inP25002D1); 		
		
		txtP25002D2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);		
		inP25002D2 = new IntegerFieldInput(txtP25002D2)
		.setOnCambioTextoListener(listener)
		.setMinimo(0)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!(valor == null && inP25002D1.getValor() == null )) {
					BigDecimal p25002d1;
					if (inP25002D1.getValor() == null || inP25002D1.isVacio() ) p25002d1 = BigDecimal.ZERO;  
						else p25002d1 = StringUtil.StringtoBigDecimal(inP25002D1.getValor());
					Integer p25002d2 = StringUtil.StringtoInt(valor);
					if((p25002d1.compareTo(BigDecimal.ZERO)==0 )&& (p25002d2!=0) ) {
						return "Si la cantidad es 0, el valor S/. también debe ser cero";
					}
					
					if(!(p25002d1.compareTo(BigDecimal.ZERO)==0) && (p25002d2==0) ) {
						return "Si declara cantidad, el valor S/. debe ser mayor que cero";
					}
				}
				return null;
			}
		});
		grid2500.addComponent(1,txtP25002D2);
		f.agregar("P25002D2", inP25002D2);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialog(sP2500A1, 4, inP25002D2, inP25002D1);
			}
		});
		grid2500.addComponent(btnAgregar);
		
		grid2500.agregarLabelComponent(R.string.campoena02_cap_2500p2e, altoComponente+15, 250);
		txtP25002E1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5);		
		txtP25002E1.setDecimales(2);
		inP25002E1 = new DecimalFieldInput(txtP25002E1)
		.setOnCambioTextoListener(listener);		
		grid2500.addComponent(1,txtP25002E1);
		f.agregar("P25002E1", inP25002E1); 		
		
		txtP25002E2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);		
		inP25002E2 = new IntegerFieldInput(txtP25002E2)
		.setOnCambioTextoListener(listener)
		.setMinimo(0)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!(valor == null && inP25002E1.getValor() == null )) {
					BigDecimal p25002e1;
					if (inP25002E1.getValor() == null || inP25002E1.isVacio() ) p25002e1 = BigDecimal.ZERO;  
						else p25002e1 = StringUtil.StringtoBigDecimal(inP25002E1.getValor());
					Integer p25002e2 = StringUtil.StringtoInt(valor);
					if((p25002e1.compareTo(BigDecimal.ZERO)==0 )&& (p25002e2!=0) ) {
						return "Si la cantidad es 0, el valor S/. también debe ser cero";
					}
					
					if(!(p25002e1.compareTo(BigDecimal.ZERO)==0) && (p25002e2==0) ) {
						return "Si declara cantidad, el valor S/. debe ser mayor que cero";
					}
				}
				return null;
			}
		});
		grid2500.addComponent(1,txtP25002E2);
		f.agregar("P25002E2", inP25002E2);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialog(sP2500A1, 5, inP25002E2, inP25002E1);
			}
		});
		grid2500.addComponent(btnAgregar);
		
		
		grid2500.agregarLabelComponent(R.string.campoena02_cap_2500p2f, altoComponente, 300).alinearDerecha();
		txtP25002F1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5).readOnly();		
		txtP25002F1.setDecimales(2);
		inP25002F1 = new DecimalFieldInput(txtP25002F1);
		inP25002F1.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
//				if(!valor.equals(inP23001.getValor())) {					
//						@Override
//						{
//							inP23001.setValor(val);
//							return true;
//						}						
//						@Override
//						public  {
//						}						
//						@Override
//						public void onCancelar() throws Exception {
//						}						
//						});
//					final String val = valor;
//					d.setMensaje("El valor total de la producción = "+inP23001.getValor()+", no coincide con lo destinado a Venta + Consumo del hogar = "+val+ " ,desea cambiarlo?");
//					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {						
//					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
//					d.settitle("actualizar valor total?");
//					d.show();
//					return "";
//				} 
				
				return null;
			}
		});		
		
		grid2500.addComponent(1,txtP25002F1);
		grid2500.addComponent(2,new LabelComponent(getActivity()).text("").colorFondo(R.color.gris).size(altoComponente, 200));
		f.agregar("P25002F1", inP25002F1);
		
		grid25002 = new GridComponentEnaho(this.getActivity(),4);
		grid25002.addComponent(new LabelComponent(getActivity()).text("REDUCCIONES DE STOCK").colorFondo(R.color.gris).size(altoComponente+20, 250).centrar() );
		grid25002.addComponent(new LabelComponent(getActivity()).text("CANTIDAD").colorFondo(R.color.gris).size(altoComponente+20, 200).centrar() );
		grid25002.addComponent(2,new LabelComponent(getActivity()).text("VALOR S/. (Enteros)").colorFondo(R.color.gris).size(altoComponente+20, 260).centrar() );
		
		grid25002.agregarLabelComponent(R.string.campoena02_cap_2500p2g, altoComponente, 250);
		txtP25002G1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5);		
		txtP25002G1.setDecimales(2);
		inP25002G1 = new DecimalFieldInput(txtP25002G1)
		.setOnCambioTextoListener(listener2);
		grid25002.addComponent(1,txtP25002G1);
		f.agregar("P25002G1", inP25002G1); 		
		
		txtP25002G2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);		
		inP25002G2 = new IntegerFieldInput(txtP25002G2)
		.setOnCambioTextoListener(listener2)
		.setMinimo(0)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!(valor == null && inP25002G1.getValor() == null )) {
					BigDecimal p25002g1;
					if (inP25002G1.getValor() == null || inP25002G1.isVacio() ) p25002g1 = BigDecimal.ZERO;  
						else p25002g1 = StringUtil.StringtoBigDecimal(inP25002G1.getValor());
					Integer p25002g2 = StringUtil.StringtoInt(valor);
					if((p25002g1.compareTo(BigDecimal.ZERO)==0 )&& (p25002g2!=0) ) {
						return "Si la cantidad es 0, el valor S/. también debe ser cero";
					}
					
					if(!(p25002g1.compareTo(BigDecimal.ZERO)==0) && (p25002g2==0) ) {
						return "Si declara cantidad, el valor S/. debe ser mayor que cero";
					}
				}
				return null;
			}
		});
		grid25002.addComponent(1,txtP25002G2);
		f.agregar("P25002G2", inP25002G2);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialog2(sP2500A1, 6, inP25002G2, inP25002G1);
			}
		});
		grid25002.addComponent(btnAgregar);
		
		grid25002.agregarLabelComponent(R.string.campoena02_cap_2500p2h, altoComponente+15, 250);
		txtP25002H1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5);
		txtP25002H1.setDecimales(2);
		inP25002H1 = new DecimalFieldInput(txtP25002H1)
		.setOnCambioTextoListener(listener2);
		grid25002.addComponent(1,txtP25002H1);
		f.agregar("P25002H1", inP25002H1); 		
		
		txtP25002H2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);		
		inP25002H2 = new IntegerFieldInput(txtP25002H2)
		.setOnCambioTextoListener(listener2)
		.setMinimo(0)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!(valor == null && inP25002H1.getValor() == null )) {
					BigDecimal p25002h1;
					if (inP25002H1.getValor() == null || inP25002H1.isVacio() ) p25002h1 = BigDecimal.ZERO;  
						else p25002h1 = StringUtil.StringtoBigDecimal(inP25002H1.getValor());
					Integer p25002h2 = StringUtil.StringtoInt(valor);
					if((p25002h1.compareTo(BigDecimal.ZERO)==0 )&& (p25002h2!=0) ) {
						return "Si la cantidad es 0, el valor S/. también debe ser cero";
					}
					
					if(!(p25002h1.compareTo(BigDecimal.ZERO)==0) && (p25002h2==0) ) {
						return "Si declara cantidad, el valor S/. debe ser mayor que cero";
					}
				}
				return null;
			}
		});
		grid25002.addComponent(1,txtP25002H2);
		f.agregar("P25002H2", inP25002H2);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialog2(sP2500A1, 7, inP25002H2, inP25002H1);
			}
		});
		grid25002.addComponent(btnAgregar);
		
		grid25002.agregarLabelComponent(R.string.campoena02_cap_2500p2i, altoComponente, 250);
		txtP25002I1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5);
		txtP25002I1.setDecimales(2);
		inP25002I1 = new DecimalFieldInput(txtP25002I1)
		.setOnCambioTextoListener(listener2);
		grid25002.addComponent(1,txtP25002I1);
		f.agregar("P25002I1", inP25002I1); 		
		
		txtP25002I2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);		
		inP25002I2 = new IntegerFieldInput(txtP25002I2)
		.setOnCambioTextoListener(listener2)
		.setMinimo(0)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!(valor == null && inP25002I1.getValor() == null )) {
					BigDecimal p25002i1;
					if (inP25002I1.getValor() == null || inP25002I1.isVacio() ) p25002i1 = BigDecimal.ZERO;  
						else p25002i1 = StringUtil.StringtoBigDecimal(inP25002I1.getValor());
					Integer p25002i2 = StringUtil.StringtoInt(valor);
					if((p25002i1.compareTo(BigDecimal.ZERO)==0 )&& (p25002i2!=0) ) {
						return "Si la cantidad es 0, el valor S/. también debe ser cero";
					}
					
					if(!(p25002i1.compareTo(BigDecimal.ZERO)==0) && (p25002i2==0) ) {
						return "Si declara cantidad, el valor S/. debe ser mayor que cero";
					}
				}
				return null;
			}
		});
		grid25002.addComponent(1,txtP25002I2);
		f.agregar("P25002I2", inP25002I2);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialog2(sP2500A1, 8, inP25002I2, inP25002I1);
			}
		});
		grid25002.addComponent(btnAgregar);
		
		
		grid25002.agregarLabelComponent(R.string.campoena02_cap_2500p2j, altoComponente+45, 250);
		txtP25002J1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5);
		txtP25002J1.setDecimales(2);
		inP25002J1 = new DecimalFieldInput(txtP25002J1)
		.setOnCambioTextoListener(listener2);
		grid25002.addComponent(1,txtP25002J1);
		f.agregar("P25002J1", inP25002J1); 		
		
		txtP25002J2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);		
		inP25002J2 = new IntegerFieldInput(txtP25002J2)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!(valor == null && inP25002J1.getValor() == null )) {
					BigDecimal p25002j1;
					if (inP25002J1.getValor() == null || inP25002J1.isVacio() ) p25002j1 = BigDecimal.ZERO;  
						else p25002j1 = StringUtil.StringtoBigDecimal(inP25002J1.getValor());
					Integer p25002j2 = StringUtil.StringtoInt(valor);
					if((p25002j1.compareTo(BigDecimal.ZERO)==0 )&& (p25002j2!=0) ) {
						return "Si la cantidad es 0, el valor S/. también debe ser cero";
					}
					
					if(!(p25002j1.compareTo(BigDecimal.ZERO)==0) && (p25002j2==0) ) {
						return "Si declara cantidad, el valor S/. debe ser mayor que cero";
					}
				}
				return null;
			}
		})
		.setMinimo(0);
		grid25002.addComponent(1,txtP25002J2);
		f.agregar("P25002J2", inP25002J2);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialog2(sP2500A1, 9, inP25002J2, inP25002J1);
			}
		});
		grid25002.addComponent(btnAgregar);
		
		grid25002.agregarLabelComponent(R.string.campoena02_cap_2500p2k, altoComponente, 250);
		txtP25002K1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5);
		txtP25002K1.setDecimales(2);
		inP25002K1 = new DecimalFieldInput(txtP25002K1)
		.setOnCambioTextoListener(listener2);
		grid25002.addComponent(1,txtP25002K1);
		f.agregar("P25002K1", inP25002K1); 		
		
		txtP25002K2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);		
		inP25002K2 = new IntegerFieldInput(txtP25002K2)
		.setMinimo(0)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!(valor == null && inP25002K1.getValor() == null )) {
					BigDecimal p25002k1;
					if (inP25002K1.getValor() == null || inP25002K1.isVacio() ) p25002k1 = BigDecimal.ZERO;  
						else p25002k1 = StringUtil.StringtoBigDecimal(inP25002K1.getValor());
					Integer p25002k2 = StringUtil.StringtoInt(valor);
					if((p25002k1.compareTo(BigDecimal.ZERO)==0 )&& (p25002k2!=0) ) {
						return "Si la cantidad es 0, el valor S/. también debe ser cero";
					}
					
					if(!(p25002k1.compareTo(BigDecimal.ZERO)==0) && (p25002k2==0) ) {
						return "Si declara cantidad, el valor S/. debe ser mayor que cero";
					}
				}
				return null;
			}
		});
		grid25002.addComponent(1,txtP25002K2);
		f.agregar("P25002K2", inP25002K2);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialog2(sP2500A1, 10, inP25002K2, inP25002K1);
			}
		});
		grid25002.addComponent(btnAgregar);
		
		grid25002.agregarLabelComponent(R.string.campoena02_cap_2500p2l, altoComponente, 250);
		txtP25002L1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5);
		txtP25002L1.setDecimales(2);
		inP25002L1 = new DecimalFieldInput(txtP25002L1)
		.setOnCambioTextoListener(listener2);
		grid25002.addComponent(1,txtP25002L1);
		f.agregar("P25002L1", inP25002L1); 		
		
		txtP25002L2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);		
		inP25002L2 = new IntegerFieldInput(txtP25002L2)
		.setMinimo(0)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!(valor == null && inP25002L1.getValor() == null )) {
					BigDecimal p25002l1;
					if (inP25002L1.getValor() == null || inP25002L1.isVacio() ) p25002l1 = BigDecimal.ZERO;  
						else p25002l1 = StringUtil.StringtoBigDecimal(inP25002L1.getValor());
					Integer p25002l2 = StringUtil.StringtoInt(valor);
					if((p25002l1.compareTo(BigDecimal.ZERO)==0 )&& (p25002l2!=0) ) {
						return "Si la cantidad es 0, el valor S/. también debe ser cero";
					}
					
					if(!(p25002l1.compareTo(BigDecimal.ZERO)==0) && (p25002l2==0) ) {
						return "Si declara cantidad, el valor S/. debe ser mayor que cero";
					}
				}
				return null;
			}
		});
		grid25002.addComponent(1,txtP25002L2);
		f.agregar("P25002L2", inP25002L2);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialog2(sP2500A1, 11, inP25002L2, inP25002L1);
			}
		});
		grid25002.addComponent(btnAgregar);
		
		grid25002.agregarLabelComponent(R.string.campoena02_cap_2500p2m, altoComponente+15, 250);
		txtP25002M1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5);		
		txtP25002M1.setDecimales(2);
		inP25002M1 = new DecimalFieldInput(txtP25002M1)
		.setOnCambioTextoListener(listener2);
		grid25002.addComponent(1,txtP25002M1);
		f.agregar("P25002M1", inP25002M1); 		
		
		txtP25002M2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(7);		
		inP25002M2 = new IntegerFieldInput(txtP25002M2)
		.setMinimo(0)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				if (!(valor == null && inP25002M1.getValor() == null )) {
					BigDecimal p25002m1;
					if (inP25002M1.getValor() == null || inP25002M1.isVacio() ) p25002m1 = BigDecimal.ZERO;  
						else p25002m1 = StringUtil.StringtoBigDecimal(inP25002M1.getValor());
					Integer p25002m2 = StringUtil.StringtoInt(valor);
					if((p25002m1.compareTo(BigDecimal.ZERO)==0 )&& (p25002m2!=0) ) {
						return "Si la cantidad es 0, el valor S/. también debe ser cero";
					}
					
					if(!(p25002m1.compareTo(BigDecimal.ZERO)==0) && (p25002m2==0) ) {
						return "Si declara cantidad, el valor S/. debe ser mayor que cero";
					}
				}
				return null;
			}
		});
		grid25002.addComponent(1,txtP25002M2);
		f.agregar("P25002M2", inP25002M2);
		btnAgregar = new ButtonComponent(getActivity());
		btnAgregar.setText("+");
		btnAgregar.setSize(60, altoComponente);
		btnAgregar.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				abrirDialog2(sP2500A1, 12, inP25002M2, inP25002M1);
			}
		});
		grid25002.addComponent(btnAgregar);
		
		
		grid25002.agregarLabelComponent(R.string.campoena02_cap_2500p2f, altoComponente, 300).alinearDerecha();
		txtP25002N1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 200).maxLength(5).readOnly();
		txtP25002N1.setDecimales(2);
		inP25002N1 = new DecimalFieldInput(txtP25002N1);
		
		grid25002.addComponent(1,txtP25002N1);
		grid25002.addComponent(2,new LabelComponent(getActivity()).text("").colorFondo(R.color.gris).size(altoComponente, 200));
		f.agregar("P25002N1", inP25002N1);
		
		grid25003 = new GridComponentEnaho(this.getActivity(),2);
		
		grid25003.addComponent(1,new LabelComponent(getActivity()).text("A: Sumamos (Vendió + consumió en el hogar + dió en trueque").colorFondo(R.color.gris).size(altoComponente, 400));		
		txtP25002O1 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 260).readOnly();  
		inP25002O1 = new EditTextInput(txtP25002O1);
		f.agregar("P25002O1", inP25002O1);
		grid25003.addComponent(1,txtP25002O1);
		
		grid25003.addComponent(1,new LabelComponent(getActivity()).text("B: Restamos (Compró + Recibió en trueque").colorFondo(R.color.gris).size(altoComponente, 400));
		txtP25002O2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 260).readOnly();  
		inP25002O2 = new EditTextInput(txtP25002O2);
		f.agregar("P25002O2", inP25002O2);
		grid25003.addComponent(1,txtP25002O2);
		
		grid25003.addComponent(1,new LabelComponent(getActivity()).text("TOTAL S/. Ingresos").colorFondo(R.color.gris).size(altoComponente, 400));
		txtP25002O3 = EnahoUtil.getTextField(getActivity(), altoComponente).readOnly().alinearDerecha();
		inP25002O3 = new TextFieldInput(txtP25002O3);
		f.agregar("P25002O3", inP25002O3);
		grid25003.addComponent(1,txtP25002O3);
		
		//f.setRequeridoInicial(true);
	}
	
	public void abrirDialog(String codProd, Integer pregunta, Input1 entrada, Input1 cantidad) {
		FragmentManager fm = getFragmentManager();
		DialogFragmentComponentWithoutXML dialogo = crearDialog(miembro, codProd, pregunta, cantidad, entrada);
		dialogo.setParent(this);		
		dialogo.setTitulo("Datos de Incrementos");		
		dialogo.show(fm, "dialogTag");
			
	}	

	protected DialogFragmentComponentWithoutXML crearDialog(Cap200Entity miembro, String codProd, Integer pregunta, Input1 entrada, Input1 cantidad) {		
		P2500Dialog d = new P2500Dialog((Cap2500Fragment_002)this, miembro, codProd, pregunta, entrada,cantidad);
	    return d;
	}
	
	public void abrirDialog2(String codProd, Integer pregunta, Input1 entrada, Input1 cantidad) {
		FragmentManager fm = getFragmentManager();
		DialogFragmentComponentWithoutXML dialogo =	 crearDialog2(miembro, codProd, pregunta, cantidad, entrada);
		dialogo.setParent(this);		
		dialogo.setTitulo("Datos de Reducciones");		
		dialogo.show(fm, "dialogTag");
			
	}	

	protected DialogFragmentComponentWithoutXML crearDialog2(Cap200Entity miembro, String codProd, Integer pregunta, Input1 entrada, Input1 cantidad) {		
		P2500Dialog d = new P2500Dialog((Cap2500Fragment_002)this, miembro, codProd, pregunta, entrada, cantidad);
	    return d;
	}
	
	protected void abrirMenu(CuestionarioFragmentActivity a) {
		a.irMenuEnaho01B();
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
	}
	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		return super.onContextItemSelected(item);
	}

	@Override
	protected void addComponents(LinearLayout contenedor) throws Exception {
		LabelComponent lblSubTitulo = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena02_cap_2500);
		contenedor.addView(lblSubTitulo);
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2300_orden,txtP2500A,grid2500B.component()));
		//contenedor.addView(createQuestionSection(R.string.campoena02_cap_2500_hint,grid2500B.component()));
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2500p1_a,txtP25001A));
		contenedor.addView(ly25001B = createQuestionSection(R.string.campoena02_cap_2500p2_b,txtP25001B));
		contenedor.addView(ly25002 = createQuestionSection(R.string.campoena02_cap_2500p2,grid2500.component()));
		contenedor.addView(createQuestionSection(0,grid25002.component()));
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2500p3,grid25003.component()));
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		Integer n25002O1=0,n25002O2=0;
		if (inP25002O1.getValor() != null && !inP25002O1.isVacio()) n25002O1 = Integer.valueOf(inP25002O1.getValor());				
		if (inP25002O2.getValor() != null && !inP25002O2.isVacio()) n25002O2 = Integer.valueOf(inP25002O2.getValor());
		String val4 = String.valueOf((int)(n25002O1-n25002O2));
		inP25002O3.setValor(val4);
		
		return f.guardar();
	}
	
	public void onSelectedArbolPanel(String codigo, String descripcion) throws Exception {		
		inP2500B.setValor(codigo);
		inProducto.setValor(descripcion);
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return true;
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		hogar = a.getHogar();
		c2500 = enaho02Service.findCap2500PersonaEntityById(hogar, miembro.p201, getActivityParent().getP2500A());		
		f.limpiar();
		entityToFormulario(c2500, f);
		if (c2500 == null || c2500.completo == null || !c2500.completo.equals("1")) {
			
			inP25002F1.setValor("0");
			inP25002N1.setValor("0");
			inP25002O1.setValor("0");
			inP25002O2.setValor("0");
			inP25002O3.setValor("0");
		}
		inP2500A1.setValor(getActivityParent().getP2500A());
		inP2500A.setValor(getActivityParent().getId2500());
		
		CAMPOENA02_FECHAVISITA e = enaho02Service.findFechaVisitaEntityByHogar(miembro);
		inFechaCap.setValor(e.fecha_visita);
		inFechaCap.actualizarValor(new FechaReferenciaListener() {				
			@Override
			public Date getFechaReferencia() throws Exception {					
				return hogarService.getFechaReferenciaParaRecuperaciones(getActivity(),hogar);
			}
		});
		
		sP2500A1=getActivityParent().getP2500A()==null?"":getActivityParent().getP2500A();
		/*		
		if (e==null || e.NoTieneFechaEna02()) {
			fecha = Calendar.getInstance().getTime();						
		} else {
			Calendar fecTemp = Calendar.getInstance(); 
			fecTemp.set(Integer.valueOf(e.danio), Integer.valueOf(e.dmes), Integer.valueOf(e.ddia));
			fecha = fecTemp.getTime();
		}
		*/

		//Date fecha = FechaCapituloUtil.getFecha(inFechaCap.getValor());   //desactivado 06/07/2024 
		Date fecha = enaho02Service.findFecha602_612(getActivity(),hogar);	//activado 06/07/2024	
		
		
		//Date fecha = new Date();
		
		Periodo interv = DateUtil.getUltimosMeses(12,fecha);
		String a1 = DateUtil.DateToNombreMes_Anho(interv.getInicio());
		String b1 = DateUtil.DateToNombreMes_Anho(interv.getFin());
		replaceText(ly25001B, Util.getListHashMap("{0}", a1));
		replaceText(ly25002, Util.getListHashMap("{1}", a1+" a "+b1));
		inP25001A.requestFocus();
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(!adelantar) {
			getActivityParent().nextFragment(FragmentoEnaho.CAP2500_1.ordinal());
		}
		return true;//para que continue con cargarDatosOrThrow()
	}
	
	@Override
	public Integer getPaginaSiguiente() throws Exception {
		return FragmentoEnaho.CAP2500_1.ordinal();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho02(miembro, "2500", "01", this);
	}
	
}
