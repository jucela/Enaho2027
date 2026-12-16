package gob.inei.dnce.listeners;

import gob.inei.dnce.interfaces.Pregunta;

/**
 * 
 * @author Rdelacruz
 *
 */
public interface OnSetValueEspecifique {
	String getEspecifique(Pregunta item) throws Exception;
}
