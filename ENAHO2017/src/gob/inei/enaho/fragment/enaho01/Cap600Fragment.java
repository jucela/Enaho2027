package gob.inei.enaho.fragment.enaho01;

import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.background.Exportacion;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.FechaCapituloInput;
import gob.inei.enaho.dnce.components.input.FechaReferenciaListener;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap600Entity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.date.DateUtil;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap600Fragment 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "600";
	private RegistroImpl rlt;

	public SpinnerField spnInformante;
	SpinnerFieldInput inInformante;
	TextView tvEntrevista;
	
	FechaCapituloInput inFechaCap;
	//DateTimeField dtEntrevista;
	//DateTimeInput inEntrevista;

	ButtonComponent btnFecha600;
	
	ButtonComponent btnExportar200;
	ButtonComponent btnExportar600;
	private Exportacion exporta;
	public List<String> archivosExportados = new ArrayList<String>();
	private List<ViviendaEntity> viviendas = new ArrayList<ViviendaEntity>();

	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	
	Formulario f;

	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 600";
	}
	
	@Override
	protected void buildFields() throws Exception {
		f = new Formulario(getCuestionarioContext());

		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("COMPLETO", "1");
				if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) {
					Date temp = DateUtil.StringToDate(inFecha.getValor()+" "+inHora.getValor(), "dd/MM/yyyy HH:mm");
					reg.agregar("FECHA600", DateUtil.DateToString(temp, Configuracion.PATRON_FECHA_CAPITULO));
				}
				enaho01Service.guardarCap600(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		btnFecha600 = new ButtonComponent(getActivity())
		.size(200, altoComponente)		
		;
		btnFecha600.setText("Fijar Fecha");
		btnFecha600.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					calcularFechaCap600();
				} catch (Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});
		
		btnExportar200 = new ButtonComponent(getActivity())
		.size(200, altoComponente)		
		;
		btnExportar200.setText("Exportar 200");
		btnExportar200.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					escribirEnTablet(200);
				} catch (Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});
		
		btnExportar600 = new ButtonComponent(getActivity())
		.size(200, altoComponente)		
		;
		btnExportar600.setText("Exportar 600");
		btnExportar600.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					escribirEnTablet(600);
				} catch (Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});
		
		spnInformante = new SpinnerField(getActivity()).size(altoComponente+20, 650);
		inInformante = new SpinnerFieldInput(spnInformante);
		f.agregar("INFORMANTE_MOD600", inInformante);
				
		
		inFechaCap = new FechaCapituloInput(getActivity(),altoComponente);
		/*
		dtEntrevista = new DateTimeField(getActivity(), TIPO_DIALOGO.FECHA)
		.size(altoComponente, 300)
		.readOnly().negrita();
		dtEntrevista.setColorTexto(R.color.blanco);
		dtEntrevista.setTextSize(24);
		inEntrevista = new DateTimeFieldInput(dtEntrevista)
		.setNombreDia("DIA_MOD600").setNombreMes("MES_MOD600").setNombreAnho("ANO_MOD600")
		;
		inEntrevista.setEtiquetaCorta("Fecha Cap 600");
		f.agregar(inEntrevista);
		*/
		
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap600Fragment.this,false);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,Cap600Fragment.this,false);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);			
		} else {
			inFechaCap.setEtiquetaCorta("Fecha Cap 600");
			f.agregar("FECHA600",inFechaCap);
		}
		
//		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),1);
//		if (AppContext.geModoLogueo()==ModoLogueo.DIGITADOR) { //Modo DIGITADOR.docx
//			txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap600Fragment.this);
//			txtFecha.setSize(altoComponente, 250);
//			inFecha = new DateTimeFieldInput(txtFecha);
//			inFecha.setRequerido(true);
//			
//			f.agregar("FECHA600", DateUtil.DateToString((Date)txtFecha.getValue(), Configuracion.PATRON_FECHA_CAPITULO));
//		} else {
//			inFechaCap.setEtiquetaCorta("Fecha Cap 600");
//			f.agregar("FECHA600",inFechaCap);
//		}

		
		f.setRequeridoInicial(true);		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.c600));
		contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.c600_hint1));
		
		@SuppressWarnings("unused")
		LinearLayout ly;
		contenedor.addView(ly = createQuestionSection(
				R.string.informante,
				spnInformante,
				EnahoUtil.getAviso(this.getActivity(), R.string.c600_hint2),
				tvEntrevista = createQuestionLabel(R.string.fecha_referencia)				
				));
		
		//La fecha se calcula al dejar presionado sobre el aviso "A continuación..."
		/*
		ly.setOnLongClickListener(new View.OnLongClickListener() {			
			@Override
			public boolean onLongClick(View v) {
				try {
					calcularFechaCap600();
				} catch (Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
				return false;
			}
		});
		*/
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			contenedor.addView(createQuestionSection(R.string.p600_fecha,gridFecha_HoraIni.component(),btnExportar200));
		} else contenedor.addView(createQuestionSection(R.string.p600_fecha, inFechaCap.getDtFecha(), btnFecha600,btnExportar200));
