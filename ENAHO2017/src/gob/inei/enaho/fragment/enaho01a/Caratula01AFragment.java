package gob.inei.enaho.fragment.enaho01a;

import gob.inei.dnce.components.ButtonComponent;
import gob.inei.enaho.background.Exportacion;
import gob.inei.enaho.context.AppContext;
import gob.inei.enaho.context.Configuracion;
import gob.inei.enaho.dnce.components.widgets.TableComponentEnaho1;
import gob.inei.enaho.fragment.AbstractCaratulaPersonaFragment;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.Cap200Entity;
import gob.inei.enaho.model.entity.ViviendaEntity;
import gob.inei.enaho.service.CopiaBDService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho2027.R;
import gob.inei.enaho2027.activity.CuestionarioFragmentActivity;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import android.view.ContextMenu;
import android.view.View;

public class Caratula01AFragment 
extends AbstractCaratulaPersonaFragment {	
	
	private Exportacion exporta;
	public List<String> archivosExportados = new ArrayList<String>();
	private List<ViviendaEntity> viviendas = new ArrayList<ViviendaEntity>();
	public Hogar hogar;
	
	private final Enaho01Service enaho01Service = AppContext.getServices().getEnaho01Service();
	//private final ViviendaService viviendaService = AppContext.getServices().getViviendaService();
	//private final HogarService hogarService = AppContext.getServices().getHogarService();
	private CopiaBDService copiaBDService = AppContext.getServices().getCopiaBDService();
	
		
	@Override
	public String getTitulo() {
		return "Cuestionario ENAHO.01A - PERSONAS CON MODULO 300, 400 O 500";
	}
	
	@Override
	protected void buildFields() throws Exception {
		super.buildFields();
		
		TableComponentEnaho1 tcMiembros = getTcMiembros();
		tcMiembros.headerTextSize(16);
		tcMiembros.addHeader(R.string.m_nro, 1f);
		tcMiembros.addHeader(R.string.m_nombres, 1f);
		tcMiembros.addHeader(R.string.m_apellidos, 1f);
		tcMiembros.addHeader(R.string.m_sexo, 1f);
		tcMiembros.addHeader(R.string.m_Edad_anhos, 1f);
		tcMiembros.addHeader(R.string.m_Edad_meses, 1f);
		
		btnExportar01a = new ButtonComponent(getActivity())
		.size(200, altoComponente)		
		;
		btnExportar01a.setText("Exportar 01A");
		btnExportar01a.setOnClickListener(new View.OnClickListener() {			
			@Override
			public void onClick(View v) {
				try {
					escribirEnTablet();
				} catch (Exception e) {
					getCuestionarioContext().manejarExcepcion(e);
				}
			}
		});

	}
	

	@Override
	protected void cargarTablaMiembros(Hogar hogar,	TableComponentEnaho1 tcMiembros) {
		List<Cap200Entity> lista = enaho01Service.findCap200EntityParaEnaho01A(hogar); 		
		tcMiembros.setData(lista, "p201_orden","getNombres","getApellidos","getSexo","p208a","p208b");
		
		copiaBDService.generarEnSDExterna(getActivity());
	}


	@Override
	protected void abrirMenu(ContextMenu menu, CuestionarioFragmentActivity a) {
		a.irMenuEnaho01A();
		a.fragmento=this;
		
	}
	
	private void escribirEnTablet() 
	{
		hogar = this.getActivityParent().getHogar();
		String ruta = Configuracion.RUTA_BASE + "backups/01Aparcial/";
		File directorio = new File(ruta);
		if (!directorio.exists()) {
			directorio.mkdirs();
		}
		String c = hogar.getVivienda().getConglomerado().getCodigo();
		String v = hogar.getVivienda().getCodigo();		
		archivosExportados.add(ruta+Configuracion.nANHO+"-"+c+"-"+v);
		ViviendaEntity vivienda = new ViviendaEntity();
		vivienda.conglome=c;
		vivienda.vivienda=v;
		vivienda.nrohogares=hogar.getVivienda().getNroHogares();
		viviendas.add(vivienda);
		exporta = new Exportacion(this.getActivity(), ruta, "Exportando información. ",archivosExportados,"01A");
		exporta.setViviendas(viviendas);
		exporta.execute();		
	}
	
}
