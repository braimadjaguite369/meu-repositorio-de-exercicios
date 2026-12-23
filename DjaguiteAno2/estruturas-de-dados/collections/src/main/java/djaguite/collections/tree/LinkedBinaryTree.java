package djaguite.collections.tree;
import java.util.Stack;
import djaguite.collections.common.Iterator;
import djaguite.collections.exceptions.*;
import djaguite.collections.queue.LinkedQueue;

public class LinkedBinaryTree<T> implements BinaryTreeADT<T>{
    protected  BinaryTreeNode<T> root;
    protected  int count;

    public LinkedBinaryTree() {
        this.root = null;
        this.count = 0;
    }
    public LinkedBinaryTree(T element) {
        this.root = new BinaryTreeNode<>(element);
        this.count = 1;
    }
    @Override
    public T getRoot() {
        if (isEmpty()) {
            throw new IllegalStateException("The tree is empty.");
        }
        return root.getElement();
    }
    @Override
    public boolean isEmpty() {
        return size() == 0;
    }
    @Override
    public int size() {
        return count;
    }
    @Override
    public boolean contains(T element) {
        return findRecursive(element, root) != null;
    }
    @Override
    public T find(T element) throws ElementNotFoundException, IllegalStateException {
        if (isEmpty()) {
            throw new IllegalStateException("The tree is empty.");
        }
        
        BinaryTreeNode<T> current = findRecursive(element, root);
        if(current == null){
            throw new ElementNotFoundException("Element not found");
        }
        return current.getElement();
    }
    private BinaryTreeNode<T> findRecursive(T element, BinaryTreeNode<T> next){
        if(next == null){
            return null;
        }
        if(element.equals(next.getElement())){
            return next;
        }
        BinaryTreeNode<T> temp = findRecursive(element, next.getLeft());
        if(temp == null){
            temp = findRecursive(element, next.getRight());
        }
        return temp;

    }
    @Override 
    public String toString() {
       Iterator<T> it = new InOrderIterator();
       String s = "[ ";
       for(int i = 0; i < size(); i++){
           try {
            s += it.next().toString();
           } catch (djaguite.collections.exceptions.NoSuchElementException e) {
               
           }
       }
       s += " ]";
       return s;
    }
    @Override
    public Iterator<T> iteratorInOrder() {
        return new InOrderIterator();
    }

    private  class InOrderIterator implements Iterator<T> {
        private Stack<BinaryTreeNode<T>> stack;

        public InOrderIterator(){
            stack = new Stack<>();
            pushLeft(root);

        }

        private void pushLeft(BinaryTreeNode<T> node){
            while(node != null){
                stack.push(node);
                node = node.getLeft();
            }
        }

        @Override
       public boolean hasNext() {
            return !stack.isEmpty();
       }

         @Override
        public T next() throws NoSuchElementException {
            if(!hasNext()){
                throw new NoSuchElementException("Não há mais elementos");
            }
            BinaryTreeNode<T> node = stack.pop();
            pushLeft(node.getRight());

            return node.getElement();
        }

    }

    @Override
    public Iterator<T> iteratorPreOrder() {
       return new PerOrderIterator();
    }

    private class PerOrderIterator implements Iterator<T>{
        Stack<BinaryTreeNode<T>> stack;
        public PerOrderIterator(){
            stack = new Stack<>();
            if(root != null){
                stack.push(root);
            }
        }
        @Override
        public boolean hasNext() {
            return !stack.isEmpty();
        }
        @Override
        public T next() throws NoSuchElementException {
           if(!hasNext()){
                throw new NoSuchElementException("Não há mais elementos na arvore");
           }
           BinaryTreeNode<T> node = stack.pop();
           if(node.getRight() != null){
                stack.push(node.getRight());
           }
           if(node.getLeft() != null){
            stack.push(node.getLeft());
           }
           return node.getElement();
        }

        
    }
    @Override
    public Iterator<T> iteratorPostOrder() {
       return new PostOrderIterator();
    }
    private class PostOrderIterator implements Iterator<T>{
        Stack<BinaryTreeNode<T>> stack1;
        Stack<BinaryTreeNode<T>> stack2;
       
        public PostOrderIterator(){
            stack1 = new Stack<>();
            stack2 = new Stack<>();

            if(root != null){
                stack1.push(root);
            }
            while(!stack1.isEmpty()){
                BinaryTreeNode<T> node = stack1.pop();
                stack2.push(node);
                if(node.getLeft() != null){
                    stack1.push(node.getLeft());
                }
                if(node.getRight() != null){
                    stack1.push(node.getRight());
                }
            }
        }
        @Override
        public boolean hasNext() {
            return !stack2.isEmpty();
        }
        @Override
        public T next() throws NoSuchElementException {
           if(!hasNext()){
                throw new NoSuchElementException("Não há mais elementos na arvore");
           }
           BinaryTreeNode<T> node = stack2.pop();
           return node.getElement();
        }


    }
    @Override
    public Iterator<T> iteratorLevelOrder() {
       return new LevelOrderIterator();
    }
    private class LevelOrderIterator implements Iterator<T> {

       private LinkedQueue<BinaryTreeNode<T>> queue;

       public LevelOrderIterator() {
         queue = new LinkedQueue<>();

         if (root != null) {
            queue.enqueue(root);
         }
       }

      @Override
      public boolean hasNext() {
         return !queue.isEmpty();
      }

      @Override
      public T next() throws NoSuchElementException {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }

        BinaryTreeNode<T> node = queue.dequeue();

        if (node.getLeft() != null) {
            queue.enqueue(node.getLeft());
        }

        if (node.getRight() != null) {
            queue.enqueue(node.getRight());
        }

        return node.getElement();
    }
  }
}
