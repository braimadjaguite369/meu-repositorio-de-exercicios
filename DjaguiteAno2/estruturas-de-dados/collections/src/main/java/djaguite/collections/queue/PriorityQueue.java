package djaguite.collections.queue;

import djaguite.collections.heap.ArrayHeap;

public class PriorityQueue<T> extends ArrayHeap<PriorityQueueNode<T>> {
    public PriorityQueue(){
        super();
    }
    public void addElement(T element, int priority){
        PriorityQueueNode<T> node = new PriorityQueueNode<>(element, priority);
        super.addElement(node);
    }
    public T removNext(){
        PriorityQueueNode<T> temp = (PriorityQueueNode<T>) super.removeMin();
        return temp.getElement();
    }
}
