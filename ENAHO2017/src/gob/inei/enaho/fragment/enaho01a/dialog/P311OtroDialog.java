	package gob.inei.enaho.fragment.enaho01a.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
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
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.AnexoEntity;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_300A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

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
import android.view.View;
import android.widget.LinearLayout;

public class P311OtroDialog
extends DialogFragmentComponentItem
{	
	private final P311Dialog fragmento;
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
	public List<Integer> total1;
	public List<Integer> total2;
	public List<Integer> total3;
	public List<Integer> total4;
	public List<Integer> total5;
	public List<Integer> total6;
	
	
	public IntegerField ntrab;
	protected IntegerFieldInput inntrab;
	
	public P311OtroDialog(P311Dialog fragmento) {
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
	public CAMPOENA01A_CAP_300 cap300;
	
	@FieldAnnotation(orderIndex = 1)
	public IntegerField txt311_1;
	Input1 inP311_1; 
	
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txt311_2;
	Input1 inP311_2;
	
	@FieldAnnotation(orderIndex = 3)
	public IntegerField txt311_3;
	Input1 inP311_3;
	
	@FieldAnnotation(orderIndex = 4)
	public IntegerField txt311_4;
	Input1 inP311_4;
	
	@FieldAnnotation(orderIndex = 5)
	public IntegerField txt311_5;
	Input1 inP311_5;
	
	@FieldAnnotation(orderIndex = 6)
	public IntegerField txt311_6;
	Input1 inP311_6;
	
	@FieldAnnotation(orderIndex = 7)
	public IntegerField txt311_7;
	Input1 inP311_7;
		
	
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
				reg.agregar("CODPERSO", miembro.p201);
				reg.agregar("P311N", cod);
				//ocurrencia="01";
				reg.agregar("P311N1", ocurrencia);
				
				try {
					if (editar) ocurrencia=subcod;  
					else ocurrencia = enaho01AService.findSiguienteNumero30XN1(hogar, "P311N1",cod,"300A",miembro.p201);
					reg.agregar("P311N1", ocurrencia);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
				
				reg.agregar("P311", "1");
				
				if (StringUtil.StringtoInt(inP311_1.getValor())==0) {reg.agregar("P311A1", "0"); reg.agregar("P311B", "0");} else reg.agregar("P311A1", "1");
				if (StringUtil.StringtoInt(inP311_2.getValor())==0) {reg.agregar("P311A2", "0"); reg.agregar("P311D2", "0");} else reg.agregar("P311A2", "2");
				if (StringUtil.StringtoInt(inP311_3.getValor())==0) {reg.agregar("P311A3", "0"); reg.agregar("P311D3", "0");} else reg.agregar("P311A3", "3");
				if (StringUtil.StringtoInt(inP311_4.getValor())==0) {reg.agregar("P311A4", "0"); reg.agregar("P311D4", "0");} else reg.agregar("P311A4", "4");
				if (StringUtil.StringtoInt(inP311_5.getValor())==0) {reg.agregar("P311A5", "0"); reg.agregar("P311D5", "0");} else reg.agregar("P311A5", "5");
				if (StringUtil.StringtoInt(inP311_6.getValor())==0) {reg.agregar("P311A6", "0"); reg.agregar("P311D6", "0");} else reg.agregar("P311A6", "6");
				if (StringUtil.StringtoInt(inP311_7.getValor())==0) {reg.agregar("P311A7", "0"); reg.agregar("P311D7", "0");} else reg.agregar("P311A7", "7");
			
				reg.agregar("COMPLETO", "1");
				enaho01AService.guardarCap311(reg);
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
				reg.agregar("PREGUNTA", "P311-"+cod);								
				reg.agregar("OCURRENCIA", ocurrencia);
				reg.agregar("DESCRIPCION", txtPicker.getTxtField().getText().toString());
				reg.agregar("COMPLETO", "1");
				//enaho01Service.guardarOtrosHogar(hogar,"P311A-"+cod+"-"+miembro.p201, ocurrencia,txtPicker.getTxtField().getText().toString());
				TextField temp = EnahoUtil.getTextField(getActivity(), altoComponente).soloTexto();
				temp.setMaxLength(70);
				TextFieldInput temp2 = new TextFieldInput(temp);
				temp2.setValor(txtPicker.getTxtField().getText().toString());
				enaho01AService.guardarOtrosPersona(miembro, "P311A-"+cod, ocurrencia,temp2.getValor()); 
			}
		});
		f2.agregar("COMPLETO", "1");
		
		label1 = new LabelComponent(getActivity()).text("Comprado?").colorFondo(R.color.light_plono).size(altoComponente+30, 130).centrar();
		label2 = new LabelComponent(getActivity()).text("Autoconsumo?").colorFondo(R.color.light_plono).size(altoComponente+30, 130).centrar();
		label3 = new LabelComponent(getActivity()).text("Autosuministro").colorFondo(R.color.light_plono).size(altoComponente+30, 130).centrar();
		label4 = new LabelComponent(getActivity()).text("Pago en especie?").colorFondo(R.color.light_plono).size(altoComponente+30, 130).centrar();
		label5 = new LabelComponent(getActivity()).text("Otros hogares?").colorFondo(R.color.light_plono).size(altoComponente+30, 130).centrar();
		label6 = new LabelComponent(getActivity()).text("Programa Social?").colorFondo(R.color.light_plono).size(altoComponente+30, 130).centrar();
		label7 = new LabelComponent(getActivity()).text("Otro?").colorFondo(R.color.light_plono).size(altoComponente+30, 130).centrar();
				
		txtPicker = new TextPickerItem<AnexoEntity>(getActivity());
		//List<AnexoEntity> anexos = enaho01Service.findByAnexosByCategoria("311","71");
		AnexoEntity itemAnexo = new AnexoEntity();
		itemAnexo.orden="";
		itemAnexo.descripcion="";
		txtPicker.agregar(itemAnexo);
