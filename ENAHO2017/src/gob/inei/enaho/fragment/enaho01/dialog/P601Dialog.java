package gob.inei.enaho.fragment.enaho01.dialog;

import java.util.List;

import android.os.Bundle;
import android.widget.LinearLayout;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.FragmentForm;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.GridFormComponent.Valor;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.EspecifiqueDinamicoListener;
import gob.inei.dnce.listeners.GridFormComponentListener;
import gob.inei.dnce.listeners.GridFormComponentRestriccion;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.listeners.OnSetVisibilidad;
import gob.inei.dnce.util.EspecifiqueDinamico;
import gob.inei.dnce.util.RespuestaRadioGroup;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.fragment.enaho01.Cap601RecuperacionFragment;
import gob.inei.enaho.fragment.enaho02.AbstractCap2800BFragment;
import gob.inei.enaho.fragment.enaho02.Cap2800BFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.AnexoEntity;
import gob.inei.enaho.model.entity.CAMPOENA02_REPORTE;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap601Entity;
import gob.inei.enaho.model.entity.OtroProductoEntity;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.service.CopiaBDService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import util.NumberUtil;
import util.StringUtil;
import util.form.respuesta.RegistroImpl;

public class P601Dialog
extends DialogFragmentComponentItem
{
	
	GridFormComponent gf601;
	
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private CopiaBDService copiaBDService = AppContext.getServices().getCopiaBDService();
	List<Cap200Entity> lista14;
	
//	private String codigoTemp;
//	@SuppressWarnings("rawtypes")
//	private AbstractCap2100Fragment fragmento;
	
	public P601Dialog() {
	}
	
	@SuppressWarnings("rawtypes")
	public P601Dialog(String codigoTemp, AbstractCap2800BFragment fragmento) {
		super();
		if (codigoTemp != null) 
			this.setCodigo(codigoTemp);
//		this.codigoTemp = codigoTemp;
//		this.fragmento = fragmento;
		this.setParent(fragmento);		
	}
	
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
	}
	
	@Override
	protected void buildFields(String codigo) throws Exception {
		//CuestionarioContext cc = (CuestionarioContext) getActivity();
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		final CAMPOENA02_REPORTE reporte2800b = (getParent().getClass() == Cap2800BFragment.class) ? ((Cap2800BFragment)getParent()).getReporte() : null;
		
		gf601 = new GridFormComponent(this.getParent(), altoComponente+10, 500, P601ADialog.class);
		
		final String categoria = codigo;
		List<ProductoEntity> lista = hogarService.findProductosByCategoria(categoria);
		
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(getActivity(), hogar);
		boolean especifique = true;
		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL) {
			int c = StringUtil.StringtoInt(categoria);
			if(c>=43) {
				especifique = false;
				
				switch(c) {
				case 43:
					gf601.agregar("4301", "Caramelos, Chocolates, Miel de Abeja, Mermelada, etc.?");
					break;
				case 44:
					gf601.agregar("4401", "Whisky, Ron, Pisco, Cerveza, Vino, etc.?");
					break;
				case 45:
					gf601.agregar("4501", "Gaseosa?");
					break;
				case 46:
					gf601.agregar("4601", "Agua Mineral, Jugos Envasados, etc,?");
					break;
				case 47:
					gf601.agregar("4701", "Pollo a la Brasa, Parrillada, Chifa, Tamales, Chicharrón, etc,?");
					break;
				case 48:
					gf601.agregar("4801", "Gelatina, Refresco Instantáneo, Flan, Mazamorra Morada, Aceituna Negra, etc.?");
					break;
				case 49:
					gf601.agregar("4901", "Maíz, Vitaovo, Comida para Perros, etc.?");
					break;
				case 50:
					gf601.agregar("5001", "Anticuchos, Salchipapa, Galleta Dulce, Hamburguesa, etc.?");
					break;	
				}
			}
			else {
				for(ProductoEntity e : lista) {
					gf601.agregar(e.categoria+e.codigo, e.descripcion);
				}
			}
		}
		else {
			for(ProductoEntity e : lista) {
				gf601.agregar(e.categoria+e.codigo, e.descripcion);
			}
		}
		
		if(especifique) {
	
			List<AnexoEntity> anexos = enaho01Service.findByAnexosByCategoriaOrderByDescripcion("601",categoria);		
			
			gf601.agregarEspecifique(new EspecifiqueDinamico(anexos, new EspecifiqueDinamicoListener() {			
				@Override
				public String onGenerarCodigo(int nfila, String codigoAnterior) {
					int nCodigoAnterior = Integer.parseInt(codigoAnterior);				
					return NumberUtil.intToString(nCodigoAnterior + 1, codigoAnterior.length());
				}
	
				@Override
				public List<OtroProductoEntity> onGetItemsIniciales(Pregunta itemPadre)
						throws Exception {
					return enaho01Service.findOtrosProductosByHogarCategoriaProducto(hogar, categoria);
				}

				@Override
				public void onRespuestaRadioGroupCreado(RespuestaRadioGroup r) {
					// TODO Auto-generated method stub
					
				}			
			}));
		}
										
		gf601.setOnGuardar(new OnGuardarLimpiarPregunta() {
			private String eliminarEnCategoria;
			@Override
			public void onGuardar(Pregunta item) throws Exception {
				enaho01Service.guardarCap601(reporte2800b,new RegistroImpl(),item, hogar, item.getRespuesta().getValor());
				/*
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P601A", item.getCodigo());
				reg.agregar("P601B", item.getRespuesta().getValor());
				reg.agregar("COMPLETO", "1");
				enaho01Service.guardarCap601(reg);
				
				if(item.isEspecifique()) {
					reg = new RegistroImpl();
					reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
					reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
					reg.agregar("HOGAR", hogar.getCodigoString());
					reg.agregar("P601A", item.getCodigo());
					reg.agregar("NOMBRE_OTRO", item.getNombre());
					enaho01Service.guardarOtroProducto(reg);
				}
				*/
				
			}

			@Override
			public void onLimpiar(Pregunta item)
					throws Exception {				
				enaho01Service.limpiarCap601(reporte2800b, hogar,item.getCodigo());								
			}


			@Override
			public List<Item> onAntesGuardar() throws Exception {
				eliminarEnCategoria = null;
				return null;
			}
			
			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta) throws Exception {
				enaho01Service.eliminarOtrosProductosByCodigo(hogar, pregunta.getCodigo());
				eliminarEnCategoria = pregunta.getCodigo().substring(0,2);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				if(eliminarEnCategoria!=null)
					enaho01Service.corregirP601AOtros(hogar,eliminarEnCategoria);
				actualizarParent();
				
				generarCopiaBD(categoria);
			}

		});
		gf601.setRequerido(true);
		
		gf601.setListener(new GridFormComponentListener() {			
			@Override
			public void onTodosNo() throws Exception {
				//aceptar();//GUARDADO AUTOMATICO CUANDO SE MARCA TODOS NO
			}

			@Override
			public void onCambioValor(String codigo, String subcodigo, boolean si) throws Exception {
				
			}
		});
		
		gf601.setRestriccionInmediata( new GridFormComponentRestriccion() {
			
			@Override
			public String validar(String codigo, String subcodigo, Valor valor) throws Exception {
				String categoria = codigo.substring(0,2);
				
				if(categoria.equals("50")) {
					if (valor==Valor.SI && lista14.isEmpty())  
						return Configuracion.MSJ_CAP600_MENORES_14;
				}			
				
				return null;
			}
		});
		
	}
	
	
	private void generarCopiaBD(String categoriaProducto) {
		if(categoriaProducto!=null) {
			int codigo = StringUtil.StringtoInt(categoriaProducto);
			if(codigo%5==0) {
				copiaBDService.generarEnSDExterna(getActivity());
			}
		}
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {
		//contenedor.addView(createQuestionSection(R.string.p107c,cg601a));
		contenedor.addView(createQuestionSection(gf601.component()));		
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		lista14 = enaho01Service.findCap200Menores14ParaCap602ByHogar(hogar);
		//Log.d("lista14","Miembros menores a 14: "+lista14.size());
		gf601.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {
				System.out.println("MARKINAX:"+it.getCodigo());
				Cap601Entity c = enaho01Service.findCap601Entity(hogar, it.getCodigo());
				return c!=null && c.p601b!=null ? c.p601b : null;
			}

			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return null;
			}
		});
		
		if(getParent().getClass()==Cap601RecuperacionFragment.class) {
			gf601.setVisibilidad(new OnSetVisibilidad() {				
				@Override
				public boolean setVisible(Pregunta it) throws Exception {
					Cap601Entity c = enaho01Service.findCap601Entity(hogar, it.getCodigo());					
					String valor = it.getRespuesta().getValor();
					return ("2".equals(valor) || ("1".equals(valor) && c.prodrec!=null) );
				}
			});
		}
		
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return gf601.guardar();
	}

	@Override
	protected void onCancelar() throws Exception {
		actualizarParent();
	}
	
	private void actualizarParent() {
		FragmentForm ff = (FragmentForm) getParent();
		ff.cargarDatos();
	}
	
}
