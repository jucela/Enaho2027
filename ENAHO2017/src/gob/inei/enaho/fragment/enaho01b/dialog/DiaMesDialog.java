package gob.inei.enaho.fragment.enaho01b.dialog;

import gob.inei.dnce.components.CheckBoxField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.interfaces.FieldComponent;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckBoxFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.enaho01b.Caratula01BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01B_PERSONA;
import gob.inei.enaho.model.entity.MiembrosAptos01B;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.sql.SQLException;

import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.widget.LinearLayout;

public class DiaMesDialog
extends DialogFragmentComponentWithoutXML
{
	private String codperso;
	private String mes;
	private String dia;
	private String seleccion;
	
	GrupoInputImpl grid01;
	GridComponentEnaho gridDiaMes;
	
	public CheckBoxField chbSeleccionado;
	Input1 inSeleccionado;
	
	public IntegerField txtMes;
	Input1 inMes;

	public IntegerField txtDia;
	Input1 inDia;
			
	Formulario f;
	private Hogar hogar;	
	private MiembrosAptos01B miembro;

	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();	
	
	private final Caratula01BFragment fragmento;
	
	public DiaMesDialog(Caratula01BFragment fragmento) {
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
				enaho01BService.guardar01BPersona(reg,false);
			}
		});
		
		grid01 = new GrupoInputImpl(null);
		
		txtDia = new IntegerField(this.getActivity()).maxLength(2).size(altoComponente, 100);
		inDia = new IntegerFieldInput(txtDia)
		//.setOmitible(true,Input.MISSING_2)
		.setEtiquetaCorta("Día de nacimiento")
		.setMaximo(31)
		.setMinimo(1)
		;
		f.agregar("DIANAC",inDia);				
		grid01.agregar(inDia);
		
		
		txtMes = new IntegerField(this.getActivity()).maxLength(2).size(altoComponente, 100);
		inMes = new IntegerFieldInput(txtMes)
		//.setOmitible(true,Input.MISSING_2)
		.setEtiquetaCorta("Mes de nacimiento")
		.setMaximo(12)
		.setMinimo(1)
		;
		f.agregar("MESNAC",inMes);		
		grid01.agregar(inMes);
		
		
		
		gridDiaMes = new GridComponentEnaho(this.getActivity(),2);		
		gridDiaMes.agregarLabelComponent(R.string.enaho01b_dia_nac, altoComponente+20, 200);
		gridDiaMes.addComponent(txtDia);
		gridDiaMes.agregarLabelComponent(R.string.enaho01b_mes_nac, altoComponente+20, 200);
		gridDiaMes.addComponent(txtMes);
		
		chbSeleccionado = new CheckBoxField(this.getActivity())
		.text(R.string.enaho01b_persona_seleccionada)
		.sizeText(20)
		//.callback("onChangeSeleccionado")		
		;
		chbSeleccionado.setTag("1:0");				
		inSeleccionado = new CheckBoxFieldInput(chbSeleccionado)
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {
				boolean seleccion = valor.equals("1"); 
				if(seleccion) {
					CuestionarioContext cc = (CuestionarioContext) getActivity();
					CAMPOENA01B_PERSONA sel = enaho01BService.getSeleccionado01B(hogar);			
					if(sel!=null && !sel.codperso.equals(codperso)) {
						cc.mostrarMensaje("Ya existe un Seleccionado en esta encuesta");
						chbSeleccionado.setChecked(false);
					}					
				}				
			}
		})
		
		;
		
		f.agregar("seleccion", inSeleccionado);
		f.setRequeridoInicial(true);
		grid01.agregar(inDia);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(0, gridDiaMes.component()));
		contenedor.addView(createQuestionSection(0, Gravity.CENTER,LinearLayout.HORIZONTAL,chbSeleccionado));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		if (!(dia==null)) inDia.setValor(dia);
		if (!(mes==null)) inMes.setValor(mes);
		if (!(seleccion==null)) inSeleccionado.setValor(seleccion);
	}
	
	@Override
	protected boolean onAceptar() throws Exception {		
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((Caratula01BFragment)getParent()).cargarTabla();
		super.onCerrar();
	}
	
	public void onChangeSeleccionado(FieldComponent field) throws SQLException {
		CuestionarioContext cc = (CuestionarioContext) getActivity();
		if(chbSeleccionado.isChecked()) {
			CAMPOENA01B_PERSONA inf = enaho01BService.getSeleccionado01B(hogar);			
			if(inf!=null && !inf.codperso.equals(codperso)) {
				cc.mostrarMensaje("Ya existe un Seleccionado en esta encuesta");
				chbSeleccionado.setChecked(false);
			}
		}
	}

	public String getCodperso() {
		return codperso;
	}

	public void setCodperso(String codperso) {
		this.codperso = codperso;
	}
	

	public String getMes() {
		return mes;
	}

	public void setMes(String mes) {
		this.mes = mes;
	}

	public String getDia() {
		return dia;
	}

	public void setDia(String dia) {
		this.dia = dia;
	}

	public String getSeleccion() {
		return seleccion;
	}

	public void setSeleccion(String seleccion) {
		this.seleccion = seleccion;
	}

	public Caratula01BFragment getFragmento() {
		return fragmento;
	}

	
}
