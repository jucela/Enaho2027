package gob.inei.enaho.service;

import java.sql.SQLException;
import java.util.List;

import gob.inei.enaho.dao.SupervisionDao;
import gob.inei.enaho.model.domain.persona.Hogar;
import gob.inei.enaho.model.entity.DiccionarioItem;
import gob.inei.enaho.model.entity.SupervisionRevisionItemHogar;
import gob.inei.enaho.model.entity.SupervisionCap200;
import gob.inei.enaho.model.entity.SupervisionHogarAnexo601;
import gob.inei.enaho.model.entity.SupervisionHogarProducto;
import gob.inei.enaho.model.entity.SupervisionItemHogar;
import gob.inei.enaho.model.entity.SupervisionItemPersona;
import gob.inei.enaho.model.entity.SupervisionParametrosEvaluacionEntity;
import util.NumberUtil;
import util.StringUtil;
import util.form.respuesta.RegistroImpl;

public class SupervisionService 
extends AbstractService<SupervisionDao> {
	
	private DiccionarioService diccionarioService;  

	public void guardarItemHogar(RegistroImpl reg) throws SQLException {
		getDao().guardarItemHogar(reg);
	}
	
	public void guardarRevisionItemHogar(RegistroImpl reg) throws SQLException {
		getDao().guardarRevisionItemHogar(reg);
	}
	
	public void guardarItemPersona(RegistroImpl reg) throws SQLException {
		getDao().guardarItemPersona(reg);
	}
	
	public void guardarHogarProducto(RegistroImpl reg) throws SQLException {
		getDao().guardarHogarProducto(reg);
	}
	
	public void guardarHogarAnexo601(RegistroImpl reg) throws SQLException {
		getDao().guardarHogarAnexo601(reg);
	}
	
	public List<SupervisionCap200> findItemPersonasByHogar(Hogar hogar) {
		String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findItemPersonasByHogar(conglomerado, vivienda, h);
	}
	
	public SupervisionItemHogar findItemHogarByID(Hogar hogar, String item) {
		String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findItemHogarByID(conglomerado, vivienda, h, item);
	}
	
	public SupervisionRevisionItemHogar findRevisionItemHogarByID(Hogar hogar, String item) {
		String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findRevisionItemHogarByID(conglomerado, vivienda, h, item);
	}

	public boolean tienenItemsConErrorByHogarYSeccionSuperior(Hogar hogar, String seccion) throws SQLException {
		List<DiccionarioItem> lista = diccionarioService.findItemsParaObservacionEntrevistas(StringUtil.StringtoInteger(seccion));		
		String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().tienenItemsConErrorByHogarYSeccionSuperior(conglomerado, vivienda, h, lista);
	}
	
	public boolean tienenItemsByHogarYSeccionSuperior(Hogar hogar, String seccion) throws SQLException {
		List<DiccionarioItem> lista = diccionarioService.findItemsParaObservacionEntrevistas(StringUtil.StringtoInteger(seccion));		
		String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().tienenItemsByHogarYSeccionSuperior(conglomerado, vivienda, h, lista);
	}
	
	public boolean tienenItemsByPersonaYSeccionSuperior(Hogar hogar, String p201, String seccion) throws SQLException {
		List<DiccionarioItem> lista = diccionarioService.findItemsParaObservacionEntrevistas(StringUtil.StringtoInteger(seccion));		
		String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().tienenItemsByPersonaYSeccionSuperior(conglomerado, vivienda, h, p201, lista);
	}

	public DiccionarioService getDiccionarioService() {
		return diccionarioService;
	}

	public void setDiccionarioService(DiccionarioService diccionarioService) {
		this.diccionarioService = diccionarioService;
	}

	public String findSiguienteP201ByHogar(Hogar hogar) {		
		List<SupervisionCap200> lista = findItemPersonasByHogar(hogar);
		int n=0;
		for(SupervisionCap200 c : lista) {
			int p = StringUtil.StringtoInt(c.p201);
			if(p>n)
				n=p;
		}
		return NumberUtil.intToString(n+1, 2);
	}

	public String findSiguienteP201OrdenByHogar(Hogar hogar) {
		List<SupervisionCap200> lista = findItemPersonasByHogar(hogar);
		int n=0;
		for(SupervisionCap200 c : lista) {
			int p = StringUtil.StringtoInt(c.p201_orden);
			if(p>n)
				n=p;
		}
		return NumberUtil.intToString(n+1, 2);
	}

	public void guardarCap200(RegistroImpl reg) throws SQLException {
		getDao().guardarCap200(reg);
	}

	public SupervisionCap200 findCap200ByID(Hogar hogar, String p201) {
		return getDao().findCap200ByID(hogar,p201);
	}

	public SupervisionItemPersona findItemPersonaByID(Hogar hogar, String p201, String item) {
		return getDao().findItemPersonaByID(hogar,p201,item);
	}

	public SupervisionHogarProducto findItemHogarProductoByID(Hogar hogar, String categoria, String codigo) {
		return getDao().findItemHogarProductoByID(hogar,categoria,codigo);
	}
	
	public SupervisionHogarAnexo601 findItemHogarAnexo601ByID(Hogar hogar, String categoria, String codigo) {
		return getDao().findItemHogarAnexo601ByID(hogar,categoria,codigo);
	}
	
	public boolean tienenItemsHogarProductoByHogar(Hogar hogar) throws SQLException {
		return getDao().tienenItemsHogarProductoByHogar(hogar);
	}

	public Integer tienenItemsConErrorByProductoOAnexo601HogarCategoria(Hogar hogar, String item) throws SQLException {
		DiccionarioItem it = diccionarioService.findDiccionarioItemById(item);
		String categoria = NumberUtil.intToString(it.orden,2);
		return getDao().tienenItemsConErrorByProductoOAnexo601HogarCategoria(hogar,categoria);
	}

	public List<SupervisionParametrosEvaluacionEntity> findSupervisionParametrosEvaluacionByItem_Opcion(String codigo,
			String opcion) {
		return getDao().findSupervisionParametrosEvaluacionByItem_Opcion(codigo,opcion);
	}

	public List<SupervisionParametrosEvaluacionEntity> findSupervisionParametrosEvaluacionBySeccion_Opcion(String codigo,
			String opcion) {
		return getDao().findSupervisionParametrosEvaluacionBySeccion_Opcion(codigo,opcion);
	}

	public List<SupervisionHogarAnexo601> findSupervisionHogarAnexo601ByHogarCategoriaProducto(
			Hogar hogar,
			String categoria) {
		String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
		String vivienda = hogar.getVivienda().getCodigo();
		String h = hogar.getCodigoString();
		return getDao().findSupervisionHogarAnexo601ByHogarCategoriaProducto(conglomerado, vivienda, h, categoria);
	}
	
    /**SUPERVISION*/
/*    public List<SupervisionItemHogar> findDataSupervision(String conglomerado, String vivienda, String hogar) {
        //String conglomerado = hogar.getVivienda().getConglomerado().getCodigo();
        //String vivienda     = hogar.getVivienda().getCodigo();
        //String hogarx       = hogar.getCodigoString();
        return getDao().findDataSupervision(conglomerado,vivienda,hogar);
    }*/
    
    
    public SupervisionItemHogar findItemHogarByID2(String conglomerado,String vivienda,String hogar, String item) {
        return getDao().findItemHogarByID(conglomerado, vivienda, hogar, item);
    }
    
    public List<SupervisionItemHogar> getData(String conglomerado,String vivienda,String hogar) {
        return getDao().getDataObservaciones(conglomerado, vivienda, hogar);
    }
    
    public List<SupervisionHogarProducto> getDataProducto(String conglomerado,String vivienda,String hogar) {
        return getDao().getDataObservacionesProducto(conglomerado, vivienda, hogar);
    }
    
    public List<SupervisionHogarAnexo601> getDataProducto601Anexo(String conglomerado,String vivienda,String hogar) {
        return getDao().getDataObservacionesProducto601(conglomerado, vivienda, hogar);
    }
    
    public List<SupervisionItemPersona> getDataPersona(String conglomerado,String vivienda,String hogar) {
        return getDao().getDataObservacionesPersona(conglomerado, vivienda, hogar);
    }
	
}
