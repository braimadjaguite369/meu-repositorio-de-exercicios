package djaguite.collections.stack;

public class ArrayStack<T> implements StackADT<T> {

    private static final int DEFAULT_CAPACITY = 100;
    private static final int FATOR_EXPANCAO = 2;
    private int topo;
    private T[] stack;

    public ArrayStack() {
        topo = 0;
        this(DEFAULT_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public ArrayStack(int capacidade) {
        if (capacidade <= 0) {
            System.out.println("Um array deve ter um tamanho positivo.");
            return;
        }
        topo = 0;
        stack = (T[]) new Object[capacidade];
    }
    @Override 
    public void push(T element) {
        if (size() == stack.length) {
            expandCapacity();
        }
        stack[topo++] = element;
    }
    @Override 
    public T pop() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("stack vazia");
        }
        T result = stack[--topo];
        stack[topo] = null;

        return result;
    }
    @Override 
    public boolean isEmpty() {
        return topo == 0;
    }
    @Override 
    public T peek() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("stack vazia");
        }
        return stack[topo - 1];
    }
    @Override 
    public int size() {
        return topo;
    }
    @Override 
    public String toString() {
        String s = "{";
        for (int i = 0; i < topo; i++) {
            s += stack[i].toString();
        }
        s += "}";
        return s;
    }

    @SuppressWarnings("unchecked")
    private void expandCapacity() {
        T[] stackTemporario = (T[]) new Object[size() * FATOR_EXPANCAO];
        for (int i = 0; i < topo; i++) {
            stackTemporario[i] = stack[i];
        }
        stack = stackTemporario;
    }
}
