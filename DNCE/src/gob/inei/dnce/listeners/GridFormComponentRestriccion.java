package gob.inei.dnce.listeners;

import gob.inei.dnce.components.GridFormComponent.Valor;

/**
 * 
 * @author Rdelacruz
 *
 */
public interface GridFormComponentRestriccion
{
	String validar(String codigo, String subcodigo, Valor valor) throws Exception;
}
