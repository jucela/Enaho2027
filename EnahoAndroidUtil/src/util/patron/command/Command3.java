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
 * @param <C3>
 */
public interface Command3<C1, C2, C3> {
    void execute(C1 obj1, C2 obj2, C3 obj3) throws Exception;//Ejecución con 3 objetos
}
