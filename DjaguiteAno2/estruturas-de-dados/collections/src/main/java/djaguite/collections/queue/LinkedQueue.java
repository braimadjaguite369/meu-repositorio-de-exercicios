package djaguite.collections.queue;

public class LinkedQueue<T> implements QueueADT<T> {
    public LinearNode<T> front, rear;
    private int contador;

    public LinkedQueue() {
        front = null;
        rear = null;
        contador = 0;
    }

    @Override
    public void enqueue(T element) {
        LinearNode<T> newNode = new LinearNode<>(element);
        if (isEmpty()) {
            front = newNode;
        } else {
            rear.setNext(newNode);
        }
        rear = newNode;
        contador++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            System.out.println("Não usei nenhum mecanismo para controlar este erro, mas os queue está vazia!!");
        }
        T tmp = front.getElement();
        front = front.getNext();
        contador--;
        if (size() == 0) {
            rear = null;
        }
        return tmp;
    }

    @Override
    public T first() {
        if (isEmpty()) {
            System.out.println("Não usei nenhum mecanismo para controlar este erro, mas os queue está vazia!!");
        }
        
        return front.getElement();
    }

    @Override
    public boolean isEmpty() {
       return contador == 0;
    }

    @Override
    public int size() {
        return contador;
    }

    @Override
    public String toString() {
        String s = "[";
        LinearNode<T> noAtual = front;
        while (noAtual != null) {
            s += " " + noAtual.getElement().toString();
            if (noAtual != front) {
                s += ";";
            }
            noAtual = noAtual.getNext();
        }
        s += "]";
        return s;
    }
}
