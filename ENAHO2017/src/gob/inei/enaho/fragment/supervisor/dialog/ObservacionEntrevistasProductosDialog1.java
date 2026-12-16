package gob.inei.enaho.fragment.supervisor.dialog;

import java.util.List;

import android.annotation.SuppressLint;
import android.widget.LinearLayout;
import gob.inei.dnce.components.DialogFragmentComponentItem;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.LabelComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.EspecifiqueDinamicoListener;
import gob.inei.dnce.listeners.OnGuardarPregunta;
import gob.inei.dnce.listeners.OnSetValue;
import gob.inei.dnce.util.EspecifiqueDinamico;
import gob.inei.dnce.util.RespuestaRadioGroup;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.AnexoEntity;
import gob.inei.enaho.model.entity.DiccionarioItem;
import gob.inei.enaho.model.entity.ProductoEntity;
import gob.inei.enaho.model.entity.SupervisionHogarAnexo601;
import gob.inei.enaho.model.entity.SupervisionHogarProducto;
import gob.inei.enaho.model.entity.VisitaSupervisorEntity;
import gob.inei.enaho.service.DiccionarioService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SupervisionService;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;
import rmdl.util.tipodato.estructurado.string.decorator.general.StringDecorator;
import util.NumberUtil;
import util.StringUtil;
import util.form.respuesta.RegistroImpl;

