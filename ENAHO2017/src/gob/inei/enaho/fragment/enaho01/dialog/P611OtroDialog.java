package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckBoxField;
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
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.AnexoEntity;
import gob.inei.enaho.model.entity.Cap611Entity;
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
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;

public class P611OtroDialog
extends DialogFragmentComponentItem
{	
	private final P611Dialog fragmento;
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
		
	
	public List<Integer> totales;
	public List<Double> total1;
	public List<Double> total2;
	public List<Double> total3;
	public List<Double> total4;
	public List<Double> total5;
	public List<Double> total6;
	
	
	public IntegerField ntrab;
	protected IntegerFieldInput inntrab;
	
	public P611OtroDialog(P611Dialog fragmento) {
		this.fragmento = fragmento;
		this.setParent(fragmento);
	}
	
	Formulario f;
	Formulario f2;
	private Hogar hogar;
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
	
	@FieldAnnotation(orderIndex = 1)
	public DecimalField txt611_1;
	Input1 inP611_1; 
	
	@FieldAnnotation(orderIndex = 2)
	public DecimalField txt611_2;
	Input1 inP611_2;
	
	@FieldAnnotation(orderIndex = 3)
	public DecimalField txt611_3;
	Input1 inP611_3;
	
	@FieldAnnotation(orderIndex = 4)
	public DecimalField txt611_4;
	Input1 inP611_4;
	
	@FieldAnnotation(orderIndex = 5)
	public DecimalField txt611_5;
	Input1 inP611_5;
	
	@FieldAnnotation(orderIndex = 6)
	public DecimalField txt611_6;
	Input1 inP611_6;
	
	public CheckBoxField chNoGasto;
	public CheckBoxFieldInput inNoGasto;
	public Boolean cargaInicial;
	public Integer indexOtros;
	
	@Override
	protected void buildFields(final String codigo) throws Exception {
		
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		f = new Formulario(cc);
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {		
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P611N", cod);
				try {
					if (editar) ocurrencia=subcod;  
					else ocurrencia = enaho01Service.findSiguienteNumero60XN1(hogar, "P611N1",cod,"611");
					reg.agregar("P611N1", ocurrencia);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
				reg.agregar("P611", "1");
				
				if (StringUtil.StringtoBigDecimalZero(inP611_1.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P611A1", "0"); reg.agregar("P611B", "0");} else reg.agregar("P611A1", "1");
				if (StringUtil.StringtoBigDecimalZero(inP611_2.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P611A2", "0"); reg.agregar("P611C2", "0");} else reg.agregar("P611A2", "2");
				if (StringUtil.StringtoBigDecimalZero(inP611_3.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P611A3", "0"); reg.agregar("P611C3", "0");} else reg.agregar("P611A3", "3");
				if (StringUtil.StringtoBigDecimalZero(inP611_4.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P611A4", "0"); reg.agregar("P611C4", "0");} else reg.agregar("P611A4", "4");
				if (StringUtil.StringtoBigDecimalZero(inP611_5.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P611A5", "0"); reg.agregar("P611C5", "0");} else reg.agregar("P611A5", "5");
				if (StringUtil.StringtoBigDecimalZero(inP611_6.getValor()).compareTo(BigDecimal.ZERO)==0) {reg.agregar("P611A6", "0"); reg.agregar("P611C6", "0");} else reg.agregar("P611A6", "6");
											
				reg.agregar("COMPLETO", "1");
				enaho01Service.guardarCap611(reg);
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
				reg.agregar("PREGUNTA", "P611-"+cod);
				reg.agregar("OCURRENCIA", ocurrencia);				
				reg.agregar("DESCRIPCION", txtPicker.getTxtField().getText().toString());
				reg.agregar("COMPLETO", "1");
				TextField temp = EnahoUtil.getTextField(getActivity(), altoComponente).soloTexto();
				temp.setMaxLength(70);
				TextFieldInput temp2 = new TextFieldInput(temp);
				temp2.setValor(txtPicker.getTxtField().getText().toString());
				enaho01Service.guardarOtrosHogar(hogar,"P611-"+cod, ocurrencia,temp2.getValor());
				//enaho01Service.guardarOtrosHogar(hogar,"P611", cod+subcod, "PRUEBA");
			}
		});
		f2.agregar("COMPLETO", "1");
		
		label1 = new LabelComponent(getActivity()).text("Pagado?").colorFondo(R.color.light_plono).size(altoComponente, 128).centrar();
		label2 = new LabelComponent(getActivity()).text("Autoconsumo?").colorFondo(R.color.light_plono).size(altoComponente, 128).centrar();
		label3 = new LabelComponent(getActivity()).text("Autosuministro").colorFondo(R.color.light_plono).size(altoComponente, 128).centrar();
		label4 = new LabelComponent(getActivity()).text("Regalado?").colorFondo(R.color.light_plono).size(altoComponente, 128).centrar();
		label5 = new LabelComponent(getActivity()).text("No gastó?").colorFondo(R.color.light_plono).size(altoComponente, 128).centrar();
		label6 = new LabelComponent(getActivity()).text("Otro?").colorFondo(R.color.light_plono).size(altoComponente, 128).centrar();				
		
		txtPicker = new TextPickerItem<AnexoEntity>(getActivity());
		List<AnexoEntity> anexos = enaho01Service.findByAnexosByCategoriaOrderByDescripcion("611",cod);
		AnexoEntity itemAnexo = new AnexoEntity();
		itemAnexo.orden="";
		itemAnexo.descripcion="";
		txtPicker.agregar(itemAnexo);
		for(AnexoEntity it : anexos) {
			txtPicker.agregar(it);
		}
		
		txtPicker.getTxtField().alfanumerico().readOnly(false).setSize(altoComponente, 550);
		
		txt611_1 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 128).maxLength(5);
		txt611_1.setDecimales(1);		
		inP611_1 = new DecimalFieldInput(txt611_1);
		f.agregar("P611B", inP611_1);
		
		txt611_2 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 128).maxLength(5);
		txt611_2.setDecimales(1);		
		inP611_2 = new DecimalFieldInput(txt611_2);
		f.agregar("P611C2", inP611_2);
		
		txt611_3 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 128).maxLength(5);
		txt611_3.setDecimales(1);		
		inP611_3 = new DecimalFieldInput(txt611_3);
		f.agregar("P611C3", inP611_3);
		
		txt611_4 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 128).maxLength(5);
		txt611_4.setDecimales(1);		
		inP611_4 = new DecimalFieldInput(txt611_4);
		f.agregar("P611C4", inP611_4);
		
		txt611_5 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 128).maxLength(5);
		txt611_5.setDecimales(1);		
		inP611_5 = new DecimalFieldInput(txt611_5);
		f.agregar("P611C5", inP611_5);
		
		txt611_6 = EnahoUtil.getDecimalField(getActivity(), altoComponente).size(altoComponente, 128).maxLength(5);
		txt611_6.setDecimales(1);		
		inP611_6 = new DecimalFieldInput(txt611_6)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {									
					if (txtPicker.getTxtField().getText().toString().equals("")) return "Debe ingresar la descripción del artículo";
					Double suma = 0.0; 
					if (!inP611_6.isVacio()) suma = suma + Double.valueOf(valor);
					if (!inP611_1.isVacio()) suma = suma + Double.valueOf(inP611_1.getValor());
					if (!inP611_2.isVacio()) suma = suma + Double.valueOf(inP611_2.getValor());
					if (!inP611_3.isVacio()) suma = suma + Double.valueOf(inP611_3.getValor());
					if (!inP611_4.isVacio()) suma = suma + Double.valueOf(inP611_4.getValor());
					if (!inP611_5.isVacio()) suma = suma + Double.valueOf(inP611_5.getValor());					
					if (suma == 0) return "Al menos un valor debe ser mayor que cero";
				return null;
			}
		});
		f.agregar("P611C6", inP611_6);
		
		chNoGasto = new CheckBoxField(this.getActivity());
		chNoGasto.setTag("1:0");
		chNoGasto.setText("NO GASTO");
		chNoGasto.setTextSize(20);
		chNoGasto.setBackgroundColor(getResources().getColor(R.color.amarillo));
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		params.weight = 1.0f;
		chNoGasto.setLayoutParams(params);			
		inNoGasto = (CheckBoxFieldInput) new CheckBoxFieldInput(chNoGasto)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {				 
				boolean r = !valor.equals("1");
				if (!cargaInicial) {
					if(!valor.isEmpty()) {									
					if(r) {
						inP611_1.setSoloLectura(false);
						inP611_1.setValor("");
						inP611_2.setSoloLectura(false);
						inP611_2.setValor("");
						inP611_3.setSoloLectura(false);
						inP611_3.setValor("");
						inP611_4.setSoloLectura(false);
						inP611_4.setValor("");
						inP611_5.setSoloLectura(true);
						inP611_5.setValor("0"); 					
						inP611_6.setSoloLectura(false);
						inP611_6.setValor("");
					}
					else {
						inP611_1.setSoloLectura(true);
						inP611_1.setValor("0");
						inP611_2.setSoloLectura(true);
						inP611_2.setValor("0");
						inP611_3.setSoloLectura(true);
						inP611_3.setValor("0");
						inP611_4.setSoloLectura(true);
						inP611_4.setValor("0");
						inP611_5.setSoloLectura(false);
						inP611_5.setValor("");
						inP611_6.setSoloLectura(true);
						inP611_6.setValor("0");
					}
					}	
						
				} else {
					if(!valor.isEmpty()) {									
						if(r) {
							inP611_1.setSoloLectura(false);						
							inP611_2.setSoloLectura(false);							
							inP611_3.setSoloLectura(false);
							inP611_4.setSoloLectura(false);
							inP611_5.setSoloLectura(true);
							inP611_6.setSoloLectura(false);
						}
						else {
							inP611_1.setSoloLectura(true);
							inP611_2.setSoloLectura(true);
							inP611_3.setSoloLectura(true);
							inP611_4.setSoloLectura(true);
							inP611_5.setSoloLectura(false);
							inP611_6.setSoloLectura(true);
						}
						}
				}
			}
			
		})
		;
		//f.setRequeridoInicial(true);
	}
	
	public GridComponent gridComponent() {
		return new GridComponent(this.getActivity(),8);
	}
	
	public LinearLayout linearLayout() {
		return new LinearLayout(this.getActivity());
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo)  {
		LinearLayout lyPicker = new LinearLayout(getActivity());
		lyPicker.setOrientation(LinearLayout.HORIZONTAL);
		lyPicker.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,altoComponente+40));
		lyPicker.addView(txtPicker);
		contenedor.addView(createQuestionSection(0,lyPicker,chNoGasto));		
		lydetalle = new LinearLayout(getActivity());
		lydetalle.setOrientation(LinearLayout.VERTICAL);
		lydetalle.setGravity(Gravity.CENTER);		 
		contenedor.addView(createQuestionSection(0, createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, label1,label2, label3,label4, label5,label6), createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, txt611_1,txt611_2,txt611_3,txt611_4, txt611_5,txt611_6)));		
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		cargaInicial=true;
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		f.limpiar();		   
		
		if (editar) {
			txtPicker.getTxtField().setText(producto);
			Cap611Entity e = enaho01Service.findCap611Entity(hogar, cod, subcod);
			UtilDNCE.entityToFormulario(e, f);
			if (e.p611a5.equals("5")) inNoGasto.setValor("1");
			else inNoGasto.setValor("0");
		} else {
			inP611_5.setSoloLectura(true);
			inP611_5.setValor("0");
			if (indexOtros!=null) txtPicker.setItembyIndex(indexOtros);			
		}
		cargaInicial=false;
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
	
	public Integer getIndexOtros() {
		return indexOtros;
	}

	public void setIndexOtros(Integer indexOtros) {
		this.indexOtros = indexOtros;
	}
	
}
