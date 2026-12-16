package gob.inei.enaho.fragment.enaho01;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.json.JSONException;
import org.json.JSONObject;

import android.content.Context;
import android.support.v4.app.FragmentManager;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.MyUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.controller.VisitasEncuestadorController;
import gob.inei.enaho.dnce.components.RevisionDeSupervision;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.UbigeoComponentInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.UbigeoComponent;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.P012Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.persona.Personal;
import gob.inei.enaho.model.domain.persona.ResultadoEntrevistaHogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.AbstractVisitaEntity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.model.entity.PersonalEntity;
import gob.inei.enaho.model.entity.VisitaEncuestadorEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.EnahoWebService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.PersonalService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.EditTextInput;
import util.android.widgets.OnBuscarListener;
import util.date.DateUtil;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion1;
import util.form.pregunta.TipoDato;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Hogar1Fragment 
extends Enaho01Fragment {
	
	public TextField txtP11;
	public TextField tfDNI;	
	public GridComponentEnaho gridP12;
	public GridComponentEnaho gridP15;
	
	ButtonComponent btnP12PN;
	ButtonComponent btnP12S;
	ButtonComponent btnP12B;
	
//	ButtonComponent btnP22;
	
	@FieldAnnotation(orderIndex = 1)
	public TextField txtNombreJefe;	
	public Input1 inNombreJefe;
	@FieldAnnotation(orderIndex = 2)
	public TextField txtApellidoPaternoJefe;
	public Input1 inApellidoPaternoJefe;
	@FieldAnnotation(orderIndex = 3)
	public TextField txtApellidoMaternoJefe;
	public Input1 inApellidoMaternoJefe;
//	@FieldAnnotation(orderIndex = 3)
//	public SpinnerField spnPersonaPanel;
	@FieldAnnotation(orderIndex = 4)
	public TextField txtEncuestador;
	@FieldAnnotation(orderIndex = 5)
	public RadioGroupOtherField rg16;
	public Input1 in16;
	@FieldAnnotation(orderIndex = 6)
	public RadioGroupOtherField rg22;
	public Input1 in22;
	
	public TextField txt23;
	public Input1 in23;
	//@FieldAnnotation(orderIndex = 7)
	public SpinnerField spn23Departamento;
	//@FieldAnnotation(orderIndex = 8)
	public SpinnerField spn23Provincia;
	//@FieldAnnotation(orderIndex = 9)
	public SpinnerField spn23Distrito;
	
	public RadioGroupOtherField rg24a;
	public Input1 in24a;
	
	public RadioGroupOtherField rg24b;
	public Input1 in24b;
	
	public CheckGroupOtherField cg25;
	public CheckGroupOtherFieldInput in25;
	
//	public RadioGroupOtherField rg25;
//	public Input1 in25;
	
	private VisitasEncuestadorController mntVisitas;	
	private EnahoWebService enahoWebService = AppContext.getServices().getEnahoWebService();
		
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	//private final UbigeoService ubigeoService = AppContext.getServices().getUbigeoService();
	private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final PersonalService personalService = AppContext.getServices().getPersonalService();
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	private Formulario f;
	
	
	public Hogar hogar;
	private PersonaPanelEntity jefePanelSeleccionado = null;
//	private boolean ignorarOnChangePersonaPanel = false;
	
//	private Integer siguiente;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - APERTURA Y VISITAS";
	}
	
	@Override
	protected void buildFields() throws Exception {	
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				
				String modelo = android.os.Build.MODEL;
				String androidVersion = android.os.Build.VERSION.RELEASE;								
				String serial = EnahoUtil.getSerial(getActivity());
				String ncom = android.os.Build.VERSION.INCREMENTAL;				
				String getSimSerialNumber = "";
				try {
					TelephonyManager tMgr = (TelephonyManager) getActivity().getSystemService(Context.TELEPHONY_SERVICE);
					getSimSerialNumber = tMgr.getSimSerialNumber();
				}				
				catch (Exception e) {					
				}
				JSONObject obj = new JSONObject();
		        try {
		            obj.put("modelo", modelo);
		            obj.put("serial", serial);
		            obj.put("androidVersion", androidVersion);
		            obj.put("serialSim", getSimSerialNumber);
		            obj.put("ncomp", ncom);
		        } catch (JSONException e) {
		        	
		        }
				//reg.agregar("MOVIL", modelo+" / "+serial+"/"+androidVersion);				
		        reg.agregar("MOVIL", obj.toString());
		        Log.d("json","json :"+obj.toString());
				hogarService.saveOrUpdateHogar(reg);				
				completarHogar();
				
				enaho01Service.crearModificarJefeHogar(hogar, jefePanelSeleccionado, getActivity());
			}
		});
		
		f.addRestriccion(new Restriccion0() {			
			
			@Override
			public String validar() throws Exception {
				AbstractVisitaEntity vis;
				if(Preferencias.getSubsistema(getActivity())==SubsistemaSistemaEntrevistas.SUPERVISION) {
					vis = hogarService.findUltimaVisitaSupervisorByHogar(hogar);
				}
				else {
					vis = hogarService.findUltimaVisitaEncuestadorByHogar(hogar);
				}
				
				if(vis==null) {
					return "Debe iniciar una entrevista";
				}
				
				if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
					Integer visitas = hogarService.findVisitasActivasSinAperturar(hogar);
					if(visitas < 0) {
						return "Debe poner Resultado a la visita en 13-A";
					}
				} //Modo DIGITADOR.docx
//				String msj = hogarService.puedeDiligenciarCuestionarios(hogar);
//				if(msj==null)
//					siguiente = null;
//				else
//					siguiente = FragmentoEnaho.APERTURA_VIVIENDA2.ordinal();
				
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
		inNombreJefe = new EditTextInput(txtNombreJefe)
		.setRequerido(true)		
		.addAdvertencia(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(jefePanelSeleccionado!=null && jefePanelSeleccionado.p201!=null) {
					int edad = StringUtil.StringtoInt(jefePanelSeleccionado.p208a);
					if(edad<18) {
						return "El jefe(a) del hogar panel seleccionado es menor de edad.";
					}
				}
				return null;
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				HogarEntity h = enaho01Service.getHogarAsignadoComoJefeHogar(jefePanelSeleccionado, null);				
				if(h!=null && !h.hogar.equals(hogar.getCodigoString()))
					return "El jefe del hogar panel ya fue seleccionado en el hogar Nº "+h.hogar_orden;
				return null;
			}
		})
		;
		f.agregar("NOMBRE_JEFE", inNombreJefe);

		gridP12.agregarLabelComponent(R.string.P12_ape1, altoComponente, 200);
		txtApellidoPaternoJefe = gridP12.agregarTextField(altoComponente, 300).callback("onChangeApellidos").soloTexto();
		inApellidoPaternoJefe = new EditTextInput(txtApellidoPaternoJefe).setRequerido(true);
		f.agregar("APELLIDO_JEFE", inApellidoPaternoJefe);
		
		gridP12.agregarLabelComponent(R.string.P12_ape2, altoComponente, 200);
		txtApellidoMaternoJefe = gridP12.agregarTextField(altoComponente, 300).callback("onChangeApellidos").soloTexto();
		inApellidoMaternoJefe = new EditTextInput(txtApellidoMaternoJefe).setRequerido(true);
		f.agregar("APELLIDO2_JEFE", inApellidoMaternoJefe);
		
		Hogar h = getActivityParent().getHogar();
		Conglomerado c = segmentacionService.findConglomeradoById(h.getVivienda().getConglomerado().getCodigo());
		
		btnP12PN = new ButtonComponent(getActivity());
		btnP12PN.setSize(200, altoComponente);
		btnP12PN.setText("Persona Nueva");
		btnP12PN.setOnClickListener(new View.OnClickListener() {	
			@Override
			public void onClick(View v) {
				try {
					onSelectedPersonaPanel(null,null);
				} catch (Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}			
			}
		});
		
		btnP12S = new ButtonComponent(getActivity());
		btnP12S.setSize(250, altoComponente);
		btnP12S.setText("Separar apellidos");
		btnP12S.setOnClickListener(new View.OnClickListener() {		
			@Override
			public void onClick(View v) {
				try {
					MyUtil.separarApellidos(inApellidoPaternoJefe,inApellidoMaternoJefe);					
				} catch (Exception e) {
					getActivityParent().manejarExcepcion(e);
				}		
			}
		});
		
		btnP12B = new ButtonComponent(getActivity());
		btnP12B.setSize(300, altoComponente);
		btnP12B.setText("Buscar Jefe(a) Hogar");
		btnP12B.setOnClickListener(new View.OnClickListener() {		
			@Override
			public void onClick(View v) {
					P012Dialog d = new P012Dialog(Hogar1Fragment.this);
					d.setTitulo("Seleccione el Jefe del hogar");
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");				
			}
		});
		
		if(c.isPanel()) {
			//spnPersonaPanel = EnahoUtil.getSpinnerField(getActivity(), altoComponente).callback("onChangePersonaPanel");		
			//gridP12.agregarLabelComponent(0, altoComponente, 200);
			gridP12.addComponent(btnP12S);
			//grid202.addComponent(btnP202A);
			//gridP12.agregarLabelComponent(R.string.P12_jefe_panel, altoComponente, 200);
			//gridP12.addComponent(btnP12PN);
			gridP12.addComponent(btnP12B);
		}		
		
		gridP12.component();
				
		
		mntVisitas = new VisitasEncuestadorController(this);
				
		gridP15 = new GridComponentEnaho(this.getActivity(),3);		
		int et;
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity()))
			et = R.string.P15_ver;
		else
			et = R.string.P15_enc;	
		txtEncuestador = agregarTextPersonal(et,"CODENC", new BuscarPersonal() {			
			@Override
			public Personal ejecutar(String valor) throws Exception {
				return personalService.findPosibleCodEncByDni(valor);
			}
		});		
		gridP15.component();
		
		rg16 = EnahoUtil.getRadioGroupOtherField(getActivity(),altoComponente);
		in16 = new RadioGroupOtherFieldInput(rg16)
		.agregar("1", "Si")
		.agregar("2", "No")
		.setRequerido(true)
		.setEtiquetaCorta("Pregunta 16")
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				
				//LO DEJO ABIERTO				
				/*				
				if(viviendaService.viviendaFueEntrevistadaAnhoPasado(hogar.getVivienda())) {
					if(valor.equals("2")) {
						return "La vivienda fue entrevistada el año pasado";
					}
				}
				else {
					if(valor.equals("1")) {
						return "La vivienda no fue entrevistada el año pasado";
					}
				}
				*/
				return null;
			}
		});
		f.agregar("HOGARENTRE", in16);
		
		rg22 = EnahoUtil.getRadioGroupOtherField(getActivity(),altoComponente).callback("onChange22");
		in22 = new RadioGroupOtherFieldInput(rg22)		
		.agregar("1", "Si")
		.agregar("2", "No")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) {
				if(valor!=null && valor.equals("1"))
				{
					in23.setRelevancia(true);
					
				}	
				else
				{
					in23.setRelevancia(false);
				}	
			}
		})
		.setRequerido(true)
		.setEtiquetaCorta("Pregunta 22");
		f.agregar("P22", in22);
		
		UbigeoComponent ub = new UbigeoComponent(this, altoComponente, false);
		spn23Departamento = ub.getSpnDEPARTAMENTO();
		spn23Provincia = ub.getSpnPROVINCIA();
		spn23Distrito = ub.getSpnDISTRITO();
		txt23 = ub.getTxtUBIGEO();		
		in23 = new UbigeoComponentInput(ub)
		.setRequerido(true)
		;
		f.agregar("P23", in23);
		
		rg24a = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in24a = new RadioGroupOtherFieldInput(rg24a)
		.agregar("1", "Total")
		.agregar("2", "Parcial")
		.agregar("3", "No esta tarrajeada")
		.agregar("4", "No corresponde")
		.setRequerido(true)
		;
		f.agregar("P24A", in24a);
		
		rg24b = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		in24b = new RadioGroupOtherFieldInput(rg24b)
		.agregar("1", "Totalmente")
		.agregar("2", "Parcialmente")
		.agregar("3", "Sin pintar")
		.setRequerido(true)
		;
		f.agregar("P24B", in24b);
		
		cg25 = new CheckGroupOtherField(getActivity(), "0", altoComponente, 500);
		in25 = new CheckGroupOtherFieldInput(cg25);
		in25
		.agregar("1", "Pista asfaltada","P25_1")
		.agregar("2", "Pista afirmada/tierra","P25_2")
		.agregar("3", "Veredas","P25_3")
		.agregar("4", "Poste alumbrado público","P25_4")		
		.agregarExclusivo("5", "Ninguno","P25_5")
		.setRequerido(true)
		;
		f.agregar(in25);
		
		
