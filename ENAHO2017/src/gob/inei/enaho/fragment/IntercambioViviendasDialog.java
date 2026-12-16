package gob.inei.enaho.fragment;

import gob.inei.dnce.components.DialogFragmentComponentWithoutXML;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.AceptarCancelarDialogEnaho;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.widgets.GridComponentEnaho;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.HogarEntity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.ViviendaService;
import gob.inei.enaho2027.R;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import util.StringUtil;
import util.android.window.OnAceptarCancelarListener;
import util.form.CuestionarioContext;
import util.form.respuesta.Formulario;
import util.form.respuesta.GrupoInputImpl;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;
import android.widget.LinearLayout;

public class IntercambioViviendasDialog
extends DialogFragmentComponentWithoutXML
{
		
	GrupoInputImpl grid01;
	GridComponentEnaho gridIntercambio;
	
	public SpinnerField spnIntercambio; 
	SpinnerFieldInput inIntercambio;
	
	public LabelComponent txtActual;
	
//	public TextField txtPersona;
	Input1 inPersona;
			
	Formulario f;
//	private Hogar hogar;
	
	public String nroVivienda;
	public String conglomerado;
	public String vivienda;
	public String odei;
	public String mes;
	public String periodo;

	public LabelComponent lblConglomerado;
	public LabelComponent lblVivienda;
	
//	private CheckBoxField cbSoloViviendasVacias;
	
	private final MarcoFragment fragmento;
	
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public MarcoService marcoService = AppContext.getServices().getMarcoService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	
	Map<String,String> mapIntercambio = new HashMap<String, String>();
	
	public IntercambioViviendasDialog(MarcoFragment fragmento) {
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
				
				String viviendaDestino = inIntercambio.getValor();
				
				if(!StringUtil.esVacioONulo(viviendaDestino)) {
					
					AceptarCancelarDialogEnaho d = new AceptarCancelarDialogEnaho(getActivity(), fragmento.getCuestionarioContext());					
					d.setTitle("Intercambio de viviendas");
					String etiqueta = mapIntercambio.get(viviendaDestino);
					d.setMensaje("¿Está seguro que desea intercambiar las viviendas:\n"+crearEtiquetaCorta(vivienda,nroVivienda)+" y "+etiqueta);
					d.setOnAceptarCancelarListener(new OnAceptarCancelarListener() {
						
						@Override
						public void onCerrar() throws Exception {
							
						}
						
						@Override
						public void onCancelar() throws Exception {
							
						}
						
						@Override
						public boolean onAceptar() throws Exception {
							//reg.agregar("P201", cActual.p201);
							//reg.agregar("P201_ORDEN", inNuevo.getValor());
							String vivtras = inIntercambio.getValor();		 
							try {
								viviendaService.intercambioViviendasCampo(getParent().getActivity(),vivtras, conglomerado, vivienda);				
								((MarcoFragment)getParent()).getCuestionarioContext().mostrarMensaje("Intercambio realizado correctamente");
							}
							catch(SQLException e) {
								((MarcoFragment)getParent()).getCuestionarioContext().mostrarMensaje("Error \n" +e.getMessage());	
							}
							
							fragmento.recargar(false);
							return true;
						}
					});
					d.show();
				}
				
				
			}
		});
		
//		cbSoloViviendasVacias = new CheckBoxField(this.getActivity())
//		.size(altoComponente, 600);
//		cbSoloViviendasVacias.setText("Solo Viviendas Destino Vacías");
//		cbSoloViviendasVacias.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {			
//			@Override
//			public void onCheckedChanged(CompoundButton arg0, boolean arg1) {
//				
//				try {
//					boolean soloViviendasVacias = cbSoloViviendasVacias.isChecked();
//					
//					
//					
//				} catch (SQLException e) {
//					e.printStackTrace();
//				}
//				
//			}
//		});
		
