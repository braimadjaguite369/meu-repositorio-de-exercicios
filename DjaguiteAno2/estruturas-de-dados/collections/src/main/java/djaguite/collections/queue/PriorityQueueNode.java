package djaguite.collections.queue;

public class PriorityQueueNode<T> implements Comparable<PriorityQueueNode<T>> {
    public static int nextorder = 0;
    private int order;
    private int priority;
    private T element;

    public PriorityQueueNode(T element, int priority){
        this.element = element;
        this.priority = priority;
        order = nextorder;
        nextorder++;
    }
    public T getElement(){
        return this.element;
    }
    public int getPriority(){
        return this.priority;
    }
    public int getOrder(){
        return this.order;
    }

    @Override
    public String toString(){
        String temp = (element.toString() + priority + order);
        return temp;
    }

    @Override
    public int compareTo(PriorityQueueNode<T> element){
        PriorityQueueNode<T> temp = element;
        int result = 0;
        if(this.priority > temp.getPriority()){
            result = 1;
        } else if(this.priority < temp.getPriority()){
            result = -1;
        } else if(this.order > temp.getOrder()){
            result = 1;
        } else{
            result = -1;
        }
        return result;
    }
}
