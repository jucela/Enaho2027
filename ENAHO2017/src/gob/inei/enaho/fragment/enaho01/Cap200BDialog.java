package gob.inei.enaho.fragment.enaho01;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import android.annotation.SuppressLint;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.detalle.DetalleDialog;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.UbigeoComponentInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.UbigeoComponent;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOMIGRACION;
import gob.inei.enaho.model.entity.CapMigracion200BEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.EditTextInput;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInput;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap200BDialog 
extends DetalleDialog<CapMigracion200BEntity>
{
	public GridComponentEnaho gridP4;
	@FieldAnnotation(orderIndex = 1)
	public TextField txtNombre1;	
	public Input1 inNombre1;
	@FieldAnnotation(orderIndex = 2)
	public TextField txtNombre2;	
	public Input1 inNombre2;
	@FieldAnnotation(orderIndex = 3)
	public TextField txtApellidoPaterno;
	public Input1 inApellidoPaterno;
	@FieldAnnotation(orderIndex = 4)
	public TextField txtApellidoMaterno;
	public Input1 inApellidoMaterno;	
	
	@FieldAnnotation(orderIndex = 5)
	public RadioGroupOtherField rgP5;
	Input1 inP5;
	
	GridComponentEnaho gridP6;
	@FieldAnnotation(orderIndex = 6)
	public IntegerField txtP6anhos;
	Input1 inP6anhos;
	@FieldAnnotation(orderIndex = 7)
	public IntegerField txtP6meses;
	Input1 inP6meses;
	
	GridComponentEnaho gridP7;
	@FieldAnnotation(orderIndex = 8)
	public IntegerField txtP7anhos;
	Input1 inP7anhos;
	@FieldAnnotation(orderIndex = 9)
	public IntegerField txtP7meses;
	Input1 inP7meses;
	
	UbigeoComponent ubP8;
	Input1 inP8;
	@FieldAnnotation(orderIndex = 10)
	public CheckBoxField cbP8;
	Input1 inP8ns;
		
	@FieldAnnotation(orderIndex = 11)
	public RadioGroupOtherField rgP9;
	Input1 inP9;
	
	@FieldAnnotation(orderIndex = 12)
	public RadioGroupOtherField rgP10;
	Input1 inP10;
	
	GrupoInput gExt;
	
	@FieldAnnotation(orderIndex = 13)
	public RadioGroupOtherField rgP11;
	Input1 inP11;
	
	@FieldAnnotation(orderIndex = 14)
	public RadioGroupOtherField rgP12;
	Input1 inP12;
	LinearLayout ly12;
	
	@FieldAnnotation(orderIndex = 15)
	public RadioGroupOtherField rgP13;
	Input1 inP13;
	
//	ButtonComponent btnObs;
				
	Formulario f;
	Hogar hogar;
	
	List<LinearLayout> layoutsNombre;
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
		
	@Override
	protected void buildFields() throws Exception {
				
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", getEntity().conglome);
				reg.agregar("VIVIENDA", getEntity().vivienda);
				reg.agregar("HOGAR", getEntity().hogar);
				reg.agregar("CODIGO", getEntity().codigo);
				reg.agregar("P3", getEntity().p3);
				
				CAMPOMIGRACION cap = enaho01Service.findCapMigracion(hogar);
				if(cap==null) {
					RegistroImpl reg1 = new RegistroImpl();
					reg1.agregar("CONGLOME", getEntity().conglome);
					reg1.agregar("VIVIENDA", getEntity().vivienda);
					reg1.agregar("HOGAR", getEntity().hogar);
					enaho01Service.guardarCapMigracion(reg1);
				}
				enaho01Service.guardarCapMigracion200B(reg);
			}
		});
		
				
		gridP4 = new GridComponentEnaho(this.getActivity(),2);				
		gridP4.agregarLabelComponent(R.string.mP4_nom1, altoComponente, 200);
		txtNombre1 = gridP4.agregarTextField(altoComponente, 300).soloTexto();
		inNombre1 = new EditTextInput(txtNombre1)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(layoutsNombre!=null) {
					for(LinearLayout ly : layoutsNombre ) {
						replaceText(ly, Util.getListHashMap("$", valor));	
					}
				}
			}
		})
		;
		f.agregar("P4A", inNombre1);
		
		gridP4.agregarLabelComponent(R.string.mP4_nom2, altoComponente, 200);
		txtNombre2 = gridP4.agregarTextField(altoComponente, 300).soloTexto();
		inNombre2 = new EditTextInput(txtNombre2)
		;
		f.agregar("P4B", inNombre2);

		gridP4.agregarLabelComponent(R.string.mP4_ape1, altoComponente, 200);
		txtApellidoPaterno = gridP4.agregarTextField(altoComponente, 300).soloTexto();
		inApellidoPaterno = new EditTextInput(txtApellidoPaterno).setRequerido(true);
		f.agregar("P4C", inApellidoPaterno);
		
		gridP4.agregarLabelComponent(R.string.mP4_ape2, altoComponente, 200);
		txtApellidoMaterno = gridP4.agregarTextField(altoComponente, 300).soloTexto();
		inApellidoMaterno = new EditTextInput(txtApellidoMaterno).setRequerido(true);
		f.agregar("P4D", inApellidoMaterno);
		
		rgP5 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP5 = new RadioGroupOtherFieldInput(rgP5)
		.agregar("1", "HOMBRE")
		.agregar("2", "MUJER")		
		;
		f.agregar("P5", inP5);
		
		gridP6 = new GridComponentEnaho(this.getActivity(),2);				
		
		gridP6.agregarLabelComponent(R.string.mP6_anho, altoComponente, 200);		
		txtP6anhos = EnahoUtil.getIntegerField(getActivity(), altoComponente)
				.maxLength(2);
		gridP6.addComponent(txtP6anhos);
		inP6anhos = new IntegerFieldInput(txtP6anhos)				
		.setEtiquetaCorta("Años")					
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				int anhos = StringUtil.StringtoInt(valor);
				inP11.setRelevancia(anhos>=3);
			}
		})
		;
		f.agregar("P6A", inP6anhos);	
		
		gridP6.agregarLabelComponent(R.string.mP6_mes, altoComponente, 200);
		txtP6meses = EnahoUtil.getIntegerField(getActivity(), altoComponente)
				.maxLength(2);		
		gridP6.addComponent(txtP6meses);
		inP6meses = new IntegerFieldInput(txtP6meses)		
		.excluir((IntegerFieldInput)inP6anhos)
		.setEtiquetaCorta("Meses")				
		;
		f.agregar("P6B", inP6meses);
		
		gridP7 = new GridComponentEnaho(this.getActivity(),2);				
		
		gridP7.agregarLabelComponent(R.string.mP6_anho, altoComponente, 200);		
		txtP7anhos = EnahoUtil.getIntegerField(getActivity(), altoComponente)
				.maxLength(4);
		gridP7.addComponent(txtP7anhos);
		inP7anhos = new IntegerFieldInput(txtP7anhos)
		.setEtiquetaCorta("Años")							
		;
		f.agregar("P7A", inP7anhos);	
		
		gridP7.agregarLabelComponent(R.string.mP6_mes, altoComponente, 200);
		txtP7meses = EnahoUtil.getIntegerField(getActivity(), altoComponente)
				.maxLength(2);		
		gridP7.addComponent(txtP7meses);
		inP7meses = new IntegerFieldInput(txtP7meses)
		.setEtiquetaCorta("Meses")				
		;
		f.agregar("P7B", inP7meses);
		
		ubP8 = new UbigeoComponent(this,altoComponente, true);
		ubP8.setListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {	
				if(!valor.isEmpty())
					gExt.setRelevancia(valor.length()==4);
			}
		});
		inP8 = new UbigeoComponentInput(ubP8)
		;	
		f.agregar("P8U",inP8);
		
		cbP8 = new CheckBoxField(getActivity());
		cbP8.setTag("1:0");
		cbP8.setText("1. NO SABE");
		inP8ns = new CheckBoxFieldInput(cbP8)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				inP8.setRelevancia(!"1".equals(valor));
				if("1".equals(valor)) {
					gExt.setRelevancia(false);
				}
			}
		})
		;
		f.agregar("P8NS",inP8ns);
		
		rgP9 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP9 = new RadioGroupOtherFieldInput(rgP9)
		.agregar("1", "Mejorar sus ingresos")
		.agregar("2", "Búsqueda de trabajo")		
		.agregar("3", "Pérdida de trabajo")
		.agregar("4", "Por el COVID - 19")
		.agregar("5", "Por otros motivos de salud")
		.agregar("6", "Educación / estudios")
		.agregar("7", "Familiar (asuntos familiares)")
		.agregar("8", "Mejorar sus condiciones de vida")
		.agregarOtro("9", "Otro", "P9O")
		.agregar("10", "NO SABE")
		;		
		f.agregar("P9", inP9);
		
		rgP10 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP10 = new RadioGroupOtherFieldInput(rgP10)
		.agregar("1", "Quedarse a vivir allí")
		.agregar("2", "Regresar a vivir aquí")		
		.agregar("3", "Irse a vivir a otro lado")
		.agregarOtro("4", "Otro", "P10O")
		.agregar("5", "NO SABE")
		;		
		f.agregar("P10", inP10);
		
		gExt = new GrupoInputImpl(null);
		
		rgP11 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP11 = new RadioGroupOtherFieldInput(rgP11)
		.agregar("1", "Sin nivel")
		.agregar("2", "Educación inicial")		
		.agregar("3", "Primaria incompleta")
		.agregar("4", "Primaria completa")
		.agregar("5", "Secundaria incompleta")
		.agregar("6", "Secundaria completa")
		.agregar("7", "Sup. no univ. incompleta")
		.agregar("8", "Sup. no univ. completa")
		.agregar("9", "Sup. univ. incompleta")
		.agregar("10", "Sup. univ. completa")
		.agregar("11", "Postgrado")
		;		
		f.agregar("P11", inP11);
		gExt.agregar(inP11);
		
		rgP12 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP12 = new RadioGroupOtherFieldInput(rgP12)
		.agregar("1", "Si")
		.agregar("2", "No")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				inP13.setRelevancia("1".equals(valor));
			}
		})
		;		
		f.agregar("P12", inP12);
		gExt.agregar(inP12);
		
		rgP13 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);		
		inP13 = new RadioGroupOtherFieldInput(rgP13)
		.agregar("1", "Quincena")
		.agregar("2", "Mensual")		
		.agregar("3", "Cada 2 meses")
		.agregar("4", "Cada 3 meses")
		.agregar("5", "Cada 6 meses")
		.agregar("6", "Una vez al año")
		.agregarOtro("7", "Otro", "P13O")
		;		
		f.agregar("P13", inP13);
		gExt.agregar(inP13);
		
		f.setRequeridoInicial(true);
		inNombre2.setRequerido(false);
		inApellidoMaterno.setRequerido(false);
		
	}	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		layoutsNombre = new ArrayList<LinearLayout>();
		LinearLayout ly;
		contenedor.addView(createQuestionSection(R.string.mP4,gridP4.component()));		
		contenedor.addView(ly=createQuestionSection(R.string.mP5,rgP5));
		layoutsNombre.add(ly);
		contenedor.addView(ly=createQuestionSection(R.string.mP6,gridP6.component()));
		layoutsNombre.add(ly);
		contenedor.addView(ly=createQuestionSection(R.string.mP7,gridP7.component()));
		layoutsNombre.add(ly);
		contenedor.addView(ly=createQuestionSection(R.string.mP8,ubP8.getBtnBuscarDistrito(),ubP8.getComponent(),cbP8));
		layoutsNombre.add(ly);
		contenedor.addView(ly=createQuestionSection(R.string.mP9,rgP9));
		layoutsNombre.add(ly);
		contenedor.addView(ly=createQuestionSection(R.string.mP10,rgP10));
		layoutsNombre.add(ly);
		
		contenedor.addView(ly=createQuestionSection(R.string.mP11,rgP11));
		inP11.setContenedor(new ContenedorGoneView(ly));
		layoutsNombre.add(ly);
		
		contenedor.addView(ly=createQuestionSection(R.string.mP12,rgP12));
		inP12.setContenedor(new ContenedorGoneView(ly));
		layoutsNombre.add(ly);		
		ly12 = ly;
		
		contenedor.addView(ly=createQuestionSection(R.string.mP13,rgP13));
		inP13.setContenedor(new ContenedorGoneView(ly));
		layoutsNombre.add(ly);
		
//		btnObs = new ButtonComponent(getActivity());
//		btnObs.setSize(300, altoComponente);
//		btnObs.setText("Observaciones");
//		btnObs.setOnClickListener(new View.OnClickListener() {		
//			@Override
//			public void onClick(View v) {
//				((CuestionarioFragmentActivity) getActivity()).abrirObservacionesEnaho01(hogar, "M200B", getEntity().codigo, (FragmentForm) getParent()); 
//			}
//		});
	}
	
	@SuppressLint("DefaultLocale")
	@Override
	protected void cargarDatosOrThrow() throws Exception {		
		CapMigracion200BEntity e = enaho01Service.findCapMigracion200B(getEntity());
		UtilDNCE.entityToFormulario(e, f);
		
		//Date fecha200 = enaho01Service.findFecha200(getActivity(),hogar);		
		Periodo p12 = DateUtil.getUltimosMeses(12, new Date());
		replaceText(ly12, Util.getListHashMap("*", p12.getInicioFinStringNombreMes_Anho().toUpperCase() ));
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}
	
	public Hogar getHogar() {
		return hogar;
	}

	public Cap200BDialog setHogar(Hogar hogar) {
		this.hogar = hogar;
		return this;
	}

}
