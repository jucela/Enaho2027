package gob.inei.enaho.fragment.enaho01;

import java.util.Date;
import java.util.List;

import android.widget.LinearLayout;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.components.RadioGroupOtherField;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValueEspecifique;
import gob.inei.dnce.util.OnItemSetValue;
import gob.inei.dnce.util.OpcionesGridForm;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.input.radiogroup.RadioGroupOtherFieldInput;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.P606Dialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap606Entity;
import gob.inei.enaho.model.entity.ConglomeradoEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho2027.R;
import util.StringUtil;
import util.date.DateUtil;
import util.form.respuesta.RegistroImpl;

public class Cap606Fragment 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "606";
	private RegistroImpl rlt;

	GridFormComponent gf606;
	LinearLayout ly606;
	
	public SegmentacionService segmentacionService = AppContext.getServices().getSegmentacionService();
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	public RadioGroupOtherField tg01,tg02,tg03,tg04,tg05,tg06,tg07,tg08;
	public RadioGroupOtherFieldInput in01,in02,in03,in04,in05,in06,in07,in08;
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 606";
	}
	
	@SuppressWarnings("unused")
	@Override
	protected void buildFields() throws Exception {
		
		gf606 = new GridFormComponent(this, altoComponente, 600, P606Dialog.class);
		
		hogar = this.getActivityParent().getHogar();
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(this.getActivityParent(),hogar);
		ConglomeradoEntity c = segmentacionService.findConglomeradoEntity(hogar.getVivienda().getConglomerado().getCodigo());
		int mes = StringUtil.StringtoInt(c.mes);
		
		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL) {
			List<Cap606Entity> lista = enaho01Service.findCap606Entity2(hogar,null);
			boolean agrupada = false;
			for(Cap606Entity cap : lista) {
				if("02".equals(cap.p606n1) && cap.p606n.matches("(01|02)")) {
					agrupada = true;
					break;
				}
			}
			
			if(agrupada) {
				gf606.agregarTitulo("VERSION AGRUPADA");
				gf606.agregar("01","02", "¿PERIÓDICOS, REVISTAS Y LIBROS?");
				gf606.agregar("02","02", "¿ESPARCIMIENTO Y DIVERSIÓN, APORTACIONES O CUOTAS A CLUBES, ASOCIACIONES, ARTICULOS DEPORTIVOS, ETC.?");
				gf606.agregarTitulo("VERSION DESAGRUPADA");
			}
		}
							
		gf606.agregar("01","01", "¿Periódicos, revistas y libros?",new OpcionesGridForm().setBoton(crearBotonSondeo("606", "01")));
		gf606.agregar("02","01", "¿Esparcimiento y diversión (ir al cine, comprar CD's, juguetes, espectáculos deportivos, etc.)?",new OpcionesGridForm().setBoton(crearBotonSondeo("606", "02")));
		gf606.agregar("03","01", "¿Aportaciones o cuotas a clubes, asociaciones, etc.?");
		gf606.agregar("04","01", "¿Gastos en gimnasios (aeróbicos, artes marciales, pesas)?");		
		gf606.agregar("05","01", "¿USB?");
		gf606.agregar("06","01", "¿Artículos deportivos?",new OpcionesGridForm().setBoton(crearBotonSondeo("606", "06")));
		gf606.agregar("07","01", "¿Útiles de escritorio (cuadernos, papeles, etc.)?",new OpcionesGridForm().setBoton(crearBotonSondeo("606", "07")));
		
		if((Configuracion.nANHO==2021 && mes>=9) || Configuracion.nANHO>2021)
			gf606.agregar("09","01", "¿Streaming (Spotify, Apple Music, Netflix, Prime Video, HBO Max, Youtube Premiun, Disney+, etc.)?");
		
		gf606.agregarEspecifiqueSoloLectura("08","00","¿Otros gastos?                      ");
		
				
		
		gf606.setRequerido(true);
		gf606.setOmitible(false);
		
		gf606.setOnGuardar(new OnGuardarLimpiarPregunta() {
			@Override
			public List<Cap606Entity> onAntesGuardar() throws Exception {
				return enaho01Service.findCap606Entity(hogar);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				hogarService.guadarLogTiempo(rlt);
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {				
				if(item.isEspecifique()) {
					//enaho01Service.guardarOtrosHogar(hogar, "P606", item.getCodigo(), item.getEspecifique());
				}
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {
				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P606N", item.getCodigo());
				reg.agregar("P606N1", item.getSubCodigo());
				reg.agregar("P606", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				
				reg.agregar("P606A1", null);
				reg.agregar("P606A2", null);
				reg.agregar("P606A3", null);
				reg.agregar("P606A4", null);
				reg.agregar("P606A5", null);
				reg.agregar("P606A6", null);
				reg.agregar("P606A7", null);
				reg.agregar("P606A8", null);
				reg.agregar("P606_A1", null);
				reg.agregar("P606B", null);
				reg.agregar("P606C", null);
				reg.agregar("P606C2", null);
				reg.agregar("P606C3", null);
				reg.agregar("P606C4", null);
				reg.agregar("P606C5", null);
				reg.agregar("P606C6", null);
				reg.agregar("P606C7", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				if("00".equals(item.getSubCodigo()))
					enaho01Service.eliminar606OtrosAll(hogar, item.getCodigo(), item.getSubCodigo(), "P606-"+item.getCodigo(),"P606",item.getCodigo()+item.getSubCodigo());
				enaho01Service.guardarCap606(reg);
			}

		});
				
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c606_tit));
		contenedor.addView(ly606 = createQuestionSection(R.string.p606, gf606.component()));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		
		Date fecha = enaho01Service.findFecha602_612(getActivity(),hogar);		
		
		replaceText(ly606, Util.getListHashMap("$", DateUtil.getMesAnhoAnterior(fecha)));
		
		gf606.setValue(new OnItemSetValue(enaho01Service.findCap606Entity2(hogar,null)) {			
			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P606", it.getCodigo()+it.getSubCodigo());
			}
		});			
		
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return gf606.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf606.guardarSinValidar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "606", "1", this);
	}
	
	public void actualizarEspecifique() throws Exception {		
		gf606.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P606", it.getCodigo()+it.getSubCodigo());
			}
		});	
	}
	
}
