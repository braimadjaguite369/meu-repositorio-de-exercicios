/**
 * BinarySearchTreeADT defines the interface to a binary search tree collection.
 */
package djaguite.collections.tree;
interface BinarySearchTreeADT<T>  extends BinaryTreeADT<T> {
    
    /**
     * Adds the specified element to the tree in the appropriate position according to its natural order.
     * @param element
     */
    void addElement(T element);
    /**
     * Removes and returns the specified element from the tree.     
     * @param element element to be removed from the tree
     * @return the element removed from the tree
     */
    public T removeElement(T element); 
    /**
     * Removes and returns all occurrences of the specified element from the tree.
     * @param element element to be removed from the tree
     * @return the element removed from the tree
     */
    public T removeAllOccurrences(T element);
    /**
     * Removes and returns the smallest element from the tree.
     * @return the smallest element removed from the tree
     */
    public T removeMin();
    /**
     * Removes and returns the largest element from the tree.
     * @return the largest element removed from the tree
     */
    public T removeMax();
    /**
     * Returns a reference to the smallest element in the tree.
     * @return a reference to the smallest element in the tree
     */
    public T findMin();
    /**
     * Returns a reference to the largest element in the tree.
     * @return a reference to the largest element in the tree
     */
    public T findMax();

}
