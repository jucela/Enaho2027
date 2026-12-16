package util.patron.factory;

/**
*
* @author Ramón De la Cruz Lázaro
 * @param <T>
*/
public interface FactoryBean<T> {

    public T getInstance() throws Exception;
    
}