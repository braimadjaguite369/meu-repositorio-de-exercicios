public class DLinkedList<T> {
    private DNodo<T> head, tail;
    private int size;

    public DLinkedList() {
        head = new DNodo<>();
        tail = new DNodo<>();
        tail.setPrev(head);
        head.setNext(tail);
        size = 0;
    }
    
    public void addFirst(T element) {
        DNodo<T> newNodo = new DNodo<>(element);
        newNodo.setPrev(head);
        newNodo.setNext(head.getNext());
        head.getNext().setPrev(newNodo);
        head.setNext(newNodo);
        size++;
    }

    public void addLast(T element) {
        DNodo<T> newNodo = new DNodo<>(element);
        newNodo.setNext(tail);
        newNodo.setPrev(tail.getPrev());
        tail.getPrev().setNext(newNodo);
        tail.setPrev(newNodo);
        size++;
    }
    
    public void remover(DNodo<T> no) {
        if (no == null || no == head || no == tail) {
            return;
        }
        no.getPrev().setNext(no.getNext());
        no.getNext().setPrev(no.getPrev());
        no.setNext(null);
        no.setPrev(null);
        size--;
    }
    

}
