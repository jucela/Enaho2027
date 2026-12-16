package gob.inei.dnce.listeners;

import gob.inei.dnce.interfaces.Item;
import gob.inei.dnce.interfaces.Pregunta;
import gob.inei.dnce.util.RespuestaRadioGroup;

import java.util.List;

/**
 * 
 * @author Rdelacruz
 *
 */
public interface EspecifiqueDinamicoListener {
	String onGenerarCodigo(int nfila, String codigoAnterior);
	List<? extends Item> onGetItemsIniciales(Pregunta itemPadre) throws Exception;
	void onRespuestaRadioGroupCreado(RespuestaRadioGroup r);
}
