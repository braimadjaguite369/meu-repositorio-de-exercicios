public class LinkedLists<T> {
    Nodo<T> heaNodo;

    public LinkedLists() {
        heaNodo = null;
    }

    public void adicionar(T elemento) {
        Nodo<T> newNodo = new Nodo<>(elemento);

        if (heaNodo == null) {
            heaNodo = newNodo;
            return;
        }
        Nodo<T> atual = heaNodo;
        while (atual.proximoNodo != null) {
            atual = atual.proximoNodo;
        }
        atual.setNodo(newNodo);
    }

    public T remover(T elemento) {
        
    }

    public void imprimir() {
        Nodo<T> atual = heaNodo;

        while (atual != null) {
            System.out.println(atual.elemento.toString());
            atual = atual.proximoNodo;
        }
    }
}

