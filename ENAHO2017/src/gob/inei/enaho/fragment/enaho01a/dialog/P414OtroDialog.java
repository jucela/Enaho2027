package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.GridComponent;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.components.TextPicker;
import gob.inei.dnce.components.TextPickerItem;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.AnexoEntity;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import util.StringUtil;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;

public class P414OtroDialog
extends DialogFragmentComponentItem
{	
	private final P414Dialog fragmento;
	public GridComponent gridResultado;
	public GridComponent gridTitulos;
	public LabelComponent label1;
	public LabelComponent label2;
	public LabelComponent label3;
	public LabelComponent label4;
	public LabelComponent label5;
	public LabelComponent label6;
	public LabelComponent label7;
	public LabelComponent label8;	
	public LabelComponent label10;
	public LabelComponent label11;
	
	public IntegerField ntrab;
	protected IntegerFieldInput inntrab;
	
	public P414OtroDialog(P414Dialog fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
	
	Formulario f;
	Formulario f2;
	private Hogar hogar;
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private TextPicker <AnexoEntity>txtPicker;
	LinearLayout lyprincipal;
	LinearLayout lydetalle;
	LinearLayout lytotal;
	LinearLayout lytitulos;
	public String ocurrencia;
	public String cod;
	public String subcod;
	public Boolean editar;
	public String producto;
	private Cap200Entity miembro;
	public Integer indexOtros;
	
	@FieldAnnotation(orderIndex = 1)
	public DecimalField txt414_1;
	Input1 inP414_1; 
	
	@FieldAnnotation(orderIndex = 2)
	public DecimalField txt414_2;
	Input1 inP414_2;
	
	@FieldAnnotation(orderIndex = 3)
	public DecimalField txt414_3;
	Input1 inP414_3;
	
	@FieldAnnotation(orderIndex = 4)
	public DecimalField txt414_4;
	Input1 inP414_4;
	
	@FieldAnnotation(orderIndex = 5)
	public DecimalField txt414_5;
	Input1 inP414_5;
	
	@FieldAnnotation(orderIndex = 6)
	public DecimalField txt414_6;
	Input1 inP414_6;
	
	@FieldAnnotation(orderIndex = 7)
	public DecimalField txt414_7;
	Input1 inP414_7;
	
	@FieldAnnotation(orderIndex = 8)
	public DecimalField txt414_8;
	Input1 inP414_8;
	
	@FieldAnnotation(orderIndex = 9)
	public DecimalField txt414_10;
	Input1 inP414_10;
	
	@FieldAnnotation(orderIndex = 10)
	public DecimalField txt414_11;
	Input1 inP414_11;
	
//	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
		
	
	@Override
	protected void buildFields(final String codigo) throws Exception {
		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		f = new Formulario(cc);		
		
//		Conglomerado conglome = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo()); 
//		final Integer mes = Integer.valueOf(conglome.getMes().getCodigo());
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("P414N", cod);
				reg.agregar("P414N1", ocurrencia);
				
				try {
					if (editar) ocurrencia=subcod;  
					else ocurrencia = enaho01AService.findSiguienteNumero40XN1(hogar, "P414N1",cod,"400A",miembro.p201);
					reg.agregar("P414N1", ocurrencia);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
				
				reg.agregar("P414", "1");
				
				if (StringUtil.StringtoBigDecimalZero(inP414_1.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P4151", "0"); reg.agregar("P416", "0");} else reg.agregar("P4151", "1");
				if (StringUtil.StringtoBigDecimalZero(inP414_2.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P4152", "0"); reg.agregar("P4182", "0");} else reg.agregar("P4152", "2");
				if (StringUtil.StringtoBigDecimalZero(inP414_3.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P4153", "0"); reg.agregar("P4183", "0");} else reg.agregar("P4153", "3");
				if (StringUtil.StringtoBigDecimalZero(inP414_4.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P4154", "0"); reg.agregar("P4184", "0");} else reg.agregar("P4154", "4");
				if (StringUtil.StringtoBigDecimalZero(inP414_5.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P4155", "0"); reg.agregar("P4185", "0");} else reg.agregar("P4155", "5");
				if (StringUtil.StringtoBigDecimalZero(inP414_6.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P4156", "0"); reg.agregar("P4186", "0");} else reg.agregar("P4156", "6");
				if (StringUtil.StringtoBigDecimalZero(inP414_7.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P4157", "0"); reg.agregar("P4187", "0");} else reg.agregar("P4157", "7");
				if (StringUtil.StringtoBigDecimalZero(inP414_8.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P4158", "0"); reg.agregar("P4188", "0");} else reg.agregar("P4158", "8");
//				if (mes>3) {	
					if (StringUtil.StringtoBigDecimalZero(inP414_10.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P41510", "0"); reg.agregar("P41810", "0");} else reg.agregar("P41510", "10");
					if (StringUtil.StringtoBigDecimalZero(inP414_11.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P41511", "0"); reg.agregar("P41811", "0");} else reg.agregar("P41511", "11");
//				}
				reg.agregar("COMPLETO", "1");
				enaho01AService.guardarCap414(reg);
				f2.guardar();
			}
		});
		
		f2 = new Formulario(cc);		
		f2.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("PREGUNTA", "P414-"+cod);								
				reg.agregar("OCURRENCIA", ocurrencia);
				reg.agregar("DESCRIPCION", txtPicker.getTxtField().getText().toString());
				reg.agregar("COMPLETO", "1");				
				TextField temp = EnahoUtil.getTextField(getActivity(), altoComponente).soloTexto();
				temp.setMaxLength(70);
				TextFieldInput temp2 = new TextFieldInput(temp);
				temp2.setValor(txtPicker.getTxtField().getText().toString());
				enaho01AService.guardarOtrosPersona(miembro, "P414A-"+cod, ocurrencia,temp2.getValor()); 
			}
		});
		f2.agregar("COMPLETO", "1");
		
		label1 = new LabelComponent(getActivity()).text("Pagado?").colorFondo(R.color.light_plono).size(altoComponente, 130).centrar();
		label2 = new LabelComponent(getActivity()).text("Autoconsumo?").colorFondo(R.color.light_plono).size(altoComponente, 130).centrar();
		label3 = new LabelComponent(getActivity()).text("Autosuministro?").colorFondo(R.color.light_plono).size(altoComponente, 130).centrar();
		label4 = new LabelComponent(getActivity()).text("Regalado?").colorFondo(R.color.light_plono).size(altoComponente, 130).centrar();
//		if ( mes > 3 )  
			label5 = new LabelComponent(getActivity()).text("Donado SIS?").colorFondo(R.color.light_plono).size(altoComponente, 130).centrar();
//		else label5 = new LabelComponent(getActivity()).text("Donado estado?").colorFondo(R.color.light_plono).size(altoComponente, 130).centrar();
		label6 = new LabelComponent(getActivity()).text("Donado privado?").colorFondo(R.color.light_plono).size(altoComponente, 130).centrar();
//		if ( mes > 3 ) 
			label7 = new LabelComponent(getActivity()).text("Essalud?").colorFondo(R.color.light_plono).size(altoComponente, 130).centrar();		
//		else label7 = new LabelComponent(getActivity()).text("Seguro?").colorFondo(R.color.light_plono).size(altoComponente, 130).centrar();
		label8 = new LabelComponent(getActivity()).text("Otro?").colorFondo(R.color.light_plono).size(altoComponente, 130).centrar();
		
		label10 = new LabelComponent(getActivity()).text("Donado inst.?").colorFondo(R.color.light_plono).size(altoComponente, 130).centrar();
		label11 = new LabelComponent(getActivity()).text("Seguro privado?").colorFondo(R.color.light_plono).size(altoComponente, 130).centrar();
		
		
		txtPicker = new TextPickerItem<AnexoEntity>(getActivity());
		List<AnexoEntity> anexos = enaho01Service.findByAnexosByCategoriaOrderByDescripcion("414",cod);
		AnexoEntity itemAnexo = new AnexoEntity();
		itemAnexo.orden="";
		itemAnexo.descripcion="";
		txtPicker.agregar(itemAnexo);
		for(AnexoEntity it : anexos) {
			txtPicker.agregar(it);
		}
		
		txtPicker.getTxtField().alfanumerico().readOnly(false).setSize(altoComponente, 550);
		
		txt414_1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 130).numeric(6, 1).size(altoComponente, 130);
		//txt414_1.setDecimales(1);				
		inP414_1 = new DecimalFieldInput(txt414_1);
		//inP414_1.setOmitible(true, Input.MISSING_7_1);
		f.agregar("P416", inP414_1);
		
		txt414_2 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 130).numeric(6, 1).size(altoComponente, 130);
		//txt414_2.setDecimales(1);
		inP414_2 = new DecimalFieldInput(txt414_2);
		//inP414_2.setOmitible(true, Input.MISSING_7_1);
		f.agregar("P4182", inP414_2);
		
		txt414_3 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 130).numeric(6, 1).size(altoComponente, 130);
		//txt414_3.setDecimales(1);
		inP414_3 = new DecimalFieldInput(txt414_3);
		//inP414_3.setOmitible(true, Input.MISSING_7_1);
		f.agregar("P4183", inP414_3);
		
		txt414_4 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 130).numeric(6, 1).size(altoComponente, 130);
		//txt414_4.setDecimales(1);
		inP414_4 = new DecimalFieldInput(txt414_4);
		//inP414_4.setOmitible(true, Input.MISSING_7_1);
		f.agregar("P4184", inP414_4);
		
		txt414_5 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 130).numeric(6, 1).size(altoComponente, 130);
		//txt414_5.setDecimales(1);
		inP414_5 = new DecimalFieldInput(txt414_5);
		//inP414_5.setOmitible(true, Input.MISSING_7_1);
		f.agregar("P4185", inP414_5);
		
		txt414_6 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 130).numeric(6, 1).size(altoComponente, 130);
		//txt414_6.setDecimales(1);
		inP414_6 = new DecimalFieldInput(txt414_6);
		//inP414_6.setOmitible(true, Input.MISSING_7_1);
		f.agregar("P4186", inP414_6);
		
		txt414_7 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 130).numeric(6, 1).size(altoComponente, 130);
		inP414_7 = new DecimalFieldInput(txt414_7);
		f.agregar("P4187", inP414_7);
		
		txt414_10 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 130).numeric(6, 1).size(altoComponente, 130);
		inP414_10 = new DecimalFieldInput(txt414_10);
//		if (mes>3) 
			f.agregar("P41810", inP414_10);
		
		txt414_11 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 130).numeric(6, 1).size(altoComponente, 130);
		inP414_11 = new DecimalFieldInput(txt414_11);
//		if (mes>3) 
			f.agregar("P41811", inP414_11);		
		
		txt414_8 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 130).numeric(6, 1).size(altoComponente, 130);
		//txt414_8.setDecimales(1);
		inP414_8 = new DecimalFieldInput(txt414_8)
		//inP414_8.setOmitible(true, Input.MISSING_7_1)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
					if (txtPicker.getTxtField().getText().toString().equals("")) return "Debe ingresar la descripción del gasto"; 
					Double suma = 0.0; 
					if (!inP414_8.isVacio()) suma = suma + Double.valueOf(valor);
					if (!inP414_1.isVacio()) suma = suma + Double.valueOf(inP414_1.getValor());
					if (!inP414_2.isVacio()) suma = suma + Double.valueOf(inP414_2.getValor());
					if (!inP414_3.isVacio()) suma = suma + Double.valueOf(inP414_3.getValor());
					if (!inP414_4.isVacio()) suma = suma + Double.valueOf(inP414_4.getValor());
					if (!inP414_5.isVacio()) suma = suma + Double.valueOf(inP414_5.getValor());
					if (!inP414_6.isVacio()) suma = suma + Double.valueOf(inP414_6.getValor());
					if (!inP414_7.isVacio()) suma = suma + Double.valueOf(inP414_7.getValor());
//					if (mes>3) {
						if (!inP414_10.isVacio()) suma = suma + Double.valueOf(inP414_10.getValor());
						if (!inP414_11.isVacio()) suma = suma + Double.valueOf(inP414_11.getValor());
//					}
					if (suma == 0) return "Al menos un valor debe ser mayor que cero";
					
				return null;
			}
			
		});
		
		f.agregar("P4188", inP414_8);						
		//f.setRequeridoInicial(true);
	}
	
	public GridComponent gridComponent() {
		return new GridComponent(this.getActivity(),8);
	}
	
	public LinearLayout linearLayout() {
		return new LinearLayout(this.getActivity());
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) throws SQLException  {		
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();		
//		Conglomerado conglome = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo()); 
//		Integer mes = Integer.valueOf(conglome.getMes().getCodigo());

		LinearLayout lyPicker = new LinearLayout(getActivity());
		lyPicker.setOrientation(LinearLayout.HORIZONTAL);
		lyPicker.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,altoComponente+40));
		lyPicker.addView(txtPicker);
		contenedor.addView(createQuestionSection(0,lyPicker));		
		lydetalle = new LinearLayout(getActivity());
		lydetalle.setOrientation(LinearLayout.VERTICAL);
		lydetalle.setGravity(Gravity.CENTER);
////		if (mes<=3) {
//			contenedor.addView(createQuestionSection(0, createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, label1,label2,label3,label4), 
//														createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, txt414_1,txt414_2,txt414_3,txt414_4)));		
//			contenedor.addView(createQuestionSection(0, createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, label5,label6,label7,label8), 
//														createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, txt414_5,txt414_6,txt414_7,txt414_8)));//@observacion Otros - mejor visibilidad de cuadro en vertical.docx
//		} else {
			contenedor.addView(createQuestionSection(0, createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, label1,label2,label3,label4,label5), 
														createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, txt414_1,txt414_2,txt414_3,txt414_4,txt414_5)));		
			contenedor.addView(createQuestionSection(0, createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, label10,label6,label7,label11,label8), 
														createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, txt414_10,txt414_6,txt414_7,txt414_11,txt414_8)));//@observacion Otros - mejor visibilidad de cuadro en vertical.docx
