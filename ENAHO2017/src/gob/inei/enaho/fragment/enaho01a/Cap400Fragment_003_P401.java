package gob.inei.enaho.fragment.enaho01a;


import java.sql.SQLException;
import java.util.List;

import org.json.JSONException;

import android.support.v4.app.FragmentManager;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.interfaces.RespondibleDialog;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.fragment.enaho01.dialog.TelefonoDialog;
import gob.inei.enaho.fragment.enaho01a.dialog.P401Dialog;
import gob.inei.enaho.fragment.enaho01a.dialog.P407LDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_400;
import gob.inei.enaho.model.entity.CAMPOENA01A_OBSERVACIONES_PERSONA;
import gob.inei.enaho.model.entity.CAMPOENA01A_OTROS_PERSONA;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.model.entity.TelefonoEntity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.CheckBoxInput;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion0;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInput;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.ValorObject;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

public class Cap400Fragment_003_P401 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "400_3";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	@FieldAnnotation(orderIndex=1) 
	public RadioGroupOtherField rgP401;
	Input1 inP401;
	ButtonComponent btnP401Anexo;
	ButtonComponent btnP401Items;
	ButtonComponent btnP401Observaciones;
		
//	@FieldAnnotation(orderIndex=2) 
//	public CheckGroupOtherField cgP401i;
//	CheckGroupOtherFieldInput inCgP401i;	
	
	@FieldAnnotation(orderIndex=2)
	public CheckBoxField cbP402;
	public CheckGroupOtherField cgP402;
	CheckGroupOtherFieldInput inP402;
	ButtonComponent btnP4021;
	ButtonComponent btnP4022;
	ButtonComponent btnP4024;
	public CheckBoxField cb402_6;
	
	@FieldAnnotation(orderIndex=3)
	public CheckBoxField cbP403;
	public CheckGroupOtherField cgP403;
	CheckGroupOtherFieldInput inP403;
	
	@FieldAnnotation(orderIndex=4)
	public CheckBoxField cbP404;
	public CheckGroupOtherField cgP404;
	CheckGroupOtherFieldInput inP404;
	
	@FieldAnnotation(orderIndex=5)
	public RadioGroupOtherField rgP407F2;
	Input1 inP407F2;
	
	@FieldAnnotation(orderIndex=6)
	public IntegerField txtP407F1;
	Input1 inP407F1;	

	@FieldAnnotation(orderIndex=7)
	public RadioGroupOtherField rgP407G2;
	Input1 inP407G2;
	
	@FieldAnnotation(orderIndex=8)
	public IntegerField txtP407G1;
	Input1 inP407G1;

	GrupoInputImpl gP407H;
	
	@FieldAnnotation(orderIndex=9)
	public RadioGroupOtherField rgP407H2;
	Input1 inP407H2;
	
	@FieldAnnotation(orderIndex=10)
	public IntegerField txtP407H1;
	Input1 inP407H1;
	
	@FieldAnnotation(orderIndex=11)
	public CheckBoxField cbP407H3;
	Input1 inP407H3;
	
//	@FieldAnnotation(orderIndex=12)  
//	public RadioGroupOtherField rgP407E;//Eliminado en ENAHO2019
//	Input1 inP407E;
	
//	private GridFormComponent gridP406;
	public Boolean limpiargrilla = false;
	
	
//	@FieldAnnotation(orderIndex=12)
//	public CheckBoxField cb407i1;	
//	private Input1 in407i1;
//	private UbigeoComponent ub407i;
//	@FieldAnnotation(orderIndex = 13)
//	public TextField txt407i;
//	private TextViewInput in407i2;
	
	@FieldAnnotation(orderIndex=12)
	public RadioGroupOtherField rgP407I;
	Input1 in407I;
	LinearLayout ly407I;
	
	@FieldAnnotation(orderIndex=13)
	public RadioGroupOtherField rgP407J;
	Input1 in407J;
	@FieldAnnotation(orderIndex=14)
	public RadioGroupOtherField rgP407K;
	Input1 in407K;
	@FieldAnnotation(orderIndex=15)
	public CheckBoxField cbP407L;
	public CheckGroupOtherField cgP407L;
	Input1 in407L;
