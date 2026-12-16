package gob.inei.enaho.fragment.enaho01;

import java.sql.SQLException;
import java.util.List;

import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.DecimalField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.DecimalFieldInput;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.LatitudLongitudEnaho;
import gob.inei.enaho.dnce.components.widgets.LatitudLongitudListener;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.HogarReemplazo;
import gob.inei.enaho.model.entity.UbigeoEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Vivienda1Fragment 
extends Enaho01Fragment {
	
	public LinearLayout lyVivienda;
	public TextField txtCONGLOMERADO;
	public TextField txtVIVIENDA;
	public TextField txtSELECCION;
	public TextField txtTIPO_SELECCION;
	public TextField txtDIRECCION;
	public RadioGroupOtherField rbREEMPLAZO;
	LabelComponent lblTitulo2;

	@FieldAnnotation(orderIndex = 1)
	//public IntegerField txtViviendaReemplazo;
	public SpinnerField spnViviendaReemplazo;
	SpinnerFieldInput inViviendaReemplazo;
	
	private LatitudLongitudEnaho gpsVivienda;
	
	
	public TextField txtDepartamento;
	public TextField txtProvincia;
	public TextField txtDistrito;	
	@FieldAnnotation(orderIndex = 2)
	public TextField txtCentroPoblado;
	
	
	public TextField txtZona;	
	@FieldAnnotation(orderIndex = 3)
	public TextField txtManzanaMuestral;	
	public TextField txtAER;
	public TextField txtVivienda;
	
	
	@FieldAnnotation(orderIndex = 4)
	public SpinnerField spnVia;	
	@FieldAnnotation(orderIndex = 5)
	public TextField txtNombre;
	@FieldAnnotation(orderIndex = 6)
	public TextField txtN;
	
	@FieldAnnotation(orderIndex = 7)
	public TextField txtBlock;
	@FieldAnnotation(orderIndex = 8)
	public TextField txtInt;
	@FieldAnnotation(orderIndex = 9)
	public IntegerField txtPiso;
	@FieldAnnotation(orderIndex = 10)
	public TextField txtMz;
	@FieldAnnotation(orderIndex = 11)
	public TextField txtLt;
	@FieldAnnotation(orderIndex = 12)
	public DecimalField txtKm;
	@FieldAnnotation(orderIndex = 13)
	public TextField txtTelef;
	
	@FieldAnnotation(orderIndex = 14)
	public IntegerField txtHogares;
	
	//private TextField pConglomerado;
	
	private Formulario f;
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();	
	private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();	
	private final UbigeoService ubigeoService = AppContext.getServices().getUbigeoService();	
	public LinearLayout lyUbicacionMuestral;
	public LinearLayout lyDireccion;
	public LinearLayout lyUbicacionGeografica;
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - APERTURA DE VIVIENDA";
	}
	
	@Override
	public String getSubtitulo() {
		return getSubtituloVivienda();
	}
	
	@Override
	protected void buildFields() throws Exception {
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		String conglomerado = a.getCodigoConglomerado();
		ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(conglomerado);
		int mes = Integer.parseInt(c.mes);
		
		f = new Formulario(this.getCuestionarioContext());
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				viviendaService.saveOrUpdate(reg);
			}
		});
		
		LabelComponent lblTitulo = EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.vivienda);
		
		GridComponentEnaho tblVivienda = new GridComponentEnaho(this.getActivity(), 4);						
		tblVivienda.agregarLabelComponent(R.string.Pconglomerado, altoComponente, 250);
		txtCONGLOMERADO = tblVivienda.agregarTextField(altoComponente,120).readOnly();
		TextFieldInput.cambiarColor(txtCONGLOMERADO);
		
		tblVivienda.agregarLabelComponent(R.string.Pvivienda, altoComponente, 250);
		txtVIVIENDA = tblVivienda.agregarTextField(altoComponente,120);
		
		tblVivienda.agregarLabelComponent(R.string.Pseleccion, altoComponente, 250);		
		txtSELECCION = tblVivienda.agregarTextField(altoComponente,120).readOnly();
		TextFieldInput.cambiarColor(txtSELECCION);
		
		tblVivienda.agregarLabelComponent(R.string.Ptipo, altoComponente, 250);		
		txtTIPO_SELECCION = tblVivienda.agregarTextField(altoComponente,120).readOnly();
		TextFieldInput.cambiarColor(txtTIPO_SELECCION);
		
		//tblVivienda.agregarLabelComponent(-1, altoComponente,120,2);//Agrega 2 casillas vacias
		
		tblVivienda.agregarLabelComponent(R.string.Pdireccion, altoComponente, 250);		
		txtDIRECCION  = tblVivienda.agregarTextField(altoComponente,120,3).readOnly();
		TextFieldInput.cambiarColor(txtDIRECCION);
		
		tblVivienda.component();
		
		lyVivienda = createQuestionSection(lblTitulo, tblVivienda);
		
		Input1 in;
		
		rbREEMPLAZO = EnahoUtil.getRadioGroupOtherField(this.getActivity(),altoComponente)
				.size(WRAP_CONTENT, WRAP_CONTENT)
				.orientation(RadioGroupOtherField.ORIENTATION.HORIZONTAL)
		;
		
		in = new RadioGroupOtherFieldInput(rbREEMPLAZO)
				.agregar("1", "SI")
		   		.agregar("2", "NO")
		   		.setSoloLectura(true)
		;
		f.agregar("ESREEMPLAZO",in);		
		
