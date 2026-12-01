package djaguite.collections.list;

import djaguite.collections.common.Iterator;
import djaguite.collections.exceptions.ConcurrentModificationException;
import djaguite.collections.exceptions.NoSuchElementException;

public class DoubleLinkedOrderList<T extends Comparable<T>> implements OrderListADT<T> {
    private DoubleNode<T> head;
    private DoubleNode<T> tail;
    private int contador;
    private int modCount;

    public DoubleLinkedOrderList() {
        this.head = null;
        this.tail = null;
        this.contador = 0;
        this.modCount = 0;
    }
    @Override 
    public void add(T element) {
        DoubleNode<T> newNode = new DoubleNode<>(element);
        if(head == null){
            head = newNode;
            tail = newNode;
        } else if(head.getElement().compareTo(element) > 0){
            newNode.setNext(head);
            head.setPrevious(newNode);
            head = newNode;
        } else{
            DoubleNode<T> current = head;
            while(current.getNext() != null && current.getNext().getElement().compareTo(element) < 0){
                current = current.getNext();
            }
            newNode.setNext(current.getNext());
            newNode.setPrevious(current);
            if(current.getNext() != null){
                current.getNext().setPrevious(newNode);
            } else{
                tail = newNode;
            }
            current.setNext(newNode);
        }
        contador++;
        modCount++;
    }
    @Override
    public boolean contains(T target) {
        DoubleNode<T> current = head;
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
        return head == null;
    }
    @Override
    public Iterator<T> iterator() {
       return new BasicItertor();
    }
    
    private class BasicItertor implements Iterator<T>{
        private int expectedModCount = modCount;
        private boolean okRemove = false;
        private DoubleNode<T> cursor = head;
        private DoubleNode<T> lastReturned = null;
        @Override
        public boolean hasNext() {
            checkModification();
            return cursor != null;
        }
        @Override
        public T next() throws NoSuchElementException{
            if(!hasNext()){
                throw new NoSuchElementException("Não há mais elementos a retornar.");
            }
            T resultElement = cursor.getElement();
            lastReturned = cursor;
            cursor = cursor.getNext();
            okRemove = true;
            return resultElement;
        }

        private void checkModification(){
            if(expectedModCount != modCount){
                throw new ConcurrentModificationException("Houve uma modificação estrurtural externa da lista.");
            }
        }
        @Override
        public void remove() {
           if(!okRemove){
                throw new IllegalStateException("Só é permitido um remove() por ccada next()");
           }
           checkModification();
           if(lastReturned.getPrevious() == null){
                head = lastReturned.getNext();
           } else{
                lastReturned.getPrevious().setNext(lastReturned.getNext());
           }
           if(lastReturned.getNext() == null){
              tail = lastReturned.getPrevious();
           } else{
                lastReturned.getNext().setPrevious(lastReturned.getPrevious());
           }
           okRemove = false;
           lastReturned = null;
           modCount++;
           contador--;
           expectedModCount = modCount;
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
    public T remove(T element) {
        if(head == null){
            return null;
        }
        if(head.getElement().equals(element)){
            T removedElement = head.getElement();
            head = head.getNext();
            if(head != null){
                head.setPrevious(null);
            } else{
                tail = null;
            }
            contador--;
            modCount++;
            return removedElement;
        }
        DoubleNode<T> current = head;
        while(current.getNext() != null && !current.getNext().getElement().equals(element)){
            current = current.getNext();
        }
        if(current.getNext() != null){
            T removedElement = current.getNext().getElement();
            current.setNext(current.getNext().getNext());
            if(current.getNext() != null){
                current.getNext().setPrevious(current);
            } else{
                tail = current;
            }
            contador--;
            modCount++;
            return removedElement;
        }
        return null;
    }
    @Override
    public T removeFirst() {
        if(head == null){
            return null;
        }
        T removedElement = head.getElement();
        head = head.getNext();
        if(head != null){
            head.setPrevious(null);
        } else{
            tail = null;
        }
        contador--;
        return removedElement;
    }
    @Override
    public T removeLast() {
        
        if(tail == null){
            return null;
        }
        T removedElement = tail.getElement();
        tail = tail.getPrevious();
        if(tail != null){
            tail.setNext(null);
        } else{
            head = null;
        }
        contador--;
        return removedElement;
    }
    @Override
    public int size() {
        return contador;
    }



}
