package gob.inei.enaho.fragment.enaho01;

import java.util.ArrayList;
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
import gob.inei.enaho.model.entity.CapMigracion200CEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import util.android.form.respuesta.EditTextInput;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap200CDialog 
extends DetalleDialog<CapMigracion200CEntity>
{
	
	public GridComponentEnaho gridP17;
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
		
	GridComponentEnaho gridP18;
	@FieldAnnotation(orderIndex = 5)
	public IntegerField txtP18anhos;
	Input1 inP18anhos;
	@FieldAnnotation(orderIndex = 6)
	public IntegerField txtP18meses;
	Input1 inP18meses;
	
	UbigeoComponent ubP19;
	Input1 inP19;
	@FieldAnnotation(orderIndex = 7)
	public CheckBoxField cbP19;
	Input1 inP19ns;
		
	@FieldAnnotation(orderIndex = 8)
	public RadioGroupOtherField rgP20;
	Input1 inP20;
	
	@FieldAnnotation(orderIndex = 9)
	public RadioGroupOtherField rgP21;
	Input1 inP21;	
				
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
				reg.agregar("P16", getEntity().p16);
				
				CAMPOMIGRACION cap = enaho01Service.findCapMigracion(hogar);
				if(cap==null) {
					RegistroImpl reg1 = new RegistroImpl();
					reg1.agregar("CONGLOME", getEntity().conglome);
					reg1.agregar("VIVIENDA", getEntity().vivienda);
					reg1.agregar("HOGAR", getEntity().hogar);
					enaho01Service.guardarCapMigracion(reg1);
				}
				enaho01Service.guardarCapMigracion200C(reg);
			}
		});
		
				
		gridP17 = new GridComponentEnaho(this.getActivity(),2);				
		gridP17.agregarLabelComponent(R.string.mP4_nom1, altoComponente, 200);
		txtNombre1 = gridP17.agregarTextField(altoComponente, 300).soloTexto();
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
		f.agregar("P17A", inNombre1);
		
		gridP17.agregarLabelComponent(R.string.mP4_nom2, altoComponente, 200);
		txtNombre2 = gridP17.agregarTextField(altoComponente, 300).soloTexto();
		inNombre2 = new EditTextInput(txtNombre2)
		;
		f.agregar("P17B", inNombre2);

		gridP17.agregarLabelComponent(R.string.mP4_ape1, altoComponente, 200);
		txtApellidoPaterno = gridP17.agregarTextField(altoComponente, 300).soloTexto();
		inApellidoPaterno = new EditTextInput(txtApellidoPaterno).setRequerido(true);
		f.agregar("P17C", inApellidoPaterno);
		
		gridP17.agregarLabelComponent(R.string.mP4_ape2, altoComponente, 200);
		txtApellidoMaterno = gridP17.agregarTextField(altoComponente, 300).soloTexto();
		inApellidoMaterno = new EditTextInput(txtApellidoMaterno).setRequerido(true);
		f.agregar("P17D", inApellidoMaterno);
				
		gridP18 = new GridComponentEnaho(this.getActivity(),2);				
		
		gridP18.agregarLabelComponent(R.string.mP6_anho, altoComponente, 200);		
		txtP18anhos = EnahoUtil.getIntegerField(getActivity(), altoComponente)
				.maxLength(4);
		gridP18.addComponent(txtP18anhos);
		inP18anhos = new IntegerFieldInput(txtP18anhos)
		.setEtiquetaCorta("Años")							
		;
		f.agregar("P18A", inP18anhos);	
		
		gridP18.agregarLabelComponent(R.string.mP6_mes, altoComponente, 200);
		txtP18meses = EnahoUtil.getIntegerField(getActivity(), altoComponente)
				.maxLength(2);		
		gridP18.addComponent(txtP18meses);
		inP18meses = new IntegerFieldInput(txtP18meses)	
		.setEtiquetaCorta("Meses")				
		;
		f.agregar("P18B", inP18meses);
		
		ubP19 = new UbigeoComponent(this,altoComponente, true);
		ubP19.setListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {	
				
			}
		});
		inP19 = new UbigeoComponentInput(ubP19)
		;	
		f.agregar("P19U",inP19);
		
		cbP19 = new CheckBoxField(getActivity());
		cbP19.setTag("1:0");
		cbP19.setText("1. NO SABE");
		inP19ns = new CheckBoxFieldInput(cbP19)
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				inP19.setRelevancia(!"1".equals(valor));
			}
		})
		;
		f.agregar("P19NS",inP19ns);
		
		rgP20 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP20 = new RadioGroupOtherFieldInput(rgP20)
		.agregar("1", "Mejorar sus ingresos")
		.agregar("2", "Búsqueda de trabajo")		
		.agregar("3", "Pérdida de trabajo")
		.agregar("4", "Por el COVID - 19")
		.agregar("5", "Por otros motivos de salud")
		.agregar("6", "Educación / estudios")
		.agregar("7", "Familiar (asuntos familiares)")
		.agregar("8", "Mejorar sus condiciones de vida")
		.agregarOtro("9", "Otro", "P20O")
		.agregar("10", "NO SABE")
		;		
		f.agregar("P20", inP20);
		
		rgP21 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP21 = new RadioGroupOtherFieldInput(rgP21)
		.agregar("1", "Quedarse a vivir allí")
		.agregar("2", "Regresar al lugar de donde vine")		
		.agregar("3", "Irse a otro lado")
		.agregarOtro("4", "Otro", "P21O")
		.agregar("5", "NO SABE")
		;		
		f.agregar("P21", inP21);
				
		f.setRequeridoInicial(true);
		inNombre2.setRequerido(false);
		inApellidoMaterno.setRequerido(false);
		
	}	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		layoutsNombre = new ArrayList<LinearLayout>();
		LinearLayout ly;
		contenedor.addView(createQuestionSection(R.string.mP17,gridP17.component()));
		contenedor.addView(ly=createQuestionSection(R.string.mP18,gridP18.component()));
		layoutsNombre.add(ly);		
		contenedor.addView(ly=createQuestionSection(R.string.mP19,ubP19.getBtnBuscarDistrito(),ubP19.getComponent(),cbP19));
		layoutsNombre.add(ly);
		contenedor.addView(ly=createQuestionSection(R.string.mP20,rgP20));
		layoutsNombre.add(ly);
		contenedor.addView(ly=createQuestionSection(R.string.mP21,rgP21));
		layoutsNombre.add(ly);
		
	}
	
	@SuppressLint("DefaultLocale")
	@Override
	protected void cargarDatosOrThrow() throws Exception {		
		CapMigracion200CEntity e = enaho01Service.findCapMigracion200C(getEntity());
		UtilDNCE.entityToFormulario(e, f);		
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}
	
	public Hogar getHogar() {
		return hogar;
	}

	public Cap200CDialog setHogar(Hogar hogar) {
		this.hogar = hogar;
		return this;
	}

}