//		txtViviendaReemplazo = new IntegerField(this.getActivity())
//					.size(altoComponente, 100);
		spnViviendaReemplazo = new SpinnerField(getActivity()).size(WRAP_CONTENT, WRAP_CONTENT);
		inViviendaReemplazo = new SpinnerFieldInput(spnViviendaReemplazo);		
		inViviendaReemplazo.setRequerido(true);
		inViviendaReemplazo.setMostrarSoloValor();
		f.agregar("NROREEMPLAZO",inViviendaReemplazo);
		
//		lblTitulo2 = EnahoUtil.getSubTituloCapitulo(this.getActivity(),R.string.coordenadas_gps);		
		gpsVivienda = new LatitudLongitudEnaho(getActivity());		
		f.agregar("LATITUD_GPS", new TextFieldInput(gpsVivienda.getTxtLatitud()).setRequerido(true));
		f.agregar("LONGITUD_GPS", new TextFieldInput(gpsVivienda.getTxtLongitud()).setRequerido(true));
		
		gpsVivienda.setListener(new LatitudLongitudListener() {			
			@Override
			public void onSetCoordenadasGPSNoMissing(String latitud, String longitud, boolean existenCoordenadasPreviamente) throws SQLException {
				if(!existenCoordenadasPreviamente) {
					CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)getActivity());
					String conglomerado = a.getCodigoConglomerado();
					String vivienda = a.getVivienda();  
					
					RegistroImpl r = new RegistroImpl();
					r.agregar("CONGLOME", conglomerado);
					r.agregar("VIVIENDA", vivienda);
					r.agregar("LATITUD_GPS", latitud);
					r.agregar("LONGITUD_GPS", longitud);
					
					viviendaService.saveOrUpdate(r);
				}
			}
		});		
		
		lblTitulo = EnahoUtil.getSubTituloCapitulo(this.getActivity(),R.string.ubicacion_geografica);
		
		GridComponentEnaho grid = new GridComponentEnaho(getActivity(),2);
		grid.agregarLabelComponent(R.string.Pdepartamento, altoComponente, 250);
		txtDepartamento = grid.agregarTextField(altoComponente, 150).readOnly();
		TextFieldInput.cambiarColor(txtDepartamento);
		
		grid.agregarLabelComponent(R.string.Pprovincia, altoComponente, 250);
		txtProvincia = grid.agregarTextField(altoComponente, 450).readOnly();
		TextFieldInput.cambiarColor(txtProvincia);
		
		grid.agregarLabelComponent(R.string.Pdistrito, altoComponente, 250);
		txtDistrito = grid.agregarTextField(altoComponente, 450).readOnly();
		TextFieldInput.cambiarColor(txtDistrito);
		
		grid.agregarLabelComponent(R.string.Pccpp, altoComponente, 250);
		txtCentroPoblado = grid.agregarTextField(altoComponente, 450).maxLength(80).alfanumerico();
		TextFieldInput.cambiarColor(txtCentroPoblado);
		TextFieldInput inCentroPoblado = new TextFieldInput(txtCentroPoblado);
		f.agregar("NOMCCPP", inCentroPoblado);
		grid.component();
		lyUbicacionGeografica = createQuestionSection(lblTitulo,grid);		
		
		lblTitulo = EnahoUtil.getSubTituloCapitulo(this.getActivity(),R.string.ubicacion_muestral);
		grid = new GridComponentEnaho(getActivity(),2);
		grid.agregarLabelComponent(R.string.Pzona, altoComponente, 250);		
		txtZona = grid.agregarTextField(altoComponente, 150).readOnly();
		TextFieldInput.cambiarColor(txtZona);
		
		grid.agregarLabelComponent(R.string.Pmanzana, altoComponente, 250);
		//Observacion 1 - Flujo/Pregunta 6 - no se debe permitir cambios a N° Manzana
		txtManzanaMuestral = grid.agregarTextField(altoComponente, 150).maxLength(4).readOnly();
		TextFieldInput.cambiarColor(txtManzanaMuestral);
		
		f.agregar("MANZANA", new TextFieldInput(txtManzanaMuestral));
		
		grid.agregarLabelComponent(R.string.Paer, altoComponente, 250);
		txtAER = grid.agregarTextField(altoComponente, 250).readOnly();
		TextFieldInput.cambiarColor(txtAER);
		
		grid.agregarLabelComponent(R.string.Pvivienda1, altoComponente, 250);
		txtVivienda = grid.agregarTextField(altoComponente, 150).readOnly();
		TextFieldInput.cambiarColor(txtVivienda);
		
		grid.component();
		lyUbicacionMuestral = createQuestionSection(lblTitulo,grid);
		
		lblTitulo = EnahoUtil.getSubTituloCapitulo(this.getActivity(),R.string.Pdireccion_vivienda);
		
		grid = new GridComponentEnaho(getActivity(),2);
		
		grid.agregarLabelComponent(R.string.P9_via, altoComponente, 150);
		
		spnVia = EnahoUtil.getSpinnerField(grid.getContext(),altoComponente);
		grid.addComponent(spnVia);
		
		in = new SpinnerFieldInput(spnVia)
		.agregar("","--Tipos de Vía--")
		.agregar("1","Avenida")
		.agregar("2","Calle")
		.agregar("3","Jirón")
		.agregar("4","Pasaje")
		.agregar("5","Carretera")
		.agregar("6","Otro")	
		.setRequerido(true)
		;		
		f.agregar("CATVIA", in);
		
		
		
		grid.agregarLabelComponent(R.string.P9_nombre, altoComponente, 250);
		txtNombre = grid.agregarTextField(altoComponente, 150).maxLength(50).soloTextoNumero();
		f.agregar("NOMBREVIA",new TextFieldInput(txtNombre));
		
		grid.agregarLabelComponent(R.string.P9_puerta, altoComponente, 250);
		txtN = grid.agregarTextField(altoComponente, 150).maxLength(5).soloTextoNumero();
		f.agregar("PUERTA",new TextFieldInput(txtN));
		
		grid.agregarLabelComponent(R.string.P9_block, altoComponente, 250);
		txtBlock = grid.agregarTextField(altoComponente, 150).maxLength(3).soloTextoNumero();
		f.agregar("NROBLOCK",new TextFieldInput(txtBlock));
		
		grid.agregarLabelComponent(R.string.P9_int, altoComponente, 250);
		txtInt = grid.agregarTextField(altoComponente, 150).maxLength(4).soloTextoNumero();
		f.agregar("INTERIOR",new TextFieldInput(txtInt));
		
		grid.agregarLabelComponent(R.string.P9_piso, altoComponente, 250);
		txtPiso = EnahoUtil.getIntegerField(getActivity(), altoComponente).maxLength(2).alinearIzquierda(); 
		//grid.agregarTextField(altoComponente, 150).maxLength(2);
		grid.addComponent(txtPiso);
		f.agregar("PISO",new IntegerFieldInput(txtPiso).setRequerido(true));
		
		grid.agregarLabelComponent(R.string.P9_mz, altoComponente, 250);
		txtMz = grid.agregarTextField(altoComponente, 150).maxLength(4).soloTextoNumero();
		f.agregar("MZ",new TextFieldInput(txtMz));
		
		grid.agregarLabelComponent(R.string.P9_lote, altoComponente, 250);
		txtLt = grid.agregarTextField(altoComponente, 150).maxLength(3);
		f.agregar("LOTE",new TextFieldInput(txtLt));
		
		grid.agregarLabelComponent(R.string.P9_km, altoComponente, 250);
		
		txtKm = new DecimalField(this.getActivity()).size(altoComponente, 150).numeric(5, 1).alinearIzquierda();
		
		//txtKm = EnahoUtil.getDecimalField(getActivity(), altoComponente).maxLength(4).alinearIzquierda();
