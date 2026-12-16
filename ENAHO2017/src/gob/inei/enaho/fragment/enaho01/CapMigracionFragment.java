package gob.inei.enaho.fragment.enaho01;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import android.widget.LinearLayout;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.components.SpinnerField;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.dnce.components.detalle.DetalleComponent;
import gob.inei.enaho.dnce.components.detalle.DetalleDialog;
import gob.inei.enaho.dnce.components.detalle.DetalleListener;
import gob.inei.enaho.dnce.components.input.SpinnerFieldInput;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.CAMPOMIGRACION;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.CapMigracion200BEntity;
import gob.inei.enaho.model.entity.CapMigracion200CEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.form.pregunta.Restriccion1;
import util.form.respuesta.Formulario;
import util.form.respuesta.Input1;
import util.form.respuesta.RegistroImpl;
import util.form.respuesta.listener.OnCambioValor1Listener;
import util.form.respuesta.listener.OnGuardarRegistroListener;

public class CapMigracionFragment 
extends Enaho01Fragment 
{
	private static final String FRAGMENTO = "MIG";
	private RegistroImpl rlt;

	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
//	SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	
	
	public SpinnerField spnInformante;
	SpinnerFieldInput inInformante;
	
//	@FieldAnnotation(orderIndex = 1)
	public RadioGroupOtherField rg200b1;
	public Input1 in200b1;
	
	public DetalleComponent<CapMigracion200BEntity> detalle200b;
	
	public RadioGroupOtherField rg200c14;
	public Input1 in200c14;
	public DetalleComponent<CapMigracion200CEntity> detalle200c;
	
	Formulario f;
	public Hogar hogar;
	

	@Override
	public String getTitulo() {
		return super.getTitulo()+"- MÓDULO DE MIGRACIÓN";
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
				enaho01Service.guardarCapMigracion(reg);
				
				Map<String, String> map = new HashMap<String, String>();
				map.put("CODINFOR", inInformante.getValor());				
				hogarService.guardarLogTiempo(rlt,map);
			}
		});
		
		spnInformante = new SpinnerField(getActivity()).size(altoComponente+20, 650);
		inInformante = new SpinnerFieldInput(spnInformante);
		f.agregar("CODINFOR", inInformante);
		
		rg200b1 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);				
		in200b1 = new RadioGroupOtherFieldInput(rg200b1)
		.agregar("1", "Sí")
		.agregar("2", "No")		
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				detalle200b.setRelevancia("1".equals(valor));
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if("1".equals(valor) && !detalle200b.tieneDatos())
					return "No hay personas en 200B";
				return null;
			}
		})
		;
		f.agregar("P200B1",in200b1);
					
		
		TableComponentEnaho1 tablaB = new TableComponentEnaho1(getActivity(), this, false)
				.addHeaderProperty(R.string.n, 2, "p3")
				.addHeaderProperty(R.string.nombres, 4, "getNombresApellidos")
				;				
		tablaB.size(400, 500);
		
		detalle200b = new DetalleComponent<CapMigracion200BEntity>(this,getCuestionarioContext(),tablaB);
		detalle200b.setListener(new DetalleListener<CapMigracion200BEntity>() {			
			@Override
			public void onEliminar(CapMigracion200BEntity entity) {
				enaho01Service.eliminarCapMigracion200B(entity);				
			}
				
			
			@Override
			public String getNombreCorto(CapMigracion200BEntity entity) {
				return entity.getNombresApellidos();
			}
			
			@Override
			public DetalleDialog<CapMigracion200BEntity> crearInstanciaDialog() {
				return new Cap200BDialog().setHogar(hogar);
			}

			@Override
			public CapMigracion200BEntity crearInstanciaDetalle() throws SQLException {
				CapMigracion200BEntity c = new CapMigracion200BEntity();
				c.conglome = hogar.getVivienda().getConglomerado().getCodigo();
				c.vivienda = hogar.getVivienda().getCodigo();
				c.hogar = hogar.getCodigoString();
				c.codigo = enaho01Service.findSiguienteCodigo(c);
				c.p13 = c.codigo;
				return c;
			}

			@Override
			public List<CapMigracion200BEntity> findItems() {
				return enaho01Service.findCapMigracion200B(hogar);
			}
		});
		
		rg200c14 = EnahoUtil.getRadioGroupOtherField(getActivity(), altoComponente);				
		in200c14 = new RadioGroupOtherFieldInput(rg200c14)
		.agregar("1", "Sí")
		.agregar("2", "No")		
		.setOnCambioValorListener(new OnCambioValor1Listener() {
			@Override
			public void onCambioValor(String valor) throws Exception {
				detalle200c.setRelevancia("1".equals(valor));
			}
		})
		.addRestriccion(new Restriccion1() {			
			@Override
			public String validar(String valor) throws Exception {
				if("1".equals(valor) && !detalle200c.tieneDatos())
					return "No hay personas en 200C";
				return null;
			}
		})
		;
		f.agregar("P200C14",in200c14);
					
		
		TableComponentEnaho1 tablaC = new TableComponentEnaho1(getActivity(), this, false)
				.addHeaderProperty(R.string.n, 2, "p16")
				.addHeaderProperty(R.string.nombres, 4, "getNombresApellidos")
				;				
		tablaC.size(400, 500);
		
		detalle200c = new DetalleComponent<CapMigracion200CEntity>(this,getCuestionarioContext(),tablaC);
		detalle200c.setListener(new DetalleListener<CapMigracion200CEntity>() {			
			@Override
			public void onEliminar(CapMigracion200CEntity entity) {
				enaho01Service.eliminarCapMigracion200C(entity);				
			}
				
			
			@Override
			public String getNombreCorto(CapMigracion200CEntity entity) {
				return entity.getNombresApellidos();
			}
			
			@Override
			public DetalleDialog<CapMigracion200CEntity> crearInstanciaDialog() {
				return new Cap200CDialog().setHogar(hogar);
			}

			@Override
			public CapMigracion200CEntity crearInstanciaDetalle() throws SQLException {
				CapMigracion200CEntity c = new CapMigracion200CEntity();
				c.conglome = hogar.getVivienda().getConglomerado().getCodigo();
				c.vivienda = hogar.getVivienda().getCodigo();
				c.hogar = hogar.getCodigoString();
				c.codigo = enaho01Service.findSiguienteCodigo(c);
				c.p16 = c.codigo;
				return c;
			}

			@Override
			public List<CapMigracion200CEntity> findItems() {
				return enaho01Service.findCapMigracion200C(hogar);
			}
		});
		
		f.setRequeridoInicial(true);		
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getTituloCapitulo(this.getActivity(),R.string.CMIGRACION));
		contenedor.addView(createQuestionSection(R.string.informante,spnInformante));
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(this.getActivity(),R.string.C200B));		
		contenedor.addView(createQuestionSection(R.string.p200b1,rg200b1));
		LinearLayout ly;
		contenedor.addView(ly=createQuestionSection(R.string.p200b2,detalle200b.getView1(),detalle200b.getView2()));
		detalle200b.setViewContenedor(ly);
		
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(this.getActivity(),R.string.C200C));
		contenedor.addView(createQuestionSection(R.string.p200c14,rg200c14));
		contenedor.addView(ly=createQuestionSection(R.string.p200c15,detalle200c.getView1(),detalle200c.getView2()));
		detalle200c.setViewContenedor(ly);	
	}		

	@Override
	public boolean preCargarDatos(boolean adelantar) throws Exception {
		hogar = this.getActivityParent().getHogar();		
		if(!EnahoUtil.aplicarCuestionarioMigrante(hogar.getVivienda().getConglomerado().getCodigo())) {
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
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		//f.limpiar();
		hogar = this.getActivityParent().getHogar();
					
		CAMPOMIGRACION cm = enaho01Service.findCapMigracion(hogar);
		List<Cap200Entity> lista = enaho01Service.findPosiblesInformantesParaSpinner(hogar);
		inInformante.setMostrarSoloEtiqueta();
		inInformante.limpiarItems();
		for(Cap200Entity c : lista) {
			inInformante.agregar(c.p201,c.getOrdenNombresApellidos());
		}
		entityToFormulario(cm, f);
		
		detalle200b.cargarDatos();
		detalle200c.cargarDatos();
	}
	

	@Override
	public boolean grabarOrThrow() throws Exception {	
		return f.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return f.guardar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "M200", "1", this);
	}
	
}