//	ButtonComponent btnP407L;
	
	@FieldAnnotation(orderIndex=16)
	public CheckBoxField cbP409;
	public CheckGroupOtherField cgP409;
	CheckGroupOtherFieldInput inP409;
		
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	//private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	public final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	
	private Formulario f;
	private Formulario f1;
	private Cap200Entity miembro;
	private CAMPOENA01A_CAP_400 cap;
	public Hogar hogar;
	
	//LinearLayout ly401i;
	LinearLayout ly402;
	
	private PersonaPanelEntity personaPanel;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 400 - SALUD";
	}
	
	@Override
	protected void buildFields() throws Exception {
		miembro = getActivityParent().getMiembro();
		
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				if (inP402.getValor()!=null && inP402.getValor().equals("5")) {
					reg.agregar("P4061", null);
					reg.agregar("P4061D", null);
					reg.agregar("P4062", null);
					reg.agregar("P4062D", null);
					reg.agregar("P4063", null);
					reg.agregar("P4063D", null);
					reg.agregar("P4064", null);
					reg.agregar("P4064D", null);
					reg.agregar("P4065", null);
					reg.agregar("P4065D", null);
					enaho01AService.eliminarOtrosPersonaOcurrenciaMayorIgual(miembro,"P4065",1);
				}
				if (limpiargrilla) {
					reg.agregar("P4061", null);
					reg.agregar("P4061D", null);
					reg.agregar("P4062", null);
					reg.agregar("P4062D", null);
					reg.agregar("P4063", null);
					reg.agregar("P4063D", null);
					reg.agregar("P4064", null);
					reg.agregar("P4064D", null);
					reg.agregar("P4065", null);
					reg.agregar("P4065D", null);					
					enaho01AService.eliminarOtrosPersonaOcurrenciaMayorIgual(miembro,"P4065",1);
				}
				enaho01AService.guardarCap400(reg,true);
				
				if (inP401.getValor().equals("2")) {
					enaho01AService.EliminarObservacionesOcurrencia(miembro, "400", "2");					
				}
				
				if(EnahoUtil.aplicarCuestionarioCovid(getParent(), miembro)) {
					enaho01AService.guardarOtrosPersona(miembro, "P402_6", "0", cb402_6.isChecked() ? "6" : "0");
				}
				
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		f1 = new Formulario(this.getCuestionarioContext());
		f1.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {				
				if(EnahoUtil.aplicarCuestionarioCovid(getParent(),miembro)) {
					reg.iterar(new Command1<ValorObject>() {					
						@Override
						public void execute(ValorObject obj) throws Exception {
							enaho01AService.guardarOtrosPersona(miembro, obj.getColumna(), "0", obj.toString());
						}
					});			
				}
			}
		});
			
		// TODO Inicializar componentes aquí
		rgP401 = new RadioGroupOtherField(this.getActivity(),R.string.si, R.string.no).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
		inP401 = new RadioGroupOtherFieldInput(rgP401)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(!isCargaInicial()) {
					if(valor.equals("1")) {
						//abrirObservacionesP401();
						abrirItemsP401();
					}
				}
			}
		})
		.addAdvertencia(new Restriccion1() {
			
			@Override
			public String validar(String valor) throws Exception {
				if((!valor.isEmpty()) && personaPanel!=null) {				
					if( "1".equals(personaPanel.p401) && !"1".equals(valor) )
						return "Siendo vivienda panel la información registrada es inconsistente al año anterior.\nVerifique respuesta registrada, corrija o registre en observaciones";
				}
				return null;
			}
		})
		;
		
		hogar = getActivityParent().getHogar();
		//Conglomerado conglome = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo()); 
		//Integer mes = Integer.valueOf(conglome.getMes().getCodigo());
		
		btnP401Anexo = new ButtonComponent(getActivity());
		btnP401Anexo.setSize(200, altoComponente);
		btnP401Anexo.setText("Anexo");
		btnP401Anexo.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {				
				abrirAnexo("401", "01", "01");
			}
		});
		
		btnP401Items = new ButtonComponent(getActivity());
		btnP401Items.setSize(200, altoComponente);
		btnP401Items.setText("Items");
		btnP401Items.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				abrirItemsP401();				
			}
		});
		
		
		btnP401Observaciones = new ButtonComponent(getActivity());
		btnP401Observaciones.setSize(200, altoComponente);
		btnP401Observaciones.setText("Observaciones");
		btnP401Observaciones.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				abrirObservacionesP401();				
			}
		});
				
		f.agregar("P401",inP401);
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			btnP401Items.setVisibility(View.GONE);
			btnP401Observaciones.setVisibility(View.GONE);
		}
		
//		cgP401i = new CheckGroupOtherField(getActivity(), "0", altoComponente+15, 740);
//		inCgP401i = new CheckGroupOtherFieldInput(cgP401i);		
//		inCgP401i
//		.agregar("1", "Tos con respiración rápida más de lo acostumbrado o tos con respiraciones cortas y agitadas?", "P401I1")
//		.agregar("2", "Diarrea con moco y sangre, deposiciones voluminosas y sueltas, deposiciones líquidas etc.?", "P401I2")
//		.agregarExclusivo("3", "No tuvo síntoma o enfermedad", "P401I3");		
//		f.agregar(inCgP401i);
		
		btnP4021 = new ButtonComponent(getActivity());
		btnP4021.setSize(120, altoComponente-10);
		btnP4021.setText("Anexo");
		btnP4021.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {				
				abrirAnexo("402", "01", "01");
			}
		});
		
		btnP4022 = new ButtonComponent(getActivity());
		btnP4022.setSize(120, altoComponente-10);
		btnP4022.setText("Anexo");
		btnP4022.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {				
				abrirAnexo("402", "02", "01");
			} 
		});
		
		btnP4024 = new ButtonComponent(getActivity());
		btnP4024.setSize(120, altoComponente-10);
		btnP4024.setText("Anexo");
		btnP4024.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {				
				abrirAnexo("402", "04", "01");
			}
		});
		
		
		/////////////////////////////////////////
		cgP402 = new CheckGroupOtherField(getActivity(), "0", WRAP_CONTENT, WRAP_CONTENT);
		inP402 = new CheckGroupOtherFieldInput(cgP402);
		inP402
		.agregar("1", R.string.campoena01a_cap_400p402_1,"P402A1",btnP4021)
		.agregar("2", R.string.campoena01a_cap_400p402_2,"P402A2",btnP4022)
		.agregar("3", R.string.campoena01a_cap_400p402_3,"P402A3")
		.agregar("4", R.string.campoena01a_cap_400p402_4,"P402A4",btnP4024)
		.agregarExclusivo("5", R.string.campoena01a_cap_400p402_5,"P402A5")
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = !valor.contains("5");
				
				inP403.setRelevancia(r);
//				inP407E.setRelevancia(r);//Eliminado en ENAHO2019
				setRelevancia_404_407H(r);
				
