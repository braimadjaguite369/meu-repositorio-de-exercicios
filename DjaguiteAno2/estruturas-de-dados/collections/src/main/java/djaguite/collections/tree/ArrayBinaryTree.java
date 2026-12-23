package djaguite.collections.tree;

import djaguite.collections.common.Iterator;
import djaguite.collections.list.*;

public class ArrayBinaryTree<T> implements BinaryTreeADT<T> {
    protected T[] tree;
    protected int count;
    private static final int CAPACITY = 100;
    
    @SuppressWarnings("unchecked")
    public ArrayBinaryTree() {
        tree = (T[]) new Object[CAPACITY];
        count = 0;
    }
    @SuppressWarnings("unchecked")
    public ArrayBinaryTree(T element) {
        tree = (T[]) new Object[CAPACITY];
        tree[0] = element;
        count = 1;
    }
    @Override
    public T getRoot() throws IllegalStateException {
        if (isEmpty()) {
            throw new IllegalStateException("The tree is empty.");
        }
        return tree[0];
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean contains(T element) {
        for (int i = 0; i < count; i++) {
            if (tree[i].equals(element)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public T find(T element) {
        T result = null;
        boolean found = false;
        for (int i = 0; i < count && !found; i++) {
            if (tree[i].equals(element)) {
                result = tree[i];
                found = true;
            }
        }

        return result;
    }

    @Override
    public Iterator<T> iteratorInOrder() {
        ArrayUnorderList<T> result = new ArrayUnorderList<>();
        inorder(0, result);
        return result.iterator();
    }
    private void inorder(int nodeIndex, ArrayUnorderList<T> result) {
        if (nodeIndex < count) {
            inorder(nodeIndex*2 + 1, result); // Visit left child
            result.addToRear(tree[nodeIndex]); // Visit current node
            inorder((nodeIndex + 1)*2, result); // Visit right child
        }
    }

    @Override
    public Iterator<T> iteratorPreOrder() {
        ArrayUnorderList<T> result = new ArrayUnorderList<>();
        preorder(0, result);
        return result.iterator();
    }
    private void preorder(int nodeIndex, ArrayUnorderList<T> result) {
        if (nodeIndex < count) {
            result.addToRear(tree[nodeIndex]); // Visit current node
            preorder(nodeIndex*2 + 1, result); // Visit left child
            preorder((nodeIndex + 1)*2, result); // Visit right child
        }
    }

    @Override
    public Iterator<T> iteratorPostOrder() {
        ArrayUnorderList<T> result = new ArrayUnorderList<>();
        postorder(0, result);
        return result.iterator();
    }
    private void postorder(int nodeIndex, ArrayUnorderList<T> result) {
        if (nodeIndex < count) {
            postorder(nodeIndex*2 + 1, result); // Visit left child
            postorder((nodeIndex + 1)*2, result); // Visit right child
            result.addToRear(tree[nodeIndex]); // Visit current node
        }
    }

    @Override
    public Iterator<T> iteratorLevelOrder() {
        ArrayUnorderList<T> result = new ArrayUnorderList<>();
        for (int i = 0; i < count; i++) {
            if (tree[i] != null) {
                result.addToRear(tree[i]);
            }
        }
        return result.iterator();
    }
        
    
}
