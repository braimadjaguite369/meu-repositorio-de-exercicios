public class Nodo<T> {
     Nodo<T> proximoNodo;
    T elemento;

    public Nodo() {
        elemento = null;
        proximoNodo = null;
    }

    public Nodo(T elemento) {
        this.elemento = elemento;
        proximoNodo = null;
    }

    public T getElement() {
        return elemento;
    }

    public Nodo<T> getNext() {
        return proximoNodo;
    }

    public void setNext(Nodo<T> nodo) {
        proximoNodo = nodo;
    }
}