//				if(!valor.isEmpty() && !"6".equals(valor)) {
//					in407I.setRelevancia(false);
//					in407J.setRelevancia(false);
//					in407K.setRelevancia(false);
//					in407L.setRelevancia(false);
//					inP409.setRelevancia(false);
//				}
				
				if(!inP403.isRelevante())
					inP409.setRelevancia(false);
				
				if(cb402_6!=null) {
					if(valor.contains("5"))
						cb402_6.setChecked(false);										
				}
			}
		})
		.addRestriccionInmediata(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c401 = inP401.getValor();
				
				if(valor.contains("3"))
					if(c401.equals("2"))
						return "No puede responder Recaída ya que marcó que no padece de enfermedad crónica (opción 2, Pregunta 401)";
				
				return null;
			}
		})
		.setEtiquetaCorta("P402")
		;
		
		if(EnahoUtil.aplicarCuestionarioCovid(getActivity(), miembro)) {
			//cgP402.agregar("6", R.string.campoena01a_cap_400p402_6,"P402A6");
			cb402_6 = new CheckBoxField(getActivity(),-1, "6:0")
					.size(WRAP_CONTENT,MATCH_PARENT);			; 
			cb402_6.setText(R.string.campoena01a_cap_400p402_6);
			cb402_6.setTextSize(20);
			cgP402.addView(cb402_6);
			
			/*Input1 in402_6 = */new CheckBoxFieldInput(cb402_6)
			.setOnCambioValorListener(new OnCambioValor1Listener() {				
				@Override
				public void onCambioValor(String valor) throws Exception {
//					in407I.setRelevancia("6".equals(valor));
					if("6".equals(valor)) {
						inP402.getCheckBoxInput("P402A5").getView().setChecked(false);
					}
				}
			});
		}
		
//		LinearLayout ly0 = (LinearLayout)inP402.getView().getChildAt(0);
//		LinearLayout ly1 = (LinearLayout)inP402.getView().getChildAt(1);
//		ly0.addView(btnP4021);
//		ly1.addView(btnP4022);
		
		f.agregar(inP402);
		
		cbP402 = inP402.getUltimoCheckBoxInput().getView();
		
		//////////////////////////////////////////
		
		cgP403 = new CheckGroupOtherField(getActivity(), "0", altoComponente, 700);		 
		inP403 = new CheckGroupOtherFieldInput(cgP403);
		inP403
		.setLongitudOpcion(2, "0")
		.agregar("1", R.string.campoena01a_cap_400p403_1,"P4031")
		.agregar("2", R.string.campoena01a_cap_400p403_2,"P4032")
		.agregar("3", R.string.campoena01a_cap_400p403_3,"P4033")
		.agregar("4", R.string.campoena01a_cap_400p403_4,"P4034")
		.agregar("5", R.string.campoena01a_cap_400p403_5,"P4035")
		.agregar("6", R.string.campoena01a_cap_400p403_6,"P4036")
		.agregar("7", R.string.campoena01a_cap_400p403_7,"P4037")
		.agregar("8", R.string.campoena01a_cap_400p403_8,"P4038")
		.agregar("9", R.string.campoena01a_cap_400p403_9,"P4039")
		.agregar("10", R.string.campoena01a_cap_400p403_10,"P40310")
		.agregar("11", R.string.campoena01a_cap_400p403_11,"P40311")
		.agregarOtro("13", R.string.campoena01a_cap_400p403_13,"P40313", new Input1Listener() {	
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P403", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P403", "1", valor);				
			}
		})
		.agregarExclusivo("14", R.string.campoena01a_cap_400p403_14,"P40314")
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				String[] valores = StringUtil.splitPorLongitud(valor,2);
				
				int n_1_7 = 0;
				int n_8_9 = 0;
				int n_10_14 = 0;
				for (int i = 0; i < valores.length; i++) {
					int v = Integer.parseInt(valores[i]);					
					if(v>=1 && v<=7) {
						n_1_7++;						
					}
					else if(v>=8 && v<=9) {
						n_8_9++;
					}
					else {
						n_10_14++;
					}
				}
				
				setRelevancia_404_407H(false);												
				if(n_1_7>0) {//Establecimiento Publico
					inP404.setRelevancia(true);
					setRelevancia_407F_407H(true);
//					inP407E.setRelevancia(true);//Eliminado en ENAHO2019
					limpiargrilla=false;
				}
				if(n_8_9>0) {//Establecimiento Privado
					inP404.setRelevancia(true);
//					setRelevancia_407F_407H(false);
//					inP407E.setRelevancia(false);//Eliminado en ENAHO2019
					limpiargrilla=true;
				}				
				if(n_10_14>0) {
//					inP407E.setRelevancia(false);//Eliminado en ENAHO2019
//					setRelevancia_404_407H(false);					
					limpiargrilla=true;
				}
				else {
//					inP407E.setRelevancia(true);//Eliminado en ENAHO2019
//					setRelevancia_404_409(false);
					limpiargrilla=false;
				}
				
				inP409.setRelevancia(n_10_14>0 && n_10_14==valores.length);
				
			}
		})
		.setEtiquetaCorta("P403")
		;
		f.agregar(inP403);
		
		cbP403 = inP403.getUltimoCheckBoxInput().getView();
		
		////////////////////////////////////////////////////////
		
		cgP404 = new CheckGroupOtherField(getActivity(), "0", altoComponente, 700);		 
		inP404 = new CheckGroupOtherFieldInput(cgP404);
		inP404
		.agregar("1", R.string.campoena01a_cap_400p404_1,"P4041")
		.agregar("2", R.string.campoena01a_cap_400p404_2,"P4042")
		.agregar("3", R.string.campoena01a_cap_400p404_3,"P4043")
		.agregar("4", R.string.campoena01a_cap_400p404_4,"P4044")
		.agregar("5", R.string.campoena01a_cap_400p404_5,"P4045")
		.agregar("6", R.string.campoena01a_cap_400p404_6,"P4046")
		.agregarOtro("7", R.string.campoena01a_cap_400p404_7,"P4047", new Input1Listener() {		
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P404", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P404", "1", valor);				
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
								
			}
		})
		.setEtiquetaCorta("P404")
		;
		f.agregar(inP404);
		
		cbP404 = inP404.getUltimoCheckBoxInput().getView();
		
		/*
		 * ENAHO2019. Se elimina pregunta 406 y 406D1
		gridP406 = new GridFormComponent(this, altoComponente, 550, P406DDialog.class);		
		gridP406.agregar("1", R.string.campoena01a_cap_400p406_01);
		gridP406.agregar("2", R.string.campoena01a_cap_400p406_02);
		gridP406.agregar("3", R.string.campoena01a_cap_400p406_03);
		gridP406.agregar("4", R.string.campoena01a_cap_400p406_04);
		gridP406.agregarEspecifique("5", R.string.campoena01a_cap_400p406_05);
		gridP406.setOnGuardar(new OnGuardarPregunta() {
			@Override
			public void onGuardar(Pregunta pregunta, boolean limpiar) throws Exception {
				f.agregar("P406"+pregunta.getCodigo(), "1");				
				if(limpiar) {
					f.agregar("P406"+pregunta.getCodigo(), "2");
					f.agregar("P406"+pregunta.getCodigo()+"D", (String)null);
				}				
				if(pregunta.isEspecifique()) {
					enaho01AService.guardarOtrosPersona(miembro, "P4065", "1", pregunta.getEspecifique());
				}
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				// TODO Auto-generated method stub
				return null;
			}

			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta)
					throws Exception {
				// TODO Auto-generated method stub				
			}
		});
		*/
		
		//////////////////////////////////////////
		txtP407F1 = new IntegerField(this.getActivity()).maxLength(2).size(altoComponente, 200);
