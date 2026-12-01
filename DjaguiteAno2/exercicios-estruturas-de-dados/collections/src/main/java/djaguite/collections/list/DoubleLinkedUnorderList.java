package djaguite.collections.list;

import djaguite.collections.common.Iterator;
import djaguite.collections.exceptions.NoSuchElementException;

public class DoubleLinkedUnorderList<T> implements UnorderListADT<T> {
    private DoubleNode<T> head;
    private DoubleNode<T> tail;
    private int contador;
    private int modCount;

    public DoubleLinkedUnorderList() {
        this.head = null;
        this.tail = null;
        this.contador = 0;
        this.modCount = 0;
    }
    @Override
    public void addAfter(T element, T target) {
       if(head == null){
            return;
       }
       DoubleNode<T> current = head;
       while(current != null && !current.getElement().equals(target)){
            current = current.getNext();
       }
         if(current != null){
            DoubleNode<T> newNode = new DoubleNode<>(element);
            newNode.setNext(current.getNext());
            newNode.setPrevious(current);
            if(current.getNext() != null){
                current.getNext().setPrevious(newNode);
            } else{
                tail = newNode;
            }
            current.setNext(newNode);
            contador++;
            modCount++;
         }
        
    }

    @Override
    public void addToFront(T element) {
        DoubleNode<T> newNode = new DoubleNode<>(element);
        if(head == null){
            head = newNode;
            tail = newNode;
        } else{
            newNode.setNext(head);
            head.setPrevious(newNode);
            head = newNode;
        }
        contador++;
        modCount++;
    }

    @Override
    public void addToRear(T element) {
        DoubleNode<T> newNode = new DoubleNode<>(element);
        if(tail == null){
            head = newNode;
            tail = newNode;
        } else{
            newNode.setPrevious(tail);
            tail.setNext(newNode);
            tail = newNode;
        }
        contador++;
        modCount++;
    }

    @Override
    public boolean contains(T target) {
        if(head == null){
            return false;
        }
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
    public T last() {
        if(tail != null){
            return tail.getElement();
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
        private int expectedModCoun = modCount;
        private boolean okRemove = false;
        private DoubleNode<T> cursor = head;
        private DoubleNode<T> lastReturned = null;
        @Override
        public boolean hasNext() {
           checkModification();
           return cursor != null;
        }
        @Override
        public T next() throws NoSuchElementException {
            if(!hasNext()){
                throw new NoSuchElementException("Não há mais elementos");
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
                throw new IllegalStateException("Só é possível um remove() por cada next()");
            }
            checkModification();
            DoubleNode<T> previous = lastReturned.getPrevious();
            DoubleNode<T> next = lastReturned.getNext();
            if(previous == null){
                head = next;
            } else{
                previous.setNext(next);
            }
            if(next == null){
                tail = previous;
            } else{
                next.setPrevious(previous);
            }
            okRemove = false;
            contador--;
            modCount++;
            expectedModCoun = modCount;
            lastReturned = null;
        }

        private void checkModification(){
            if(expectedModCoun != modCount){
                throw new java.util.ConcurrentModificationException("A estrutura da lista foi alterada externamente");
            }
        }
        
    }

    @Override
    public T remove(T element) {
        if(head == null){
            return null;
        }
        DoubleNode<T> current = head;
        while(current != null && !current.getElement().equals(element)){
            current = current.getNext();
        }
        if(current != null){
            if(current.getPrevious() != null){
                current.getPrevious().setNext(current.getNext());
            } else{
                head = current.getNext();
            }
            if(current.getNext() != null){
                current.getNext().setPrevious(current.getPrevious());
            } else{
                tail = current.getPrevious();
            }
            contador--;
            modCount++;
            return current.getElement();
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
        modCount++;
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
        modCount++;
        return removedElement;
    }

    @Override
    public int size() {
        return contador;
    }

}