//		for(AnexoEntity it : anexos) { // @observacion P311_otros.docx
//			txtPicker.agregar(it); 
//		}
		
		txtPicker.getTxtField().alfanumerico().readOnly(false).setSize(altoComponente, 550);
		
		txt311_1 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 130).maxLength(7);				
		inP311_1 = new IntegerFieldInput(txt311_1);
		f.agregar("P311B", inP311_1);
		
		txt311_2 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 130).maxLength(7);
		inP311_2 = new IntegerFieldInput(txt311_2);
		f.agregar("P311D2", inP311_2);
		
		txt311_3 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 130).maxLength(7);
		inP311_3 = new IntegerFieldInput(txt311_3);
		f.agregar("P311D3", inP311_3);
		
		txt311_4 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 130).maxLength(7);
		inP311_4 = new IntegerFieldInput(txt311_4);
		f.agregar("P311D4", inP311_4);
		
		txt311_5 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 130).maxLength(7);
		inP311_5 = new IntegerFieldInput(txt311_5);
		f.agregar("P311D5", inP311_5);
		
		txt311_6 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 130).maxLength(7);
		inP311_6 = new IntegerFieldInput(txt311_6);
		f.agregar("P311D6", inP311_6);
		
		txt311_7 = EnahoUtil.getIntegerField(getActivity(), altoComponente).size(altoComponente, 130).maxLength(7);
		inP311_7 = new IntegerFieldInput(txt311_7)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {	
					if (txtPicker.getTxtField().getText().toString().equals("")) return "Debe ingresar la descripción del gasto"; 
					
//					if ((Integer.valueOf(valor) + Integer.valueOf(inP311_1.getValor()) + Integer.valueOf(inP311_2.getValor())  + Integer.valueOf(inP311_3.getValor())
//					+ Integer.valueOf(inP311_4.getValor()) + Integer.valueOf(inP311_5.getValor()) + Integer.valueOf(inP311_6.getValor()) )==0) {
//						return "Al menos un valor debe ser mayor que cero";
//					}
					
					Integer suma = 0; 
					if (!inP311_7.isVacio()) suma = suma + Integer.valueOf(valor);
					if (!inP311_1.isVacio()) suma = suma + Integer.valueOf(inP311_1.getValor());
					if (!inP311_2.isVacio()) suma = suma + Integer.valueOf(inP311_2.getValor());
					if (!inP311_3.isVacio()) suma = suma + Integer.valueOf(inP311_3.getValor());
					if (!inP311_4.isVacio()) suma = suma + Integer.valueOf(inP311_4.getValor());
					if (!inP311_5.isVacio()) suma = suma + Integer.valueOf(inP311_5.getValor());
					if (!inP311_6.isVacio()) suma = suma + Integer.valueOf(inP311_6.getValor());
					if (suma == 0) return "Al menos un valor debe ser mayor que cero";
					
				return null;
			}
		});
		f.agregar("P311D7", inP311_7);						
		//f.setRequeridoInicial(true);
		
		//No debi poner esto
//		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
//			label1.setVisibility(View.GONE);
//			txt311_1.setVisibility(View.GONE);
//			label2.setVisibility(View.GONE);
//			txt311_2.setVisibility(View.GONE);
//			label3.setVisibility(View.GONE);
//			txt311_3.setVisibility(View.GONE);
//			label4.setVisibility(View.GONE);
//			txt311_4.setVisibility(View.GONE);
//			label5.setVisibility(View.GONE);
//			txt311_5.setVisibility(View.GONE);
//			//label6.setVisibility(View.GONE);
//			//txt311_6.setVisibility(View.GONE);
//			label7.setVisibility(View.GONE);
//			txt311_7.setVisibility(View.GONE);
//			
//			
//		}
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
		contenedor.addView(createQuestionSection(0,lyPicker));		
		lydetalle = new LinearLayout(getActivity());
		lydetalle.setOrientation(LinearLayout.VERTICAL);
		lydetalle.setGravity(Gravity.CENTER);		 
		contenedor.addView(createQuestionSection(0, createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, label1,label2,label3,label4), createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, txt311_1,txt311_2,txt311_3,txt311_4)));		
		contenedor.addView(createQuestionSection(0, createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, label5,label6,label7), createLy(LinearLayout.HORIZONTAL, Gravity.CENTER, txt311_5,txt311_6,txt311_7))); //@observacion Otros - mejor visibilidad de cuadro en vertical.docx
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		f.limpiar();
		cap300 = enaho01AService.findCap300Entity(miembro);
		List<AnexoEntity> anexos = null;
		if (cap300!=null && cap300.p301a!=null && (cap300.p301a.equals("07") || cap300.p301a.equals("08") || cap300.p301a.equals("09") || cap300.p301a.equals("10") || cap300.p301a.equals("11") || cap300.p301a.equals("13") || cap300.p301a.equals("14"))) 
			anexos = enaho01Service.findByAnexosByCategoriaOrderByDescripcion("311","72");  // @observacion P311_otros.docx
		else 
			anexos = enaho01Service.findByAnexosByCategoriaOrderByDescripcion("311","71"); // @observacion P311_otros.docx
		for(AnexoEntity it : anexos) {
			txtPicker.agregar(it);
		}
		
		if (editar) {
			txtPicker.getTxtField().setText(producto);
			CAMPOENA01A_CAP_300A e = enaho01AService.findCap311(miembro, cod, subcod);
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
