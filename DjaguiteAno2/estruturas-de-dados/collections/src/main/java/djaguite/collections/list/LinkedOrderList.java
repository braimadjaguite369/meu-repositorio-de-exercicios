package djaguite.collections.list;

import djaguite.collections.common.Iterator;
import djaguite.collections.exceptions.ConcurrentModificationException;
import djaguite.collections.exceptions.ElementNotFound;
import djaguite.collections.exceptions.EmptyCollectionException;
import djaguite.collections.exceptions.NoSuchElementException;

public class LinkedOrderList<T extends Comparable<T>> implements OrderListADT<T> {
    private Node<T> head;
    private Node<T> tail;
    private int contador;
    private int modCount;

    public LinkedOrderList() {
        this.head = null;
        this.tail = null;
        this.contador = 0;
        this.modCount = 0;
    }

    @Override
    public void add(T element) {
        Node<T> newNodo = new Node<>(element);
        if(isEmpty()){
            head = newNodo;
            tail = newNodo;
        } else if(head.getElement().compareTo(element) > 0){
            newNodo.setNext(head);
            head = newNodo;
        } else{
            Node<T> current = head;
            while(current.getNext() != null && current.getNext().getElement().compareTo(element) < 0){
                current = current.getNext();
            }
            newNodo.setNext(current.getNext());
            current.setNext(newNodo);
            if(newNodo.getNext() == null){
                tail = newNodo;
            }
        }
        contador++;
        modCount++;
    }

    @Override
    public boolean contains(T target) {
        Node<T> current = head;
        while(current != null){
            if(current.getElement().equals(target)){
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    @Override
    public T first() {
        if(head != null){
            return head.getElement();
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
            private int expectedModCount = modCount;
            private Node<T> cursor = head;
            private Node<T> lastReturned = null;
            private boolean okRemove = false;
            
            @Override 
            public  boolean hasNext(){
                checkModification();
                return cursor != null;
            }
            @Override 
            public  T next() throws NoSuchElementException{
                if(!hasNext()){
                    throw new NoSuchElementException("Não existe mais elemento na lista.");
                }
                T resultElement = cursor.getElement();
                lastReturned = cursor;
                cursor = cursor.getNext();
                okRemove = true;
                return resultElement;
            }

            @Override 
            public void remove(){
                if(!okRemove){
                    throw new IllegalStateException("Só dá para fazer remove() por cada next()");
                }
                checkModification();
                if(lastReturned == head){
                    head = head.getNext();
                    if(head == null){
                        tail = null;
                    }
                } else{
                    Node<T> current = head;
                    while(current.getNext() != lastReturned){
                        current = current.getNext();
                    }
                    current.setNext(lastReturned.getNext());
                    if(lastReturned == tail){
                        tail = current;
                    }
                }
                lastReturned = null;
                modCount++;
                contador--;
                expectedModCount = modCount;
                okRemove = false;
            }

            private void checkModification(){
                if(expectedModCount != modCount){
                    throw new ConcurrentModificationException("Houve adição/remoção durante a iteração.");
                }
            }
    }

    @Override
    public T last() {
        if(tail != null){
            return tail.getElement();
        }
        return null;
    }

    @Override
    public T remove(T element) throws EmptyCollectionException, ElementNotFound {
        if(isEmpty()){
            throw new EmptyCollectionException("A lista está vazia.");
        }
        boolean found = false;
        Node<T> current = head;
        Node<T> previous = null;
        
        while(current != null && !found){
            if(current.getElement().equals(element)){
                found = true;
            } else{
                previous = current;
                current = current.getNext();
            }
        }
        if(!found){
            throw new ElementNotFound("Elemento não encontrado na lista.");
        } 
        if(size() == 1){
            head = null;
            tail = null;
        } else if(current == head){
            head = head.getNext();
        } else if(current == tail){
            tail = previous;
            tail.setNext(null);
        } else{
            previous.setNext(current.getNext());
        }
        contador--;
        modCount++;
        return current.getElement();
    }

    @Override
    public T removeFirst() {
        if(head == null){
            return null;
        }
        T removedElement = head.getElement();
        head = head.getNext();
        if(head == null){
            tail = null;
        }
        contador--;
        modCount++;
        return removedElement;
    }

    @Override
    public T removeLast() {
        if(tail == null){
            return null;
        }
        T removedElement = tail.getElement();
        if(head == tail){
            head = null;
            tail = null;
        } else{
            Node<T> current = head;
            while(current.getNext() != tail){
                current = current.getNext();
            }
            current.setNext(null);
            tail = current;
        }
        contador--;
        return removedElement;
    }

    @Override
    public int size() {
        return contador;
    }

}
