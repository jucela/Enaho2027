package gob.inei.enaho.fragment.enaho01a;

import java.sql.SQLException;

import org.json.JSONException;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.RadioGroupOtherField.ORIENTATION;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01AFragment;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.android.form.ContenedorGoneView;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap500Fragment_006_P530 
extends Enaho01AFragment {
	
	private static final String FRAGMENTO = "500_6";
	private RegistroImpl rlt;
	
	// TODO Agregar declaración de componentes aquí
	
	@FieldAnnotation(orderIndex=1)
	public IntegerField txt530a;
	Input1 in530a;
	
	ButtonComponent boton530;
	
	@FieldAnnotation(orderIndex=2)
	public CheckBoxField cb530b;
	CheckBoxFieldInput in530b;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rg535;
	Input1 in535;
	
	@FieldAnnotation(orderIndex=4)
	public IntegerField txt536;
	Input1 in536;
	
	ButtonComponent boton536;
		
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
		
	private Formulario f;
	private Cap200Entity miembro;
	
	private CAMPOENA01A_CAP_500 cap500;
	private CAMPOENA01A_CAP_500A cap;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 500";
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
				
				enaho01AService.guardarCap500A(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
			
			
		// TODO Inicializar componentes aquí
		txt530a = new IntegerField(getActivity()).size(altoComponente, 200);
		in530a = new IntegerFieldInput(txt530a)
		.setOmitible(true, Input.MISSING_6)
		;
		f.agregar("P530A",in530a);
		/////////////////////////////////
		
		cb530b = new CheckBoxField(this.getActivity(), R.string.campoena01a_cap_500p530_ns, "1:0").size(altoComponente, -1);
		in530b = new CheckBoxFieldInput(cb530b);		
		in530b.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if(!in530a.isMissing())
					if(in530b.isChecked())
						return "El informante no puede declarar tener ganancia neta y No sabe/No tiene ganancia, a la vez";
				
				String c507 = cap500.p507 == null ? "" : cap500.p507;
				String c510a = cap500.p510a == null ? "" : cap500.p510a; 
//				String c510b = cap500.p510b == null ? "" : cap500.p510b; 
				String c5118 = cap500.p5118 == null ? "" : cap500.p5118;
				
				if(c507.matches("[12]")) {
					if(c5118.equals("8") && !in530a.isMissing())
						return  "Error 530: Productor Agropecuario";
				}
				
				if(c510a.equals("1")) { //@observacion Enaho01A - 530 y 546.docx
				//if(c510a.equals("1") && (c510b.equals("2") || c510b.equals("1"))) { //obs3 Yamile 21-01-2016.docx
					if(in530a.isMissing()) {
						/*
						Mensaje = "Cuando P510A=1 y P510B=1 se debe ingresar necesariamente la ganancia neta. Si el informante no quiere dar la informanción ¿Desea omitir los Datos?"
		                If MsgBox(Mensaje, MsgBoxStyle.YesNo, "Ganancia Neta") = vbYes Then
		                    Me.P530_1.Text = Missing_6
		                    c530a = Missing_6
		                    F_Asigna = True
		                Else
		                    c530a = Null
		                    Me.P530_1.Text = Blank
		                    F_Asigna = False
		                End If
						 */
					}
				}
				else {
					if(!EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
						if(!in530a.isMissing()) {
							return "Aplicar Enaho.04";//No estoy seguro si esto va
						}
					}
				}				
				return null;
			}
		})
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(in530b.isChecked())
					in530a.setMissing();
			}
		})
		;
		f.agregar("P530B",in530b);
		
		boton530 = new ButtonComponent(getActivity());
		boton530.setSize(360, altoComponente);
		accionBoton(boton530,in530a);
		
		/*boton530.setText("VER ENAHO 02 O ENAHO 04");
		boton530.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				try {
					in530a.setValor(Input.MISSING_6);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});*/
		
		rg535 = new RadioGroupOtherField(getActivity(),R.string.campoena01a_cap_500p535_1,R.string.campoena01a_cap_500p535_2,R.string.campoena01a_cap_500p535_3).orientation(ORIENTATION.VERTICAL);
		in535 = new RadioGroupOtherFieldInput(rg535)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean r = valor.equals("1");
				in536.setRelevancia(r);
			}
		})
		;
		f.agregar("P535",in535);
				
		txt536 = new IntegerField(getActivity()).size(altoComponente, 200);
		txt536.setHint("S/.");		
		in536 = new IntegerFieldInput(txt536)
		.setLongitudMaxima(6)
		.setOmitible(true, Input.MISSING_6)
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				String c5118 = cap500.p5118 == null ? "" : cap500.p5118;
				String c510a = cap500.p510a == null ? "" : cap500.p510a;
//				String c510b = cap500.p510b == null ? "" : cap500.p510b;
				String c535 = in535.getValor();
				
				if(c510a.equals("1")) { //@observacion Enaho01A - 530 y 546.docx
				//if(c510a.equals("1") && c510b.equals("2")) {
					
				}
				else {
					if(!EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
						//if(!in536.isMissing()) {
							return "Aplicar Enaho.04";//No estoy seguro si esto va
						//}
					}
				}	
				
				if(c5118.equals("8") && in530a.isMissing() && c535.equals("1")) {
					//if(!in536.isMissing()) {
					return "Error 536: Verifique P511,P530,P535 y P536 (Productor Agropecuario)";
					//}
				}
				
				return null;
			}
		})
		;
		f.agregar("P536",in536);
		
		boton536 = new ButtonComponent(getActivity());
		boton536.setSize(360, altoComponente);
		accionBoton(boton536,in536);
		
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {
			
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p530_tit1));
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.campoena01a_cap_500p530_tit2));
		contenedor.addView(EnahoUtil.getAviso(getActivity(), R.string.campoena01a_cap_500p530_tit2_hint));
		
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p530,txt530a, cb530b, boton530));
		contenedor.addView(createQuestionSection(R.string.campoena01a_cap_500p535,rg535));
		LinearLayout ly536;
		contenedor.addView(ly536 = createQuestionSection(R.string.campoena01a_cap_500p536,txt536, boton536));
		in536.setContenedor(new ContenedorGoneView(ly536));
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			if(adelantar)
				getActivityParent().avanzar();
			else
				getActivityParent().retroceder();
			return false;
		}
		return super.preCargarDatos(adelantar);
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();		
		
		cap500 = enaho01AService.findCap500(getActivityParent().getHogar(), miembro.p201);
		cap = enaho01AService.findCap500AEntity(miembro);
				
		entityToFormulario(cap, f);
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(getActivity(), miembro)) {
			boton530.setVisibility(View.GONE);
			boton536.setVisibility(View.GONE);			
		}
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardarSinValidar();
	}
	
	@Override
	public Integer getPaginaAnterior() throws Exception {
		return FragmentoEnaho.CAP500_E.ordinal();
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		return f.guardar();
	}
	
	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01A(miembro, "500", "1", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}

	public void accionBoton(ButtonComponent boton, final Input1 in) {		
		boton.setText("VER ENAHO 02 O ENAHO 04");
		boton.setSize(WRAP_CONTENT, WRAP_CONTENT);
		boton.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				try {
					in.setValor(Input.MISSING_6);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});		
		
	}

}
