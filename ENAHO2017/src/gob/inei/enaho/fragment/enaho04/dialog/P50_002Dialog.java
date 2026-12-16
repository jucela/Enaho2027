package gob.inei.enaho.fragment.enaho04.dialog;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho04.Cap50Fragment_002;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_1;
import gob.inei.enaho.model.entity.CAMPOENA04_CAP_4;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.sql.SQLException;

import util.StringUtil;
import util.form.CuestionarioContext;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class P50_002Dialog
extends DialogFragmentComponentWithoutXML
{
	protected String codperso;
	protected String activid;
	protected String e24a;

	public int ancho_label = 180;
	GridComponentEnaho grid24e;
		
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgE24B;
	protected  RadioGroupOtherFieldInput inE24B;
	
	@FieldAnnotation(orderIndex=2)
	public IntegerField txtE24C;
	protected Input1 inE24C;
	
	@FieldAnnotation(orderIndex=3)
	public SpinnerField spE24D; 
	SpinnerFieldInput inE24D;
	
	@FieldAnnotation(orderIndex=4)
	public IntegerField txtE24E1;
	protected Input1 inE24E1;
	
	@FieldAnnotation(orderIndex=5)
	public IntegerField txtE24E2;
	protected Input1 inE24E2;
	
	@FieldAnnotation(orderIndex=6)
	public IntegerField txtE24F;
	protected Input1 inE24F;
	
	@FieldAnnotation(orderIndex=7)
	public IntegerField txtE24G;
	protected Input1 inE24G;
	
	@FieldAnnotation(orderIndex=8)
	public RadioGroupOtherField rgE24H; 
	protected RadioGroupOtherFieldInput inE24H;
	
	@FieldAnnotation(orderIndex=9)
	public RadioGroupOtherField rgE24I; 
	protected RadioGroupOtherFieldInput inE24I;
			
	
	protected Formulario f;
	protected Hogar hogar;	
	protected CAMPOENA04_CAP_1 cap1;
	public CAMPOENA04_CAP_4 e;
	//private final HogarService hogarService = AppContext.getServices().getHogarService();
	protected final Enaho04Service enaho04Service = AppContext.getServices().getEnaho04Service();
	
	
	protected final Cap50Fragment_002 fragmento;
	
	public P50_002Dialog(Cap50Fragment_002 fragmento) {
		this.fragmento = fragmento;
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
				reg.agregar("CODPERSO", codperso);				
				reg.agregar("ACTIVID", activid);
				reg.agregar("E24A", e24a);
				
				reg.agregar("COMPLETO", "1");
				enaho04Service.guardarCap40(reg);
			}
		});
		
				
		rgE24B = new RadioGroupOtherField(this.getActivity()).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);	
		inE24B = new RadioGroupOtherFieldInput(rgE24B)
		.agregar("1", "Hombre")
		.agregar("2", "Mujer");
		
		f.agregar("E24B",inE24B);
		
		
		txtE24C = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		txtE24C.setMaxLength(2);
		inE24C = new IntegerFieldInput(txtE24C);
		inE24C.setOmitible(true,Input.MISSING_2);
		
		inE24C.addRestriccionInmediata(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				
				if(!valor.isEmpty()) { 
					int tot_anios = Integer.parseInt(valor);
									
					//int npersonas = findCantidadPersonasCap50_24a(cap1);					
					
					if(tot_anios < 6 && tot_anios!=99) {
						return "Ingrese de 6 a 98 años ó 99 si es omisión";
						}
				}
				return null;
			}
		});
		
		
		f.agregar("E24C", inE24C);
		
		
		spE24D = EnahoUtil.getSpinnerField(getActivity(), altoComponente);

		inE24D = new SpinnerFieldInput(spE24D)
		.agregar("1", "Sin nivel")
		.agregar("2", "Educación inicial")
		.agregar("3", "Primaria")
		.agregar("4", "Secundaria")
		.agregar("5", "Sup. no universitaria")
		.agregar("6", "Sup. universitaria");
		
		f.agregar("E24D",inE24D);
		
		
		Restriccion1 restriccion6 = new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
								
				String edad = inE24E1.getValor();
				String meses = inE24E2.getValor();
				
				if( (edad.equals("0") && meses.equals("0")) ||
						(edad.equals("") && meses.equals("0")) ||
						(edad.equals("0") && meses.equals("")) ||
						(edad.equals("") && meses.equals("")) ) {
						return "El año y el mes no pueden ser ceros al mismo tiempo";					
					}
				return null;
			}
		}; 	
		
		
		txtE24E1 = EnahoUtil
				.getIntegerField(getActivity(), altoComponente)
				.maxLength(2)
				;
				
		
		inE24E1 = new IntegerFieldInput(txtE24E1)
		.setEtiquetaCorta("Años")	
		.addRestriccion(restriccion6)
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				int edad = StringUtil.StringtoInt(valor);
				
				if(edad>98) {
					return "Ingrese una cantidad de años correcto";
				}
			
				return null;
			}
		})
		
		;
		f.agregar("E24E1", inE24E1);	
		
		txtE24E2 = EnahoUtil.getIntegerField(getActivity(), altoComponente)
				.maxLength(2);		
		inE24E2 = new IntegerFieldInput(txtE24E2)
		//PREGUNTA: P208A  ¿QUE EDAD TIENE EN AÑOS CUMPLIDOS? 
		//VERIFICACION: Si P208A (años) > 0  -->  P208A (meses) = Blanco ó Saltar a P208A1

		.setEtiquetaCorta("Meses")
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				int meses = StringUtil.StringtoInt(valor);				
				
				if(!valor.isEmpty()) {	
					if(!(meses>=0 && meses<=11)) {
						return "La edad debe estar entre 0 y 11 meses";
					}
				}		
				return null;
			}
		})
		;
		f.agregar("E24E2", inE24E2);
		
		grid24e = new GridComponentEnaho(this.getActivity(),2);		
		grid24e.agregarLabelComponent(R.string.anhos, altoComponente, 200);
		grid24e.addComponent(txtE24E1);
		grid24e.agregarLabelComponent(R.string.meses, altoComponente, 200);
		grid24e.addComponent(txtE24E2);

		txtE24F = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		inE24F = new IntegerFieldInput(txtE24F);
		inE24F.setOmitible(true,Input.MISSING_3);
		inE24F.addRestriccionInmediata(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				
				if(!valor.isEmpty()) { 
					int tot_horas = Integer.parseInt(valor);
									
					//int npersonas = findCantidadPersonasCap50_24a(cap1);					
					if(tot_horas == 0) {
						return "Debe ingresar un total de horas trabajadas";
						}
							
					if(tot_horas > 112) {
						return "Las horas trabajadas van 1 a 112 ó 999 si es omisión";
						}
				}
				return null;
			}
		});
		f.agregar("E24F", inE24F);
		
		
		txtE24G = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		inE24G = new IntegerFieldInput(txtE24G)
		.setRequerido(true);
		
		inE24G.addRestriccionInmediata(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				// TODO Auto-generated method stub
				
				if(!valor.isEmpty()) {
				int monto = Integer.parseInt(valor);
				int remunerados = Integer.parseInt(cap1.e8b);
				int noremunerados = Integer.parseInt(cap1.e8c);
				
				//int npersonas = findCantidadPersonasCap50_24a(cap1);
				
				
				int totalremunerados = enaho04Service.findCantidadPersonasRemuneradosDetCap50_24a(cap1, e24a);
				int totalnoremunerados = enaho04Service.findCantidadPersonasNoRemuneradosDetCap50_24a(cap1, e24a);
				
				if(monto > 0) {
					if(totalremunerados >= Integer.parseInt(cap1.e8b)) {
						return "No puede agregar más de " + cap1.e8b + " trabajadores remunerados";
					}					
				}
				else {
					if(totalnoremunerados >= Integer.parseInt(cap1.e8c)) {
						return "No puede agregar más de " + cap1.e8c + " familiares no remunerados";
					}		
				}
				}
				return null;
			}
		});
		
		f.agregar("E24G", inE24G);
		
		
		
		rgE24H=new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE24H = new RadioGroupOtherFieldInput(rgE24H);
		f.agregar("E24H",inE24H);
		
		rgE24I=new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(50,300).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inE24I = new RadioGroupOtherFieldInput(rgE24I);
		f.agregar("E24I",inE24I);
		
		f.setRequeridoInicial(true);
		
		f.addRestriccion(new Restriccion0() {
			
			@Override
			public String validar() throws Exception {
				// TODO Auto-generated method stub
				int anios = Integer.parseInt(inE24E1.getValor());
				int meses = Integer.parseInt(inE24E2.getValor());
				
				int anios_declarados=Integer.parseInt(cap1.e6a);
				int meses_declarados=Integer.parseInt(cap1.e6b);
				
				if(anios>anios_declarados || (anios==anios_declarados && meses> meses_declarados)) {
					return "Los años "+anios+" y/o meses "+meses+" sobrepasan lo declarado  \n "+
				    anios_declarados+" años y " + meses_declarados + "meses";					
				}
				
				return null;
			}
		});
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {		
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e24A_B, rgE24B));
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e24A_C, txtE24C));
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e24A_D, spE24D));
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e24A_E, grid24e.component()));
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e24A_F, txtE24F));
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e24A_G, txtE24G));
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e24A_H, rgE24H));
		contenedor.addView(createQuestionSection(R.string.campoena04_cap_10e24A_I, rgE24I));
	}
	
	
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		
		e = enaho04Service.findCap4Entity(cap1,e24a);	
		
		if(e == null) 
		{
		/*	int nproducto = ((AbstractCap20FragmentA)this.getParent()).findCantidadProductosCap20(getCap1());
			if(nproducto+1>=4) {
				inE14B.setValor("OTROS PRODUCTOS");
				inE14B.setSoloLectura(true);
				inE14G.requestFocus();
				}*/
		}
		else {
			UtilDNCE.entityToFormulario(e, f);			
		}
	}
	
	
	@Override
	protected boolean onAceptar() throws Exception {
			//((Cap20Fragment_001)getParent()).limpiarGrupoProgramas();
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((Cap50Fragment_002)getParent()).estadoVentana();
		((Cap50Fragment_002)getParent()).cargarTabla();
		super.onCerrar();
	}
	

	public String getCodperso() {
		return codperso;
	}

	public void setCodperso(String codperso) {
		this.codperso = codperso;
	}

	public String getActivid() {
		return activid;
	}

	public void setActivid(String activid) {
		this.activid = activid;
	}

	
	public CAMPOENA04_CAP_1 getCap1() {
		return cap1;
	}

	public void setCap1(CAMPOENA04_CAP_1 cap1) {
		this.cap1 = cap1;
	}
	
	public String getE24a() {
		return e24a;
	}

	public void setE24a(String e24a) {
		this.e24a = e24a;
	}
	
	public int findCantidadPersonasCap50_24a(CAMPOENA04_CAP_1 cap4_1) throws SQLException {
		return enaho04Service.findCantidadPersonasCap50_24a(cap4_1);
	}
	
}
