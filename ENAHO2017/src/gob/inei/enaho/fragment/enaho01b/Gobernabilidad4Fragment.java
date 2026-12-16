package gob.inei.enaho.fragment.enaho01b;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONException;

import android.util.Log;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import gob.inei.dnce.annotations.FieldAnnotation;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho01BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01B_A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ProblemaPrincipal;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.android.form.ContenedorGoneView;
import util.android.form.respuesta.CheckBoxInput;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

public class Gobernabilidad4Fragment 
extends Enaho01BFragment {
	
	private static final String FRAGMENTO = "01B_GOB4";
	private RegistroImpl rlt;
	
	protected Cap200Entity miembro;
	Formulario f;
	
	CheckGroupOtherField cgProblemas;
	CheckGroupOtherFieldInput inCgProblemas;
	
	GrupoInputImpl g002A;
	@FieldAnnotation(orderIndex=1)
	public RadioGroupOtherField rgP002A1;
	Input1 inP002A1;
	
	@FieldAnnotation(orderIndex=2)
	public RadioGroupOtherField rgP002A2;
	Input1 inP002A2;
	
	@FieldAnnotation(orderIndex=3)
	public RadioGroupOtherField rgP002A3;
	Input1 inP002A3;
	
	@FieldAnnotation(orderIndex=4)
	public RadioGroupOtherField rgP002A4;
	Input1 inP002A4;
	
	@FieldAnnotation(orderIndex=5)
	public RadioGroupOtherField rgP002A5;
	Input1 inP002A5;
	
	public TableComponentEnaho1 tabla;
	
	public Hogar hogar;
	
	public CAMPOENA01B_A gob;
	public Boolean inicializar;
	
	GridFormComponent gf02;	
	public LinearLayout ly22;
	
	
	List<ProblemaPrincipal> problemas = new ArrayList<ProblemaPrincipal>();
	
//	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
//	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	@Override
	protected void buildFields() throws Exception {
		
		f = new Formulario(getCuestionarioContext());
		
		f.setOnGuardarListener(new OnGuardarRegistroListener() {			
			@Override
			public void onGuardar(RegistroImpl reg) throws Exception {				
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				enaho01BService.guardarCap1BA(reg);
				hogarService.guadarLogTiempo(rlt);
			}
		});
		
		cgProblemas = new CheckGroupOtherField(getActivity(), "0", altoComponente+15, 740);
		inCgProblemas = new CheckGroupOtherFieldInput(cgProblemas);		
		
		inCgProblemas.agregar("1", getResources().getString(R.string.campoena01b_cap_10p2_1), "P2_11")
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p2_2), "P2_21")
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p2_3), "P2_31")
		.agregar("4", getResources().getString(R.string.campoena01b_cap_10p2_4), "P2_41")
		.agregar("5", getResources().getString(R.string.campoena01b_cap_10p2_5), "P2_51")
		.agregar("6", getResources().getString(R.string.campoena01b_cap_10p2_6), "P2_61")
		.agregar("7", getResources().getString(R.string.campoena01b_cap_10p2_7), "P2_71")
		.agregar("8", getResources().getString(R.string.campoena01b_cap_10p2_8), "P2_81")
		.agregar("9", getResources().getString(R.string.campoena01b_cap_10p2_9), "P2_91")
		.agregar("10", getResources().getString(R.string.campoena01b_cap_10p2_10), "P2_101")
		.agregar("11", getResources().getString(R.string.campoena01b_cap_10p2_11), "P2_111")
		.agregar("12", getResources().getString(R.string.campoena01b_cap_10p2_12), "P2_121")
		.agregar("13", getResources().getString(R.string.campoena01b_cap_10p2_13), "P2_131")
		.agregar("14", getResources().getString(R.string.campoena01b_cap_10p2_14), "P2_141")
		.agregar("15", getResources().getString(R.string.campoena01b_cap_10p2_15), "P2_151")
		.agregarOtro("16", getResources().getString(R.string.campoena01b_cap_10p2_16), "P2_161"	, new Input1Listener() {
			@Override
			public String onSetValor() throws Exception {
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P2", "1");
			}
			
			@Override
			public void onGuardar(String valor) throws Exception {
				enaho01BService.guardarOtrosHogar(hogar, "P2", "1", valor);				
			}
		})	
		.agregarExclusivo("17", getResources().getString(R.string.campoena01b_cap_10p2_17), "P2_17")
		.setLongitudOpcion(2, "0")
		.setValorPorDefecto("0")
		;
		f.agregar(inCgProblemas);		
		
		inCgProblemas.iterarButtons(new Command1<CheckBoxInput>() {			
			@Override
			public void execute(CheckBoxInput obj) throws Exception {
				obj.isChecked();
				
			}
		});
		
		tabla = new TableComponentEnaho1(getActivity(), this, false)
		.addHeaderProperty(R.string.campoena01b_cap_10p2Problema, 6, "problema")
		.addHeaderProperty(R.string.campoena01b_cap_10p2prioridad, 2, "prioridad")
		;
		tabla.size(400, 750);		
		
		g002A = new GrupoInputImpl(null);
		rgP002A1 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p2a101,R.string.campoena01a_cap_10p2a102,
				R.string.campoena01a_cap_10p2a103,R.string.campoena01a_cap_10p2a104,R.string.campoena01a_cap_10p2a105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP002A1 = new RadioGroupOtherFieldInput(rgP002A1);
		g002A.agregar(inP002A1);
		f.agregar("P2A1_1", inP002A1);
		
		rgP002A2 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p2a101,R.string.campoena01a_cap_10p2a102,
				R.string.campoena01a_cap_10p2a103,R.string.campoena01a_cap_10p2a104,R.string.campoena01a_cap_10p2a105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP002A2 = new RadioGroupOtherFieldInput(rgP002A2);
		g002A.agregar(inP002A2);
		f.agregar("P2A1_2", inP002A2);
		
		rgP002A3 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p2a101,R.string.campoena01a_cap_10p2a102,
				R.string.campoena01a_cap_10p2a103,R.string.campoena01a_cap_10p2a104,R.string.campoena01a_cap_10p2a105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP002A3 = new RadioGroupOtherFieldInput(rgP002A3);
		g002A.agregar(inP002A3);
		f.agregar("P2A1_3", inP002A3);
		
		rgP002A4 = new RadioGroupOtherField(this.getActivity(),R.string.campoena01a_cap_10p2a101,R.string.campoena01a_cap_10p2a102,
				R.string.campoena01a_cap_10p2a103,R.string.campoena01a_cap_10p2a104,R.string.campoena01a_cap_10p2a105).size(WRAP_CONTENT,WRAP_CONTENT).orientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
		inP002A4 = new RadioGroupOtherFieldInput(rgP002A4);
		g002A.agregar(inP002A4);
		f.agregar("P2A1_4", inP002A4);
		
		gf02 = new GridFormComponent(this, altoComponente, 550, null);		
		gf02.setAnchoRadioGroup(200);
		gf02.agregarTitulo("INSTITUCIONES:");
		gf02.agregarTitulo("A. TRÁMITES EN:").alinearIzquierda();
		gf02.agregar("1", getResources().getString(R.string.campoena01b_cap_10p2b_1));
		gf02.agregar("2", getResources().getString(R.string.campoena01b_cap_10p2b_2));
		gf02.agregar("3", getResources().getString(R.string.campoena01b_cap_10p2b_3));
		gf02.agregar("4", getResources().getString(R.string.campoena01b_cap_10p2b_4));
		gf02.agregar("5", getResources().getString(R.string.campoena01b_cap_10p2b_5));
		gf02.agregar("6", getResources().getString(R.string.campoena01b_cap_10p2b_6));
		gf02.agregar("7", getResources().getString(R.string.campoena01b_cap_10p2b_7));
		gf02.agregarTitulo("B. SOLICITUDES EN:").alinearIzquierda();
		gf02.agregar("8", getResources().getString(R.string.campoena01b_cap_10p2b_8));
		gf02.agregar("9", getResources().getString(R.string.campoena01b_cap_10p2b_9));
		gf02.agregar("10", getResources().getString(R.string.campoena01b_cap_10p2b_10));
		gf02.agregar("11", getResources().getString(R.string.campoena01b_cap_10p2b_11));
		gf02.agregar("12", getResources().getString(R.string.campoena01b_cap_10p2b_12));
		gf02.agregar("13", getResources().getString(R.string.campoena01b_cap_10p2b_13));
		gf02.agregar("14", getResources().getString(R.string.campoena01b_cap_10p2b_14));
		gf02.agregarTitulo("C. ATENCIONES EN:").alinearIzquierda();
		gf02.agregar("15", getResources().getString(R.string.campoena01b_cap_10p2b_15));
		gf02.agregar("16", getResources().getString(R.string.campoena01b_cap_10p2b_16));
		gf02.agregarEspecifique("17", getResources().getString(R.string.campoena01b_cap_10p2b_17));
		
		gf02.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {			
				return null;
			}			
			@Override
			public void onDespuesGuardar() throws Exception {				
			}			
			@Override
			public void onGuardar(Pregunta item) throws Exception {
				f.agregar("P2B"+item.getCodigo(), item.getRespuesta().getValor());
				if(item.isEspecifique()) {
					enaho01BService.guardarOtrosHogar(hogar, "P2B17", "1", item.getEspecifique());
				}
			}			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P2B"+item.getCodigo(), "2");
				reg.agregar("P2C"+item.getCodigo(), null);				
				reg.agregar("P2D"+item.getCodigo(), null);
				reg.agregar("P2E"+item.getCodigo(), null);
				reg.agregar("P2F"+item.getCodigo(), null);				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");	
				enaho01BService.guardarCap1BA(reg);
			}			

		});
		
		 
		//gf02.setRequerido(true);
				
		
		f.setRequeridoInicial(true);		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) throws SQLException, JSONException {	
		miembro = getActivityParent().getMiembro(); 
		
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10p2_0,tabla.getTableView()));
		
		LinearLayout ly;
		LinearLayout q1 = createQuestionSection(R.string.campoena01b_cap_10p2a1_1,Gravity.START|Gravity.CENTER_VERTICAL,rgP002A1); 
		LinearLayout q2 = createQuestionSection(R.string.campoena01b_cap_10p2a1_2,Gravity.START|Gravity.CENTER_VERTICAL,rgP002A2);
		LinearLayout q3 = createQuestionSection(R.string.campoena01b_cap_10p2a1_3,Gravity.START|Gravity.CENTER_VERTICAL,rgP002A3); 
		LinearLayout q4 = createQuestionSection(R.string.campoena01b_cap_10p2a1_4,Gravity.START|Gravity.CENTER_VERTICAL,rgP002A4);		
		contenedor.addView(ly=createQuestionSection(R.string.campoena01b_cap_10p2a1,
				Gravity.START|Gravity.CENTER_VERTICAL,q1,q2,q3,q4));
		inP002A1.setContenedor(new ContenedorGoneView(ly));
		