//		}
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		f.limpiar();		   
		if (editar) {
			txtPicker.getTxtField().setText(producto);
			CAMPOENA01A_CAP_400A e = enaho01AService.findCap414(miembro, cod, subcod);
			UtilDNCE.entityToFormulario(e, f);
		} else {
			if (indexOtros!=null) txtPicker.setItembyIndex(indexOtros);
		}	
	}

	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar() ;
	}	

	@Override
	protected void onCerrar() throws Exception {
		if (txtPicker.getPos()>0) fragmento.setIndexOtros(txtPicker.getPos()+1);
		fragmento.cargarTabla(cod);
		fragmento.f.guardarSinValidar();
		super.onCerrar();
	}

	public String getCod() {
		return cod;
	}

	public void setCod(String cod) {
		this.cod = cod;
	}

	public String getSubcod() {
		return subcod;
	}

	public void setSubcod(String subcod) {
		this.subcod = subcod;
	}

	public Boolean getEditar() {
		return editar;
	}

	public void setEditar(Boolean editar) {
		this.editar = editar;
	}

	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public Cap200Entity getMiembro() {
		return miembro;
	}

	public void setMiembro(Cap200Entity miembro) {
		this.miembro = miembro;
	}
	
	public Integer getIndexOtros() {
		return indexOtros;
	}

	public void setIndexOtros(Integer indexOtros) {
		this.indexOtros = indexOtros;
	}
	
}
