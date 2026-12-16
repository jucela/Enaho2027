package gob.inei.enaho.fragment.enaho01;

import java.sql.SQLException;
import java.util.List;

import android.graphics.Typeface;
import android.support.v4.app.FragmentManager;
import android.text.SpannableString;
import android.text.style.BulletSpan;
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
import gob.inei.dnce.components.DateTimeField;
import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.IntegerField;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.IntegerFieldInput;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.Cap900Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_900;
import gob.inei.enaho.model.entity.CAMPOENA01A_CAP_900A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap800AEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.FragmentoEnaho;
import util.StringUtil;
import util.android.ViewUtil;
import util.android.form.ContenedorGoneView;
import util.android.window.OnAceptarCancelarListener;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class Cap900Fragment 
extends Enaho01Fragment {

	public SpinnerField spnInformante;
	SpinnerFieldInput inInformante;
	TextView tvEntrevista;	

	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;	
	
	GridFormComponent gf02;
	public GridComponentEnaho gridServDias;
	public GridComponentEnaho gridServHoras;
	public GridComponentEnaho gridServMomento;
	public Input1 inFecha;
	public Input1 inHora;
	public DateTimeField txtFecha;
	public DateTimeField txtHora;
	
	@FieldAnnotation(orderIndex = 1)
	public RadioGroupOtherField rg901;
	public Input1 in901;
	
	@FieldAnnotation(orderIndex = 2)
	public IntegerField txt902;
	public Input1 in902;
	
	private TableComponentEnaho1 tcMiembros;
	
	ButtonComponent btnNuevo;
	private String anhoPasado;
	LinearLayout ly901;
	
	Formulario f;
	
	SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();

	@Override
	public String getTitulo() {
		return super.getTitulo()+"- 900. MORTALIDAD GENERAL Y MATERNA";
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
				enaho01Service.guardarCap900(reg);
				if (in901.getValor()!=null && in901.getValor().equals("2")) {
					enaho01Service.eliminarCap900A(hogar);
				}
			}
		});
		
		spnInformante = new SpinnerField(getActivity()).size(altoComponente+20, 650);
		inInformante = new SpinnerFieldInput(spnInformante);
		f.agregar("CODPERSO", inInformante);
		
		rg901 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);				
		in901 = new RadioGroupOtherFieldInput(rg901)
		.agregar("1", "Sí")
		.agregar("2", "No")		
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				if(valor.equals("1")) {
					in902.setRelevancia(true);
					ViewUtil.aparecerTeclado(txt902);
				}
				else {
					in902.setRelevancia(false);		
				}
			}
		})
		;
		f.agregar("p901",in901);		
		
		txt902 = EnahoUtil.getIntegerField(getActivity(), altoComponente);
		in902 = new IntegerFieldInput(txt902)
		.setLongitudMaxima(2)		
		.addRestriccion(new Restriccion1() {
			@Override
			public String validar(String valor) throws Exception {
				Integer n01a = StringUtil.StringtoInt(valor);
			    if (n01a==0) return "DEBE INGRESAR UN VALOR MAYOR A CERO";
				return null;
			}
		})
		;
		f.agregar("p902",in902);
		
		tcMiembros = (TableComponentEnaho1) (new TableComponentEnaho1(getActivity(), this,false).size(400, 780)
				.dataColumHeight(65).headerHeight(65).headerTextSize(19));
		
		tcMiembros.addHeader(R.string.p900_orden, 0.3f);
		tcMiembros.addHeader(R.string.p900_904, 1.5f);
		tcMiembros.addHeader(R.string.p900_905, 0.5f);
		tcMiembros.addHeader(R.string.p900_906, 0.5f);
		tcMiembros.addHeader(R.string.p900_907m, 0.5f);
		tcMiembros.addHeader(R.string.p900_907a, 0.5f);
		tcMiembros.addHeader(R.string.p900_908, 0.5f);
		
		btnNuevo = new ButtonComponent(getActivity(),
				gob.inei.dnce.R.style.btnStyleButtonGreen).text(
				R.string.p900_nuevo).size(250, 60);
		btnNuevo.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					int p902 = StringUtil.StringtoInt(in902.getValor());
