package gob.inei.enaho.fragment.enaho01.dialog;

import java.util.ArrayList;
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
import gob.inei.enaho.model.entity.AnexoMascotaEntity;
import gob.inei.enaho.model.entity.CAMPOENA02_REPORTE;
import gob.inei.enaho.model.entity.Cap118Entity;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.Cap601Entity;
import gob.inei.enaho.model.entity.MascotaEntity;
import gob.inei.enaho.model.entity.OtroMascotaEntity;
import gob.inei.enaho.model.entity.OtroProductoEntity;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.service.CopiaBDService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import util.NumberUtil;
import util.StringUtil;
import util.form.respuesta.RegistroImpl;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;


public class P118Dialog
extends DialogFragmentComponentItem
{
	
	GridFormComponent gf118;
	
	private Hogar hogar;	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	private final HogarService hogarService = AppContext.getServices().getHogarService();
	private CopiaBDService copiaBDService = AppContext.getServices().getCopiaBDService();
	List<Cap200Entity> lista14;
	
//	private String codigoTemp;
//	@SuppressWarnings("rawtypes")
//	private AbstractCap2100Fragment fragmento;
	
	public P118Dialog() {
	}
	
	@SuppressWarnings("rawtypes")
	public P118Dialog(String codigoTemp, AbstractCap2800BFragment fragmento) {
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
		//final CAMPOENA02_REPORTE reporte2800b = (getParent().getClass() == Cap2800BFragment.class) ? ((Cap2800BFragment)getParent()).getReporte() : null;
		
		gf118 = new GridFormComponent(this.getParent(), altoComponente+10, 500, P119a122Dialog.class);
		
		final String categoria = codigo;
		System.out.println("MARKINAxx:"+codigo);
		//List<ProductoEntity> lista1 = hogarService.findProductosByCategoria(categoria);
		List<MascotaEntity> lista1 = hogarService.findMascotasByCategoria(categoria);
		List<ProductoEntity> lista = new ArrayList<ProductoEntity>();
		ProductoEntity x1 = new ProductoEntity();
		x1.categoria   = "118";
		x1.codigo      = "01";
		x1.produc61    = "1180101";
		x1.descripcion = "PERRO";
		
		ProductoEntity x2 = new ProductoEntity();
		x2.categoria   = "118";
		x2.codigo      = "02";
		x2.produc61    = "1180201";
		x2.descripcion = "GATO";

		
		lista.add(x1);
		lista.add(x2);
		
//		TipoCuestionario t = EnahoUtil.aplicarCuestionario(getActivity(), hogar);
		boolean especifique = true;
//		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL) {
//			int c = StringUtil.StringtoInt(categoria);
//			if(c>=43) {
//				especifique = false;
//				
//				switch(c) {
//				case 43:
//					gf601.agregar("4301", "Caramelos, Chocolates, Miel de Abeja, Mermelada, etc.?");
//					break;
//				case 44:
//					gf601.agregar("4401", "Whisky, Ron, Pisco, Cerveza, Vino, etc.?");
//					break;
//				case 45:
//					gf601.agregar("4501", "Gaseosa?");
//					break;
//				case 46:
//					gf601.agregar("4601", "Agua Mineral, Jugos Envasados, etc,?");
//					break;
//				case 47:
//					gf601.agregar("4701", "Pollo a la Brasa, Parrillada, Chifa, Tamales, Chicharrón, etc,?");
//					break;
//				case 48:
//					gf601.agregar("4801", "Gelatina, Refresco Instantáneo, Flan, Mazamorra Morada, Aceituna Negra, etc.?");
//					break;
//				case 49:
//					gf601.agregar("4901", "Maíz, Vitaovo, Comida para Perros, etc.?");
//					break;
//				case 50:
//					gf601.agregar("5001", "Anticuchos, Salchipapa, Galleta Dulce, Hamburguesa, etc.?");
//					break;	
//				}
//			}
//			else {
//				for(ProductoEntity e : lista) {
//					gf601.agregar(e.categoria+e.codigo, e.descripcion);
//				}
//			}
//		}
//		else {
//			for(ProductoEntity e : lista) {
//				gf118.agregar(e.categoria+e.codigo, e.descripcion);
//			}
			
			for(MascotaEntity e : lista1) {
				gf118.agregar(e.categoria+e.codigo, e.descripcion);
			}
//		}
		
		if(especifique) {	
			//List<AnexoEntity> anexosx = enaho01Service.findByAnexosByCategoriaOrderByDescripcion("118",categoria);
			List<AnexoMascotaEntity> anexosx = enaho01Service.findByAnexosMascota("118",categoria);
			List<AnexoEntity> anexos = new ArrayList<AnexoEntity>();
			AnexoEntity y1 = new AnexoEntity();
			y1.pregunta    = "118";
			y1.grupo       = "118";
			y1.orden       = "01";
			y1.produc61    = "1180301";
			y1.descripcion = "CONEJOS";
			
			AnexoEntity y2 = new AnexoEntity();
			y2.pregunta    = "118";
			y2.grupo       = "118";
			y2.orden       = "02";
			y2.produc61    = "1180302";
			y2.descripcion = "HAMSTER";
			
			AnexoEntity y3 = new AnexoEntity();
			y3.pregunta    = "118";
			y3.grupo       = "118";
			y3.orden       = "03";
			y3.produc61    = "1180303";
			y3.descripcion = "CANARIOS";
			
			AnexoEntity y4 = new AnexoEntity();
			y4.pregunta    = "118";
			y4.grupo       = "118";
			y4.orden       = "04";
			y4.produc61    = "1180304";
			y4.descripcion = "PERICOS";
			
			AnexoEntity y5 = new AnexoEntity();
			y5.pregunta    = "118";
			y5.grupo       = "118";
			y5.orden       = "05";
			y5.produc61    = "1180305";
			y5.descripcion = "LOROS";
			
			anexos.add(y1);
			anexos.add(y2);
			anexos.add(y3);
			anexos.add(y4);
			anexos.add(y5);
			
			gf118.agregarEspecifique(new EspecifiqueDinamico(anexosx, new EspecifiqueDinamicoListener() {			
				@Override
				public String onGenerarCodigo(int nfila, String codigoAnterior) {
					int nCodigoAnterior = Integer.parseInt(codigoAnterior);				
					return NumberUtil.intToString(nCodigoAnterior + 1, codigoAnterior.length());
				}
	
				@Override
				//public List<OtroProductoEntity> onGetItemsIniciales(Pregunta itemPadre)
				public List<OtroMascotaEntity> onGetItemsIniciales(Pregunta itemPadre)
						throws Exception {
					//return enaho01Service.findOtrosProductosByHogarCategoriaP118(hogar, categoria);
					return enaho01Service.findOtrosMascotasByHogarCategoriaP118(hogar, categoria);
				}

				@Override
				public void onRespuestaRadioGroupCreado(RespuestaRadioGroup r) {
					// TODO Auto-generated method stub
					
				}			
			}));
		}
										
		gf118.setOnGuardar(new OnGuardarLimpiarPregunta() {
			private String eliminarEnCategoria;
			@Override
			public void onGuardar(Pregunta item) throws Exception {
				enaho01Service.guardarCap118(new RegistroImpl(),item, hogar, item.getRespuesta().getValor());			
			}

			@Override
			public void onLimpiar(Pregunta item)
					throws Exception {				
				//enaho01Service.limpiarCap601(reporte2800b, hogar,item.getCodigo());	
				enaho01Service.limpiarCap118(hogar,item.getCodigo());
			}


			@Override
			public List<Item> onAntesGuardar() throws Exception {
				eliminarEnCategoria = null;
				return null;
			}
			
			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta) throws Exception {
				//enaho01Service.eliminarOtrosProductosByCodigo(hogar, pregunta.getCodigo());
				enaho01Service.eliminarOtrosProductosByCodigo2(hogar, pregunta.getCodigo());
				eliminarEnCategoria = pregunta.getCodigo().substring(0,3);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				if(eliminarEnCategoria!=null)
					enaho01Service.corregirP118AOtros(hogar,eliminarEnCategoria);
				actualizarParent();
				
				generarCopiaBD(categoria);
			}

		});
		gf118.setRequerido(true);
		
		gf118.setListener(new GridFormComponentListener() {			
			@Override
			public void onTodosNo() throws Exception {
				//aceptar();//GUARDADO AUTOMATICO CUANDO SE MARCA TODOS NO
			}

			@Override
			public void onCambioValor(String codigo, String subcodigo, boolean si) throws Exception {
				
			}
		});
		
		gf118.setRestriccionInmediata( new GridFormComponentRestriccion() {			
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
		contenedor.addView(createQuestionSection(gf118.component()));		
	}
	
	@Override
	protected void cargarDatosOrThrow(String codigo) throws Exception {
		lista14 = enaho01Service.findCap200Menores14ParaCap602ByHogar(hogar);
		//Log.d("lista14","Miembros menores a 14: "+lista14.size());
		gf118.setValue(new OnSetValue() {			
			@Override
			public String getValue(Pregunta it) throws Exception {
				System.out.println("MARKINA:"+it.getCodigo());
				//Cap601Entity c = enaho01Service.findCap601Entity(hogar, it.getCodigo());
				//return c!=null && c.p601b!=null ? c.p601b : null;
				Cap118Entity c = enaho01Service.findCap118Entity(hogar, it.getCodigo());
				return c!=null && c.p118b!=null ? c.p118b : null;
			}

			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return null;
			}
		});
		
		
		if(getParent().getClass()==Cap601RecuperacionFragment.class) {
			gf118.setVisibilidad(new OnSetVisibilidad() {				
				@Override
				public boolean setVisible(Pregunta it) throws Exception {
//					Cap601Entity c = enaho01Service.findCap601Entity(hogar, it.getCodigo());					
//					String valor = it.getRespuesta().getValor();
//					return ("2".equals(valor) || ("1".equals(valor) && c.prodrec!=null) );
					Cap118Entity c = enaho01Service.findCap118Entity(hogar, it.getCodigo());					
					String valor = it.getRespuesta().getValor();
					return ("2".equals(valor) || ("1".equals(valor)) );
				}
			});
		}
		
	}

	@Override
	protected boolean onAceptar() throws Exception {		
		return gf118.guardar();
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
