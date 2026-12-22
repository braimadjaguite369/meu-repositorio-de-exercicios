package djaguite.collections.queue;

public class CircularArrayQueue<T> implements QueueADT<T> {
    private static final int DEFAULT_CAPACITY = 100;
    private T[] arrayQueue;
    private int front, rear;
    private int count;

    public CircularArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public CircularArrayQueue(int capacidade) {
        arrayQueue = (T[]) new Object[capacidade];
        front = 0;
        rear = 0;
        count = 0;
    }

    @Override
    public void enqueue(T element) {
        if (isFull()) {
            expandCpacity();
            while (arrayQueue[rear] != null) {
                rear++;
            }
       }
       arrayQueue[rear] = element;
       rear = (rear + 1) % arrayQueue.length;
       count++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            System.out.println("Não usei nenhum mecanismo para controlar este erro, mas os queue está vazia!!");
        }
        T tmp = arrayQueue[front];
        arrayQueue[front] = null;
        front = (front + 1) % arrayQueue.length;
        count--;
        return tmp;
    }

    @Override
    public T first() {
        if (isEmpty()) {
            System.out.println("Não usei nenhum mecanismo para controlar este erro, mas os queue está vazia!!");
        }
        return arrayQueue[front];
    }

    @Override
    public boolean isEmpty() {
        return front == rear;
    }

    /*A condição de estar ou não cheia poderia ser testada com: 
       int N = arrayQueue.length;
       int tam = (N - front + rear) % N;
       return tam == N - 1;
         
    */
    public boolean isFull(){
        return size() == (arrayQueue.length - 1);
    }

    @Override
    public int size() {
        return count;
    }

    public void expandCpacity() {
        @SuppressWarnings("unchecked")
        T[] copy = (T[]) new Object[arrayQueue.length * 2];
        for (int i = front; i < rear; i++) {
            copy[i] = arrayQueue[i];
        }
        arrayQueue = copy;
    }

    @Override
    public String toString() {
        String s = "[";
        
        for (int i = front; i < rear; i++) {
            s += " " + arrayQueue[i].toString();
            if (i != front) {
                s += ";";
            }
        }
        s += "]";
        return s;
    }
}
