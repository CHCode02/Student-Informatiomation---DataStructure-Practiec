/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author nocry
 */
public interface StackInterface<T> {
    public T pop();
    public void push(T newEntry);
}
