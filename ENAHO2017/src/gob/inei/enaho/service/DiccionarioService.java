package gob.inei.enaho.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import gob.inei.enaho.dao.DiccionarioDao;
import gob.inei.enaho.model.entity.DiccionarioItem;
import gob.inei.enaho.model.entity.DiccionarioSeccion;
import gob.inei.enaho.model.entity.DiccionarioTabla;
import gob.inei.enaho.model.entity.DiccionarioTipoTabla;
import gob.inei.enaho.model.entity.DiccionarioVariable;
import gob.inei.enaho.model.entity.ProductoEntity;

public class DiccionarioService extends AbstractService<DiccionarioDao> {
	
	public List<DiccionarioTipoTabla> findTipos() {
		return getDao().findTipos();
	}
	
	public List<DiccionarioTipoTabla> findTiposParaObservacionEntrevistas() {
		return getDao().findTiposParaObservacionEntrevistas();
	}
	
	public List<DiccionarioSeccion> findSeccionesParaObservacionEntrevistasNivel1() throws SQLException {
		return getDao().findSeccionesParaObservacionEntrevistasNivel1();
	}
	
	public List<DiccionarioItem> findItemsParaObservacionEntrevistas(Integer seccionid) throws SQLException {
		return getDao().findItemsParaObservacionEntrevistas(seccionid);
	}
	
	public boolean tieneItemsParaObservacionEntrevistas(Integer seccionid) throws SQLException {
		return getDao().tieneItemsParaObservacionEntrevistas(seccionid);
	}
	
	public List<DiccionarioSeccion> findSeccionesParaObservacionEntrevistasNivel2(Integer seccionPadreId) throws Exception {
		return findSeccionesParaObservacionEntrevistasNivel2(seccionPadreId,1,null);
	}
	
	private List<DiccionarioSeccion> findSeccionesParaObservacionEntrevistasNivel2(Integer seccionPadreId,int nivel, DiccionarioSeccion seccionNivel2) throws Exception {
		List<DiccionarioSeccion> lista1 = getDao().findSeccionesByPadre(seccionPadreId);
		List<DiccionarioSeccion> lista2 = new ArrayList<DiccionarioSeccion>();
		for(DiccionarioSeccion ds:lista1) {
//			if(ds.id==58) {
//				System.out.println("abc");
//			}
			if(nivel==1)
				seccionNivel2 = ds;
			List<DiccionarioSeccion> lista3 = findSeccionesParaObservacionEntrevistasNivel2(ds.id, nivel+1, seccionNivel2);
			boolean tieneItems = tieneItemsParaObservacionEntrevistas(ds.id);
			ds.setTieneItemsParaObservaciones(tieneItems);
			ds.setNivel(nivel);
			ds.seccionPadreNivel2 = seccionNivel2;
			if(ds.item_anterior==null && (tieneItems || ds.tieneRegla("NA") || ds.getNivel()==1)) {
				lista2.add(ds);
			}
			lista2.addAll(lista3);
		}
		return lista2;
	}
	
	public List<DiccionarioTabla> findTablas() {
		return getDao().findTablas();
	}
	
	public List<DiccionarioTabla> findTablasByTipo(String cod_tipo) {
		return getDao().findTablasByTipo(cod_tipo);
	}

	public List<DiccionarioVariable> findVariablesByTabla(String nombre) {
		return getDao().findVariablesByTabla(nombre);
	}

	public DiccionarioItem findDiccionarioItemById(String id) {
		return getDao().findDiccionarioItemById(id);
	}

	public String getNombreNoNullEnPadreBySeccionId(Integer id) throws SQLException {		
		return getDao().getNombreNoNullEnPadreBySeccionId(id);
	}

	public DiccionarioSeccion findDiccionarioSeccionById(String idSeccion) {
		return getDao().findDiccionarioSeccionById(idSeccion);
	}

	public List<DiccionarioItem> findDiccionarioItemsByIdItemPadre(Integer idItemPadre) {
		return getDao().findDiccionarioItemsByIdItemPadre(idItemPadre);
	}

	public boolean seccionTienePadreOAbuelo(Integer idSeccion, int idSeccionPadreOAbuelo) {		
		DiccionarioSeccion ds = getDao().findDiccionarioSeccionById(idSeccion+"");
		if(ds.seccion_padre==null)
			return false;
		if(ds.seccion_padre==idSeccionPadreOAbuelo)
			return true;
		else
			return seccionTienePadreOAbuelo(ds.seccion_padre,idSeccionPadreOAbuelo);
	}
	
	//SUPERVISION
//	public DiccionarioItem findItemParaObservacionEntrevistas(Integer item) throws SQLException {
//		return getDao().findItemParaObservacionEntrevistas(item);
//	}
	
	public DiccionarioItem findItemParaObservacionEntrevistas2(Integer item) throws SQLException {
		return getDao().findDiccionarioItem(item);
	}
	
	public ProductoEntity findProduct(String categoria,String codigo) throws SQLException {
		return getDao().findProduct(categoria, codigo);
	}
	
}
