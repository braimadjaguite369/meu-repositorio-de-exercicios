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

    public void setNodo(Nodo<T> nodo) {
        proximoNodo = nodo;
    }
    
    public Nodo<T> getNodo() {
        return proximoNodo;
    }
}