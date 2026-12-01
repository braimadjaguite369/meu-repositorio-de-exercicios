package djaguite.collections.list;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

import djaguite.collections.common.Iterator;

public class ArrayOrderList<T extends Comparable<T>> implements OrderListADT<T> {
    private static final int DEFAULT_CAPACITY = 10;
    private int contador;
    private T[] lista;
    private int modCount;

    public ArrayOrderList() {
        this(DEFAULT_CAPACITY);
    }
    @SuppressWarnings("unchecked")
    public ArrayOrderList(int capacity) {
        lista = (T[]) new Comparable[capacity];
        contador = 0;
        modCount = 0;
    }

    @Override
    public void add(T element) {
       int i = 0;
        while (i < contador && lista[i].compareTo(element) <= 0) {
            i++;
        }
        for (int j = contador; j > i; j--) {
            lista[j] = lista[j - 1];
        }
        lista[i] = element;
        contador++;
        modCount++;
    }

    @Override
    public boolean contains(T target) {
        for(int i = 0; i < contador; i++){
            if(lista[i].equals(target)){
                return true;
            }
        }
        return false;
    }

    @Override
    public T first() {
        if(contador > 0){
            return lista[0];
        }
        return null;
    }

    @Override
    public boolean isEmpty() {
        return contador == 0;
    }

    @Override
    public Iterator<T> iterator() {
       return new BasicIterator();
    }

    private class BasicIterator implements Iterator<T>{
         private int cursor = 0;
         private int expectedModCount = modCount;
         private boolean okRemove = false;
         @Override
         public boolean hasNext() {
            checkModifiation();
            return cursor < size();
         }
         @Override
         public T next() throws NoSuchElementException {
            if(!hasNext()){
                throw new NoSuchElementException("Não existe mais elementos");
            }
            okRemove = true;
            return lista[cursor++];
         }
         @Override
         public void remove() {
            if(!okRemove){
                throw new IllegalStateException("Só dá para chamar o remove() uma vez por cada next()");
            }
            checkModifiation();
             
            for(int i = cursor - 1; i < size() - 1; i++){
                lista[i] = lista[i+1];
            }
            lista[size() - 1] = null;
            
            cursor--;
            contador--;
            modCount++;
            expectedModCount = modCount;
            okRemove = false;
         }

        private void checkModifiation(){
            if(expectedModCount != modCount){
                throw new ConcurrentModificationException("Houve remoção/adição de um elemento");
            }
        }
    }


    @Override
    public T last() {
        if(contador > 0){
            return lista[contador-1];
        }
        return null;
    }

    @Override
    public T remove(T element) {
        for(int i = 0; i < contador; i++){
            if(lista[i].equals(element)){
                T removedElement = lista[i];
                for(int j = i; j < contador - 1; j++){
                    lista[j] = lista[j + 1];
                }
                lista[contador - 1] = null;
                contador--;
                modCount++;
                return removedElement;
            }
        }
        return null;
    }

    @Override
    public T removeFirst() {
       if(contador > 0){
            T removedElement = lista[0];
            for(int i = 0; i < contador - 1; i++){
                lista[i] = lista[i + 1];
            }
            lista[contador - 1] = null;
            contador--;
            modCount++;
            return removedElement;
        }
        return null;
    }

    @Override
    public T removeLast() {
        if(contador > 0){
            T removedElement = lista[contador - 1];
            lista[contador - 1] = null;
            contador--;
            modCount++;
            return removedElement;
        }
        return null;
    }

    @Override
    public int size() {
        return contador;
    }

    @Override 
    public String toString() {
        String s = "[";
        for(int i = 0; i < contador; i++){
            s += lista[i];
            if(i < contador - 1){
                s += ", ";
            }
        }
        s += "]";
        return s;
    }

}