//		inP407F1 = new IntegerFieldInput(txtP407F1);
//		f.agregar("P407F1",inP407F1);
		
		rgP407F2 = new RadioGroupOtherField(this.getActivity(), R.string.campoena01a_cap_400p407f1, R.string.campoena01a_cap_400p407f2, R.string.campoena01a_cap_400p407f3,R.string.campoena01a_cap_400p407f4).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
//		inP407F2 = new RadioGroupOtherFieldInput(rgP407F2)
//		.addRestriccion(new Restriccion1() {			
//			@Override
//			public String validar(String valor) throws Exception {
//				String c407f2 = valor;
//				int n407f1 = StringUtil.StringtoInt(inP407F1.getValor());
//				if(c407f2.matches("[1,2,3]"))
//					if(!(n407f1>0))
//						return "Debe ingresar un monto mayor que cero";
//				if(c407f2.matches("[1]"))
//					if(!(n407f1>=1 && n407f1<=12))
//						return "El número de meses " + n407f1 + " está fuera de rango";
//				if(c407f2.matches("[2]"))
//					if(!(n407f1>=1 && n407f1<=98))
//						return "El número de días " + n407f1 + " está fuera de rango";
//				if(c407f2.matches("[3]"))
//					if(!(n407f1>=1 && n407f1<=23))
//						return "El número de horas " + n407f1 + " está fuera de rango";
//				if(c407f2.matches("[4]"))
//					if(!(n407f1>=0 && n407f1<=59))
//						return "El número de minutos " + n407f1 + " está fuera de rango";
//				return null;
//			}
//		})
//		;
//		f.agregar("P407F2",inP407F2);
//		inP407F1.agregar(inP407F2);
		
		//////////////////////////////////////////
		
		txtP407G1 = new IntegerField(this.getActivity()).maxLength(2).size(altoComponente, 200);
//		inP407G1 = new IntegerFieldInput(txtP407G1);
//		f.agregar("P407G1",inP407G1);
		
		rgP407G2 = new RadioGroupOtherField(this.getActivity(), R.string.campoena01a_cap_400p407g1, R.string.campoena01a_cap_400p407g2, R.string.campoena01a_cap_400p407g3).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
//		inP407G2 = new RadioGroupOtherFieldInput(rgP407G2)
//		.addRestriccion(new Restriccion1() {			
//			@Override
//			public String validar(String valor) throws Exception {
//				String c407g2 = valor;
//				int n407g1 = StringUtil.StringtoInt(inP407G1.getValor());
//				if(!(n407g1>0))
//					return "Debe ingresar un valor mayor que cero";
//				
//				if(c407g2.matches("[1]"))
//					if(!(n407g1>=1 && n407g1<=31))
//						return "El número de días " + n407g1 + " está fuera de rango";
//				if(c407g2.matches("[2]"))
//					if(!(n407g1>=1 && n407g1<=23))
//						return "El número de horas " + n407g1 + " está fuera de rango";
//				if(c407g2.matches("[3]"))
//					if(!(n407g1>=1 && n407g1<=59))
//						return "El número de minutos " + n407g1 + " está fuera de rango";
//				return null;
//			}
//		})
//		;
//		inP407G1.agregar(inP407G2);
//		f.agregar("P407G2",inP407G2);
		
		//////////////////////////////////////////////////////////
		gP407H = new GrupoInputImpl(null);
		
		txtP407H1 = new IntegerField(this.getActivity()).maxLength(2).size(altoComponente, 200);
//		inP407H1 = new IntegerFieldInput(txtP407H1);
//		gP407H.agregar(inP407H1);
//		f.agregar("P407H1",inP407H1);
		
		rgP407H2 = new RadioGroupOtherField(this.getActivity(), R.string.campoena01a_cap_400p407h1, R.string.campoena01a_cap_400p407h2).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL);
