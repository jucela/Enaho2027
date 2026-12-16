package gob.inei.dnce.listeners;

import gob.inei.dnce.interfaces.Pregunta;

/**
 * 
 * @author Rdelacruz
 *
 */
public interface OnSetValue {
	String getValue(Pregunta item) throws Exception;
	String getEspecifique(Pregunta item) throws Exception;
}
