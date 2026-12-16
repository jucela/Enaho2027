package gob.inei.enaho.fragment.enaho01;

import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValueEspecifique;
import gob.inei.dnce.util.OnItemSetValue;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.P603Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap603Entity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;

import java.util.Date;
import java.util.List;

import util.date.DateUtil;
import util.form.respuesta.RegistroImpl;
import android.widget.LinearLayout;

public class Cap603Fragment 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "603";
	private RegistroImpl rlt;

	public GridFormComponent gf603;
	LinearLayout ly603;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 603";
	}
	
	@Override
	protected void buildFields() throws Exception {			
		
		//Validacion: me quede en603_4
		//Cambiar Dialogs desde 604 hasta 611
		
		gf603 = new GridFormComponent(this, altoComponente, 600, P603Dialog.class);
		gf603.setMostrarValorSiNo(true);
		
		hogar = this.getActivityParent().getHogar();	
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(this.getActivityParent(),hogar);
		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL) {
			List<Cap603Entity> lista = enaho01Service.findCap603Entity(hogar,null);
			boolean agrupada = false;
			for(Cap603Entity c : lista) {
				if("02".equals(c.p603n1) && c.p603n.matches("(01|02|03|04)") ) {
					agrupada = true;
					break;
				}
			}
			
			if(agrupada) {
				gf603.agregarTitulo("VERSION AGRUPADA");
				gf603.agregar("01","02", "¿ARTÍCULOS DE LAVANDERÍA (Jabón de lavar ropa, detergentes, lejía, etc.)?");
				gf603.agregar("02","02", "¿ARTÍCULOS PARA ASEO DEL HOGAR (Cera, pulitón, ayudín, desinfectantes, etc.)?");
				gf603.agregar("03","02", "SERVICIOS DE LIMPIEZA (Lavado de cortinas, tintorería, etc.)?");
				gf603.agregar("04","02", "ARTÍCULOS PARA LA CONSERVACIÓN Y REPARACIÓN DE LA VIVIENDA (Pinturas, gasfiteros, fósforos, vela, etc.)");
				gf603.agregarTitulo("VERSION DESAGRUPADA");
			}
		}		
		
		gf603.agregarTitulo("ARTÍCULOS DE LAVANDERÍA");		
		gf603.agregar("01","01", "¿Jabón de lavar ropa?");
		gf603.agregar("02","01", "¿Detergentes?");
		gf603.agregar("03","01", "¿Lejía y similares?");		
		gf603.agregar("04","01", "¿Sal de soda y almidón?"); 
		gf603.agregarEspecifiqueSoloLectura("05","00","¿Otros?                      ");
				
		gf603.agregarTitulo("ARTÍCULOS PARA ASEO DEL HOGAR");		
		gf603.agregar("06","01", "¿Cera?");
		gf603.agregar("07","01", "¿Pulitón, Ayudín y similares?");
		gf603.agregar("08","01", "¿Insecticidas, fungicidas, desinfectantes?");		
		gf603.agregar("09","01", "¿Escoba, escobillones?");
		gf603.agregar("10","01", "¿Desodorante para baño?");
		gf603.agregar("11","01", "¿Papel Higiénico?");
		gf603.agregarEspecifiqueSoloLectura("12","00", "¿Otros artículos para el aseo del hogar (Ácido quita sarro, papel toalla, etc.)?");		
		
		gf603.agregarTitulo("SERVICIOS DE LIMPIEZA");
		gf603.agregar("13","01", "¿Lavado de Cortina, Servicios de Tintorería, fumigación, etc.?",new OpcionesGridForm().setBoton(crearBotonSondeo("603", "13")));
				
		gf603.agregarTitulo("ARTÍCULOS PARA LA CONSERVACIÓN Y REPARACIÓN DE LA VIVIENDA");
		gf603.agregar("14","01", "¿Pinturas, gasfiteros, etc.?",new OpcionesGridForm().setBoton(crearBotonSondeo("603","14")));
		gf603.agregarEspecifiqueSoloLectura("15","00", "¿Otros artículos (fósforos, vela, etc.)?");
			
		gf603.setRequerido(true);
		gf603.setOmitible(false);		
				
		gf603.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public List<Cap603Entity> onAntesGuardar() throws Exception {
				return enaho01Service.findCap603Entity(hogar,null);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				hogarService.guadarLogTiempo(rlt);
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {				
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {							
				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P603N", item.getCodigo());
				reg.agregar("P603N1", item.getSubCodigo());
				reg.agregar("P603", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				
				reg.agregar("P603A1", null);
				reg.agregar("P603A2", null);
				reg.agregar("P603A3", null);
				reg.agregar("P603A4", null);
				reg.agregar("P603A5", null);
				reg.agregar("P603A6", null);
				reg.agregar("P603A7", null);
				reg.agregar("P603A8", null);
				reg.agregar("P603_A1", null);
				reg.agregar("P603B", null);
				reg.agregar("P603C", null);
				reg.agregar("P603C2", null);
				reg.agregar("P603C3", null);
				reg.agregar("P603C4", null);
				reg.agregar("P603C5", null);
				reg.agregar("P603C6", null);
				reg.agregar("P603C7", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				if("00".equals(item.getSubCodigo()))
					enaho01Service.eliminar603OtrosAll(hogar, item.getCodigo(), item.getSubCodigo(), "P603-"+item.getCodigo(),"P603",item.getCodigo()+item.getSubCodigo());
				enaho01Service.guardarCap603(reg);
			}

		});
				
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getTituloCapitulo(getActivity(), R.string.c_otros));
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c603_tit));
		contenedor.addView(ly603 = createQuestionSection(R.string.p603, gf603.component()));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		Date fecha = enaho01Service.findFecha602_612(getActivity(),hogar);		
		replaceText(ly603, Util.getListHashMap("$", DateUtil.getMesAnhoAnterior(fecha)));
		List<Cap603Entity> lista603 = enaho01Service.findCap603Entity(hogar,null);
		gf603.setValue(new OnItemSetValue(lista603) {
			@Override
			public String getEspecifique(Pregunta item) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P603", item.getCodigo()+item.getSubCodigo());
			}
		});
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return gf603.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf603.guardarSinValidar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "603", "1", this);
	}
	
	
	public void actualizarEspecifique() throws Exception {		
		gf603.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {
			@Override
			public String getEspecifique(Pregunta item) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P603", item.getCodigo()+item.getSubCodigo());
			}			
		});
	}
}