//		inicializarFormulario(f);		
	}
	
	@Override
	protected void onFinalizarCargaInicial() {
		f.setGuardarOnCambioValor(true);
	}
	
	public void onSelectedPersonaPanel(PersonaPanelEntity p, Cap200Entity cap200) throws Exception {		
		if(p==null || p.p201==null) {
			jefePanelSeleccionado = null;
		}
		else {
			if(cap200==null) {
				inNombreJefe.setValor(p.p202a);
				inApellidoPaternoJefe.setValor(p.p202b);
				inApellidoMaternoJefe.setValor(StringUtil.StringOVacio(p.p202c));
			}
			jefePanelSeleccionado = p;
		}
		onChangeApellidos(null);
	}
	
	
	public void onChange22(FieldComponent f) {
		spn23Departamento.requestFocus();
	}
	
	public void onChangeApellidos(FieldComponent f) {
		VisitaEncuestadorEntity vis;
		try {
			vis = hogarService.findUltimaVisitaEncuestadorByHogar(hogar);
			if(vis==null && !inApellidoPaternoJefe.isVacio() && !inApellidoMaternoJefe.isVacio()) {
				mntVisitas.iniciar();
				txtEncuestador.requestFocus();
			}
		} catch (Exception e) {
			getCuestionarioContext().manejarExcepcion(e);
		}		
	}
	
	private void completarHogar() {
		RegistroImpl r = new RegistroImpl();
		r.agregar("COMPLETO", "1");
		try {
			r.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
			r.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
			r.agregar("HOGAR", hogar.getCodigoString());

			hogarService.actualizarHogar(r);
		} catch (SQLException e) {
			getCuestionarioContext().manejarExcepcion(e);
		}
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());		
		this.hogar = a.getHogar();
		
		contenedor.addView(createQuestionSection(R.string.P11,txtP11));
		contenedor.addView(createQuestionSection(R.string.P12,gridP12));
		
		if(!EnahoUtil.aplicarSubsistemaSupervision(getActivity()))
			contenedor.addView(mntVisitas.crearVista());			
		
		int etP15;
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity()))
			etP15 = R.string.P15r;
		else
			etP15 = R.string.P15;		
		contenedor.addView(createQuestionSection(etP15,gridP15));
		
		LinearLayout ly16;
		contenedor.addView(ly16 = createQuestionSection(R.string.P16,rg16));
		in16.setContenedor(new ContenedorGoneView(ly16));
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.P22,rg22, new RevisionDeSupervision(this,hogar,"6")));
		in22.setContenedor(new ContenedorGoneView(ly));
		
		UbigeoComponent ub23 = ((UbigeoComponentInput)in23).getUbigeoComponent();

		contenedor.addView(ly = createQuestionSection(R.string.P23,txt23,
				ub23.getBtnBuscarDistrito(),
				ub23.getSpnDEPARTAMENTO(),
				ub23.getSpnPROVINCIA(),
				ub23.getSpnDISTRITO())
				);
		in23.setContenedor(new ContenedorGoneView(ly));
		
		LabelComponent lbTitulo;
		contenedor.addView(lbTitulo=EnahoUtil.getAviso(this.getActivity(), R.string.P24_hint));
		LinearLayout q1 = createQuestionSection(R.string.P24a,Gravity.START|Gravity.CENTER_VERTICAL,rg24a); 
		LinearLayout q2 = createQuestionSection(R.string.P24b,Gravity.START|Gravity.CENTER_VERTICAL,rg24b);
		contenedor.addView(ly=createQuestionSection(R.string.P24,Gravity.START|Gravity.CENTER_VERTICAL,q1,q2));
		in24b.setContenedor(new ContenedorGoneView(ly,lbTitulo));
		
		contenedor.addView(ly=createQuestionSection(R.string.P25,Gravity.START|Gravity.START,cg25));
		in25.setContenedor(new ContenedorGoneView(ly));
	}
	
	private TextField agregarTextPersonal(int label, String nombreInput, final BuscarPersonal comando) throws Exception {
		gridP15.agregarLabelComponent(label, altoComponente, 420);
		TextField tfDNI = gridP15.agregarTextField(altoComponente, 170);
		
		TextField tfResultado = gridP15.agregarTextField(altoComponente, 400)
				.readOnly().alfanumerico();		
		
		final EditTextInput in = new EditTextInput(tfDNI);
		f.agregar(nombreInput, in);
		
		in.setEtiquetaCorta(getActivity().getResources().getString(label));
		in.setTipo(TipoDato.ENTERO).setPositivo().setLongitud(8);
				
		if("CODENC".equals(nombreInput)) {
			in.setRequerido(true);
		}
		else {
			in.setRequerido(false);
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
	
	//public void onDNIChangeValue(FieldComponent component) {
	//	EditTextInput in = (EditTextInput) ((TextField)component).getTag();		
	//	in.buscar();
	//}
	
	public interface BuscarPersonal {
		Personal ejecutar(String valor) throws Exception;
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
		
		try {
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
			
			if (view.equals(mntVisitas.getTabla().getListView())) {
				VisitaEncuestadorEntity v = (VisitaEncuestadorEntity) info.targetView.getTag();
				
				//if(!StringUtil.esVacioONulo(v.horafin_entre))
				menu.add(0, 0, 1, "Modificar visita "+v.visita_orden);
				
				menu.add(0, 1, 1, "Eliminar visita "+v.visita_orden);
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
			
			if (item.getGroupId() == 0) {
											
				final VisitaEncuestadorEntity v = (VisitaEncuestadorEntity) info.targetView.getTag();
				
				switch (item.getItemId()) {
				case 0:					
					mntVisitas.verModificar(v);
					break;
				case 1:
					mntVisitas.verEliminar(v);					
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
	public void cargarDatosOrThrow() throws Exception {
		f.setGuardarOnCambioValor(false);
		f.limpiar();//porque sino al retroceder y regresar a la pagina se quedan los datos del hogar anterior
		
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());		
		this.hogar = a.getHogar();
		
		String cong = hogar.getVivienda().getConglomerado().getCodigo();
		String viv = hogar.getVivienda().getCodigo();
		String hog = hogar.getCodigoString();
		
		if(Preferencias.getSubsistema(getActivity())!=SubsistemaSistemaEntrevistas.SUPERVISION) {					
	//		List<HogarEntity> hogares = hogarService.findEntitiesByViviendaParaListaEnApertura(cong, viv);
			List<VisitaEncuestadorEntity> visitas = hogarService.findVisitasEncuestador(hogar);
			
			//Copiando las coordenadas GPS de la vivienda para la primera visita
			//if(hogares.size()==1 && visitas.isEmpty()) {//Para el primer hogar
			if(visitas.isEmpty()) {//Para todos los hogares: 
				Date d = new Date();
				
				ViviendaEntity v = viviendaService.findVivienda(cong , viv);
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
				
				hogarService.actualizarVisitaEncuestador(getActivity(),r);
				
				String anho = AppContext.getServices().getSegmentacionService().getAnhoConglomerado(v.conglome);
				
	//			enviarGps("inicio",anho,v.conglome, v.vivienda, hog, "", ""+AppContext.geModoLogueo().getCodigo());
				enahoWebService.invokeGpsUpload_incompleto(getActivity(), "inicio",anho,v.conglome, v.vivienda, hog, "", ""+AppContext.geModoLogueo(getActivity()).getCodigo());
				
				CuestionarioFragmentActivity c = this.getActivityParent();
				c.setConglomeGps(cong);
				c.setViviendaGps(viv);
				c.setHogarGps(hog);
				c.setVisitaGps("1");
				String tipoVisita = "E";
				c.setTipo_visitaGps(tipoVisita);
				c.iniciarGpsService();			
			}
		}
		
		//ViviendaEntity v = viviendaService.getVivienda(cong, viv);
		Conglomerado c = segmentacionService.findConglomeradoById(cong);
//		int tipo = StringUtil.StringtoInt(c.getTipoSeleccion());
//		in16.setRelevancia(tipo==3);
		in16.setRelevancia(c.isPanel());
		
//		f.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
//		f.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
//		f.agregar("HOGAR", hogar.getCodigoString());
		
		viviendaService.setearNumeroHogares(hogar.getVivienda());
				
		String texto = hogar.getOrden()+" DE "+hogar.getVivienda().getNroHogares();
		txtP11.setValue(texto);
		
		mntVisitas.buscar();
		mntVisitas.inicializarBotones();						
		
		HogarEntity he = hogarService.findHogarEntityByHogar(hogar);
		entityToFormulario(he, f);
		
		String usuario = AppContext.getNombreUsuarioLogueado();
		PersonalEntity persona = personalService.findByUsuario(usuario);
		if (txtEncuestador.getText()==null || txtEncuestador.getText().toString().isEmpty()){
			RegistroImpl r = new RegistroImpl();			
			r.agregar("CONGLOME", cong);
			r.agregar("VIVIENDA", viv);
			r.agregar("HOGAR", hog);
			
			TextField txt;			
			r.agregar("CODENC", persona.dni);
			txt = txtEncuestador;
			
			hogarService.actualizarDni(r);
			txt.setText(persona.dni);
		}
		
		jefePanelSeleccionado = null;
		if(c.isPanel()) {
			Cap200Entity cap = enaho01Service.findCap200EntityByOrden(hogar,"01");
			jefePanelSeleccionado = hogarService.findPersonaPanel(cap);
			onSelectedPersonaPanel(jefePanelSeleccionado,cap);
		}
		
//		if(spnPersonaPanel!=null) {
//			MyUtil.llenarPersonasPanel(getActivity(), hogarService, spnPersonaPanel, hogar.getVivienda().getConglomerado().getCodigo(), hogar.getVivienda().getCodigo(), hogar.getCodigoString());
//			spnPersonaPanel.setSelection(0);
//		}
		
		inicializarP16_P22_P23();	
		
		txtNombreJefe.requestFocus();
			
//////////////
		
//	String cong = hogar.getVivienda().getConglomerado().getCodigo();
//	String viv = hogar.getVivienda().getCodigo();	
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			in16.setRelevanciaFija(false);
			in22.setRelevanciaFija(false);
			in23.setRelevanciaFija(false);
		}
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,hogar)) {
			in22.setRelevanciaFija(false);
			in23.setRelevanciaFija(false);
			in24a.setRelevanciaFija(false);
			in24b.setRelevanciaFija(false);
			in25.setRelevanciaFija(false);
		}
		
	}	
	
	public void inicializarP16_P22_P23() throws Exception {
		//Desactivando P22 y P23 segun sea el caso
		VisitaEncuestadorEntity vis = hogarService.findUltimaVisitaEncuestadorByHogar(hogar);
		
		Integer visitaTipo2 = hogarService.findUltimaVisitaEncuestadorTipo2(hogar);
		
		if(vis!=null && vis.resultado!=null) {
			int r = Integer.parseInt(vis.resultado);
			ResultadoEntrevistaHogar res = ResultadoEntrevistaHogar.getEnum(r);
			
			boolean relevancia = true;
			switch(res) {
			case RECHAZADA: 
			case DESOCUPADO:
			case AUSENTE:
			case OTROS:
			case SIN_INICIAR:
				if (visitaTipo2==0) relevancia = false;
			default:
				break;
			}
			in16.setSoloLectura(!relevancia);
			in22.setSoloLectura(!relevancia);
			in23.setSoloLectura(!relevancia);
			in24a.setSoloLectura(!relevancia);
			in24b.setSoloLectura(!relevancia);
			in25.setSoloLectura(!relevancia);
		}
		else {
			in16.setSoloLectura(false);			
			in22.setSoloLectura(false);
			in23.setSoloLectura(false);
			in24a.setSoloLectura(false);
			in24b.setSoloLectura(false);
			in25.setSoloLectura(false);
			
//			if (in22.getValor().toString().equals("1")) {
//				in23.setRelevancia(true);
//				in23.setSoloLectura(true);
//				
//				} else {
//					in23.setRelevancia(false);
//					//in23.setSoloLectura(false);				
//
//			}
			
		}
		
		in22.onCambioValor();//para actualizar la relevancia de P23
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {		
		return f.guardarSinValidar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(getActivityParent().getHogar(), "000", "1", this);
	}
	
	@Override
	public void onNoNextFragment() {
		grabar();
	}
	
}
