package djaguite.collections.queue;

public class LinearNode<T> {
    private LinearNode<T> next;
    private T element;

    public LinearNode(T newElement) {
        element = newElement;
        next = null;
    }
    
    public LinearNode<T> getNext() {
        return next;
    }

    public void setNext(LinearNode<T> node) {
        next = node;
    }

    public T getElement() {
        return element;
    }

    public void setElement(T newElement) {
        element = newElement;
    }

}
