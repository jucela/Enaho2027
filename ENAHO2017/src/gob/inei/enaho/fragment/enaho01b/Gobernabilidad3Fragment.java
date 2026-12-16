package gob.inei.enaho.fragment.enaho01b;

import java.util.ArrayList;
import java.util.List;

import android.util.Log;
import android.view.ContextMenu;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import gob.inei.dnce.components.CheckGroupOtherField;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.CheckGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.input.SubItems;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho01BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOENA01B_A;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.model.entity.ProblemaPrincipal;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.android.form.respuesta.CheckBoxInput;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.Input1Listener;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import util.patron.command.Command1;

public class Gobernabilidad3Fragment 
extends Enaho01BFragment {
	
	private static final String FRAGMENTO = "01B_GOB3";
	private RegistroImpl rlt;
	
	protected Cap200Entity miembro;
	Formulario f;
	
	CheckGroupOtherField cgProblemas;
	CheckGroupOtherFieldInput inCgProblemas;
	
	GrupoInputImpl g002A;
	
	public TableComponentEnaho1 tabla;
	
	public Hogar hogar;
	
	public CAMPOENA01B_A gob;
	public Boolean inicializar;
	
	
	List<ProblemaPrincipal> problemas = new ArrayList<ProblemaPrincipal>();
	
	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private final Enaho01BService enaho01BService = AppContext.getServices().getEnaho01BService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	
	@SuppressWarnings("unused")
	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
		ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
		int mes = StringUtil.StringtoInt(c.mes);
		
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
		inCgProblemas.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {				
				if (!inicializar) {
					ProblemaPrincipal item;
					String[] valores = StringUtil.splitPorLongitud(valor,2);					
					for (int i = 0; i < valores.length; i++) {
						int v = Integer.parseInt(valores[i]);
						if (!buscarTabla(problemas, findGrupoByCodigo(v))) {
							for (int j = 1;j <= 16; j++)
								if (v == j) {
								item = new ProblemaPrincipal();
								item.problema = findGrupoByCodigo(v);								
								//if (j==16) item.problema = item.problema +": "+ inCgProblemas.getCheckBoxInput("P2_161").getSoloEtiqueta();
								item.id= v;
								problemas.add(item);
								tabla.setData(problemas);						
								}
							} 
						}					
					for (int i = 1; i <= 16; i++) {	
						if (!buscarArrayTabla(valores, i)) {
							item = new ProblemaPrincipal();
							item.problema = findGrupoByCodigo(i);
							for (ProblemaPrincipal item2:problemas) {
								if (item2.problema.equals(item.problema)) {
									item = item2;
									break;
								}								
							}
							problemas.remove(item);
							f.agregar("P2_"+i+"2", "");
							tabla.setData(problemas);											
						}
					}
					
					}
				}			
		});		
		
		
		
		inCgProblemas.agregar("1", getResources().getString(R.string.campoena01b_cap_10p2_1), "P2_11")
		.agregar("2", getResources().getString(R.string.campoena01b_cap_10p2_2), "P2_21")
		.agregar("3", getResources().getString(R.string.campoena01b_cap_10p2_3), "P2_31")
		.agregar("4", getResources().getString(R.string.campoena01b_cap_10p2_4), "P2_41")
		.agregar("5", getResources().getString(R.string.campoena01b_cap_10p2_5), "P2_51")
		.agregar("6", getResources().getString(R.string.campoena01b_cap_10p2_6), "P2_61")
		.agregar("7", getResources().getString(R.string.campoena01b_cap_10p2_7), "P2_71")
		.agregar("8", getResources().getString(R.string.campoena01b_cap_10p2_8), "P2_81")
		.agregar("9", getResources().getString(R.string.campoena01b_cap_10p2_9), "P2_91");
		
		if(Configuracion.nANHO<2022 || Configuracion.nANHO==2022 && mes<5) {
			inCgProblemas.agregar("10", getResources().getString(R.string.campoena01b_cap_10p2_10), "P2_101");
		}
		else {
			inCgProblemas.agregar("10", getResources().getString(R.string.campoena01b_cap_10p2_10), "P2_101", new SubItems(this) {			
				@Override
				protected void definirCheckGroup(CheckGroupOtherFieldInput in) throws Exception {
					in
					.agregar("1", "Bajos sueldos", "P2_101_1")
					.agregar("2", "Aumento de Precios", "P2_101_2")
					;
				}
	
				@Override
				protected void cargarDatos(Formulario f) throws Exception {
					CAMPOENA01B_A e = enaho01BService.findCap01BAEntity(hogar);
					entityToFormulario(e, f);			
				}
	
				@Override
				protected void onGuardar(RegistroImpl reg) throws Exception {
					reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
					reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
					reg.agregar("HOGAR", hogar.getCodigoString());
					enaho01BService.guardarCap1BA(reg);
				}
	
				@Override
				protected String getEtiquetaCheckGroupOtherField() {				
					return "Encuestador: De alternativa 10. Bajos sueldos / aumento de precios, ¿Qué consideró él informante como principal?";
				}				
			});		
		}
		
		inCgProblemas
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
		
		//tcP202A = new TableComponentEnaho(getActivity(), this, false);
		tabla = new TableComponentEnaho1(getActivity(), this, false)
		.addHeaderProperty(R.string.campoena01b_cap_10p2Problema, 4, "problema")
		.addHeaderProperty(R.string.campoena01b_cap_10p2prioridad, 4, "prioridad")
		;
		tabla.size(400, 750);					
		f.setRequeridoInicial(true);
		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10p2,
				createQuestionLabel(R.string.acepte_alternativas),								
				cgProblemas));
		//contenedor.addView(createQuestionSection(R.string.campoena01b_cap_10p2_0,tabla.getTableView()));
	}
	
	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		inicializar = true;
		miembro = getActivityParent().getMiembro(); 
		hogar = this.getActivityParent().getHogar();
		CAMPOENA01B_A e = enaho01BService.findCap01BAEntity(hogar);
		entityToFormulario(e, f);
		cargarTabla();
		registerForContextMenu(tabla.getListView());
		inicializar = false;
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
				item.prioridad=gob.getValorString("p2_"+i+"2");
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
	
	protected final String findGrupoByCodigo(Integer cGrupo) {
		return cgProblemas.getCheckBoxField(cGrupo+"").getText().toString();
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
	public void onCreateContextMenu(ContextMenu menu, View view,
			ContextMenuInfo menuInfo) {
		super.onCreateContextMenu(menu, view, menuInfo);		
		try {
			AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
			
			if (view.equals(tabla.getListView())) {
				ProblemaPrincipal c = (ProblemaPrincipal) info.targetView.getTag();
				Log.d("valor", "problema: "+c.problema+" prioridad: "+c.prioridad);
				menu.setHeaderTitle("Prioridad");
				for (int k=1; k <= problemas.size(); k++ ) {
					menu.add(0, k+1, k+1, "Prioridad "+k);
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
				for (int k = 2; k <= 17;k++) {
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
								item3.prioridad=String.valueOf(k-1);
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
