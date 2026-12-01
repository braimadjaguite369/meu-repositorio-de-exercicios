package djaguite.collections.stack;

public class LinearNode<T> {
    T element;
    private LinearNode<T> next;

    public LinearNode() {
        element = null;
        next = null;
    }

    public LinearNode(T newElelement) {
        element = newElelement;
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
