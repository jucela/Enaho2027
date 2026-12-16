package gob.inei.enaho.fragment.enaho02;

import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.ButtonComponent;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.components.TextField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.DateTimeFieldInput;
import gob.inei.enaho.dnce.components.input.FechaCapituloInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.TextFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.fragment.Enaho02Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.domain.proceso.operacion_campo.ModoLogueoSistemaEntrevistas;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_500;
import gob.inei.enaho.model.entity.CAMPOENA02_FECHAVISITA;
import gob.inei.enaho.model.entity.Cap2000Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;

import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import util.StringUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.date.DateUtil;
import util.date.Periodo;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;

public class Cap2000Fragment_001
extends Enaho02Fragment {
	
	private static final String FRAGMENTO = "02_2000_1";
	private RegistroImpl rlt;
	
	private LabelComponent lblTitulo;

	@FieldAnnotation(orderIndex=1)
	public TextField   txtP2000N;
	public TextField   txtP2000N1;
	@FieldAnnotation(orderIndex=2)
	public SpinnerField spnP2000I;
	SpinnerFieldInput   inP2000I;

	public CheckGroupOtherField cgP1;
	CheckGroupOtherFieldInput inP1;

	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rgP2;
	Input1 inP2;

	public CheckGroupOtherField cgP2B;
	CheckGroupOtherFieldInput   inP2B;
	
	@FieldAnnotation(orderIndex=4)
	public IntegerField txt2c;
	public Input1 inP2c;
	
	public ButtonComponent btnSoloPecuario;

	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();     //Para obtener datos del miembro
	private final Enaho01AService enaho01AService = AppContext.getServices().getEnaho01AService();
	private final Enaho02Service enaho02Service = AppContext.getServices().getEnaho02Service();
	
	private LinearLayout  ly2b;
	private LinearLayout  lyPecuario;

	Hogar hogar;
	
	private Formulario f;
	protected Cap200Entity miembro;
	private Cap2000Entity cap;
	FechaCapituloInput inFechaCap;
	
	public GridComponentEnaho gridFecha_HoraIni;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public LabelComponent fechaReferencia;

	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 2000";
	}

	@Override
	protected void buildFields() throws Exception {
		f = new Formulario(this.getCuestionarioContext());
		f.setOnGuardarListener(new OnGuardarRegistroListener() {
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {
				reg.agregar("CONGLOME", miembro.conglome);
				reg.agregar("VIVIENDA", miembro.vivienda);
				reg.agregar("HOGAR", miembro.hogar);
				reg.agregar("CODPERSO", miembro.p201);
				enaho02Service.guardarCap2000(reg);
				
				CAMPOENA02_FECHAVISITA e = enaho02Service.findFechaVisitaEntityByHogar(miembro);
				if (e==null) {
					enaho02Service.guardarFechaVisita(miembro, DateUtil.DateToString(new Date(), Configuracion.PATRON_FECHA_CAPITULO));
				}
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("CODINFOR", inP2000I.getValor());				
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
		// TODO INICIALIZAR COMPONENTES AQUI
		lblTitulo = EnahoUtil.getTituloCapitulo(getActivity(), R.string.campoena02_cap_2000);
		txtP2000N = new TextField(this.getActivity()).size(altoComponente+10, 800).readOnly().alfanumerico();
		TextFieldInput.cambiarColor(txtP2000N);
		txtP2000N1 = new TextField(this.getActivity()).size(altoComponente+10, 400).readOnly().alfanumerico();
		TextFieldInput.cambiarColor(txtP2000N1);

		spnP2000I = EnahoUtil.getSpinnerField(getActivity(), altoComponente,600);
		inP2000I =  new SpinnerFieldInput(spnP2000I);
		
		inP2000I.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				String codP201 = enaho02Service.findInformanteCap2000(miembro) == null ? "" : enaho02Service.findInformanteCap2000(miembro);
				
				if ((valor.equals("00")) && !codP201.equals("") && !codP201.isEmpty()) { //|| !valor.equals(codP201)
				
					Cap200Entity cap200 = enaho01Service.findPosibleInformante(miembro, codP201);
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Eliminar datos?");
					d.setMensaje("Está seguro que desea eliminar los datos ingresados por el informante "+cap200.getNombresApellidos()+" ?");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}
						@Override
						public void onCancelar() throws Exception {
						}
						@Override
						public boolean onAceptar() throws Exception {
							
							enaho02Service.EliminarCap2000(miembro);
							enaho02Service.EliminarCap2000APropia(miembro);
							enaho02Service.EliminarCap2000ANoPropia(miembro);
							enaho02Service.limpiar2100(miembro);
							enaho02Service.limpiar2200(miembro);
							enaho02Service.limpiar2300(miembro);
							enaho02Service.limpiar2400(miembro);
							enaho02Service.limpiar2500(miembro);
							enaho02Service.limpiar2600(miembro);
							enaho02Service.limpiar2700(miembro);
							enaho02Service.limpiarDetalleCalculo(miembro);
							enaho02Service.limpiarOtros(miembro);
							enaho02Service.limpiarFechaVisita(miembro);
							enaho02Service.limpiarObservacion(miembro);
							cargarDatosOrThrow();
							
							return true;
						}
						});
					d.show();
				}
			}
		})
		
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
								
				if(valor.equals("00"))
					return "El informante no puede ser Omisión de datos";
				return null;
			}
		})
		;
		
		
		
		f.agregar("CODINFOR",inP2000I);
        //1
		cgP1 = new CheckGroupOtherField(getActivity(), "0", altoComponente, MATCH_PARENT );
		inP1 = new CheckGroupOtherFieldInput(cgP1);
		inP1
		.agregar("1", R.string.campoena02_cap_2000p1_1,"P20001A")
		.agregar("2", R.string.campoena02_cap_2000p1_2,"P20001B")
		.agregar("3", R.string.campoena02_cap_2000p1_3,"P20001C")
		;
		inP1.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if (valor.equals("2"))
					lyPecuario.setVisibility(View.VISIBLE);
				else
					lyPecuario.setVisibility(View.GONE);
			}
		});
		f.agregar(inP1);
		//2
		rgP2=new RadioGroupOtherField(this.getActivity(),R.string.campoena02_cap_2000p2_1,
				                                         R.string.campoena02_cap_2000p2_2)
		.size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP2 = new RadioGroupOtherFieldInput(rgP2)
		;
		f.agregar("P20002",inP2);
		//3
		cgP2B = new CheckGroupOtherField(getActivity(), "0", altoComponente, WRAP_CONTENT );
		inP2B = new CheckGroupOtherFieldInput(cgP2B);
		inP2B
		.agregar("1", R.string.campoena02_cap_2000p2b_1,"P20002A1")
		.agregarDecimalField("P20002B1", "Superficie Total (Hect\u00e1reas)", 3, 3).getView().size(46, 200);
		inP2B
		.agregar("2", R.string.campoena02_cap_2000p2b_2,"P20002A2")
		.agregarDecimalField("P20002B2", "Superficie Total (Hect\u00e1reas)", 3, 3).getView().size(46, 200);
		inP2B
		.agregar("3", R.string.campoena02_cap_2000p2b_3,"P20002A3")
		.agregarDecimalField("P20002B3", "Superficie Total (Hect\u00e1reas)", 3, 3).getView().size(46, 200);
		;
		inP2B.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				String sP1 = inP1==null?"0":inP1.getValor();
				if ((valor.equals("0") || valor.isEmpty() || valor.equals("")) && sP1.equals("2"))
					lyPecuario.setVisibility(View.VISIBLE);
				else
					lyPecuario.setVisibility(View.GONE);
			}
		});
		f.agregar(inP2B);
		/////
		btnSoloPecuario= new ButtonComponent(getActivity());
		btnSoloPecuario.setSize(280, altoComponente+10);
		btnSoloPecuario.setText("Sólo Actividad Pecuaria");
		
		btnSoloPecuario.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v)  {
				
				String sP2;
				try {
					sP2 = inP2==null?"0":inP2.getValor();
					
					if (sP2.equals("1") || sP2.equals("2")) {
						AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
						d.setTitle("Actividad Pecuaria");
						d.setMensaje("Sólo tiene producción pecuaria y no tiene áreas de explotación. Continuar con capitulo 2500 ?");
						d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
							@Override
							public void onCerrar() throws Exception {
							}
							@Override
							public void onCancelar() throws Exception {
							}
							@Override
							public boolean onAceptar() throws Exception {
								
								getActivityParent().nextFragment(FragmentoEnaho.CAP2500_1.ordinal());
								enaho02Service.actualizarP20002C(miembro);
								enaho02Service.limpiar2000A(miembro);
								enaho02Service.limpiar2100(miembro);
								enaho02Service.limpiar2200(miembro);
								enaho02Service.limpiar2300(miembro);
								enaho02Service.limpiar2400(miembro);
								return grabarSinValidar();
							}
						});
						d.show();
					}else {
						getCuestionarioContext().mostrarMensaje("Debe marcar la Pregunta 2");
					}
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});
		
		gridFecha_HoraIni = new GridComponentEnaho(getActivity(),2);
		gridFecha_HoraIni.agregarLabelComponent(R.string.fecha, altoComponente, 200);
		txtFecha = gridFecha_HoraIni.agregarDateField(altoComponente,Cap2000Fragment_001.this).readOnly(true);
		txtFecha.setSize(altoComponente, 250);
		inFecha = new DateTimeFieldInput(txtFecha);
		gridFecha_HoraIni.agregarLabelComponent(R.string.hora, altoComponente, 200);
		txtHora = gridFecha_HoraIni.agregarTimeField(altoComponente,Cap2000Fragment_001.this).readOnly(true);
		txtHora.setSize(altoComponente, 250);
		inHora = new DateTimeFieldInput(txtHora);
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { //Modo DIGITADOR.docx
			inFecha.setRequerido(true);
			inHora.setRequerido(true);
			f.agregar(null,inFecha);
			f.agregar(null,inHora);
		}
		
		fechaReferencia = new LabelComponent(getActivity()).text("").colorFondo(R.color.light_plono).size(altoComponente, 700)
				.centrar().textSize(20).negrita();
		
		f.setRequeridoInicial(true);

	}
	@Override
	protected void addComponents(LinearLayout contenedor) {

		contenedor.addView(createQuestionSection(lblTitulo));
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2000p1n,txtP2000N,txtP2000N1));
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2000p1i,spnP2000I));

		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2000p1,Gravity.START|Gravity.CENTER_VERTICAL,cgP1));
		contenedor.addView(createQuestionSection(R.string.campoena02_cap_2000p2,Gravity.START|Gravity.CENTER_VERTICAL,rgP2));
		
		lyPecuario = createQuestionSection(0,Gravity.START|Gravity.CENTER_VERTICAL,btnSoloPecuario);
		contenedor.addView(ly2b=createQuestionSection(R.string.campoena02_cap_2000p2b,Gravity.START|Gravity.CENTER_VERTICAL,lyPecuario,cgP2B));//btnSoloPecuario
		
		inP2B.setContenedor(new ContenedorGoneView(ly2b));
		
		LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.MATCH_PARENT);
		params.gravity = Gravity.CENTER;
		
		LinearLayout ly = new LinearLayout(getActivity());
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			contenedor.addView(ly = createQuestionSection(R.string.fecha_entrevista,gridFecha_HoraIni.component(),fechaReferencia));
			inFecha.setContenedor(new ContenedorGoneView(ly)); // Modo DIGITADOR.docx
		}
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),getActivityParent().getMiembro().p201,null,FRAGMENTO);
		miembro = getActivityParent().getMiembro();
		txtP2000N.setValue(miembro.getOrdenNombresApellidos());
		txtP2000N1.setValue(miembro.getSexoEdad());
		CAMPOENA01A_CAP_500 cap500 = enaho01AService.findCap500Entity(miembro);
		
		Date fecha500 =DateUtil.StringToDate(cap500.fecha500, Configuracion.PATRON_FECHA_CAPITULO);
		Periodo ult_meses = DateUtil.getUltimosMeses(12,fecha500);
		fechaReferencia.setText("Periodo de Referencia de "+DateUtil.DateToNombreMes_Anho(ult_meses.getInicio())+" a "+DateUtil.DateToNombreMes_Anho(ult_meses.getFin()));
		
		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaCap300(miembro);
		inP2000I.limpiarItems();
		inP2000I.agregar("00", "Omisión de datos");
		inP2000I.setMostrarSoloEtiqueta();
		for(Cap200Entity c : lista) {
			inP2000I.agregar(c.p201, c.getOrdenNombresApellidos());
		}
		cap = enaho02Service.findCap2000Entity(miembro);
		entityToFormulario(cap, f);
		
		if (AppContext.geModoLogueo(getActivity())==ModoLogueoSistemaEntrevistas.DIGITADOR) { // Modo DIGITADOR.docx
			inFecha.setRelevancia(true);
			//setearRangosFechas();
			CAMPOENA02_FECHAVISITA e = enaho02Service.findFechaVisitaEntityByHogar(miembro);
			if(e==null || StringUtil.esVacioONulo(e.fecha_visita)) {
				//Date fecha = hogarService.findFechaEntrevista(hogar);
				Date fecha =DateUtil.StringToDate(cap500.fecha500, Configuracion.PATRON_FECHA_CAPITULO);
				//SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.US);
				//Date hora = simpleDateFormat.parse(fecha);
				txtFecha.setValue(fecha);
				txtHora.setValue(fecha);
			} else {
				Date fecha = enaho02Service.findFecha2000(hogar,miembro);
				txtFecha.setValue(fecha);	
				txtHora.setValue(fecha);
			}			
		} else {
			inFecha = null; inHora=null;			
		} // Modo DIGITADOR.docx		
	}
	
	public void setearRangosFechas() throws ParseException {
		Calendar fecIni = Calendar.getInstance();
		fecIni.setTime(hogarService.findFechaEntrevistaPrimera(hogar));
		Calendar fecFin = Calendar.getInstance();
		fecFin.setTime(hogarService.findFechaEntrevistaUltima(hogar));
		txtFecha.setRangoMonth(fecFin.get(Calendar.MONTH)+1, fecIni.get(Calendar.MONTH)+1);
		txtFecha.setRangoDay(fecFin.get(Calendar.DAY_OF_MONTH), fecIni.get(Calendar.DAY_OF_MONTH));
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
		getActivityParent().abrirObservacionesEnaho02(miembro, "2000", "1", this);
	}
}