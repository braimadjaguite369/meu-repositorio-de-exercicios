public class SLinkedList<T> {
    Nodo<T> head, tail;

    public SLinkedList() {
        head = null;
        tail = head;
    }

    public void addFirst(T element) {
        Nodo<T> newNodo = new Nodo<>(element);

        if (head == null) {
            head = newNodo;
            tail = newNodo;
            return;
        }
        newNodo.setNext(head);
        head = newNodo;
    }

    public void addLast(T element) {
        Nodo<T> newNodo = new Nodo<>(element);
        if (tail == null) {
            head = newNodo;
            tail = newNodo;
            return;
        }
        tail.setNext(newNodo);
        tail = newNodo;

    }

    public void remover(T element) {
        
        if (head == null) {
            return;
        }
        if (head.getElement().equals(element)) {
            if (head == tail) {
                head = null;
                tail = null;
            } else {
                head = head.getNext();
            }
            return;
        }
        Nodo<T> atual = head;
        while (atual.getNext() != null && atual.getNext().getElement().equals(element)) {
            atual = atual.getNext();
        }
        if (atual.getNext() != null) {
            if (atual.getNext() == tail) {
                tail = atual;
                tail.setNext(null);
            } else {
                atual.setNext(atual.getNext().getNext());
            }
            
        }
        

    }

}