//		txtPersona = new TextField(this.getActivity()).size(altoComponente, 500).readOnly().centrar();
//		inPersona = new TextFieldInput(txtPersona);
		
		lblConglomerado = new LabelComponent(getActivity());
		lblConglomerado.setSize(altoComponente, 120);
		
		lblVivienda  = new LabelComponent(getActivity());
		lblVivienda.setSize(altoComponente, 350);
		
		grid01 = new GrupoInputImpl(null);
		
		spnIntercambio=EnahoUtil.getSpinnerField(getActivity(), altoComponente, 200);
		inIntercambio = new SpinnerFieldInput(spnIntercambio);		
		inIntercambio
		.setMostrarSoloEtiqueta()
		.setOnCambioValorListener(new OnCambioValor1Listener() {			
			@Override
			public void onCambioValor(String valor) throws Exception {				
			}
		})
		.setRequerido(true)
		.setEtiquetaCorta("Nuevo")		
		;
		grid01.agregar(inIntercambio);		
		txtActual = new LabelComponent(this.getActivity()).size(altoComponente, 100);		
		gridIntercambio = new GridComponentEnaho(this.getActivity(),2);		
		gridIntercambio.agregarLabelComponent(R.string.m_sconglomerado, altoComponente, 200);
		gridIntercambio.addComponent(lblConglomerado);
		gridIntercambio.agregarLabelComponent(R.string.m_svivienda, altoComponente, 200);
		gridIntercambio.addComponent(lblVivienda);
		gridIntercambio.agregarLabelComponent(R.string.m_svivienda_destino, altoComponente, 200);
		gridIntercambio.addComponent(spnIntercambio);
		f.agregar("P215", inIntercambio);
		f.setRequeridoInicial(true);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
//		contenedor.addView(EnahoUtil.getAviso(getParentActivity(), R.string.nota_traslado));
//		contenedor.addView(createQuestionSection(0,cbSoloViviendasVacias, gridIntercambio.component()));
		contenedor.addView(createQuestionSection(0, gridIntercambio.component()));
	}
	
	@Override
	protected void cargarDatosOrThrow() throws Exception {
//		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		
//		cbSoloViviendasVacias.setChecked(true);
		inIntercambio.limpiarItems();
		mapIntercambio.clear();
		List<ViviendaEntity> lista = viviendaService.findViviendasCampoParaTraslado(conglomerado);
		for (ViviendaEntity item: lista){
			if(!item.vivienda.equals(vivienda)) {
				Integer nro = StringUtil.StringtoInteger(item.nrovivienda);
				inIntercambio.agregar(item.vivienda, crearEtiqueta(item.conglome, item.vivienda, nro+""));
				mapIntercambio.put(item.vivienda, crearEtiquetaCorta(item.vivienda, nro+""));
			}
		}

		lblConglomerado.setText(conglomerado);
		lblVivienda.setText(crearEtiqueta(conglomerado,vivienda,nroVivienda));
	}
	
	private String crearEtiquetaCorta(String vivienda, String nroVivienda) throws SQLException {
		return "("+nroVivienda+") Sel. "+vivienda;
	}
	
	private String crearEtiqueta(String conglome, String vivienda, String nroVivienda) throws SQLException {
		List<HogarEntity> hogares = hogarService.findEntitiesByViviendaParaListaEnApertura(conglome,vivienda);
		StringBuilder sb = new StringBuilder();
		if(hogares.isEmpty()) {
			sb.append(" (Vivienda vacía)");
		} else {
			for(HogarEntity he: hogares) {
				Hogar h = he.getHogarBean();
				sb.append("; "+he.getResultado());
				if(hogares.size()>1)
					sb.append(" (H"+h.getOrden()+")");
			}
		}
		return crearEtiquetaCorta(vivienda,nroVivienda)+sb.toString();		
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		return f.guardar();
	}
	
	@Override
	protected void onCerrar() throws Exception {
		((MarcoFragment)getParent()).llenarConglomerados(conglomerado);
					
		//((MarcoFragment)getParent()).buscar();
		super.onCerrar();
	}

	
	public MarcoFragment getFragmento() {
		return fragmento;
	}


	public String getConglomerado() {
		return conglomerado;
	}

	public void setConglomerado(String conglomerado) {
		this.conglomerado = conglomerado;
	}

	public String getVivienda() {
		return vivienda;
	}

	public void setVivienda(String vivienda) {
		this.vivienda = vivienda;
	}

	public String getOdei() {
		return odei;
	}

	public void setOdei(String odei) {
		this.odei = odei;
	}

	public String getMes() {
		return mes;
	}

	public void setMes(String mes) {
		this.mes = mes;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}
}