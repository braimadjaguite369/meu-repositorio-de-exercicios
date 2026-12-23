package djaguite.collections.heap;

import djaguite.collections.tree.ArrayBinaryTree;

public class ArrayHeap<T> extends ArrayBinaryTree<T> implements HeapADT<T> {

    public ArrayHeap(){
        super();
    }

    @Override
    public void addElement(T element) {
        if(size() == tree.length){
            expandCpacity();
        }
        tree[count] = element;
        count++;
        if(count > 1){
            heapifyAdd();
        }
    }
    private void heapifyAdd(){
        T temp;
        int next = count - 1;
        temp = tree[next];
        while ((next != 0) && (((Comparable<T>) temp).compareTo(tree[(next - 1)/2]) < 0)) { 
            tree[next] = tree[(next - 1)/2];
            next = (next - 1)/2;
        }
        tree[next] = temp;
    }

    private void expandCpacity(){
        @SuppressWarnings("unchecked")
        T[] copy = (T[])new Object[tree.length*2];

        for(int i = 0; i < tree.length; i++){
            copy[i] = tree[i];
        }
        tree = copy;
    }

    @Override
    public T removeMin() {
       if(!isEmpty()){
            throw new IllegalStateException("Arvore vazia.");
       }
       T minElement = tree[0];
       tree[0] = tree[count - 1];
       heapifyRemove();
       count--;
       return minElement;
    }

    @SuppressWarnings("rawtypes")
    private void heapifyRemove(){
        T temp;
        int node = 0;
        int left = 1;
        int right = 2;
        int next;
        if((tree[left] == null) && (tree[right] == null)){
            next = count;
        } else if (tree[left] == null) {
            next = right;
        } else if(tree[right] == null){
            next = left;
        } else if(((Comparable)tree[left]).compareTo(tree[right]) < 0){
            next = left;
        } else{
            next = right;
        }

        temp = tree[node];

        while (next < count && ((Comparable)tree[next]).compareTo(temp) < 0) { 
            tree[node] = tree[next];
            node = next;
            left = 2*node + 1;
            right = 2*(node + 1);
            if((tree[left] == null) && (tree[right] == null)){
            next = count;
             } else if (tree[left] == null) {
            next = right;
             } else if(tree[right] == null){
            next = left;
             } else if(((Comparable)tree[left]).compareTo(tree[right]) < 0){
            next = left;
             } else{
            next = right;
           }
        }
        tree[node] = temp;
    }

    @Override
    public T findMin() {
        if(!isEmpty()){
            throw new IllegalStateException("Arvore vazia.");
       }
       return  tree[0];
    }

}
