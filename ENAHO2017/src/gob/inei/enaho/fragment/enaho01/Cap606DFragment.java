package gob.inei.enaho.fragment.enaho01;

import java.util.Date;
import java.util.List;

import android.widget.LinearLayout;
import gob.inei.dnce.components.GridFormComponent;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.OnGuardarLimpiarPregunta;
import gob.inei.dnce.listeners.OnSetValueEspecifique;
import gob.inei.dnce.util.OnItemSetValue;
import gob.inei.dnce.util.Util;
import gob.inei.enaho.common.EnahoUtil;
import gob.inei.enaho.common.TipoCuestionario;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.fragment.Enaho01Fragment;
import gob.inei.enaho.fragment.enaho01.dialog.P606DDialog;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap606DEntity;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho2027.R;
import util.date.DateUtil;
import util.form.respuesta.RegistroImpl;

public class Cap606DFragment 
extends Enaho01Fragment {
	
	private static final String FRAGMENTO = "606D";
	private RegistroImpl rlt;

	GridFormComponent gf606d;
	LinearLayout ly606d;
	
	public HogarService hogarService = AppContext.getServices().getHogarService();
	public Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	public Hogar hogar;
	
	@Override
	public String getTitulo() {
		return super.getTitulo()+" - CAPITULO 606D";
	}
	
	@Override
	protected void buildFields() throws Exception {
		hogar = this.getActivityParent().getHogar();
//		boolean reducir = EnahoUtil.aplicarCuestionarioReducido(this.getActivityParent(),hogar);
		
		gf606d = new GridFormComponent(this, altoComponente, 600, P606DDialog.class);
		TipoCuestionario t = EnahoUtil.aplicarCuestionario(this.getActivityParent(),hogar);
		if(t==TipoCuestionario.COVID19_REDUCIDO_MAR_JUL) {
			List<Cap606DEntity> lista = enaho01Service.findCap606DEntity2(hogar,null);
			boolean agrupada = false;
			for(Cap606DEntity c : lista) {
				if("02".equals(c.p606dn1) && c.p606dn.matches("(01|02)")) {
					agrupada = true;
					break;
				}
			}
			
			if(agrupada) {
				gf606d.agregarTitulo("VERSION AGRUPADA");
				gf606d.agregar("01","02", "¿ARTÍCULOS PERSONALES (Jabón de tocador, champú, pasta de dientes, colonias,etc.)?");
				gf606d.agregar("02","02", "SERVICIOS DE CUIDADO PERSONAL (Corte de cabello, baños públicos, lustrado de calzado, etc.)");

				gf606d.agregarTitulo("VERSION DESAGRUPADA");
			}
		}
		
		gf606d.agregarTitulo("ARTÍCULOS PERSONALES");
		gf606d.agregar("01","01", "¿Jabón de tocador?");
		gf606d.agregar("02","01", "¿Champú y reacondicionador?");
		gf606d.agregar("03","01", "¿Pasta de dientes");		
		gf606d.agregar("04","01", "¿Desodorante?");		
		gf606d.agregar("05","01", "¿Toallas higiénicas?");		
		gf606d.agregar("06","01", "¿Colonia (para hombre y/o mujer)?");		
		gf606d.agregar("07","01", "¿Lápiz labial?");		
		gf606d.agregar("08","01", "¿Artículos de tocador para bebés (jabón de tocador, champú, aceite, colonia, etc.)?");		
		gf606d.agregarEspecifiqueSoloLectura("09","00","¿Otros (crema para manos, máquina de afeitar, polvos faciales, rimel, tinte para cabello, peine, esmalte para uñas, etc.)?");
		
		gf606d.agregarTitulo("SERVICIOS DE CUIDADO PERSONAL");
		gf606d.agregar("10","01", "¿Corte de cabello?");
		gf606d.agregarEspecifiqueSoloLectura("11","00", "¿Otros servicios (baños públicos, ondulación, lustrada de calzado, etc.)?");
		
		gf606d.setRequerido(true);
		gf606d.setOmitible(false);
		
		gf606d.setOnGuardar(new OnGuardarLimpiarPregunta() {
			
			@Override
			public List<Cap606DEntity> onAntesGuardar() throws Exception {
				return enaho01Service.findCap606DEntity(hogar);
			}
			
			@Override
			public void onDespuesGuardar() throws Exception {
				hogarService.guadarLogTiempo(rlt);
			}
			
			@Override
			public void onGuardar(Pregunta item) throws Exception {				
				if(item.isEspecifique()) {
					//enaho01Service.guardarOtrosHogar(hogar, "P606D", item.getCodigo(), item.getEspecifique());
				}
			}
			
			@Override
			public void onLimpiar(Pregunta item) throws Exception {
				
				RegistroImpl reg = new RegistroImpl();
				reg.agregar("CONGLOME", hogar.getVivienda().getConglomerado().getCodigo());
				reg.agregar("VIVIENDA", hogar.getVivienda().getCodigo());
				reg.agregar("HOGAR", hogar.getCodigoString());
				reg.agregar("P606DN", item.getCodigo());
				reg.agregar("P606DN1", item.getSubCodigo());
				reg.agregar("P606D", item.isRelevante() ? item.getRespuesta().getValor() : "2");
				
				reg.agregar("P606E1", null);
				reg.agregar("P606E2", null);
				reg.agregar("P606E3", null);
				reg.agregar("P606E4", null);
				reg.agregar("P606E5", null);
				reg.agregar("P606E6", null);
				reg.agregar("P606E7", null);
				reg.agregar("P606E8", null);
				reg.agregar("P606_E1", null);
				reg.agregar("P606F", null);
				reg.agregar("P606G", null);
				reg.agregar("P606G2", null);
				reg.agregar("P606G3", null);
				reg.agregar("P606G4", null);
				reg.agregar("P606G5", null);
				reg.agregar("P606G6", null);
				reg.agregar("P606G7", null);
				
				reg.agregar("COMPLETO", item.getRespuesta().isMissing() ? null:"1");
				if("00".equals(item.getSubCodigo()))
					enaho01Service.eliminar606DOtrosAll(hogar, item.getCodigo(), item.getSubCodigo(), "P606D-"+item.getCodigo(),"P606D",item.getCodigo()+item.getSubCodigo());
				enaho01Service.guardarCap606D(reg);
			}
		});
				
	}
	
	
	@Override
	protected void addComponents(LinearLayout contenedor) {
		contenedor.addView(EnahoUtil.getSubTituloCapitulo(getActivity(), R.string.c606d_tit));
		contenedor.addView(ly606d = createQuestionSection(R.string.p606d, gf606d.component()));
	}

	@Override
	public void cargarDatosOrThrow() throws Exception {
		rlt = hogarService.guardarLogTiempo(getActivityParent().getHogar(),null,null,FRAGMENTO);
		hogar = this.getActivityParent().getHogar();
		
		Date fecha = enaho01Service.findFecha602_612(getActivity(),hogar);		
		
		replaceText(ly606d, Util.getListHashMap("$", DateUtil.getMesAnhoAnterior(fecha)));
		
		gf606d.setValue(new OnItemSetValue(enaho01Service.findCap606DEntity2(hogar,null)) {			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P606D", it.getCodigo()+it.getSubCodigo());
			}
		});			
		
	}

	@Override
	public boolean grabarOrThrow() throws Exception {		
		return gf606d.guardar();
	}
	
	@Override
	public boolean grabarSinValidar() throws Exception {
		return gf606d.guardarSinValidar();
	}

	@Override
	public void abrirObservaciones() {
		getActivityParent().abrirObservacionesEnaho01(hogar, "606D", "1", this);
	}
	
	public void actualizarEspecifique() throws Exception {		
		gf606d.setValueEspecifiqueSoloLectura(new OnSetValueEspecifique() {			
			@Override
			public String getEspecifique(Pregunta it) throws Exception {
				return enaho01Service.findDescripcionOtrosHogarById(hogar, "P606D", it.getCodigo()+it.getSubCodigo());
			}
		});	
	}
	
}
