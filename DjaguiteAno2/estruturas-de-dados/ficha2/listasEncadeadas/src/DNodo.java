public class DNodo<T> {
    DNodo<T> next, prev;
    T elemento;

    public DNodo() {
        elemento = null;
        next = null;
        prev = null;
    }

    public DNodo(T newElemt) {
        this.elemento = newElemt;
        next = null;
        prev = null;
    }

    public T getElement(){
        return elemento;
    }
    public DNodo<T> getPrev() {
        return prev;
    }

    public DNodo<T> getNext() {
        return next;
    }

    public void setElement(T newElement) {
        elemento = newElement;
    }
    public void setPrev(DNodo<T> nodo) {
        prev = nodo;
    }

    public void setNext(DNodo<T> nodo) {
        next = nodo;
    }
}