//		if(!EnahoUtil.aplicarCuestionarioCovidReducido(this.getActivity(),miembro)) {
//			contenedor.addView(EnahoUtil.getSubTituloCapitulo(this.getActivity(), R.string.campoena01b_cap_10p2b_sub));
//			contenedor.addView(EnahoUtil.getAviso(this.getActivity(), R.string.campoena01b_cap_10p2b_hint));
//		}
//		contenedor.addView(ly22 = createQuestionSection(R.string.campoena01b_cap_10p2b, gf02.component()));
//		gf02.setContenedor(ly22);
	}
	
//	@Override
//	public boolean preCargarDatos(boolean adelantar) throws Exception {
//		miembro = getActivityParent().getMiembro();
//		if(EnahoUtil.aplicarCuestionarioReducido(this.parent,miembro)) {
//			if(adelantar)
//				getActivityParent().avanzar();
//			else
//				getActivityParent().retroceder();
//			return false;
//		}
//		return super.preCargarDatos(adelantar);
//	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		inicializar = true;
		miembro = getActivityParent().getMiembro(); 
		hogar = this.getActivityParent().getHogar();
		final CAMPOENA01B_A e = enaho01BService.findCap01BAEntity(hogar);
		entityToFormulario(e, f);
		
		gf02.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {
				String codigo = it.getCodigo();
				if(codigo.equals("1")) return e.p2b1;
				if(codigo.equals("2")) return e.p2b2;					
				if(codigo.equals("3")) return e.p2b3;					
				if(codigo.equals("4")) return e.p2b4;
				if(codigo.equals("5")) return e.p2b5;					
				if(codigo.equals("6")) return e.p2b6;
				if(codigo.equals("7")) return e.p2b7;					
				if(codigo.equals("8")) return e.p2b8;
				if(codigo.equals("9")) return e.p2b9;
				if(codigo.equals("10")) return e.p2b10;
				if(codigo.equals("11")) return e.p2b11;
				if(codigo.equals("12")) return e.p2b12;					
				if(codigo.equals("13")) return e.p2b13;
				if(codigo.equals("14")) return e.p2b14;
				if(codigo.equals("15")) return e.p2b15;					
				if(codigo.equals("16")) return e.p2b16;
				if(codigo.equals("17")) return e.p2b17;
				return null;
			}
			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {				
				return enaho01BService.findDescripcionOtrosHogarById(hogar, "P2B17", "1"); 
			}
		});

		
		cargarTabla();
		registerForContextMenu(tabla.getListView());
		inicializar = false;
		
		if(EnahoUtil.aplicarCuestionarioCovidReducido(this.parent,miembro)) {
			inP002A1.setRelevanciaFija(false);
			inP002A2.setRelevanciaFija(false);
			inP002A3.setRelevanciaFija(false);
			inP002A4.setRelevanciaFija(false);
			gf02.setRelevanciaFija(false);			
		}
	}
	
	public final void cargarTabla() throws Exception {
		problemas = new ArrayList<ProblemaPrincipal>();
		gob = enaho01BService.findCap01BAEntity(hogar);
		ProblemaPrincipal item;
		for (int i=1;i<17;i++)
		{			
			item = new ProblemaPrincipal();
			if (!(gob.getValorString("p2_"+i+"1")==null) && !(gob.getValorString("p2_"+i+"1").equals("0") || gob.getValorString("p2_"+i+"1").equals("00") ) ) {				
				item.problema=findGrupoByCodigo(i);
				if (gob.getValorString("p2_"+i+"2")==null || gob.getValorString("p2_"+i+"2").equals("0")) item.prioridad="";  
					else item.prioridad=gob.getValorString("p2_"+i+"2");
				item.id=i;
				problemas.add(item);
			}
		}		
		tabla.setData(problemas);
	}
	
	public Boolean buscarTabla(List<ProblemaPrincipal> problemas, String busqueda){
		Boolean resultado = false;
		for (ProblemaPrincipal item:problemas) {
			if (item.problema.equals(busqueda)) resultado = true;
		}
		return resultado; 
	}
	
	public Boolean buscarArrayTabla(String[] valores, Integer busqueda){
		Boolean resultado = false;
		for (String item:valores) {
			if (Integer.valueOf(item.toString())==busqueda) resultado = true;
		}
		return resultado; 
	}
	
	public Integer validarTabla(List<ProblemaPrincipal> problemas){
		Integer resultado = 0, suma = 0, sumaP = 0, j = 1;
		for (ProblemaPrincipal item:problemas) {
			suma= suma + j;
			if (item.prioridad== null || item.prioridad.equals("")) resultado = 1;
				else sumaP = sumaP + Integer.valueOf(item.prioridad); 
			j++;
		}		
		if (resultado==0 && suma!=sumaP) resultado=2;
		return resultado; 
	}
	
	protected final String findGrupoByCodigo(Integer cGrupo) throws SQLException {
		String resultado = "";
		if (cGrupo==16) resultado = cgProblemas.getCheckBoxField(cGrupo+"").getText().toString() +": "+ enaho01BService.findDescripcionOtrosHogarById(hogar, "P2", "1"); 
			else resultado = cgProblemas.getCheckBoxField(cGrupo+"").getText().toString();
		return resultado;
	}	

	@Override
	public boolean grabarOrThrow() throws Exception {
		Integer val = validarTabla(problemas);
		switch (val) {
		case 1:
			getCuestionarioContext().mostrarMensaje("Falta completar la lista de prioridades");
			return false;
		case 2:
			getCuestionarioContext().mostrarMensaje("Se ha asignado erroneamente una prioridad");
			return false;
		default:
			break;
		}
		return gf02.guardar() && f.guardar();
	}
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf02.guardarSinValidar() && f.guardarSinValidar();
	}
	@Override
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;			
			if (view.equals(tabla.getListView())) {
				ProblemaPrincipal c = (ProblemaPrincipal) info.targetView.getTag();
				Log.d("valor", "problema: "+c.problema+" prioridad: "+c.prioridad);
				menu.setHeaderTitle("Prioridad");
				menu.add(0, 1, 1, "Eliminar Prioridad");
				for (int k=1; k <= problemas.size(); k++ ) {
					menu.add(0, k+1, k+1, "Asignar Prioridad "+k);
				}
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
			if (item.getGroupId() == 0) {				
				AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item
						.getMenuInfo();
				ProblemaPrincipal c = (ProblemaPrincipal) info.targetView.getTag();
				for (int k = 1; k <= 17; k++) {
					if (item.getItemId() == k) {
						f.agregar("P2_"+c.id+"2", String.valueOf(k-1));
						for (ProblemaPrincipal item3:problemas) {
							if (item3.id==c.id) {
								for (ProblemaPrincipal item4:problemas) {
									if (!(item4.prioridad==null) && !(item4.prioridad.equals("")) && item4.prioridad.equals(String.valueOf(k-1))) {
										getCuestionarioContext().mostrarMensaje("La prioridad N° "+(k-1)+" ya se ha asignado");
										return false;
									}
								}
								if (item.getItemId()==1) item3.prioridad=""; 
									else item3.prioridad=String.valueOf(k-1);
							}
						}
					}
				}				
			tabla.setData(problemas);	
		}}
		catch(Exception e) {
			this.getCuestionarioContext().manejarExcepcion(e);
		}		
		return super.onContextItemSelected(item);
	}	

	@Override
	public String getTitulo() {
		return super.getTitulo()+" - GOBERNABILIDAD";
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01B(miembro, "01B", "01", this);
	}

	@Override
	public Cap200Entity getMiembro() {
		return miembro;
	}
	
}