//		txtKm = grid.agregarTextField(altoComponente, 150).maxLength(4);
//		txtKm.setTipoTexto(Util.MyTextWatcher.DECIMAL);
		//txtKm.setDecimales(1);
		grid.addComponent(txtKm);
		f.agregar("KM",new DecimalFieldInput(txtKm));
		
		grid.agregarLabelComponent(R.string.P9_telef, altoComponente, 250);
		txtTelef = grid.agregarTextField(altoComponente, 150).maxLength(9);
		txtTelef.setTipoTexto(Util.MyTextWatcher.TELEFONO);		
		f.agregar("TELEFONO",new TextFieldInput(txtTelef));
		
		grid.component();
		lyDireccion = createQuestionSection(lblTitulo,grid);
		
		txtHogares = new IntegerField(this.getActivity())
				.size(altoComponente, 100);
		
		txtHogares.setMinValue(1);
		int nAnho = Configuracion.nANHO;
		if(nAnho<2024 || (nAnho==2024 && mes==1))
			txtHogares.setMaxValue(5);
			
		f.agregar("NROHOGARES", new IntegerFieldInput(txtHogares).setLongitud(1).setRequerido(true).setLimpiarOnTouchPrimeraVez(true));
		
		//f.setRequerido(true);
	}

	@Override
	protected void addComponents(LinearLayout contenedor) {	
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.aviso_legal));
		
		contenedor.addView(lyVivienda);		
		contenedor.addView(createQuestionSection(R.string.Pviv_reemp, rbREEMPLAZO));		
		contenedor.addView(createQuestionSection(R.string.Pnsel_viv_reemp, spnViviendaReemplazo));		
		//contenedor.addView(createQuestionSection(lblTitulo2,gpsVivienda));		
		contenedor.addView(createQuestionSection(gpsVivienda));		
		contenedor.addView(lyUbicacionGeografica);		
		contenedor.addView(lyUbicacionMuestral);			
		contenedor.addView(lyDireccion);
		
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.P10_hint));
		contenedor.addView(createQuestionSection(R.string.P10, txtHogares));
	}
	
	@Override
	public void cargarDatosOrThrow() throws Exception {
		f.limpiar();
		
		CuestionarioFragmentActivity a = ((CuestionarioFragmentActivity)this.getActivity());
		String conglomerado = a.getCodigoConglomerado();
		String vivienda = a.getVivienda();  
		
		hogarService.corregirNroHogares(conglomerado, vivienda);
		
		ViviendaEntity v = viviendaService.findViviendaConDireccion(conglomerado, vivienda);
		ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(v.conglome);
		txtCONGLOMERADO.setValue(v.conglome);	
		txtVIVIENDA.setValue(v.nrovivienda);
		txtSELECCION.setValue(v.vivienda);
		txtTIPO_SELECCION.setValue(c.tiposeleccion);
		txtDIRECCION.setValue(v.getViviendaBean().getDireccion());
		rbREEMPLAZO.setValue(v.esreemplazo);
		spnViviendaReemplazo.setValue(v.nroreemplazo);
		
		//List<HogarReemplazo> viviendas = hogarService.findHogarIsReemplazo(conglomerado, vivienda);
		if( hogarService.findHogarIsReemplazo(conglomerado, vivienda).isEmpty() ) {
		//if(! a.getHogar().getVivienda().getViviendaMarco().isReemplazo()) {
			inViviendaReemplazo.setRelevancia(false);
			//txtViviendaReemplazo.readOnly();
			//TextFieldInput.cambiarColor(txtViviendaReemplazo);
			
			txtVIVIENDA.readOnly();
			TextFieldInput.cambiarColor(txtVIVIENDA);
			
		}
		else {
			inViviendaReemplazo.setRelevancia(true);
			
			txtVIVIENDA.setTipoTexto(TextField.NUMERO);
			f.agregar("NROVIVIENDA",new TextFieldInput(txtVIVIENDA).setRequerido(true));
		}
		
		
		List<HogarReemplazo> viviendasParaReemplazar = hogarService.findHogarByReemplazo(this.getActivity(),conglomerado,vivienda);
		inViviendaReemplazo.limpiarItems();
		for(HogarReemplazo hr : viviendasParaReemplazar) {
			inViviendaReemplazo.agregar(hr.vivienda, hr.resfin);
		}
		/*
		List<HogarEntity> viviendasParaReemplazar = viviendaService.findViviendasReemplazables(conglomerado);
		inViviendaReemplazo.limpiarItems();
		for(HogarEntity hr : viviendasParaReemplazar) {
			inViviendaReemplazo.agregar(hr.vivienda, hr.getResultado() );
		}*/
		
		
		
		
		//ccdd, ccpp, ccdi salen del conglomerado
		UbigeoEntity u = ubigeoService.getDistrito(c.dpto, c.prov, c.dist);
		txtDepartamento.setValue(u.departamento);
		txtProvincia.setValue(u.provincia);
		txtDistrito.setValue(u.distrito);

		txtZona.setValue(c.zona);
		StringBuilder sbAer = new StringBuilder();
		if(c.aerini!=null && !c.aerini.isEmpty()) {
			sbAer.append(c.aerini);
			sbAer.append(" - ");
		}
		sbAer.append(c.aerfin);		
		txtAER.setValue(sbAer.toString());
		txtVivienda.setValue(v.nrovivienda);
		
		f.agregar("CONGLOME", conglomerado);
		f.agregar("VIVIENDA", vivienda);
		entityToFormulario(v,f);
		
		//Observacion 2 - Tipo Otro/Pregunta 10 
		if(v.nrohogares==null || v.nrohogares.isEmpty() || v.nrohogares.equals("0") )
			//txtHogares.setValue("1");   //Se desactiva 10/07 email Yamile
		    txtHogares.setValue("");   //Se sactiva 10/07 email Yamile
		
		if(AppContext.getSubsistema(getActivity())!=SubsistemaSistemaEntrevistas.CAMPO) {
			inViviendaReemplazo.setRequerido(false);
		}
		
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
		//getActivityParent().abrirObservacionesEnaho01(getActivityParent().getHogar(), "000", "1", this);
	}

	@Override
	public Integer getPaginaAnterior() throws Exception {
		return null;
	}
	
	
	
}