//		inP407H2 = new RadioGroupOtherFieldInput(rgP407H2)
//		.addRestriccion(new Restriccion1() {			
//			@Override
//			public String validar(String valor) throws Exception {
//				String c407h2 = valor;
//				int n407h1 = StringUtil.StringtoInt(inP407H1.getValor());				
//				if(c407h2.matches("[1]"))
//					if(!(n407h1>0))
//						return "Debe ingresar un monto mayor que cero";						
//				if(c407h2.matches("[1]"))
//					if(!(n407h1>=1 && n407h1<=23))
//						return "El número de horas " + n407h1 + " está fuera de rango";
//				if(c407h2.matches("[2]"))
//					if(!(n407h1>=0 && n407h1<=59))
//						return "El número de minutos " + n407h1 + " está fuera de rango";
//				return null;
//			}
//		})
//		;
//		gP407H.agregar(inP407H2);
//		f.agregar("P407H2",inP407H2);
		//
		cbP407H3 = new CheckBoxField(this.getActivity()).size(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
		cbP407H3.setText(R.string.campoena01a_cap_400p407h3);
		cbP407H3.setTag("1:0");
//		inP407H3 = new CheckBoxFieldInput(cbP407H3)
//		.addRestriccionInmediata(new Restriccion1() {
//			@Override
//			public String validar(String valor) throws Exception {
//				if(!valor.isEmpty()) {				
//				String c404 = inP404.getValor();
//				String msj = "Error. Verificar la pregunta P404";
//				
//				if(valor.equals("1") && !c404.equals("7")) {// c404.equals("7") implica que solo se marque 7
//					inP407H3.setValor("0");					
//					return msj;
//				}
//				}
//				return null;
//			}
//		})
//		.setOnCambioValorListener(new OnCambioValor1Listener() {
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				
//				//if(!inP402.getValor().equals("5")) {
//				if(!valor.isEmpty()) {
//				
//					boolean r = !valor.equals("1");
//					if(r==false) {
//						inP407H1.setRelevanciaFija(r);
//						inP407H2.setRelevanciaFija(r);
//					}
//					else {
//						//if (valor.equals("0")) {
//							inP407H1.setRelevanciaFija(null);
//							inP407H2.setRelevanciaFija(null);
//							inP407H1.setRelevancia(r);
//							inP407H2.setRelevancia(r);
//						//}
//					}
//				//}
//				}
//			}
//		})
//		;
//		gP407H.agregar(inP407H3);
//		f.agregar("P407H3",inP407H3);
		
		/////////// ENAHO2018 ///////////
		
//		cb407i1 = new CheckBoxField(this.getActivity())
//		.size(altoComponente, 350)
//		.callback("onChangeNacioDistrito");
//		cb407i1.setTag("1:0");		
//		cb407i1.setText(R.string.p308c);		
//		in407i1 = new CheckBoxFieldInput(cb407i1);
//		f.agregar("P407I1",in407i1);
//		
//		ub407i = new UbigeoComponent(this,altoComponente, true);						
//		txt407i = ub407i.getTxtUBIGEO();
//		in407i2 = new UbigeoComponentInput(ub407i)		
//		.setOmitible(true);
//		f.agregar("P407I2",in407i2);
		
		/*
		 //Eliminado en ENAHO2019
		rgP407E = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
		inP407E = new RadioGroupOtherFieldInput(rgP407E)
		.agregar("1", "Sí, totalmente")
		.agregar("2", "Sí, parcialmente")
		.agregar("3", "No, porque no tuvo dinero para medicamentos")
		.agregar("4", "No, porque no siguió las indicaciones del médico")
		.agregar("5", "No, porque el tratamiento no es el adecuado")
		.agregar("6", "Aún no concluye el tratamiento")
		.agregarOtro("7","Otro" ,new Input1Listener() {			
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P407E", "1"); 
			}			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P407E", "1", valor); 
			}
		})
		;
		f.agregar("P407E", inP407E);
		*/
		////////////////////////////////////////////////////////
		
		rgP407I = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);
//		rgP407I.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
//		in407I = new RadioGroupOtherFieldInput(rgP407I)
//		.agregar("1", "Si")
//		.agregar("2", "No")
//		.setOnCambioValorListener(new OnCambioValor1Listener() {			
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				in407J.setRelevancia("1".equals(valor));
//			}
//		})
//		;
//		f1.agregar("P407I", in407I);//antes: P407A
//		
		rgP407J = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);	
//		rgP407J.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
//		in407J = new RadioGroupOtherFieldInput(rgP407J)
//		.agregar("1", "Negativo")
//		.agregar("2", "Positivo")
//		.agregar("3", "Aún no recibe el resultado")
//		.setOnCambioValorListener(new OnCambioValor1Listener() {			
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				//PASE a 407L
//				in407K.setRelevancia(!"2".equals(valor));
//				in407L.setRelevancia("2".equals(valor));
//			}
//		})
//		;
//		f1.agregar("P407J", in407J);//antes: P407B
//		
		rgP407K = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);	
//		rgP407K.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
//		in407K = new RadioGroupOtherFieldInput(rgP407K)
//		.agregar("1", "Si")
//		.agregar("2", "No")
//		.setOnCambioValorListener(new OnCambioValor1Listener() {			
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				in407L.setRelevancia("1".equals(valor));
//			}
//		})
//		;
//		f1.agregar("P407K", in407K);
//		
		cgP407L = new CheckGroupOtherField(getActivity(), "0", altoComponente, 700);	
//		in407L = new CheckGroupOtherFieldInput(cgP407L)
//		.setLongitudOpcion(2, "0")
//		.agregar("1", "Cloroquina?","P407L1")
//		.agregar("2", "Hidroxicloroquina?","P407L2")
//		.agregar("3", "Ivermectina?","P407L3")
//		.agregar("4", "Azitromicina?","P407L4")
//		.agregar("5", "Paracetamol?","P407L5")
//		.agregar("6", "Enoxaparina o anticoagulante?","P407L6")
//		.agregar("7", "Corticoides (metilprednisolona o dexametasona)?","P407L7")
//		.agregar("8", "Administración de oxígeno?","P407L8")
//		.agregar("9", "Hidratación por vía endovenosa?","P407L9")
//		.agregar("10", "Remedios caseros?","P407L10")
//		.agregarOtro("11","Otro?" ,"P407L11",new Input1Listener() {		
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P407L", "1"); 
//			}			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P407L", "1", valor); 
//			}
//		})
//		.agregarOtro("12","Otro?" ,"P407L12",new Input1Listener() {		
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P407L", "2"); 
//			}			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P407L", "2", valor); 
//			}
//		})
//		.agregarOtro("13","Otro?" ,"P407L13",new Input1Listener() {		
//			@Override
//			public String onSetValor() throws Exception {
//				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P407L", "3"); 
//			}			
//			@Override
//			public void onGuardar(String valor) throws Exception {
//				enaho01AService.guardarOtrosPersona(miembro, "P407L", "3", valor); 
//			}
//		})
//		.agregar("11A", "Otros?","P407L11A")
//		.setEtiquetaCorta("P407L")
//		;
//		f1.agregar(in407L);
//		cbP407L = ((CheckGroupOtherFieldInput)in407L).getUltimoCheckBoxInput().getView();
		
