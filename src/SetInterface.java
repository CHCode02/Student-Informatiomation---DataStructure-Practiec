
import java.util.Iterator;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author nocry
 */
public interface SetInterface<T extends Comparable<T>> {
    public boolean insert(T newEntry); //done
    public boolean remove(T targetEntry);
    public boolean contain(T targetEntry); //done
    public void clear();
    public int length();
    public int idGenerator();
    public T getEntry(T targetEntry) throws RecordNotFoundException;
    public T getEntry(int targetId) throws RecordNotFoundException;
    public void initializeIdGenerator(int counter,int idStart);
    
    public void union(SetInterface<T> set);
    public Iterator<T> getIterator();


//    public void removeAll(T removeSet);
//    public void difference();
//    public void subset(T set);
}