public class ObservacionEntrevistasProductosDialog1
extends DialogFragmentComponentItem
implements ObservacionEntrevistasPadre
{
	ObservacionEntrevistasDialog1 parent;
	private Hogar hogar;
	VisitaSupervisorEntity ultimaVisita;
	
	private final SupervisionService supervisionService = AppContext.getServices().getSupervisionService();	
//	private final SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	private DiccionarioService diccionarioService = AppContext.getServices().getDiccionarioService();
	private HogarService hogarService = AppContext.getServices().getHogarService();
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();

	public GridFormComponent gridPreguntas;
	public int nProductos;
	
	@SuppressLint("UseSparseArrays")
	@Override
	protected void buildFields(final String codigo) throws Exception {
//		final CuestionarioContext cc = (CuestionarioContext) getActivity();
				
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
//		Conglomerado c = segmentacionService.findConglomeradoById(hogar.getVivienda().getConglomerado().getCodigo());
//		HogarEntity he = hogarService.findHogarEntityByHogar(hogar);		
		
		DiccionarioItem it = diccionarioService.findDiccionarioItemById(codigo);
				
		gridPreguntas = new GridFormComponent(this, altoComponente+26, 850, ObservacionEntrevistasDialog2.class);		
		//gridPreguntas.setMostrarSoloEtiqueta();
		//gridPreguntas.setActivarNoCorresponde(true);
		
		LabelComponent lbl_1 = new LabelComponent(this.getActivity())
		.size(altoComponente, LinearLayout.LayoutParams.MATCH_PARENT)
		.textSize(20).colorTexto(R.color.azul_hog)
		.centrar().negrita().colorFondo(R.color.blanco)
		.text("¿Hay errores?")
		;
		gridPreguntas.addComponent(lbl_1, 2);
		
		final String categoria = NumberUtil.intToString(it.orden,2);
		final List<ProductoEntity> productos = hogarService.findProductosByCategoria(categoria);
		nProductos = productos.size();
		for(ProductoEntity p : productos) {			
			RadioGroupOtherField rg = gridPreguntas.agregar(p.categoria+p.codigo,"1", p.descripcion);
			rg.getRadioButton(0).setText("1. Con error");
			rg.getRadioButton(1).setText("2. Sin error");
			rg.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
			rg.size(rg.getHeight(), 250);
		}
		
//		LabelComponent lbl_2 = new LabelComponent(this.getActivity())
//		.size(altoComponente, LinearLayout.LayoutParams.MATCH_PARENT)
//		.textSize(20).colorTexto(R.color.azul_hog)
//		.centrar().negrita().colorFondo(R.color.blanco)
//		.text("ANEXOS")
//		;
//		gridPreguntas.addComponent(lbl_2, 2);
		
		List<AnexoEntity> anexos = enaho01Service.findByAnexosByCategoriaOrderByDescripcion("601",categoria);
//		for(AnexoEntity a : anexos) {			
//			RadioGroupOtherField rg = gridPreguntas.agregar(a.grupo+calcularOrdenFinalDeAnexo(a,productos),"1",a.descripcion);
//			rg.getRadioButton(0).setText("1. Con error");
//			rg.getRadioButton(1).setText("2. Sin error");
//			rg.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
//			rg.size(rg.getHeight(), 250);
//		}
		
		gridPreguntas.agregarEspecifique(new EspecifiqueDinamico(anexos, new EspecifiqueDinamicoListener() {			
			@Override
			public String onGenerarCodigo(int nfila, String codigoAnterior) {
				int nCodigoAnterior = Integer.parseInt(codigoAnterior);				
				return NumberUtil.intToString(nCodigoAnterior + 1, codigoAnterior.length());
			}

			@Override
			public List<SupervisionHogarAnexo601> onGetItemsIniciales(Pregunta itemPadre)
					throws Exception {
				List<SupervisionHogarAnexo601> lista = supervisionService.findSupervisionHogarAnexo601ByHogarCategoriaProducto(hogar, categoria);
				return lista;
			}

			@Override
			public void onRespuestaRadioGroupCreado(RespuestaRadioGroup r) {
				r.setDeshabilitarEspecifiqueEnValor2(false);
				r.setSiRequerido(false);
				RadioGroupOtherField rg = (RadioGroupOtherField)r.getView();
				rg.getRadioButton(0).setText("1. Error");
				rg.getRadioButton(1).setText("2. Sin error");
//				rg.setOrientation(RadioGroupOtherField.ORIENTATION.VERTICAL);
//				rg.size(rg.getHeight(), 250);
			}			
		}));
		
		gridPreguntas.setOnGuardar(new OnGuardarPregunta() {			
			@Override
			public void onGuardar(Pregunta item, boolean limpiar) throws Exception {
				String tiene_error = item.getRespuesta().getValor();
				if("2".equals(tiene_error) || "3".equals(tiene_error)) {
					RegistroImpl reg = new RegistroImpl();
					reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
					reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
					reg.agregar("HOGAR", hogar.getCodigoString());
					String categoria = item.getCodigo().substring(0,2);
					reg.agregar("CATEGORIA", categoria);
					String codigo = item.getCodigo().substring(2,4);
					reg.agregar("CODIGO", codigo);
					reg.agregar("VISITA", ultimaVisita.visita+"");
					reg.agregar("TIENE_ERROR", tiene_error);
					reg.agregar("TIPO_ERROR1", null);
					reg.agregar("TIPO_ERROR2", null);
					reg.agregar("TIPO_ERROR3", null);
					reg.agregar("TIPO_ERROR4", null);
					
					if(item.isEspecifique()) {
						AnexoEntity a = enaho01Service.findByAnexosByPregunta("601", categoria, codigo);
						reg.agregar("NOMBRE", item.getEspecifique());
						if(a!=null)
							reg.agregar("PRODUC61", a.produc61);
						supervisionService.guardarHogarAnexo601(reg);
					}
					else {						
						supervisionService.guardarHogarProducto(reg);
					}
				}
			}
			
			@Override
			public void onEliminarOtroDinamico(Pregunta pregunta) throws Exception {
//				enaho01Service.eliminarOtrosProductosByCodigo(hogar, pregunta.getCodigo());
//				eliminarEnCategoria = pregunta.getCodigo().substring(0,2);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public List<? extends Item> onAntesGuardar() throws Exception {
				// TODO Auto-generated method stub
				return null;
			}
		});				
		
		gridPreguntas.component();		
		
	}
	
	public static String calcularOrdenFinalDeAnexo(AnexoEntity a, List<ProductoEntity> productos) {
		int ord = Integer.parseInt(a.orden)+productos.size();
		return new StringDecorator(ord+"").completarIzquierda("0", 2);
	}
	
	public static String calcularOrdenInicialDeAnexo(String ordenFinal, List<ProductoEntity> productos) {
		int ord = Integer.parseInt(ordenFinal)-productos.size();
		return new StringDecorator(ord+"").completarIzquierda("0", 2);
	}
	
	@Override
	protected void addComponents(LinearLayout contenedor, String codigo) {		
		contenedor.addView(createQuestionSection(R.string.P_sup_preguntas,gridPreguntas));
	}
	
	@Override
	protected void cargarDatosOrThrow(final String codigo) throws Exception {		
		parent = (ObservacionEntrevistasDialog1)getParent();		
		hogar = ((CuestionarioFragmentActivity)this.getActivity()).getHogar();
		ultimaVisita = hogarService.findUltimaSupervisionByHogar(hogar);			
		actualizarGrid(null);
	}


	@Override
	public String getP201Seleccionado() throws Exception {		
		return null;
	}

	@Override
	public TipoItem getTipoItem() {
		return TipoItem.PRODUCTO;
	}
	
	@Override
	protected boolean onAceptar() throws Exception {
		boolean b = gridPreguntas.guardar();
		if(b) {
			parent.onDespuesGuardarSubdialogoItems(getCodigo());
		}
		return b;		
	}

	@Override
	public void onDespuesGuardarSubdialogoItems(String codigo) throws Exception {
		if(getTipoItem()==TipoItem.PRODUCTO) {
			actualizarGrid(codigo);
		}
	}
	
	private void actualizarGrid(String codigo) throws Exception {
		
		gridPreguntas.setValueUnoOTodos(codigo,null,new OnSetValue() {		
			@Override
			public String getValue(Pregunta it) throws Exception {			
				String cod = it.getCodigo();
				String sub = cod.substring(2,4);
				int orden =  StringUtil.StringtoInt(sub);
				if(orden<=nProductos) {
					SupervisionHogarProducto s = supervisionService.findItemHogarProductoByID(hogar, cod.substring(0,2), sub);
					return s!=null && s.tiene_error!=null ? s.tiene_error+"" : null;
				}
				else {
					SupervisionHogarAnexo601 s = supervisionService.findItemHogarAnexo601ByID(hogar, cod.substring(0,2), sub);
					return s!=null && s.tiene_error!=null ? s.tiene_error+"" : null;
				}
					
			}
	
			@Override
			public String getEspecifique(Pregunta p) {
				return null;
			}
		});
		
		//actualizarGridPreguntas();
	}
}
