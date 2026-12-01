package djaguite.collections.stack;

public interface StackADT<T> {
    public void push(T element);

    public T pop() throws EmptyCollectionException;

    public boolean isEmpty();

    public T peek() throws EmptyCollectionException;

    public int size();

    @Override
    public String toString();
}
