package djaguite.collections.tree;

public class BinaryTreeNode<T> {
    private T element;
    private BinaryTreeNode<T> left;
    private BinaryTreeNode<T> right;

    /**
     * Constructs a new BinaryTreeNode with the specified element.
     *
     * @param element the element to be stored in the node
     */
    public BinaryTreeNode(T element) {
        this.element = element;
        this.left = null;
        this.right = null;
    }
    /**
     * Returns the element stored in this node.
     * @return the element stored in this node
     */
    public T getElement() {
        return element;
    }
    /**
     * Sets the element stored in this node.
     * @param element the element to be stored in this node
     */
    public void setElement(T element) {
        this.element = element;
    }

    /**
     * Returns the left child of this node.
     * @return the left child of this node
     */
    public BinaryTreeNode<T> getLeft() {
        return left;
    }

    /**
     * Sets the left child of this node.
     * @param left the left child to be set
     */
    public void setLeft(BinaryTreeNode<T> left) {
        this.left = left;
    }

    /**
     * Returns the right child of this node.
     * @return the right child of this node
     */
    public BinaryTreeNode<T> getRight() {
        return right;
    }

    /**
     * Sets the right child of this node.
     * @param right the right child to be set
     */
    public void setRight(BinaryTreeNode<T> right) {
        this.right = right;
    }
    /**
     * Returns the number of children of non-null this node.
     * @return the number of children of non-null this node
     */
    public int numChildren(){
        int children = 0;
        if(left != null){
            children = 1 + left.numChildren();
        }
        if(right != null){
            children = children + 1 + right.numChildren();
        }
        return children;
    }
    
}
