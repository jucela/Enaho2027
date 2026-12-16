/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package util.patron.command;

/**
 *
 * @author Rdelacruz
 * @param <C1>
 * @param <C2>
 */
public interface Command2<C1, C2> {
    void execute(C1 obj1, C2 obj2) throws Exception;//Ejecución con 2 objetos
}
