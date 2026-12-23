package djaguite.collections.stack;

public class LinkedStack<T> implements StackADT<T> {

    private int contador;
    private LinearNode<T> head;

    public LinkedStack() {
        contador = 0;
        head = null;
    }

    @Override
    public void push(T element) {
        LinearNode<T> newNode = new LinearNode<>(element);
        newNode.setNext(head);
        head = newNode;
        contador++;
    }

    @Override
    public T pop() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("stack vazia");
        }
        T resultado = head.getElement();
        head = head.getNext();
        contador--;
        return resultado;
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }

    @Override
    public T peek() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("stack vazia");
        }
        return head.getElement();
    }

    @Override
    public int size() {
        return contador;
    }

    @Override
    public String toString() {
        String s = "{";
        LinearNode<T> no = head;
        while (no != null) {
            s += no.getElement().toString();
            no = no.getNext();
        }
        s += "}";
        return s;
    }
}
