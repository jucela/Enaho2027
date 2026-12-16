/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package rmdl.util.tipodato;

/**
 *
 * @author Rdelacruz
 */
public class TipoDatoException 
extends Exception
{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public TipoDatoException(String mensaje) {
        super(mensaje);
    }
	
	public TipoDatoException(Throwable t) {
        super(t);
    }
	
}
