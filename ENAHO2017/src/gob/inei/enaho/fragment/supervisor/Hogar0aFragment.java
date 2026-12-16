package gob.inei.enaho.fragment.supervisor;

import java.sql.SQLException;
import java.util.List;

import android.support.v4.app.Fragment;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.controller.VisitasSupervisorController;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.CheckGroupOnClickListener;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.Hogar1Fragment.BuscarPersonal;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.persona.Personal;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.entity.AbstractVisitaEntity;
import gob.inei.enaho.model.entity.CargoEntity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.PersonalEntity;
import gob.inei.enaho.model.entity.VisitaSupervisorEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.EnahoWebService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.PersonalService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.EditTextInput;
import util.android.widgets.OnBuscarListener;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion1;
import util.form.pregunta.TipoDato;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Hogar0aFragment 
extends Enaho01Fragment {

	public TextField txtP11;
	
	public GridComponentEnaho gridP12;
	@FieldAnnotation(orderIndex = 1)
	public TextField txtNombreJefe;	
	public Input1 inNombreJefe;
	@FieldAnnotation(orderIndex = 2)
	public TextField txtApellidoPaternoJefe;
	public Input1 inApellidoPaternoJefe;
	@FieldAnnotation(orderIndex = 3)
	public TextField txtApellidoMaternoJefe;
	public Input1 inApellidoMaternoJefe;
	
	public GridComponentEnaho gridP15;
	private VisitasSupervisorController mntSupervision;
	
	@FieldAnnotation(orderIndex = 4)
	public TextField txtSupervisorLocal;
	public Input1 inSupLoc;
	
	@FieldAnnotation(orderIndex = 5)
	public TextField txtCoordinadorDepartamental;
	public Input1 inCoordDep;
	
	@FieldAnnotation(orderIndex = 6)
	public TextField txtSupervisorNacional;
	public Input1 inSupNac;
	
	@FieldAnnotation(orderIndex = 10)
	public RadioGroupOtherField rgPObs0; 
	Input1 inPObs0;
	
	@FieldAnnotation(orderIndex = 7)
	public RadioGroupOtherField rgObs1;
	RadioGroupOtherFieldInput inObs1;
	private static final String OBS1 = "OBS1";
	
	@FieldAnnotation(orderIndex = 8)
	public RadioGroupOtherField rgObs2;
	RadioGroupOtherFieldInput inObs2;
	private static final String OBS2 = "OBS2";

	@FieldAnnotation(orderIndex = 9)
	public RadioGroupOtherField rgObs3;
	RadioGroupOtherFieldInput inObs3;
	private static final String OBS3 = "OBS3";
	
	public CheckGroupOtherField cgObs1;
	CheckGroupOtherFieldInput inCobs1;
	
	public CheckGroupOtherField cgObs2;
	CheckGroupOtherFieldInput inCobs2;
	
	public CheckGroupOtherField cgObs3;
	CheckGroupOtherFieldInput inCobs3;
	
	public CheckGroupOtherField cgObs4;
	CheckGroupOtherFieldInput inCobs4;
	
	
	private final PersonalService personalService = AppContext.getServices().getPersonalService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	private EnahoWebService enahoWebService = AppContext.getServices().getEnahoWebService();
	private Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	private Formulario f;
	private Formulario f1;
	public Hogar hogar;
	private CargoEntity cargoUsuarioLogueado;
	
	public String checkObs1 = "";
	public String checkObs2 = "";
	public String checkObs3 = "";
	public String checkObs4 = "";
	
	public String getTitulo() {
		return super.getTitulo()+" - VISITAS DE SUPERVISION";
	}
	
	@Override
	protected void buildFields() throws Exception {	
		
		if(Preferencias.getSubsistema(getActivity())==SubsistemaSistemaEntrevistas.SUPERVISION) {				
			cargoUsuarioLogueado = personalService.findCargoByDni(AppContext.getDniUsuarioLogueado());
			mntSupervision = new VisitasSupervisorController(this);
			
			f = new Formulario(this.getCuestionarioContext());
			f.setOnGuardarListener(new OnGuardarRegistroListener() {			
				@Override
				public void onGuardar(RegistroImpl reg) throws Exception {
					reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
					reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
					reg.agregar("HOGAR", hogar.getCodigoString());
					hogarService.saveOrUpdateHogar(reg);
				}
			});
			
			f.addRestriccion(new Restriccion0() {	
				
				@Override
				public String validar() throws Exception {
					AbstractVisitaEntity vis;
					vis = hogarService.findUltimaVisitaSupervisorByHogar(hogar);
					
					if(vis==null) {
						return "Debe iniciar una entrevista";
					}		
					
					int n=0;
					if(!inSupLoc.isVacio())
						n++;
					if(!inSupNac.isVacio())
						n++;
					if(!inCoordDep.isVacio())
						n++;
					
					if(n==0)
						return "Debe ingresar el DNI de al menos un personal de la encuesta";
					else if(n>1)
						return "Debe ingresar un solo DNI como personal de la encuesta";
					return null;
				}
			});
			
			
			
			txtP11 = new TextField(this.getActivity()).size(altoComponente, 150)
					.alfanumerico()
					.readOnly();
			TextFieldInput.cambiarColor(txtP11);
			
			gridP12 = new GridComponentEnaho(this.getActivity(),2);
			
			gridP12.agregarLabelComponent(R.string.P12_nom, altoComponente, 200);
			txtNombreJefe = gridP12.agregarTextField(altoComponente, 300).soloTexto();
			inNombreJefe = new EditTextInput(txtNombreJefe);
			f.agregar("NOMBRE_JEFE", inNombreJefe);

			gridP12.agregarLabelComponent(R.string.P12_ape1, altoComponente, 200);
			txtApellidoPaternoJefe = gridP12.agregarTextField(altoComponente, 300).soloTexto();
			inApellidoPaternoJefe = new EditTextInput(txtApellidoPaternoJefe);
			f.agregar("APELLIDO_JEFE", inApellidoPaternoJefe);
			
			gridP12.agregarLabelComponent(R.string.P12_ape2, altoComponente, 200);
			txtApellidoMaternoJefe = gridP12.agregarTextField(altoComponente, 300).soloTexto();
			inApellidoMaternoJefe = new EditTextInput(txtApellidoMaternoJefe);
			f.agregar("APELLIDO2_JEFE", inApellidoMaternoJefe);
			gridP12.component();
			
			gridP15 = new GridComponentEnaho(this.getActivity(),3);
			//Nota: Para supervisar Reentrevista: no aplica supervisor local
			txtSupervisorLocal = agregarTextPersonal(R.string.P15_sup_loc, "CODSUPLOC", new BuscarPersonal() {
				
				@Override
				public Personal ejecutar(String valor) throws Exception {
					if(cargoUsuarioLogueado != null && ("01".equals(cargoUsuarioLogueado.cargo) || "02".equals(cargoUsuarioLogueado.cargo) || "03".equals(cargoUsuarioLogueado.cargo)))
						return personalService.findSupervisorLocalActivoByDni(valor);
					else
						return personalService.findPersonalByDni(AppContext.getDniUsuarioLogueado());
				}
			});
			inSupLoc = (Input1)txtSupervisorLocal.getTag();
			
			txtCoordinadorDepartamental = agregarTextPersonal(R.string.P15_coord_dep, "CODCOORD", new BuscarPersonal() {			
				@Override
				public Personal ejecutar(String valor) throws Exception {
					return personalService.findCoordinadorDepartamentalActivoByDni(valor);
				}
			});
			inCoordDep = (Input1)txtCoordinadorDepartamental.getTag();
			
			txtSupervisorNacional = agregarTextPersonal(R.string.P15_sup_nac,"CODSUPNAC", new BuscarPersonal() {			
				@Override
				public Personal ejecutar(String valor) throws Exception {
					return personalService.findPosibleSupervisorNacionalActivoByDni(valor);
				}
			});
			inSupNac = (Input1)txtSupervisorNacional.getTag();
	
			gridP15.component();
	
			///////////////////////////////////////////////
			f1 = new Formulario(getActivityParent());
			f1.setOnGuardarListener(new OnGuardarRegistroListener() {				
				@Override
				public void onGuardar(RegistroImpl reg) throws Exception {
					
				}
			});
            
			/*INICIO SUPSINO*/
			rgPObs0 = new RadioGroupOtherField(getActivity(), R.string.si, R.string.no).size(WRAP_CONTENT, WRAP_CONTENT).orientation(ORIENTATION.HORIZONTAL);
			inPObs0 = new RadioGroupOtherFieldInput(rgPObs0)
			.setOnCambioValorListener(new OnCambioValor1Listener() {			
				@Override
				public void onCambioValor(String valor) throws Exception {
					boolean r = valor.equals("2");
					
						inCobs1.setRelevancia(!r);
						inCobs2.setRelevancia(!r);
						inCobs3.setRelevancia(!r);
						inCobs4.setRelevancia(!r);
					

				}
			})
			.setRequerido(true)
			;
			f.agregar("ESTADOSUP",inPObs0);
			/*FIN SUPSINO*/
			
			
			rgObs1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente*3);
			rgObs1.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
			inObs1 = new RadioGroupOtherFieldInput(rgObs1);
			inObs1.agregar("1", "Correcto");
			inObs1.agregar("2", "Incorrecto");			
			inObs1.setOnCambioValorListener(new OnCambioValor1Listener() {				
				@Override
				public void onCambioValor(String valor) throws Exception {
					enaho01Service.guardarOtrosHogar(hogar, OBS1, "0", valor);//0: Opcion			
				}
			});			
						
			inObs1.setListenerSubvaloresCheckGroup(new CheckGroupOnClickListener() {					
				@Override
				public Fragment getFragmento() {
					return Hogar0aFragment.this;
				}
				
				@Override
				public void agregarSubvalores(String key, CheckGroupOtherFieldInput in1) throws Exception {
					if(key.equals("1"))	 {
						in1.agregar("1", "Ubicó correctamente la vivienda","1");
					}
					else if(key.equals("2"))	 {
						in1.agregar("3", "Seleccionó mal reemplazo","3");
						in1.agregarOtro("98", "Otro (especifique)","98",new Input1Listener() {//antes 2							
							@Override
							public String onSetValor() throws Exception {
								return enaho01Service.findDescripcionOtrosHogarById(hogar, OBS1, "2");
							}
							
							@Override
							public void onGuardar(String valor) throws Exception {
								enaho01Service.guardarOtrosHogar(hogar, OBS1, "2", valor);								
							}
						});
					}
				}

				@Override
				public void guardar(String key, String key_subopcion, String valor) throws SQLException {
					enaho01Service.guardarOtrosHogar(hogar, OBS1+"_"+key+key_subopcion, "1", valor);					
				}

				@Override
				public String getValor(String key, String key_subopcion) throws SQLException {
					return enaho01Service.findDescripcionOtrosHogarById(hogar, OBS1+"_"+key+key_subopcion, "1");
				}
			});
			
			f1.agregar(inObs1);

						
			rgObs2 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente*3);
			rgObs2.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
			inObs2 = new RadioGroupOtherFieldInput(rgObs2);
			inObs2.agregar("1", "Malo");
			inObs2.agregar("2", "Aceptable");
			inObs2.agregar("3", "Buena");
			inObs2.agregar("4", "Muy buena");
			inObs2.setOnCambioValorListener(new OnCambioValor1Listener() {				
				@Override
				public void onCambioValor(String valor) throws Exception {
					enaho01Service.guardarOtrosHogar(hogar, OBS2, "0", valor);					
				}
			});
			inObs2.setListenerSubvaloresCheckGroup(new CheckGroupOnClickListener() {				
				
				@Override
				public Fragment getFragmento() {
					return Hogar0aFragment.this;
				}
				
				@Override
				public void agregarSubvalores(String key, CheckGroupOtherFieldInput in) throws Exception {
					if(key.equals("1"))	 {
						in.agregar("1", "No realizó presentación al hogar de acuerdo al protocolo","1");
						in.agregar("2", "No presentó credencial, no mencionó su nombre y apellidos","2");
						in.agregar("3", "No entregó carta de presentación y/o no mencionó la confidencialidad","3");						
					}
					else if(key.equals("2"))	 {
						in.agregar("1", "Presentación al hogar de acuerdo al protocolo","1");
						in.agregar("2", "Presentó credencial e indico su nombre y apellidos","2");
					}
					else if(key.equals("3")) {
						in.agregar("1", "Presentación al hogar de acuerdo al protocolo","1");
						in.agregar("2", "Presentó credencial e indico su nombre y apellidos","2");
						in.agregar("3", "Mencionó la confidencialidad","3");
					}
					else if(key.equals("4")) {
						in.agregar("1", "Presentación al hogar de acuerdo al protocolo","1");
						in.agregar("2", "Presentó credencial e indico su nombre y apellidos","2");
						in.agregar("3", "Mencionó la confidencialidad","3");
						in.agregar("4", "Presentó seguridad y carisma","4");
					}
				}

				@Override
				public void guardar(String key, String key_subopcion, String valor) throws SQLException {
					enaho01Service.guardarOtrosHogar(hogar, OBS2+"_"+key+key_subopcion, "1", valor);					
				}

				@Override
				public String getValor(String key, String key_subopcion) throws SQLException {
					return enaho01Service.findDescripcionOtrosHogarById(hogar, OBS2+"_"+key+key_subopcion, "1");
				}
			});		
			f1.agregar(inObs2);
					
			
			rgObs3 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente*3);
			rgObs3.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
			inObs3 = new RadioGroupOtherFieldInput(rgObs3);
			inObs3.agregar("1", "Malo");
			inObs3.agregar("2", "Aceptable");
			inObs3.agregar("3", "Buena");
			inObs3.agregar("4", "Muy buena");
			inObs3.setOnCambioValorListener(new OnCambioValor1Listener() {				
				@Override
				public void onCambioValor(String valor) throws Exception {
					enaho01Service.guardarOtrosHogar(hogar, OBS3, "0", valor);	
					System.out.println("Julio:"+valor+"/");
				}
			});
			inObs3.setListenerSubvaloresCheckGroup(new CheckGroupOnClickListener() {				
				
				@Override
				public Fragment getFragmento() {
					return Hogar0aFragment.this;
				}
				
				@Override
				public void agregarSubvalores(String key, CheckGroupOtherFieldInput in) throws Exception {
					if(key.equals("1"))	 {
						in.agregar("1", "Omitió objetivos general","1");
						in.agregar("2", "Omitió objetivos específicos","2");						
					}
					else if(key.equals("2"))	 {
						in.agregar("1", "Mencionó objetivo general","1");
					}
					else if(key.equals("3")) {
						in.agregar("1", "Mencionó objetivo general","1");
						in.agregar("2", "Menciono objetivos específicos","2");
						in.agregar("3", "Demostró fluidez en presentación","3");
					}
					else if(key.equals("4")) {
						in.agregar("1", "Mencionó objetivo general","1");
						in.agregar("2", "Menciono objetivos específicos","2");
						in.agregar("3", "Utilidad en la política pública","3");
						in.agregar("4", "Demostró carisma y fluidez en la presentación","4");
					}
				}

				@Override
				public void guardar(String key, String key_subopcion, String valor) throws SQLException {
					enaho01Service.guardarOtrosHogar(hogar, OBS3+"_"+key+key_subopcion, "1", valor);					
				}

				@Override
				public String getValor(String key, String key_subopcion) throws SQLException {
					return enaho01Service.findDescripcionOtrosHogarById(hogar, OBS3+"_"+key+key_subopcion, "1");
				}
			});
		
			f1.agregar(inObs3);
			/*
			btnObs3 = new ButtonComponent(getActivity());
			btnObs3.setSize(120, altoComponente-10);
			btnObs3.setText("Anexo");
			btnObs3.setOnClickListener(new View.OnClickListener() {			
				@Override
				public void onClick(View v) {
					ReporteEtiquetas r = new ReporteEtiquetas();
					r.agregar("1. Malo (no mencionó objetivos)").agregar(
							"Omitió objetivo general",
							"Omitió objetivos específicos"
							);
					r.agregar("2. Aceptable (mencionó solo objetivo general)").agregar(
							"Mencionó objetivo general"
							);
					r.agregar("3. Buena").agregar(
							"Mencionó objetivo general"
							,"Mencionó objetivos específicos"
							,"Demostró fluidez en presentación"
							);
					r.agregar("4. Muy buena").agregar(
							"Mencionó objetivo general"
							,"Mencionó objetivos específicos"
							,"Utilidad en la política pública"
							,"Demostró carisma y fluidez en la presentación"
							);
					getActivityParent().abrirAnexoEtiquetas(OBS3, r, Hogar0aFragment.this);
				} 
			});
			*/
			//f1.setRequeridoInicial(true);
			
			
			/**INICIO OBSERVACION1 2024*/
			cgObs1 = new CheckGroupOtherField(getActivity(), "0", 120, MATCH_PARENT );		 
			inCobs1 = new CheckGroupOtherFieldInput(cgObs1);
			inCobs1
			.agregar("1", R.string.P_sup_obs1_4,"OBS1_1")
			.agregar("2", R.string.P_sup_obs1_5,"OBS1_2")
			//.agregar("1", R.string.P_sup_obs1_1,"OBS1_1")
			//.agregar("2", R.string.P_sup_obs1_2,"OBS1_2")
			//.agregar("3", R.string.P_sup_obs1_3,"OBS1_3")
			//.agregar("4", R.string.P_sup_obs1_4,"OBS1_4")
			//.agregar("5", R.string.P_sup_obs1_5,"OBS1_5")
			.setOnCambioValorListener(new OnCambioValor1Listener() {			
				@Override
				public void onCambioValor(String valor) throws Exception {
					checkObs1 = valor;	
					
//					if(valor.equals("123")|| valor.equals("13")|| valor.equals("23")|| valor.equals("3")){
//						inCobs1.getCheckBoxInput("OBS1_4").getView().setChecked(false);
//						inCobs1.getCheckBoxInput("OBS1_5").getView().setChecked(false);
//						inCobs1.getCheckBoxInput("OBS1_4").getView().setEnabled(false);
//						inCobs1.getCheckBoxInput("OBS1_5").getView().setEnabled(false);
//					}else if(valor.equals("124")|| valor.equals("14")|| valor.equals("24")|| valor.equals("4")){
//						inCobs1.getCheckBoxInput("OBS1_3").getView().setChecked(false);
//						inCobs1.getCheckBoxInput("OBS1_5").getView().setChecked(false);
//						inCobs1.getCheckBoxInput("OBS1_3").getView().setEnabled(false);
//						inCobs1.getCheckBoxInput("OBS1_5").getView().setEnabled(false);
//					}else if(valor.equals("125")|| valor.equals("15")|| valor.equals("25")|| valor.equals("5")){
//						inCobs1.getCheckBoxInput("OBS1_3").getView().setChecked(false);
//						inCobs1.getCheckBoxInput("OBS1_4").getView().setChecked(false);
//						inCobs1.getCheckBoxInput("OBS1_3").getView().setEnabled(false);
//						inCobs1.getCheckBoxInput("OBS1_4").getView().setEnabled(false);
//					}else if(valor.equals("12")|| valor.equals("")){
//						inCobs1.getCheckBoxInput("OBS1_3").getView().setChecked(false);
//						inCobs1.getCheckBoxInput("OBS1_4").getView().setChecked(false);
//						inCobs1.getCheckBoxInput("OBS1_5").getView().setChecked(false);
//						inCobs1.getCheckBoxInput("OBS1_3").getView().setEnabled(true);
//						inCobs1.getCheckBoxInput("OBS1_4").getView().setEnabled(true);
//						inCobs1.getCheckBoxInput("OBS1_5").getView().setEnabled(true);
//					}
//					System.out.println("Julio value:"+valor);
					
				}			
			})
			;
			f1.agregar(inCobs1);
			
			
			cgObs2 = new CheckGroupOtherField(getActivity(), "0", 120, MATCH_PARENT );		 
			inCobs2 = new CheckGroupOtherFieldInput(cgObs2);
			inCobs2
			.agregar("1", R.string.P_sup_obs2_1,"OBS2_1")
			.agregar("2", R.string.P_sup_obs2_2,"OBS2_2")
			.agregar("3", R.string.P_sup_obs2_3,"OBS2_3")
			.agregar("4", R.string.P_sup_obs2_4,"OBS2_4")
			//.agregar("5", R.string.P_sup_obs2_5,"OBS2_5")
			.setOnCambioValorListener(new OnCambioValor1Listener() {			
				@Override
				public void onCambioValor(String valor) throws Exception {
                checkObs2 = valor;	
				}			
			})
			;
			f1.agregar(inCobs2);
			
			cgObs3 = new CheckGroupOtherField(getActivity(), "0", 120, MATCH_PARENT );		 
			inCobs3 = new CheckGroupOtherFieldInput(cgObs3);
			inCobs3
			.agregar("1", R.string.P_sup_obs3_1,"OBS3_1")
			.agregar("2", R.string.P_sup_obs3_2,"OBS3_2")
			.agregar("3", R.string.P_sup_obs3_3,"OBS3_3")
			.agregar("4", R.string.P_sup_obs3_4,"OBS3_4")
			.setOnCambioValorListener(new OnCambioValor1Listener(){			
				@Override
				public void onCambioValor(String valor) throws Exception {
                checkObs3 = valor;	
				}			
			})
			;
			f1.agregar(inCobs3);
			
			cgObs4 = new CheckGroupOtherField(getActivity(), "0", 120, MATCH_PARENT );		 
			inCobs4 = new CheckGroupOtherFieldInput(cgObs4);
			inCobs4
			.agregar("1", R.string.P_sup_obs4_1,"OBS4_1")
			.agregar("2", R.string.P_sup_obs4_2,"OBS4_2")
			.agregar("3", R.string.P_sup_obs4_3,"OBS4_3")
			//.agregar("4", R.string.P_sup_obs4_4,"OBS4_4")
			.setOnCambioValorListener(new OnCambioValor1Listener() {			
				@Override
				public void onCambioValor(String valor) throws Exception {
                checkObs4 = valor;	
				}			
			})
			;
			f1.agregar(inCobs4);
			/**FIN OBSERVACION1 2024*/
			
		}
	}
	
	private TextField agregarTextPersonal(int label, String nombreInput, final BuscarPersonal comando) throws Exception {
		gridP15.agregarLabelComponent(label, altoComponente, 450);
		TextField tfDNI = gridP15.agregarTextField(altoComponente, 170);
		
		TextField tfResultado = gridP15.agregarTextField(altoComponente, 400)
				.readOnly().alfanumerico();	
		
		final EditTextInput in = new EditTextInput(tfDNI);
		f.agregar(nombreInput, in);
		
		in.setEtiquetaCorta(getActivity().getResources().getString(label));
		in.setTipo(TipoDato.ENTERO).setPositivo().setLongitud(8);
		
		if(Preferencias.getSubsistema(getActivity())==SubsistemaSistemaEntrevistas.SUPERVISION) {
			/*
			if("CODSUPNAC".equals(nombreInput) && "01".equals(cargoUsuarioLogueado.cargo)) {
				in.setRequerido(true);
			}
			else if("CODCOORD".equals(nombreInput) && "02".equals(cargoUsuarioLogueado.cargo)) {
				in.setRequerido(true);
			}
			else if("CODSUPLOC".equals(nombreInput)) {
				in.setRequerido(true);
			}
			else {
				in.setRequerido(false);
			}
			*/
		}				
		
		in.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				//COMENTADO PARA EL CURSO DE CAPACITACION
				if(!valor.isEmpty() && comando.ejecutar(valor)==null)
					return "DNI '"+valor+"' inválido";				
				return null;
			}
		});
		
		in.setOnBuscarListener(tfResultado, new OnBuscarListener() {			
			@Override
			public void onBuscar(String valor, TextView tvResultado) throws Exception {
				Personal p = comando.ejecutar(valor);
				if(p!=null) {
					tvResultado.setText(p.getApellidosYNombres());					
				}		
				else {
					tvResultado.setText("(NO ENCONTRADO)");
				}
			}
		});
		in.setOnCambioTextoListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				in.buscar();
			}
		});
		
		tfDNI.setTag(in);		
		//tfDNI.setCallback("onDNIChangeValue");
		
		return tfDNI;
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		if(Preferencias.getSubsistema(getActivity())==SubsistemaSistemaEntrevistas.SUPERVISION) {
			
			contenedor.addView(createQuestionSection(R.string.P11,txtP11));
			contenedor.addView(createQuestionSection(R.string.P12,gridP12));
			contenedor.addView(mntSupervision.crearVista());
			
			contenedor.addView(createQuestionSection(R.string.P15,gridP15));
			
			contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.P_sup_ubic_pres));
			//contenedor.addView(createQuestionSection(R.string.P_sup_obs1,rgObs1));
			//contenedor.addView(createQuestionSection(R.string.P_sup_obs2,rgObs2));
			//contenedor.addView(createQuestionSection(R.string.P_sup_obs3,rgObs3));
			LinearLayout lyEstadoSup;
			contenedor.addView(lyEstadoSup = createQuestionSection(R.string.P_sup_realizo,rgPObs0));
			inPObs0.setContenedor(new ContenedorGoneView(lyEstadoSup));
			
			
			contenedor.addView(createQuestionSection(R.string.P_sup_obs1,cgObs1));
			contenedor.addView(createQuestionSection(R.string.P_sup_obs2,cgObs2));
			contenedor.addView(createQuestionSection(R.string.P_sup_obs3,cgObs3));
			contenedor.addView(createQuestionSection(R.string.P_sup_obs7,cgObs4));
		}
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		
		try {
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;			
			if (view.equals(mntSupervision.getTabla().getListView())) {
				VisitaSupervisorEntity v = (VisitaSupervisorEntity) info.targetView.getTag();
				
				menu.add(1, 0, 1, "Modificar supervisión "+v.visita_orden);
				menu.add(1, 1, 1, "Eliminar supervisión "+v.visita_orden);
			} 
		} catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
	}
	
	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;
				
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
			
			if (item.getGroupId() == 1) {				
				final VisitaSupervisorEntity v = (VisitaSupervisorEntity) info.targetView.getTag();
				
				switch (item.getItemId()) {
					case 0:					
					mntSupervision.verModificar(v);
					break;
					case 1:
					mntSupervision.verEliminar(v);					
					break;			
				}
			}
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(Preferencias.getSubsistema(getActivity())==SubsistemaSistemaEntrevistas.SUPERVISION) {
			return true;
		} else {	
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		f.setGuardarOnCambioValor(false);
		f.limpiar();
		
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());		
		this.hogar = a.getHogar();
		
		String cong = hogar.getVivienda().getConglomerado().getCodigo();
		String viv = hogar.getVivienda().getCodigo();
		String hog = hogar.getCodigoString();
		
		List<VisitaSupervisorEntity> visitas = hogarService.findVisitasSupervisorOrdenDescendiente(hogar);
		if(visitas.isEmpty()) {//Para todos los hogares:
			ViviendaEntity v = viviendaService.findVivienda(cong , viv);
			/*
			Date d = new Date();
			RegistroImpl r = new RegistroImpl();
			r.agregar("FECHA_ENTRE", DateUtil.DateToString(d,DateUtil.dateFormatFecha));
			r.agregar("HORAINI_ENTRE", DateUtil.DateToString(d,DateUtil.dateFormatHora) );
			r.agregar("LATITUD_GPS", v.latitud_gps);
			r.agregar("LONGITUD_GPS", v.longitud_gps);
			r.agregar("CONGLOME", cong);
			r.agregar("VIVIENDA", viv);
			r.agregar("HOGAR", hog);
			r.agregar("VISITA", "1");
			r.agregar("ACTIVO", "1");
			r.agregar("VISITA_ORDEN", "1");
			
			hogarService.actualizarVisitaSupervisor(r);			
			*/
			
			String anho = AppContext.getServices().getSegmentacionService().getAnhoConglomerado(v.conglome);
			
//			enviarGps("inicio",anho,v.conglome, v.vivienda, hog, "", ""+AppContext.geModoLogueo().getCodigo());
			enahoWebService.invokeGpsUpload_incompleto(getActivity(), "inicio",anho,v.conglome, v.vivienda, hog, "", ""+AppContext.geModoLogueo(getActivity()).getCodigo());
			
			CuestionarioFragmentActivity c = this.getActivityParent();
			c.setConglomeGps(cong);
			c.setViviendaGps(viv);
			c.setHogarGps(hog);
			c.setVisitaGps("1");
			String tipoVisita = "S";
			c.setTipo_visitaGps(tipoVisita);
			c.iniciarGpsService();			
		}
		
		mntSupervision.buscar();
		
		HogarEntity he = hogarService.findHogarEntityByHogar(hogar);
		entityToFormulario(he, f);
		
		ViviendaEntity v = viviendaService.findVivienda(hogar);
		String texto = hogar.getOrden()+" DE "+v.nrohogares;
		txtP11.setValue(texto);
		
		String usuario = AppContext.getNombreUsuarioLogueado();
		PersonalEntity persona = personalService.findByUsuario(usuario);
		if(persona!=null && (inSupLoc.isVacio() || inCoordDep.isVacio() || inSupNac.isVacio())) {
			RegistroImpl r = new RegistroImpl();			
			r.agregar("CONGLOME", cong);
			r.agregar("VIVIENDA", viv);
			r.agregar("HOGAR", hog);
			
			TextField txt;
			//if("01".equals(persona.cargo)) {
			if(personalService.findPosibleSupervisorNacionalActivoByDni(persona.dni)!=null) {
				r.agregar("CODSUPNAC", persona.dni);
				txt = txtSupervisorNacional;
			}
			else if(personalService.findCoordinadorDepartamentalActivoByDni(persona.dni)!=null) {
				r.agregar("CODCOORD", persona.dni);
				txt = txtCoordinadorDepartamental;
			}
			else {
				r.agregar("CODSUPLOC", persona.dni);
				txt = txtSupervisorLocal;
			}
			
			hogarService.actualizarDni(r);
			txt.setText(persona.dni);
		}
		
		String val;
		val = enaho01Service.findDescripcionOtrosHogarById(hogar, OBS1, "0");
		inObs1.setValor(val);
		
		val = enaho01Service.findDescripcionOtrosHogarById(hogar, OBS2, "0");
		inObs2.setValor(val);
		
		val = enaho01Service.findDescripcionOtrosHogarById(hogar, OBS3, "0");
		inObs3.setValor(val);		
		
		String val11 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS1_1", "0");
		String val12 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS1_2", "0");
		//String val13 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS1_3", "0");
		//String val14 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS1_4", "0");
		//String val15 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS1_5", "0");
		
		String val21 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS2_1", "0");
		String val22 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS2_2", "0");
		String val23 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS2_3", "0");
		String val24 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS2_4", "0");
		//String val25 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS2_5", "0");
		
		String val31 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS3_1", "0");
		String val32 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS3_2", "0");
		String val33 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS3_3", "0");
		String val34 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS3_4", "0");
		
		String val41 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS4_1", "0");
		String val42 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS4_2", "0");
		String val43 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS4_3", "0");
		//String val44 = enaho01Service.findDescripcionOtrosHogarById(hogar, "OBS4_4", "0");
		
		inCobs1.getCheckBoxInput("OBS1_1").getView().setChecked(validate(val11));
		inCobs1.getCheckBoxInput("OBS1_2").getView().setChecked(validate(val12));
		//inCobs1.getCheckBoxInput("OBS1_3").getView().setChecked(validate(val13));
		//inCobs1.getCheckBoxInput("OBS1_4").getView().setChecked(validate(val14));
		//inCobs1.getCheckBoxInput("OBS1_5").getView().setChecked(validate(val15));
		
		inCobs2.getCheckBoxInput("OBS2_1").getView().setChecked(validate(val21));
		inCobs2.getCheckBoxInput("OBS2_2").getView().setChecked(validate(val22));
		inCobs2.getCheckBoxInput("OBS2_3").getView().setChecked(validate(val23));
		inCobs2.getCheckBoxInput("OBS2_4").getView().setChecked(validate(val24));
		//inCobs2.getCheckBoxInput("OBS2_5").getView().setChecked(validate(val25));
		
		inCobs3.getCheckBoxInput("OBS3_1").getView().setChecked(validate(val31));
		inCobs3.getCheckBoxInput("OBS3_2").getView().setChecked(validate(val32));
		inCobs3.getCheckBoxInput("OBS3_3").getView().setChecked(validate(val33));
		inCobs3.getCheckBoxInput("OBS3_4").getView().setChecked(validate(val34));
		
		inCobs4.getCheckBoxInput("OBS4_1").getView().setChecked(validate(val41));
		inCobs4.getCheckBoxInput("OBS4_2").getView().setChecked(validate(val42));
		inCobs4.getCheckBoxInput("OBS4_3").getView().setChecked(validate(val43));
		//inCobs4.getCheckBoxInput("OBS4_4").getView().setChecked(validate(val44));
		
		
		
		
		//if(val1.equals("4")) {
		//	inCobs1.getCheckBoxInput("OBS1_1").getView().setChecked(true);
		//}else {
		//	inCobs1.getCheckBoxInput("OBS1_1").getView().setChecked(false);
		//}
		//inCobs1.getCheckBoxInput("OBS1_1").getView().setChecked(false);
		
	}	
	
	@Override
	public boolean grabarOrThrow() throws Exception {		
		System.out.println("Julio1:"+inPObs0.getValor());
		if(inPObs0.getValor().equals("1")){
			saveObs1();
			saveObs2();
			saveObs3();
			saveObs4();
			System.out.println("Julio_if:"+inPObs0.getValor());
		}else {
			System.out.println("Julio_else:"+inPObs0.getValor());
			deleteOtros();
		}

		return f.guardar() && f1.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		System.out.println("Julio2:"+inPObs0.getValor());
		if(inPObs0.getValor().equals("1")){
			saveObs1();
			saveObs2();
			saveObs3();
			saveObs4();
			
		}else {
			deleteOtros();
		}
		return f.guardarSinValidar() && f1.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(getActivityParent().getHogar(), "000", "0", this);
	}
	
	@Override
	public void onNoNextFragment() {
		grabar();
	}
	
	public boolean validate(String value) {
		if(value!=null) {
			 if(value.equals("1")){
				 System.out.println("adele1:"+value);
				 return true;}
		}
		 System.out.println("adele2:"+value);
		 return false;
	}
	
	public void saveObs1(){
        try {
            enaho01Service.guardarOtrosHogar(hogar, "OBS1_1", "0", "0");
            enaho01Service.guardarOtrosHogar(hogar, "OBS1_2", "0", "0");
            //enaho01Service.guardarOtrosHogar(hogar, "OBS1_3", "0", "0");
            //enaho01Service.guardarOtrosHogar(hogar, "OBS1_4", "0", "0");
            //enaho01Service.guardarOtrosHogar(hogar, "OBS1_5", "0", "0");
           
            for(int i = 0; i< checkObs1.length(); i ++){
                if(Character.isDigit(checkObs1.charAt(i))){
                    String campo = "OBS1_"+checkObs1.charAt(i);
    				enaho01Service.guardarOtrosHogar(hogar, campo, "0", "1");
    	            System.out.println("Julio guardando1:"+campo);
                }
            }
		} catch (SQLException e) {
			e.printStackTrace();
		}
        
	}
	
	public void saveObs2(){
        try {
            enaho01Service.guardarOtrosHogar(hogar, "OBS2_1", "0", "0");
            enaho01Service.guardarOtrosHogar(hogar, "OBS2_2", "0", "0");
            enaho01Service.guardarOtrosHogar(hogar, "OBS2_3", "0", "0");
            enaho01Service.guardarOtrosHogar(hogar, "OBS2_4", "0", "0");
            //enaho01Service.guardarOtrosHogar(hogar, "OBS2_5", "0", "0");
           
            for(int i = 0; i< checkObs2.length(); i ++){
                if(Character.isDigit(checkObs2.charAt(i))){
                    String campo = "OBS2_"+checkObs2.charAt(i);
    				enaho01Service.guardarOtrosHogar(hogar, campo, "0", "1");
    	            System.out.println("Julio guardando2:"+campo);
                }
            }
		} catch (SQLException e) {
			e.printStackTrace();
		}
        
	}
	
	public void saveObs3(){
        try {
            enaho01Service.guardarOtrosHogar(hogar, "OBS3_1", "0", "0");
            enaho01Service.guardarOtrosHogar(hogar, "OBS3_2", "0", "0");
            enaho01Service.guardarOtrosHogar(hogar, "OBS3_3", "0", "0");
            enaho01Service.guardarOtrosHogar(hogar, "OBS3_4", "0", "0");
           
            for(int i = 0; i< checkObs3.length(); i ++){
                if(Character.isDigit(checkObs3.charAt(i))){
                    String campo = "OBS3_"+checkObs3.charAt(i);
    				enaho01Service.guardarOtrosHogar(hogar, campo, "0", "1");
    	            System.out.println("Julio guardando3:"+campo);
                }
            }
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void saveObs4(){
        try {
            enaho01Service.guardarOtrosHogar(hogar, "OBS4_1", "0", "0");
            enaho01Service.guardarOtrosHogar(hogar, "OBS4_2", "0", "0");
            enaho01Service.guardarOtrosHogar(hogar, "OBS4_3", "0", "0");
            //enaho01Service.guardarOtrosHogar(hogar, "OBS4_4", "0", "0");
           
            for(int i = 0; i< checkObs4.length(); i ++){
                if(Character.isDigit(checkObs4.charAt(i))){
                    String campo = "OBS4_"+checkObs4.charAt(i);
    				enaho01Service.guardarOtrosHogar(hogar, campo, "0", "1");
    	            System.out.println("Julio guardando4:"+campo);
                }
            }
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	public void deleteOtros() {
		System.out.println("Julio_a:"+hogar.getVivienda().getConglomerado().getCodigo());
		System.out.println("Julio_b:"+hogar.getVivienda().getCodigo());
		System.out.println("Julio_c:"+hogar.getCodigoString());
		checkObs1 = "";
		checkObs2 = "";
		checkObs3 = "";
		checkObs4 = "";
        try {
            enaho01Service.eliminarOtrosHogar(hogar, "OBS1_1", "0");
            enaho01Service.eliminarOtrosHogar(hogar, "OBS1_2", "0");
            
            enaho01Service.eliminarOtrosHogar(hogar, "OBS2_1", "0");
            enaho01Service.eliminarOtrosHogar(hogar, "OBS2_2", "0");
            enaho01Service.eliminarOtrosHogar(hogar, "OBS2_3", "0");
            enaho01Service.eliminarOtrosHogar(hogar, "OBS2_4", "0");
            
            enaho01Service.eliminarOtrosHogar(hogar, "OBS3_1", "0");
            enaho01Service.eliminarOtrosHogar(hogar, "OBS3_2", "0");
            enaho01Service.eliminarOtrosHogar(hogar, "OBS3_3", "0");
            enaho01Service.eliminarOtrosHogar(hogar, "OBS3_4", "0");
            
            enaho01Service.eliminarOtrosHogar(hogar, "OBS4_1", "0");
            enaho01Service.eliminarOtrosHogar(hogar, "OBS4_2", "0");
            enaho01Service.eliminarOtrosHogar(hogar, "OBS4_3", "0");
           
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	
}
