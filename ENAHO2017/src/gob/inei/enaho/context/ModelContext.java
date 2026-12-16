package gob.inei.enaho.context;


import gob.inei.enaho.dao.ConfiguracionDao;
import gob.inei.enaho.dao.DiccionarioDao;
import gob.inei.enaho.dao.Enaho01ADao;
import gob.inei.enaho.dao.Enaho01BDao;
import gob.inei.enaho.dao.Enaho01Dao;
import gob.inei.enaho.dao.Enaho02Dao;
import gob.inei.enaho.dao.Enaho04Dao;
import gob.inei.enaho.dao.HogarDao;
import gob.inei.enaho.dao.MarcoDAO;
import gob.inei.enaho.dao.MyDatabaseHelper;
import gob.inei.enaho.dao.MyDatabaseHelperReentrevista;
import gob.inei.enaho.dao.MyDatabaseHelperSupervision;
import gob.inei.enaho.dao.ParameterDAO;
import gob.inei.enaho.dao.PersonalDao;
import gob.inei.enaho.dao.SegmentacionDAO;
import gob.inei.enaho.dao.SupervisionDao;
import gob.inei.enaho.dao.UbigeoDAO;
import gob.inei.enaho.dao.UsuarioDAO;
import gob.inei.enaho.dao.ViviendaDao;
import gob.inei.enaho.model.domain.proceso.operacion_campo.SubsistemaSistemaEntrevistas;
import gob.inei.enaho.model.entity.DiccionarioActividad;
import gob.inei.enaho.service.ConfiguracionService;
import gob.inei.enaho.service.CopiaBDService;
import gob.inei.enaho.service.DiccionarioService;
import gob.inei.enaho.service.Enaho01AService;
import gob.inei.enaho.service.Enaho01BService;
import gob.inei.enaho.service.Enaho01Service;
import gob.inei.enaho.service.Enaho02Service;
import gob.inei.enaho.service.Enaho04Service;
import gob.inei.enaho.service.EnahoWebService;
import gob.inei.enaho.service.HogarService;
import gob.inei.enaho.service.MarcoService;
import gob.inei.enaho.service.ParameterService;
import gob.inei.enaho.service.PersonalService;
import gob.inei.enaho.service.SegmentacionService;
import gob.inei.enaho.service.SupervisionService;
import gob.inei.enaho.service.UbigeoService;
import gob.inei.enaho.service.UsuarioService;
import gob.inei.enaho.service.ViviendaService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import util.android.sqlite.SQLiteUtil;
import util.patron.command.Command1;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

public class ModelContext {

	
	private MyDatabaseHelper openHelper;
	
	private final ParameterService parameterService = new ParameterService();  
	private final HogarService hogarService = new HogarService();  
	private final MarcoService marcoService = new MarcoService();  
	private final SegmentacionService segmentacionService = new SegmentacionService();  
	private final UbigeoService ubigeoService = new UbigeoService();  
	private final UsuarioService usuarioService = new UsuarioService();  
	private final ViviendaService viviendaService = new ViviendaService();  
	private final PersonalService personalService = new PersonalService();  
	private final Enaho01Service enaho01Service = new Enaho01Service();  
	private final Enaho01AService enaho01AService = new Enaho01AService();  
	private final Enaho01BService enaho01BService = new Enaho01BService();  
	private final Enaho02Service enaho02Service = new Enaho02Service();  
	private final Enaho04Service enaho04Service = new Enaho04Service();
	
	private final EnahoWebService enahoWebService = new EnahoWebService();
	private final CopiaBDService copiaBDService = new CopiaBDService();
	
	private final ConfiguracionService configuracionService = new ConfiguracionService();
	
	private final DiccionarioService diccionarioService = new DiccionarioService();
	private final SupervisionService supervisionService = new SupervisionService();
	
	private List<DiccionarioActividad> diccionarioOcupacion = new ArrayList<DiccionarioActividad>();
	

	public ModelContext() {		
		
	}
	
