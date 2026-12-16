package gob.inei.enaho.fragment.enaho01.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.GridComponent2;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.fragment.enaho01.Cap700AFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap700DEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.util.Date;

import util.NumberUtil;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion0;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class P700ADialog
extends DialogFragmentComponentWithoutXML
{
	private String p711n;
	private String p711;
	private String p712;
	
	public TextField txtPersona;
	
	GridComponent2 grid;
	@FieldAnnotation(orderIndex = 1)
	public IntegerField txtDesdeMes;
	Input1 inDesdeMes;
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txtDesdeAnho;
	Input1 inDesdeAnho;
	@FieldAnnotation(orderIndex = 3)
	public IntegerField txtHastaMes;
	Input1 inHastaMes;
	@FieldAnnotation(orderIndex = 4)
	public IntegerField txtHastaAnho;
	Input1 inHastaAnho;
	
	@FieldAnnotation(orderIndex = 5)
	public CheckBoxField cbActualidad;
	Input1 inActualidad;
	
	private Date fechaEntrevista;
		
	Formulario f;
	private Hogar hogar;	
	//private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	private LinearLayout ly713;
	
	public String fecha;
	Periodo interv;
	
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
				reg.agregar("P711N", p711n);
				
				reg.agregar("P711", p711);
				reg.agregar("P712", p712);
				
				reg.agregar("COMPLETO", "1");
				enaho01Service.guardarCap700APersonas(reg);
				
				//enaho01Service.guardarFecha700A(hogar);
				enaho01Service.guardarFecha700A(getActivity(),hogar,fecha);
			}
		});
		
		txtPersona = EnahoUtil.getTextField(getActivity(), altoComponente)
				.size(altoComponente, 600).readOnly();
		
		grid = new GridComponent2(getActivity(),3);		
		grid.addComponent(EnahoUtil.getLabelComponent(getActivity(), 100, altoComponente, ""));		
		grid.addComponent(EnahoUtil.getLabelComponent(getActivity(), 100, altoComponente, "Mes"));		
		grid.addComponent(EnahoUtil.getLabelComponent(getActivity(), 100, altoComponente, "Año"));
		
		grid.addComponent(EnahoUtil.getLabelComponent(getActivity(), 100, altoComponente, "Desde"));
		
		txtDesdeMes  = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(2);
		inDesdeMes = new IntegerFieldInput(txtDesdeMes)
		.setRangoValores(1, 12)
		.setEtiquetaCorta("Mes [desde]")
		.setOmitible(true,"99");		
		f.agregar("P713A", inDesdeMes);
		
		txtDesdeAnho = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(4);
		inDesdeAnho = new IntegerFieldInput(txtDesdeAnho).setEtiquetaCorta("Año [desde]");
		f.agregar("P713B", inDesdeAnho);
		
		grid.addComponent(txtDesdeMes);
		grid.addComponent(txtDesdeAnho);
		
		grid.addComponent(EnahoUtil.getLabelComponent(getActivity(), 100, altoComponente, "Hasta"));
		
		txtHastaMes  = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(2);
		
		inHastaMes = new IntegerFieldInput(txtHastaMes)
		.setRangoValores(1, 12)
		.setEtiquetaCorta("mes [hasta]")
		.setOmitible(true,"99")
		;
		f.agregar("P713C", inHastaMes);
		
		txtHastaAnho = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(4);
		inHastaAnho= new IntegerFieldInput(txtHastaAnho).setEtiquetaCorta("año [hasta]");
		f.agregar("P713D", inHastaAnho);
		
		grid.addComponent(txtHastaMes);
		grid.addComponent(txtHastaAnho);
		
		cbActualidad = new CheckBoxField(getActivity());		
		cbActualidad.setText("Hasta la actualidad");
		cbActualidad.setTag("1:0");
		inActualidad = new CheckBoxFieldInput(cbActualidad)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean hastaActualidad = valor.equals("1"); 
				if(hastaActualidad) {
					//Date hoy = new Date();
					if(interv!=null) {
						inHastaMes.setValor(DateUtil.DateToMesString(interv.getFin()));
						inHastaAnho.setValor(DateUtil.DateToAnhoString(interv.getFin()));
					}
				}
				
				inHastaMes.setSoloLectura(hastaActualidad);
				inHastaAnho.setSoloLectura(hastaActualidad);
			}
		})
		;
		f.agregar("P713E", inActualidad);
		
		
		f.addRestriccion(new Restriccion0() {			
			@Override
			public String validar() throws Exception {
				String c713a = NumberUtil.intStringToString(inDesdeMes.getValor(), 2);
				String c713b = inDesdeAnho.getValor();
				String c713c = NumberUtil.intStringToString(inHastaMes.getValor(), 2);
				String c713d = inHastaAnho.getValor();
				
		        if(Integer.parseInt(c713b + c713a) > Integer.parseInt(c713d + c713c)) {
	            	return "Revise el orden de las fechas [Desde] y [Hasta]";
		        }
		        
		        Periodo p = DateUtil.getUltimosMeses(12*3, fechaEntrevista, true);		        
		        if( Integer.parseInt(c713b + c713a) < Integer.parseInt(DateUtil.DateToAnhoMes(p.getInicio())) ) {
		        	return "Mes y/o Año [desde] fuera de rango";
	            }
		        
		        if( Integer.parseInt(c713d + c713c) > Integer.parseInt(DateUtil.DateToAnhoMes(p.getFin())) ) {
		        	return "Mes y/o Año [hasta] fuera de rango";
	            }
		        
				return null;
			}
		});
		
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.persona, txtPersona));
		//contenedor.addView(ly713 = createQuestionSection(R.string.p713, grid.component(), cbActualidad ));
		contenedor.addView(ly713 = createQuestionSection(R.string.p713,cbActualidad,grid.component()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		
		//fechaEntrevista = hogarService.getFechaEntrevista(hogar);
		fechaEntrevista = enaho01Service.findFecha700A(getActivity(),hogar);
		
		interv = DateUtil.getUltimosMeses(12*3,fechaEntrevista);
		String a = DateUtil.DateToNombreMes_Anho(interv.getInicio());
		String b = DateUtil.DateToNombreMes_Anho(interv.getFin());
		replaceText(ly713, Util.getListHashMap("$", a+" a "+b));
						
		Cap200Entity persona = enaho01Service.findCap200EntityByID(hogar, p711);
		txtPersona.setValue(persona.getOrdenNombresApellidosYMas());
		
		Cap700DEntity e = enaho01Service.findCap700APersonaEntity(hogar,p711,p712);
		UtilDNCE.entityToFormulario(e, f);
		
		
		
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		((Cap700AFragment)getParent()).limpiarGrupoProgramas();
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((Cap700AFragment)getParent()).cargarTabla();
		super.onCerrar();
	}

	public String getP711n() {
		return p711n;
	}

	public void setP711n(String p711n) {
		this.p711n = p711n;
	}

	public String getP711() {
		return p711;
	}

	public void setP711(String p711) {
		this.p711 = p711;
	}

	public String getP712() {
		return p712;
	}

	public void setP712(String p712) {
		this.p712 = p712;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}	

	
}
