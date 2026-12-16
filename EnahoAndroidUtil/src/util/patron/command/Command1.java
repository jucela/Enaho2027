/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package util.patron.command;

/**
 *
 * @author Rdelacruz
 * @param <C>
 */
public interface Command1<C> {
    void execute(C obj) throws Exception;//Ejecución con un objeto
}