	@SuppressWarnings("unused")
	private void temp() {
		try {
			SQLiteUtil.executeTransaccion(openHelper, new Command1<SQLiteDatabase>() {			
				@Override
				public void execute(SQLiteDatabase db) throws Exception {
					openHelper.onUpgrade(db, 1, 1);
				}
			});
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void inicializar(SubsistemaSistemaEntrevistas tipo) {
		Context ctx = Aplicacion.getAplicacion();
		switch(tipo) {
		case CAMPO:
			openHelper = new MyDatabaseHelper(ctx);
			break;
		case REENTREVISTA:
			openHelper = new MyDatabaseHelperReentrevista(ctx);
			break;
		case SUPERVISION:
			openHelper = new MyDatabaseHelperSupervision(ctx);
			break;
		}
		
		//temp();
		
		HogarDao hogarDao = new HogarDao(openHelper);
		hogarService.setDao(hogarDao);		
		hogarService.setViviendaService(viviendaService);
		hogarService.setSegmentacionService(segmentacionService);
		hogarService.setEnaho01Service(enaho01Service);
		hogarService.setCopiaBDService(copiaBDService);
		
		marcoService.setDao(new MarcoDAO(openHelper));
		parameterService.setDao(new ParameterDAO(openHelper));
		
		segmentacionService.setDao(new SegmentacionDAO(openHelper));
		
		ubigeoService.setDao(new UbigeoDAO(openHelper));
		usuarioService.setDao(new UsuarioDAO(openHelper));
		
		viviendaService.setDao(new ViviendaDao(openHelper).setHogarDao(hogarDao));
		viviendaService.setMarcoService(marcoService);
		viviendaService.setHogarService(hogarService);
		viviendaService.setEnaho01Service(enaho01Service);
		viviendaService.setEnaho01AService(enaho01AService);
		viviendaService.setSegmentacionService(segmentacionService);
		viviendaService.setCopiaBDService(copiaBDService);
		
		personalService.setDao(new PersonalDao(openHelper));
		
		enaho01Service.setDao(new Enaho01Dao(openHelper,hogarService.getDao()));
		enaho01Service.setHogarService(hogarService);
		enaho01Service.setSegmentacionService(segmentacionService);
		enaho01Service.setViviendaService(viviendaService);
		enaho01Service.setEnaho01AService(enaho01AService);
		
		enaho01AService.setDao(new Enaho01ADao(openHelper,hogarService.getDao()));
		enaho01AService.setEnaho01Service(enaho01Service);
		enaho01AService.setSegmentacionService(segmentacionService);
		
		enaho01BService.setDao(new Enaho01BDao(openHelper,hogarService.getDao()));
		
		enaho02Service.setDao(new Enaho02Dao(openHelper,hogarService.getDao()));
		
		enaho04Service.setDao(new Enaho04Dao(openHelper,hogarService.getDao()));
		
		
		//setDiccionarioOcupacion(enaho01AService.findDiccionarioOcupacion());
		
		enahoWebService.setViviendaService(viviendaService);
		enahoWebService.setConfiguracionService(configuracionService);
				
		configuracionService.setDao(new ConfiguracionDao(openHelper));
		
		diccionarioService.setDao(new DiccionarioDao(openHelper));
		
		supervisionService.setDao(new SupervisionDao(openHelper,hogarDao));
		supervisionService.setDiccionarioService(diccionarioService);
		
	}

	public ViviendaService getViviendaService() {
		return viviendaService;
	}

	public HogarService getHogarService() {
		return hogarService;
	}
			
	public MyDatabaseHelper getOpenHelper() {
		return openHelper;
	}

//	public void setOpenHelper(MyDatabaseHelper openHelper) {
//		this.openHelper = openHelper;
//	}


	public MarcoService getMarcoService() {
		return marcoService;
	}

	public ParameterService getParameterService() {
		return parameterService;
	}

	public SegmentacionService getSegmentacionService() {
		return segmentacionService;
	}

	public UbigeoService getUbigeoService() {
		return ubigeoService;
	}

	public UsuarioService getUsuarioService() {
		return usuarioService;
	}

	public PersonalService getPersonalService() {
		return personalService;
	}

	public Enaho01Service getEnaho01Service() {
		return enaho01Service;
	}

	public Enaho01AService getEnaho01AService() {
		return enaho01AService;
	}

	public Enaho02Service getEnaho02Service() {
		return enaho02Service;
	}

	public Enaho04Service getEnaho04Service() {
		return enaho04Service;
	}

	public Enaho01BService getEnaho01BService() {
		return enaho01BService;
	}

	public List<DiccionarioActividad> getDiccionarioOcupacion() {
		return diccionarioOcupacion;
	}

	public void setDiccionarioOcupacion(List<DiccionarioActividad> diccionarioOcupacion) {
		this.diccionarioOcupacion = diccionarioOcupacion;
	}

	public EnahoWebService getEnahoWebService() {
		return enahoWebService;
	}

	public CopiaBDService getCopiaBDService() {
		return copiaBDService;
	}

	public ConfiguracionService getConfiguracionService() {
		return configuracionService;
	}

	public DiccionarioService getDiccionarioService() {
		return diccionarioService;
	}
	
	public SupervisionService getSupervisionService() {
		return supervisionService;
	}
}
