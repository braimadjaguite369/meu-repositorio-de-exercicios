package djaguite.collections.list;

import djaguite.collections.common.Iterator;
import djaguite.collections.exceptions.ConcurrentModificationException;
import djaguite.collections.exceptions.NoSuchElementException;

public class ArrayUnorderList<T> implements  UnorderListADT<T> {
    
    private static final int DEFAULT_CAPACITY = 10;
    private int contador;
    private T[] lista;
    private int modCount;

    public ArrayUnorderList() {
        this(DEFAULT_CAPACITY);
    }
    @SuppressWarnings("unchecked")
    public ArrayUnorderList(int capacity) {
        lista = (T[]) new Object[capacity];
        contador = 0;
        modCount = 0;
    }

    @Override
    public void addAfter(T element, T target) {
        for(int i = 0; i < contador; i++){
            if(lista[i].equals(target)){
                for(int j = contador; j > i+1; j--){
                    lista[j] = lista[j-1];
                }
                lista[i+1] = element;
                contador++;
                modCount++;
            }
        }
        
    }

    @Override 
    public void addToFront(T element) {
        for(int i = contador; i > 0; i--){
            lista[i] = lista[i-1];
        }
        lista[0] = element;
        contador++;
        modCount++;
        
    }
 
    @Override
    public void addToRear(T element) {
        lista[contador] = element;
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
    public T last() {
        if(contador > 0){
            return lista[contador-1];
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
         private final int expectedModCount = modCount;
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
            return lista[cursor++];
         }

        private void checkModifiation() {
            if(expectedModCount != modCount){
                throw new ConcurrentModificationException("Houve remoção/adição de um elemento");
            }
        }
    }

    @Override
    public T remove(T element) {
        for(int i = 0; i < contador; i++){
           if(lista[i].equals(element)){
                T removedElement = lista[i];
                for(int j = i; j < contador-1; j++){
                    lista[j] = lista[j+1];
                }
                lista[contador-1] = null;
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
            T firstElement = lista[0];
            for(int i = 0; i < contador -1; i++){
                lista[i] = lista[i+1];
            }
            lista[contador-1] = null;
            contador--;
            modCount++;
            return firstElement;
        }
        return null;
    }

    @Override
    public T removeLast() {
       if(contador > 0){
            T lastElement = lista[contador-1];
            lista[contador-1] = null;
            contador--;
            modCount++;
            return lastElement;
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