//		contenedor.addView(createQuestionSection(gridMenu.component()));
	}
	
	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		if(EnahoUtil.aplicarSubsistemaReentrevista(this.parent)) {
			getActivityParent().nextFragment(FragmentoEnaho.CAP200.ordinal());
			return false;
		}	
	
		return true;
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {	
		hogar = this.getActivityParent().getHogar();
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
			
		//PREGUNTA: INFORMANTE Nº (P600I)
		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaSpinner(hogar);
		inInformante.setMostrarSoloEtiqueta();
		inInformante.limpiarItems();
		for(Cap200Entity c : lista) {
			inInformante.agregar(c.p201,c.getOrdenNombresApellidos());
		}
		
		//Date fecha = hogarService.findFechaEntrevista(hogar);
		Date fecha = hogarService.getFechaReferenciaParaRecuperaciones(getActivity(),hogar);
		String fecha_entrevista = DateUtil.DateToString(fecha);
		replaceText(tvEntrevista, Util.getListHashMap("$", fecha_entrevista));
		
		/////////////////////////////////
		
		Cap600Entity e = enaho01Service.findCap600Entity(hogar);
		entityToFormulario(e, f);
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			inFecha.setRelevancia(true);
			setearRangosFechas();
			if(e==null || e.fecha600==null || e.fecha600.isEmpty()) {
				Date fecha2 = hogarService.findFechaEntrevista(hogar);
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
				Date hora = simpleDateFormat.parse(hogarService.findHoraEntrevista(hogar));
				txtFecha.setValue(fecha2);
				txtHora.setValue(hora);
			} else {
				Date fecha2 =DateUtil.StringToDate(e.fecha600, Configuracion.PATRON_FECHA_CAPITULO);
				txtFecha.setValue(fecha2);	
				txtHora.setValue(fecha2);
			}			
		} else {
			inFecha = null; inHora=null;			
		} // Modo DIGITADOR.docx
		
		
//		if (AppContext.geModoLogueo()==ModoLogueo.ENCUESTADOR) { // Modo DIGITADOR.docx		
//			inFecha.setRelevancia(false); 
//			inFecha = null;
//		} else {
//			inFecha.setRelevancia(true);
//			if(e==null || e.fecha600==null || e.fecha600.isEmpty()) {
//				txtFecha.setValue(hogarService.findFechaEntrevista(hogar));
//			}	
//		} // Modo DIGITADOR.docx
		
				
		//calcularFechaCap600();
	}
	
	public void setearRangosFechas() throws ParseException {
		Calendar fecIni = Calendar.getInstance();
		fecIni.setTime(hogarService.findFechaEntrevistaPrimera(hogar));
		Calendar fecFin = Calendar.getInstance();
		fecFin.setTime(hogarService.findFechaEntrevistaUltima(hogar));
		txtFecha.setRangoMonth(fecFin.get(Calendar.MONTH)+1, fecIni.get(Calendar.MONTH)+1);
		txtFecha.setRangoDay(fecFin.get(Calendar.DAY_OF_MONTH), fecIni.get(Calendar.DAY_OF_MONTH));
	}
	
	private void calcularFechaCap600() throws Exception {
		inFechaCap.actualizarValor(new FechaReferenciaListener() {				
			@Override
			public Date getFechaReferencia() throws Exception {					
				return hogarService.getFechaReferenciaParaRecuperaciones(getActivity(),hogar);
			}
		});
		/*
		Cap600Entity e = enaho01Service.findCap600Entity(hogar);
		
		if(e==null || e.NoTieneFechaCap600()) {
			inEntrevista.setValor(new Date());
		}
		*/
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
	public Integer getPaginaAnterior() {
		return FragmentoEnaho.CAP200.ordinal();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "600", "1", this);
	}
	
	private void escribirEnTablet(Integer opcion) 
	{
		hogar = this.getActivityParent().getHogar();
		String ruta=null;
		if (opcion==200) ruta = Configuracion.RUTA_BASE + "backups/0200parcial/";
		if (opcion==600) ruta = Configuracion.RUTA_BASE + "backups/0600parcial/";
		File directorio = new File(ruta);
		if (!directorio.exists()) {
			directorio.mkdirs();
		}
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();		
		archivosExportados.add(ruta+Configuracion.nANHO+"-"+c+"-"+v);
		ViviendaEntity vivienda = new ViviendaEntity();
		vivienda.conglome=c;
		vivienda.vivienda=v;
		vivienda.nrohogares=hogar.getVivienda().getNroHogares();
		viviendas.add(vivienda);
		exporta = new Exportacion(this.getActivity(), ruta, "Exportando información. ",archivosExportados,""+opcion);
		exporta.setViviendas(viviendas);
		exporta.execute();		
	}
}