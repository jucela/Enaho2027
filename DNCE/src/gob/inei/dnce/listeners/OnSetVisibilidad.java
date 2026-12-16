package gob.inei.dnce.listeners;

import gob.inei.dnce.interfaces.Pregunta;

/**
 * 
 * @author Rdelacruz
 *
 */
public interface OnSetVisibilidad {
	boolean setVisible(Pregunta item) throws Exception;
}