//		final CheckBoxInput in = ((CheckGroupOtherFieldInput)in407L).getCheckBoxInput("P407L11A");
//		in.setOnCambioValorListener(new OnCambioValor1Listener() {			
//			@Override
//			public void onCambioValor(String valor) throws Exception {
//				if(!isCargaInicial()) {
//					if(in.isChecked()) {
//						FragmentManager fm = getFragmentManager();
//						P407LDialog d407L = new P407LDialog(Cap400Fragment_003_P401.this, miembro);
//						d407L.show(fm,"DialogTag");
//					}
//				}
//			}
//		});
		
//		btnP407L = new ButtonComponent(getActivity());
//		btnP407L.setSize(200, altoComponente);
//		btnP407L.setText("OTROS");
//		btnP407L.setOnClickListener(new View.OnClickListener() {			
//			@Override
//			public void onClick(View v) {
//				FragmentManager fm = getFragmentManager();
//				P407LDialog d407L = new P407LDialog(Cap400Fragment_003_P401.this, miembro);
//				d407L.show(fm,"DialogTag");
//			}
//		});
//		btnP407L.setVisibility(View.GONE);
		
		///////////////////////////////////////////////////////////
				
		cgP409 = new CheckGroupOtherField(getActivity(), "0", altoComponente, 700);		 
		inP409 = new CheckGroupOtherFieldInput(cgP409);
		inP409
		.setLongitudOpcion(2, "0")
		.agregar("1", R.string.campoena01a_cap_400p409_1,"P4091")
		.agregar("2", R.string.campoena01a_cap_400p409_2,"P4092")
		.agregar("3", R.string.campoena01a_cap_400p409_3,"P4093")
		.agregar("4", R.string.campoena01a_cap_400p409_4,"P4094")
		.agregar("5", R.string.campoena01a_cap_400p409_5,"P4095")
		.agregar("6", R.string.campoena01a_cap_400p409_6,"P4096")
		.agregar("7", R.string.campoena01a_cap_400p409_7,"P4097")
		.agregar("8", R.string.campoena01a_cap_400p409_8,"P4098")
		.agregar("9", R.string.campoena01a_cap_400p409_9,"P4099")
		.agregar("10", R.string.campoena01a_cap_400p409_10,"P40910")
		.agregarOtro("11", R.string.campoena01a_cap_400p409_11,"P40911", new Input1Listener() {	
			@Override
			public String onSetValor() throws Exception {
				return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P409", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01AService.guardarOtrosPersona(miembro, "P409", "1", valor);				
			}
		})
		.setEtiquetaCorta("P409")
		;
		f.agregar(inP409);
		
		cbP409 = inP409.getUltimoCheckBoxInput().getView();
		
		//////////////////////////////////////////////////////
				
		f.setRequeridoInicial(true);
		f1.setRequeridoInicial(true);
		
		if(EnahoUtil.aplicarCuestionarioCovid(getActivity(), miembro)) {
			inP402.setRequerido(false);
			f.addRestriccion(new Restriccion0() {				
				@Override
				public String validar() throws Exception {
					if(!cb402_6.isChecked() && inP402.isVacio())
						return "Pregunta 402 requerida";
					return null;
				}
			});
		}
		
	}
	
//	private void setRelevancia_404_409(boolean relevancia) {
//		setRelevancia_404_407H(relevancia);
//		inP409.setRelevancia(relevancia);
//	}
	
	private void setRelevancia_404_407H(boolean relevancia) {
		inP404.setRelevancia(relevancia);
		setRelevancia_407F_407H(relevancia);
	}
	
	private void setRelevancia_407F_407H(boolean relevancia) {
		//inP407F1.setRelevancia(relevancia);
		//inP407G1.setRelevancia(relevancia);
		//gP407H.setRelevancia(relevancia);
	}
	
