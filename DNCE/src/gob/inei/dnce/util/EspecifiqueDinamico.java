package gob.inei.dnce.util;

import gob.inei.dnce.components.GridFormComponent.TipoOpciones;
import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.listeners.EspecifiqueDinamicoListener;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 
 * @author Rdelacruz
 * @since 16/11/2015
 */
public class EspecifiqueDinamico  {
	
	private final TipoOpciones tipoOpciones; 
	private List<? extends Item> itemsIniciales;//T1
	private final Map<String,Item> mapItemsIniciales;
	private final List<? extends Item> opciones;//T2
	private final EspecifiqueDinamicoListener especifiqueDinamicoListener;
	
	//<T1 extends Item, T2 extends Item>
	
	private boolean aceptarComasEnDescripcion;
	
	public EspecifiqueDinamico (
			TipoOpciones tipoOpciones, 
			List<? extends Item> opciones, 
			EspecifiqueDinamicoListener especifiqueDinamicoListener) {
		this.tipoOpciones = tipoOpciones;
		//this.itemsIniciales = itemsIniciales;
		this.opciones = opciones;
		this.especifiqueDinamicoListener = especifiqueDinamicoListener;		
		this.mapItemsIniciales = new HashMap<String, Item>();
		this.aceptarComasEnDescripcion = false;		
	}
	
	public Item getItemInicial(String codigo, String subcodigo) {
		return mapItemsIniciales.get(OnItemSetValue.getKey(codigo,subcodigo));
	}
	
	public EspecifiqueDinamico(EspecifiqueDinamicoListener onGenerarCodigo) {
		this(TipoOpciones.PICKER, null, onGenerarCodigo);
	}

	public EspecifiqueDinamico(List<? extends Item> opciones,EspecifiqueDinamicoListener onGenerarCodigo) {
		this(TipoOpciones.PICKER, opciones, onGenerarCodigo);
	}

	public TipoOpciones getTipoOpciones() {
		return tipoOpciones;
	}

	public List<? extends Item> getItemsIniciales(Pregunta itemPadre) throws Exception {
		if(itemsIniciales==null) {
			itemsIniciales = especifiqueDinamicoListener.onGetItemsIniciales(itemPadre);
			for(Item it : itemsIniciales) {
				mapItemsIniciales.put(OnItemSetValue.getKey(it.getCodigo(), it.getSubCodigo()), it);
			}
		}
		return itemsIniciales;
	}

	public List<? extends Item> getOpciones() {
		return opciones;
	}

	public EspecifiqueDinamicoListener getEspecifiqueDinamicoListener() {
		return especifiqueDinamicoListener;
	}

	public boolean tieneOpciones() {
		return opciones!=null && !opciones.isEmpty();
	}

	public boolean isAceptarComasEnDescripcion() {
		return aceptarComasEnDescripcion;
	}

	public EspecifiqueDinamico setAceptarComasEnDescripcion(boolean aceptarComasEnDescripcion) {
		this.aceptarComasEnDescripcion = aceptarComasEnDescripcion;
		return this;
	}

	public void onRespuestaRadioGroupCreado(RespuestaRadioGroup r) {
		especifiqueDinamicoListener.onRespuestaRadioGroupCreado(r);
	}
	
	
}