//					int size900 = enaho01Service.findListaCap900AEntity(hogar).size();
//					Log.d("p901", "p901: "+p901);
//					Log.d("p900", "size: "+size900);
					if( p902>=1 && p902> enaho01Service.findListaCap900AEntity(hogar).size()) {						
					abrirDialog(hogar.getVivienda().getConglomerado().getCodigo(), hogar.getVivienda().getCodigo(),hogar.getCodigoString(), "nuevo","");
				} else	getCuestionarioContext().mostrarMensaje("No puede agregar mas fallecidos que lo especificado en P901");				
				}
				catch(Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});		
		
		f.setRequeridoInicial(true);		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.C900));		
		contenedor.addView(createQuestionSection(R.string.informante,spnInformante));		
		LinearLayout ly902;
		LinearLayout ly903;
		LinearLayout lyButton;
		LinearLayout lyTexto;
		contenedor.addView(ly901 = createQuestionSection(R.string.p901,EnahoUtil.getAviso(this.getActivity(), R.string.p901_hint),rg901));
		contenedor.addView(ly902 = createQuestionSection(R.string.p902,txt902));
		TextView tv1 = new TextView(getActivity());
		preguntaVineta(tv1,R.string.p900_hint2);	
		TextView tv2 = new TextView(getActivity());
		preguntaVineta(tv2,R.string.p900_hint3);
		contenedor.addView(lyTexto = createQuestionSection(createQuestionLabel(R.string.p900_hint1),tv1,tv2));		
		contenedor.addView(ly903 = createQuestionSection(0, tcMiembros.getTableView()));
		contenedor.addView(lyButton = createQuestionSection(0, Gravity.CENTER, LinearLayout.HORIZONTAL,
				btnNuevo));
		in902.setContenedor(new ContenedorGoneView(ly902,ly903,lyButton,lyTexto));
	}
	
	public void preguntaVineta(TextView tv,int pregunta) {
		CharSequence t2 = getText(pregunta);
		SpannableString s2 = new SpannableString(t2);		
		s2.setSpan(new BulletSpan(15), 0, t2.length(), 0);	
		formatoTextView(tv);
		tv.setText(s2);		
	}
	
	public void formatoTextView(TextView tv) {
		tv.setPadding(14, 10, 7, 14);
		tv.setTextSize(getTextQuestionSize());
        tv.setTypeface(Typeface.DEFAULT_BOLD);		
	}

	public static boolean mostrar(String conglome) throws SQLException {
		/*
		ConglomeradoEntity c = AppContext.getServices().getSegmentacionService().findConglomeradoEntity(conglome);
		if((Configuracion.nANHO==2019 && StringUtil.StringtoInt(c.mes)>=3) || Configuracion.nANHO>2019)
			return false;
		return true;
		*/
		return false;
	}
	

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		hogar = this.getActivityParent().getHogar();		
		if(!mostrar(hogar.getVivienda().getConglomerado().getCodigo())) {
			if(adelantar)
				getActivityParent().continuar();
			else
				getActivityParent().retroceder();
			return false;
		}
		return true;
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		f.limpiar();
		hogar = this.getActivityParent().getHogar();
		anhoPasado = (Configuracion.nANHO - 5)+"";
		
		replaceText(ly901, Util.getListHashMap("$",anhoPasado));
		final CAMPOENA01A_CAP_900 e = enaho01Service.findCap900Entity(hogar);
		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaSpinner(hogar);
		inInformante.setMostrarSoloEtiqueta();
		inInformante.limpiarItems();
		for(Cap200Entity c : lista) {
			inInformante.agregar(c.p201,c.getOrdenNombresApellidos());
		}
		cargarTabla();
		registerForContextMenu(tcMiembros.getListView());
		entityToFormulario(e, f);		
	}
	
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);				
		AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;		
		CAMPOENA01A_CAP_900A cap900A = (CAMPOENA01A_CAP_900A) info.targetView.getTag();
		menu.add(0, 0, 1, "Editar persona "+ cap900A.p903);				
		menu.add(0, 1, 1, "Eliminar persona "+cap900A.p903);
	}
	
	

	@Override
	public boolean onContextItemSelected(MenuItem item) {
		try {
			if (!getUserVisibleHint())
				return false;					
			if (item.getGroupId() == 0) {				
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item
						.getMenuInfo();
				final CAMPOENA01A_CAP_900A cap900A = (CAMPOENA01A_CAP_900A) info.targetView.getTag();							
				switch (item.getItemId()) {
				case 0:
					abrirDialog(hogar.getVivienda().getConglomerado().getCodigo(), hogar.getVivienda().getCodigo(),hogar.getCodigoString(), "editar", cap900A.p903);
					break;
				case 1:
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), getCuestionarioContext());
					d.setTitle("Eliminar Persona");
					d.setMensaje("Se va a Eliminar la persona seleccionada, desea continuar?");
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						@Override
						public void onCerrar() throws Exception {
						}			
						@Override
						public void onCancelar() throws Exception {							
						}
						@Override
						public boolean onAceptar() throws Exception {
							enaho01Service.eliminarCap900A(hogar, cap900A.p903);
							cargarTabla();
							return true;
						}					
					});
					d.show();
					break;			
				}
			}
		}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}
		return super.onContextItemSelected(item);
	}

	
	public void cargarTabla() {
		List<CAMPOENA01A_CAP_900A> lista = null;
		try {
			lista = enaho01Service.findListaCap900AEntity(hogar);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		tcMiembros.setData(lista, "p903","p904","p905","p906","p907a","p907b","p908");				
	}
	
	protected void abrirDialog(String conglomerado, String vivienda, String hogar, String modo, String persona) {		
		FragmentManager fm = getFragmentManager();				
		DialogFragmentComponentWithoutXML dialogo = crearDialog(conglomerado, vivienda, hogar, modo, persona);
		dialogo.setParent(this);
		dialogo.setTitulo("Mortalidad General y Materna");
		dialogo.show(fm, "dialogTag");
	}
	
	protected DialogFragmentComponentWithoutXML crearDialog(String conglomerado, String vivienda, String hogar, String modo, String persona) {
		Cap900Dialog d = new Cap900Dialog(Cap900Fragment.this);
		d.setConglomerado(conglomerado);
		d.setVivienda(vivienda);
		d.setHogar(hogar);
		d.setModo(modo);
		d.setPersona(persona);
		return d;
	}

	@Override
	public boolean grabarOrThrow() throws Exception {
		if( in901.getValor()!=null && in901.getValor().equals("1") && enaho01Service.findListaCap900AEntity(hogar).size()==0  ) {
			getCuestionarioContext().mostrarMensaje("Si P901 = 1 entonces debe ingresar alguna persona fallecida");
			return false;
		}
		
		if(in901.getValor()!=null && in901.getValor().equals("1") && in902!=null && in902.getValor()!=null &&   StringUtil.StringtoInt(in902.getValor() )!= enaho01Service.findListaCap900AEntity(hogar).size()) {
			getCuestionarioContext().mostrarMensaje("El número de personas fallecidas debe corresponder con P902");
			return false;
		}
		
		return f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "900", "1", this);
	}
	
	private boolean existePaginaAnterior() {
		Cap800AEntity c = enaho01Service.findCap800Entity(hogar);
		return (c!=null && "1".equals(c.completo));
	}
	
	@Override
	public Integer getPaginaAnterior() throws Exception {
		if(existePaginaAnterior())
			return super.getPaginaAnterior();
		return FragmentoEnaho.MARCO.ordinal();
	}
	
	@Override
	public Integer getPaginaSiguiente() throws Exception {
		if(existePaginaAnterior())
			return super.getPaginaSiguiente();
		return FragmentoEnaho.MARCO.ordinal();
	}
}