package djaguite.collections.tree;

import djaguite.collections.common.Iterator;

interface Iterable<T> {
     /**
     * performs an inorder traversal of the tree and returns a string representation of the elements in the tree
     * @return a string representation of the elements in the tree
     */
    public Iterator<T> iteratorInOrder();
    /**
     * performs a preorder traversal of the tree and returns an iterator over the elements in the tree
     * @return an iterator over the elements in the tree
     */
    public Iterator<T> iteratorPreOrder();
    /**
     * performs a postorder traversal of the tree and returns an iterator over the elements in the tree
     * @return an iterator over the elements in the tree
     */
    public Iterator<T> iteratorPostOrder();
    /**
     * performs a level order traversal of the tree and returns an iterator over the elements in the tree
     * @return an iterator over the elements in the tree
     */
    public Iterator<T> iteratorLevelOrder();
}
