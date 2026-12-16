package gob.inei.enaho.fragment.supervisor.dialog;

import java.util.List;

import android.support.v4.app.FragmentManager;
import android.view.View;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.MyUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Preferencias;
import gob.inei.enaho.dnce.components.UtilDNCE;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho01.dialog.P202ADialog;
import gob.inei.enaho.fragment.enaho01.dialog.P202ADialogListener;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.ubicacion.Conglomerado;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.PersonaPanelEntity;
import gob.inei.enaho.model.entity.SupervisionCap200;
import gob.inei.enaho.model.entity.VisitaSupervisorEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.SupervisionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.EditTextInput;
import util.form.CuestionarioContext;
import util.form.respuesta.EventoListener;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.StringInput;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class ObservacionPersonasDialog
extends DialogFragmentComponentItem
implements P202ADialogListener
{
	
	private Hogar hogar;
	Conglomerado cong;
	VisitaSupervisorEntity ultimaVisita;
	
	private final SupervisionService supervisionService = AppContext.getServices().getSupervisionService();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	private PadreDeDialogoEditarPersonas parent;
	
	public TextField txtP201P;
	EditTextInput inP201P;

	@FieldAnnotation(orderIndex = 1)
	public TextField txt201_orden;
	Input1 in201;
	Input1 in201_orden;
	GridComponentEnaho grid202;
	@FieldAnnotation(orderIndex = 2)
	public TextField txtNombre;
	Input1 inNombre;
	@FieldAnnotation(orderIndex = 3)
	public TextField txtApellidoPaterno;
	Input1 inApellidoPaterno;
	@FieldAnnotation(orderIndex = 4)
	public TextField txtApellidoMaterno;
	Input1 inApellidoMaterno;	
	ButtonComponent btnP202S;
	ButtonComponent btnP202A;
		
	GrupoInputImpl g208;
	GridComponentEnaho grid208;
	@FieldAnnotation(orderIndex = 5)
	public IntegerField txt208anhos;
	Input1 in208anhos;
	@FieldAnnotation(orderIndex = 6)
	public IntegerField txt208meses;
	Input1 in208meses;
	
	private Formulario f;
		
	@Override
	protected void buildFields(final String codigo) throws Exception {
		CuestionarioContext cc = (CuestionarioContext) getActivity();				
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();

		cong = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo());
		
		f = new Formulario(cc);
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				String c = hogar.getVivienda().getConglomerado().getCodigo();
				String v = hogar.getVivienda().getCodigo();
				String h = hogar.getCodigoString();				
				reg.agregar("CONGLOME", c);
				reg.agregar("VIVIENDA", v);
				reg.agregar("HOGAR", h);
				reg.agregar("VISITA", ultimaVisita.visita+"");
				supervisionService.guardarCap200(reg);			
			}
		});
		
		in201 = new StringInput();
		f.agregar("P201", in201);
		
		txt201_orden = EnahoUtil.getTextField(getActivity(), altoComponente);//.readOnly();	
		in201_orden = new TextFieldInput(txt201_orden)
		.setLongitudMaxima(2)
		;
		f.agregar("P201_ORDEN", in201_orden);
		
		grid202 = new GridComponentEnaho(this.getActivity(),2);
		
		grid202.agregarLabelComponent(R.string.P12_codpanel, altoComponente, 200);
		txtP201P = grid202.agregarTextField(altoComponente,120).readOnly();
		TextFieldInput.cambiarColor(txtP201P);
		inP201P = new EditTextInput(txtP201P);
		inP201P.setRequerido(false);
		inP201P.setOnLimpiarListener(new EventoListener() {			
			@Override
			public void onProcesar() throws Exception {
				onSelectedPersonaPanel(null,null);
//				usarPersonaPanelAlmacenada = false;
			}
		});
		f.agregar("P201P", inP201P);
		
		grid202.agregarLabelComponent(R.string.P12_nom, altoComponente, 200);
		txtNombre = grid202.agregarTextField(altoComponente, 300);
		txtNombre.soloTexto();
		inNombre = new EditTextInput(txtNombre)	;
		f.agregar("P202A", inNombre);

		grid202.agregarLabelComponent(R.string.P12_ape1, altoComponente, 200);
		txtApellidoPaterno = grid202.agregarTextField(altoComponente, 300);
		txtApellidoPaterno.soloTexto();
		inApellidoPaterno = new EditTextInput(txtApellidoPaterno);
		f.agregar("P202B", inApellidoPaterno);
		
		grid202.agregarLabelComponent(R.string.P12_ape2, altoComponente, 200);
		txtApellidoMaterno = grid202.agregarTextField(altoComponente, 300);
		txtApellidoMaterno.soloTexto();
		inApellidoMaterno = new EditTextInput(txtApellidoMaterno);
		f.agregar("P202C", inApellidoMaterno);
		
		btnP202S = new ButtonComponent(getActivity());
		btnP202S.setSize(250, altoComponente);
		btnP202S.setText("Separar apellidos");
		btnP202S.setOnClickListener(new View.OnClickListener() {		
			@Override
			public void onClick(View v) {
				try {
					MyUtil.separarApellidos(inApellidoPaterno,inApellidoMaterno);					
				} catch (Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}		
			}
		});
		
		btnP202A = new ButtonComponent(getActivity());
		btnP202A.setSize(300, altoComponente);
		btnP202A.setText("Buscar Persona");
		btnP202A.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
					P202ADialog d = new P202ADialog(ObservacionPersonasDialog.this,ObservacionPersonasDialog.this);
					d.setTitulo("Seleccione un miembro del hogar");
					FragmentManager fm = getFragmentManager();
					d.show(fm, "dialog");				
			}
		});
		
		
		if(cong.isPanel()) {
			grid202.addComponent(btnP202S);
			grid202.addComponent(btnP202A);
		}
		
		txt208anhos = EnahoUtil
				.getIntegerField(getActivity(), altoComponente)
				.callback("onChange208Anhos")
				.maxLength(2)
				;
				
		g208 = new GrupoInputImpl(null);
				
		in208anhos = new IntegerFieldInput(txt208anhos)
		.setEtiquetaCorta("Años");
		f.agregar("P208A", in208anhos);	
		g208.agregar(in208anhos);
		
		txt208meses = EnahoUtil.getIntegerField(getActivity(), altoComponente)
				.maxLength(2);		
		in208meses = new IntegerFieldInput(txt208meses)
		//PREGUNTA: P208A  ¿QUE EDAD TIENE EN AÑOS CUMPLIDOS? 
		//VERIFICACION: Si P208A (años) > 0  -->  P208A (meses) = Blanco ó Saltar a P208A1
		.excluir((IntegerFieldInput)in208anhos)
		.setEtiquetaCorta("Meses")		
		;
		f.agregar("P208B", in208meses);
		g208.agregar(in208meses);
		
		grid208 = new GridComponentEnaho(this.getActivity(),2);		
		grid208.agregarLabelComponent(R.string.anhos, altoComponente, 200);
		grid208.addComponent(txt208anhos);
		grid208.agregarLabelComponent(R.string.meses, altoComponente, 200);
		grid208.addComponent(txt208meses);
				
		inNombre.setRequerido(true);
		inApellidoPaterno.setRequerido(true);	
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		contenedor.addView(createQuestionSection(R.string.p201,txt201_orden));
		contenedor.addView(createQuestionSection(
				R.string.p202,
				createQuestionLabel(R.string.p202_hint)
				,grid202.component()));
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.p208,grid208.component()));
		g208.setContenedor(new ContenedorGoneView(ly));
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		
		
		ultimaVisita = hogarService.findUltimaSupervisionByHogar(hogar);		
		parent = (PadreDeDialogoEditarPersonas)getParent();
		SupervisionCap200 cap = supervisionService.findCap200ByID(hogar,parent.getInputPersonas().getValor());		
		
		if(cap==null) {
			String p201 = supervisionService.findSiguienteP201ByHogar(hogar);
			in201.setValor(p201);
			String p201_orden = supervisionService.findSiguienteP201OrdenByHogar(hogar); 
			in201_orden.setValor(p201_orden);
			g208.setRelevancia(false);
		}
		else {
			getBtnAceptar().requestFocus();
			UtilDNCE.entityToFormulario(cap, f);
		}
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		boolean b = f.guardar();
		if(b) {
			//parent.actualizarComboPersonas(in201.getValor());
			
			actualizarComboPersonas(hogar, in201.getValor(), parent.getInputPersonas());
			parent.onDespuesActualizarComboPersonas(in201.getValor());
		}
		return b;
	}
	
	public static void actualizarComboPersonas(Hogar hogar, String p201, SpinnerFieldInput inPersonas) throws Exception {
		SupervisionService supervisionService = AppContext.getServices().getSupervisionService();
//		System.out.println("LINEA 1");
		List<SupervisionCap200> items = supervisionService.findItemPersonasByHogar(hogar);
//		System.out.println("LINEA 2");
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		if(items.isEmpty()) {
			HogarService hogarService = AppContext.getServices().getHogarService();
			HogarEntity he = hogarService.findHogarEntityByHogar(hogar);
			if(!StringUtil.esVacioONulo(he.nombre_jefe) 
					|| !StringUtil.esVacioONulo(he.apellido_jefe)
					|| !StringUtil.esVacioONulo(he.apellido2_jefe) ) {
				VisitaSupervisorEntity ultimaVisita = hogarService.findUltimaSupervisionByHogar(hogar);
				RegistroImpl reg = new RegistroImpl();								
				reg.agregar("CONGLOME", c);
				reg.agregar("VIVIENDA", v);
				reg.agregar("HOGAR", h);
				reg.agregar("VISITA", ultimaVisita.visita+"");
				reg.agregar("P201", "01");
				reg.agregar("P201_ORDEN", "01");
				reg.agregar("P202A", he.nombre_jefe );
				reg.agregar("P202B", he.apellido_jefe);
				reg.agregar("P202C", he.apellido2_jefe);
				supervisionService.guardarCap200(reg);					
				items = supervisionService.findItemPersonasByHogar(hogar);
			}
		}	
		inPersonas.limpiarItems();
		for(SupervisionCap200 s : items) {
			inPersonas.agregar(s.p201, s.getNombresApellidosEdad());	
		}
		
		if(items.size()==1) {
			inPersonas.setValor(items.get(0).p201);
		}
		
		if(p201!=null) {
			inPersonas.setValor(p201);
		}
		else {
			p201 = Preferencias.getSupervisionPersonaElegida(inPersonas.getView().getContext(), c, v, h);
			if(p201!=null) {
				inPersonas.setValor(p201);
			}	
		}
		
		
	}

	@Override
	public void onSelectedPersonaPanel(PersonaPanelEntity p, Cap200Entity cap) throws Exception {
		if(p==null || p.p201==null) {
			
		}
		else {//Es Persona panel
			inP201P.setValor(p.codpanel);
			inNombre.setValor(p.p202a);
			inApellidoPaterno.setValor(p.p202b);
			inApellidoMaterno.setValor(StringUtil.StringOVacio(p.p202c));
		}
	}

	@Override
	public CuestionarioContext getCuestionarioContext() {
		return (CuestionarioContext) getActivity();
	}
	
}
