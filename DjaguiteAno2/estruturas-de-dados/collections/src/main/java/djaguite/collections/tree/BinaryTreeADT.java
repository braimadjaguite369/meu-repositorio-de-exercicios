package djaguite.collections.tree;

public interface BinaryTreeADT<T> extends Iterable<T> {
    /**
     * returns the root element of the tree
     * @return the root element of the tree
     */
    public T getRoot();

    /**
     * return true if the tree is empty, false otherwise
     * @return true if the tree is empty, false otherwise
     */
    public boolean isEmpty();
    /**
     * returns the number of nodes in the tree
     * @return the number of nodes in the tree
     */
    public int size();
    /** returns true if the tree contains the specified element, false otherwise
     * @param element the element to search for
     * @return true if the tree contains the specified element, false otherwise
     */
    public boolean contains(T element);
    /**
     * return a reference to the specified element if it is found in the tree, null otherwise
     * @param element the element to search for
     * @return a reference to the specified element if it is found in the tree, null otherwise
     */
    public T find(T element);
    /**
     * returns a string representation of the tree
     * @return a string representation of the tree
     */
    
    @Override
    public String toString();
}
