package util.exception;

/**
 *
 * @author Rdelacruz
 */
public class ServiceException 
extends Exception
{
	private static final long serialVersionUID = 1L;

	public ServiceException(String mensaje) {
		super(mensaje);
	}
}