//	public void onChangeNacioDistrito(FieldComponent field) {
//		CheckBoxField cb = (CheckBoxField)field;
//		if(cb.isChecked()) {
//			try {
//				ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(miembro.conglome);
//				in407i2.setValor(c.dpto+c.prov+c.dist);
//				ub407i.lockView(true);
//			} catch (Exception e) {
//				getCuestionarioContext().manejarExcepcion(e);
//			}
//		}
//		else {
//				ub407i.lockView(false);
//		}
//	}
//	
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {
		hogar = getActivityParent().getHogar();
		//Conglomerado conglome = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo()); 
		//Integer mes = Integer.valueOf(conglome.getMes().getCodigo());
		
		//contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c100));		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_400_salud));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_400p401, Gravity.START, btnP401Anexo, rgP401, btnP401Items, btnP401Observaciones));
		//contenedor.addView(ly401i= createQuestionSection(R.string.campoena01a_cap_400p401i, cgP401i));

		contenedor.addView(ly402 = createQuestionSection(R.string.campoena01a_cap_400p402,Gravity.LEFT, cgP402));
		LinearLayout ly403;
		contenedor.addView(ly403 = createQuestionSection(R.string.campoena01a_cap_400p403,Gravity.LEFT, cgP403));		
		inP403.setContenedor(new ContenedorGoneView(ly403));
		LinearLayout ly404;
		contenedor.addView(ly404 = createQuestionSection(R.string.campoena01a_cap_400p404,Gravity.LEFT, cgP404));
		inP404.setContenedor(new ContenedorGoneView(ly404));
//		LinearLayout ly406 =  null;//ENAHO2019
//		if (mes > 3 ) contenedor.addView(ly406 = createQuestionSection(R.string.campoena01a_cap_400p406, gridP406.component())); //ENAHO2019
//		LinearLayout ly407f;
//		contenedor.addView(ly407f = createQuestionSection(R.string.campoena01a_cap_400p407f, rgP407F2, txtP407F1));
//		inP407F1.setContenedor(new ContenedorGoneView(ly407f));
//		LinearLayout ly407g;
//		contenedor.addView(ly407g = createQuestionSection(R.string.campoena01a_cap_400p407g, rgP407G2, txtP407G1));
//		inP407G1.setContenedor(new ContenedorGoneView(ly407g));
//		LinearLayout ly407h;
//		contenedor.addView(ly407h = createQuestionSection(R.string.campoena01a_cap_400p407h, rgP407H2, txtP407H1, cbP407H3));
//		inP407H3.setContenedor(new ContenedorGoneView(ly407h));
		
		//Eliminado en ENAHO2019
//		LinearLayout ly407e = null;
//		contenedor.addView(ly407e = createQuestionSection(R.string.campoena01a_cap_400p407e, rgP407E));
//		inP407E.setContenedor(new ContenedorGoneView(ly407e));//ENAHO2019
		
		//LinearLayout q = createQuestionSection(R.string.campoena01a_cap_300p407i1,cb407i1,ub407i.getBtnBuscarDistrito(),ub407i.getComponent() );
		//contenedor.addView(createQuestionSection(R.string.campoena01a_cap_300p407i,cb407i1,ub407i.getBtnBuscarDistrito(),ub407i.getComponent()));
		
		LinearLayout ly;
		miembro = getActivityParent().getMiembro();
		boolean covid = EnahoUtil.aplicarCuestionarioCovid(this.parent,miembro);
		if(covid) {
//			contenedor.addView(ly407I=createQuestionSection(R.string.campoena01a_cap_400p407I,Gravity.START|Gravity.CENTER_VERTICAL,rgP407I));
//			in407I.setContenedor(new ContenedorGoneView(ly407I));
//			contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_400p407J,Gravity.START|Gravity.CENTER_VERTICAL,rgP407J));
//			in407J.setContenedor(new ContenedorGoneView(ly));
//			contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_400p407K,Gravity.START|Gravity.CENTER_VERTICAL,rgP407K));
//			in407K.setContenedor(new ContenedorGoneView(ly));
//			contenedor.addView(ly=createQuestionSection(R.string.campoena01a_cap_400p407L,Gravity.START,createQuestionLabel(R.string.acepte_alternativas),cgP407L));
//			in407L.setContenedor(new ContenedorGoneView(ly));
		}
		
		LinearLayout ly409;
		contenedor.addView(ly409 = createQuestionSection(R.string.campoena01a_cap_400p409,Gravity.LEFT, cgP409));		
		inP409.setContenedor(new ContenedorGoneView(ly409));
	}

	@Override	
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		//inP409.setRelevancia(false);//comentado porque hacia desaparecer la pregunta cuando se avanzaba y retrocedía
		
		miembro = getActivityParent().getMiembro();	
		personaPanel = hogarService.findPersonaPanel(miembro);
		cap = enaho01AService.findCap400Entity(miembro);
		entityToFormulario(cap, f);
		
		mostrarObservacionesP401();
						
//		Periodo p1 = DateUtil.getUltimosDias(14, cap.getFechaEntrevistaCapitulo());
//		replaceText(ly401i, Util.getListHashMap("$",p1.getInicioString(),"#",p1.getFinString()));
		
		//Periodo p = DateUtil.getUltimasSemanas(4, cap.getFechaEntrevistaCapitulo(), DateUtil.CAMBIO_SEMANA.SABADO_MEDIODIA);
		Periodo p = DateUtil.getUltimasSemanas(4, cap.getFechaEntrevistaCapitulo(), DateUtil.CAMBIO_SEMANA.DOMINGO_00HRS);		
		replaceText(ly402, Util.getListHashMap("$",p.getInicioString(),"#",p.getFinString()));
		if(ly407I!=null)
			replaceText(ly407I, Util.getListHashMap("$",p.getInicioString(),"#",p.getFinString()));
//		if (cap!=null && cap.p407i1!=null && cap.p407i1.equals("1")) 
//			ub407i.lockView(true);
//		else 
//			ub407i.lockView(false);
		
		hogar = getActivityParent().getHogar();
		
		/*
		Conglomerado conglome = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo());
		Integer mes = Integer.valueOf(conglome.getMes().getCodigo());
		if (mes > 3 ) {
			gridP406.setValue(new OnSetValue() {			
				@Override
				public String getValue(Pregunta it) throws Exception {
					String codigo = it.getCodigo();
					if(codigo.equals("1")) return cap.p4061;
					if(codigo.equals("2")) return cap.p4062;					
					if(codigo.equals("3")) return cap.p4063;					
					if(codigo.equals("4")) return cap.p4064;
					if(codigo.equals("5")) return cap.p4065;
					return null;
				}
				
				@Override
				public String getEspecifique(Pregunta it) throws Exception {				
					return enaho01AService.findDescripcionOtrosPersonaById(miembro, "P4065", "1"); 
				}
			});
		}
		*/
		
		if(EnahoUtil.aplicarCuestionarioCovid(getActivity(), miembro)) {
			String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, "P402_6", "0");
			cb402_6.setChecked("6".equals(val));
			
			f1.iterar(new Command1<GrupoInput>() {			
				@Override
				public void execute(GrupoInput obj) throws Exception {
					if(obj instanceof CheckGroupOtherFieldInput) {
						CheckGroupOtherFieldInput in = (CheckGroupOtherFieldInput) obj;
						in.iterarButtons(new Command1<CheckBoxInput>() {							
							@Override
							public void execute(CheckBoxInput obj) throws Exception {
								String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, obj.getPregunta().getNombre(), "0");
								obj.setValor(val);
							}
						});					
					}
					else {
						Input1 in = (Input1) obj;
						String val = enaho01AService.findDescripcionOtrosPersonaById(miembro, in.getPregunta().getNombre(), "0");
						in.setValor(val);
					}
				}
			});
			
			//cbP407L.getRe
