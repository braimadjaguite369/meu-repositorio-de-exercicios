package djaguite.collections.tree;

public class HeapNode<T> extends BinaryTreeNode<T>{
    HeapNode<T> parent;
    public BinaryTreeNode<T> getParent() {
        return parent;
    }
    public void setParent(HeapNode<T> parent) {
        this.parent = parent;
    }
    public HeapNode(T element) {
        super(element);
    }
    
    
}
