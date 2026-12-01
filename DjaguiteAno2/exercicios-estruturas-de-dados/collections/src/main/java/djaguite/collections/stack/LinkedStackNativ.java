package djaguite.collections.stack;
import java.util.LinkedList;
import java.util.NoSuchElementException;

public class LinkedStackNativ<T> {

    private LinkedList<T> stack;

    public LinkedStackNativ() {
        stack = new LinkedList<>();
    }

    public void push(T element) {
        stack.addFirst(element);
    }

    public T pop() throws EmptyCollectionException, NoSuchElementException {
        if (isEmpty()) {
            throw new EmptyCollectionException("stack vazia");
        }

        return stack.removeFirst();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    public T peek() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("stack vazia");
        }

        return stack.getFirst();
    }

}