//			CheckGroupOtherFieldInput incg407L = (CheckGroupOtherFieldInput)in407L;	
//			ocultarSiNoTieneCheck(incg407L,"P407L11");			
//			ocultarSiNoTieneCheck(incg407L,"P407L12");
//			ocultarSiNoTieneCheck(incg407L,"P407L13");			
		}
		else {
			f1.setRelevanciaFija(false);
		}
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			inP404.setRelevanciaFija(false);			
			
			//inP407F2.setRelevanciaFija(false);
			//inP407F1.setRelevanciaFija(false);
			//inP407G2.setRelevanciaFija(false);
			//inP407G1.setRelevanciaFija(false);
			//inP407H2.setRelevanciaFija(false);
			//inP407H1.setRelevanciaFija(false);
			//inP407H3.setRelevanciaFija(false);
		}
		
		if(EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			inP403.setRelevanciaFija(false);
			inP404.setRelevanciaFija(false);			
			
			//inP407F2.setRelevanciaFija(false);
			//inP407F1.setRelevanciaFija(false);
			//inP407G2.setRelevanciaFija(false);
			//inP407G1.setRelevanciaFija(false);
			//inP407H2.setRelevanciaFija(false);
			//inP407H1.setRelevanciaFija(false);
			//inP407H3.setRelevanciaFija(false);
			
//			in407I.setRelevanciaFija(false);
//			in407J.setRelevanciaFija(false);
//			in407K.setRelevanciaFija(false);
//			in407L.setRelevanciaFija(false);
			inP409.setRelevanciaFija(false);
		}
	}	

	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);
//		otros.onCreateContextMenu(menu, view, menuInfo);
		//AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
//		CAMPOENA01A_OTROS_PERSONA t = (CAMPOENA01A_OTROS_PERSONA) info.targetView.getTag();
		menu.add(0, 1, 1, "Editar ");
		menu.add(0, 2, 1, "Eliminar ");
	}
	
	@Override
	public boolean onContextItemSelected(MenuItem item) {
		//otros.onContextItemSelected(item);
		try {
			if (!getUserVisibleHint())//para evitar que se ejecute  al seleccionar otro MenuItem de otro menu contextual
				return false;
					
			if (item.getGroupId() == 0) {			
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item
						.getMenuInfo();
				final TelefonoEntity t = (TelefonoEntity) info.targetView.getTag();
//				final CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());

				switch (item.getItemId()) {
				case 1:
					FragmentManager fm = getFragmentManager();
					TelefonoDialog dt = new TelefonoDialog();
					dt.setMiembro(miembro);
					dt.setParent(this);
//					dt.setCap(cap);
					dt.setEntity(t);
					dt.show(fm,"DialogTag");
					dt.setResponsibleListener(new RespondibleDialog() {					
						@Override
						public void onCancel() {
							// TODO Auto-generated method stub
							
						}
						
						@Override
						public void onAccept() {
//							try {
//								onActualizarTabla.execute();
//							} catch (Exception e) {
//								f.getCuestionarioContext().manejarExcepcion(e);
//							}
						}
						
						@Override
						public void onCerrar() {
							// TODO Auto-generated method stub
							
						}
					});
					break;
				case 2:
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());					
					d.setTitle("Eliminar teléfono ");
					d.setMensaje("¿Está seguro que desea eliminar el teléfono Nº "+t.telefono);
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						//Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
						
						@Override
						public void onCerrar() throws Exception {
							//onActualizarTabla.execute();
						}
						
						@Override
						public void onCancelar() throws Exception {
							
						}
						
						@Override
						public boolean onAceptar() throws Exception {
							//enaho01Service.eliminarTelefono(t);
							return true;
						}
					});
					d.show();
					break;			
				}
				
			}
		}
		catch(Exception e) {
			getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}
	
	private void ocultarSiNoTieneCheck(CheckGroupOtherFieldInput inCg, String nombre) {
		CheckBoxInput in = inCg.getCheckBoxInput(nombre); 
		if("00".equals(in.getValor())) {
			in.getView().setVisibility(View.GONE);
			in.getOtro().getView().setVisibility(View.GONE);
		}
	}
		
	@Override
	public boolean grabarOrThrow() throws Exception {
		if(!EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			if(inP401.getValor().equals("1") && !existeObs400() && !existeItems400()) {
				getCuestionarioContext().mostrarMensaje("Si especificó P401 = 1, debe digitar items para esa pregunta");
				btnP401Items.requestFocus();
				return false;
			}
		}
		
		//return gridP406.guardar() && f.guardar();
		return f.guardar() && f1.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		//return gridP406.guardar() & f.guardarSinValidar();
		return f.guardarSinValidar() && f1.guardarSinValidar();
	}
	
	public void abrirItemsP401() {
		if(!EnahoUtil.aplicarSubsistemaReentrevista(getActivity())) {
			FragmentManager fm = getFragmentManager();
			P401Dialog d = new P401Dialog(Cap400Fragment_003_P401.this, miembro);
			d.show(fm,"DialogTag");
		}
	}
	
	public void abrirObservacionesP401() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "400", "2", this);
	}
	
	private void mostrarObservacionesP401() {
		btnP401Observaciones.setVisibility(existeObs400() ? View.VISIBLE : View.GONE);
	}
	
	public boolean existeObs400() {
		CAMPOENA01A_OBSERVACIONES_PERSONA e = new CAMPOENA01A_OBSERVACIONES_PERSONA();
		Hogar hogar = this.getActivityParent().getHogar();
		e.conglome = hogar.getVivienda().getConglomerado().getCodigo();
		e.vivienda = hogar.getVivienda().getCodigo();
		e.hogar = hogar.getCodigoString();
		e.persona = miembro.p201;
		e.modulo = "400";
		e.ocurrencia = "2";		
		CAMPOENA01A_OBSERVACIONES_PERSONA bean = enaho01AService.findObservacionesEntityById(e);
		return bean!=null && !StringUtil.esVacioONulo(bean.descripcion);
	}
	
	public boolean existeItems400() {
		List<CAMPOENA01A_OTROS_PERSONA> lista = enaho01AService.findOtrosPersonaDesde(miembro, "P401", 1);
		return !lista.isEmpty();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "400", "1", this);
	}
		
	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	

}
