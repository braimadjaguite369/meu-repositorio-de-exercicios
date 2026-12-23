package djaguite.collections.tree;

public class LinkedBinarySearchTree<T> extends LinkedBinaryTree<T> implements BinarySearchTreeADT<T> {
    private BinaryTreeNode<T> root;
    private int count;

    public LinkedBinarySearchTree() {
        super();
    }
    public LinkedBinarySearchTree(T element) {
        super(element);
    }
    @Override
    public void addElement(T element) {
        BinaryTreeNode<T> newNode = new BinaryTreeNode<>(element);
        Comparable<T> comparableElement = (Comparable<T>) element;
        
        if(isEmpty()){
            root = newNode;
        } else{
            BinaryTreeNode<T> current = root;
            boolean added = false;
           while(!added){
             if(comparableElement.compareTo(current.getElement()) < 0){
                if(current.getLeft() == null){
                    current.setLeft(newNode);
                    added = true;
                } else{
                    current = current.getLeft();
                }
            } else{
                if(current.getRight() == null){
                    current.setRight(newNode);
                    added = true;
                } else{
                    current = current.getRight();
                }
            }
           }
        }
        count++;
    }

    @Override
    public T removeElement(T element) {   
        T result = null;

        if(!isEmpty()){
            Comparable<T> targetElemnt = (Comparable<T>) element;

            if(targetElemnt.equals(root.getElement())){
                result = root.getElement();
                root = replacement(root);
                count --;
            } else{
                BinaryTreeNode<T> parent = root;
                BinaryTreeNode<T> current = root;

                boolean found = false;
                
                if(targetElemnt.compareTo(root.getElement()) < 0){
                    current = root.getLeft();
                } else{
                    current = root.getRight();
                }

                while(current != null && !found){
                    
                    if(targetElemnt.equals(current.getElement())){

                        result = current.getElement();
                        found = true;
                        count--;
                        if(current == parent.getLeft()){
                            parent.setLeft(replacement(current));
                        } else{
                            parent.setRight(current);
                        }
                    } else{
                        parent = current;
                        if(targetElemnt.compareTo(current.getElement()) < 0){
                            current = current.getLeft();
                        } else{
                            current = current.getRight();
                        }
                    }
                }
                
            }
        }  
        return result;
    }

    protected  BinaryTreeNode<T> replacement(BinaryTreeNode<T> node) {

        BinaryTreeNode<T> result = null;

        if(node.getLeft() == null && node.getRight() == null){
             result = null;
        } else if(node.getLeft() != null && node.getRight() == null){
            result = node.getLeft();

         } else if (node.getLeft() == null && node.getRight() != null) {
              result = node.getRight();

         } else{
             BinaryTreeNode<T> current = node.getRight();
             BinaryTreeNode<T> parent = node;
        
            while(current.getLeft() != null){
            parent = current;
            current = current.getLeft();
             }

            if(node.getLeft() == current){
            current.setLeft(node.getLeft());
            } else{
            parent.setLeft(current.getRight());
            current.setRight(node.getRight());
            current.setLeft(node.getLeft());
            }
        }

        return result;
    }

    @Override
    public T removeAllOccurrences(T element) {
        T result = null;
        if(!isEmpty()){
            Comparable<T> targetElement = (Comparable<T>) element;
            if(targetElement.equals(root.getElement())){
                result = root.getElement();
                root = replacement(root);
                count--;
            } else{
                BinaryTreeNode<T> parent = root;
                BinaryTreeNode<T> current = root;
                boolean found = false;

                while(current != null && !found){
                    if(targetElement.equals(current.getElement())){
                        result = current.getElement();
                        found = true;
                        count--;
                        if(parent.getLeft() == current){
                            parent.setLeft(replacement(current));
                        } else{
                            parent.setRight(replacement(current));
                        }

                    } else{
                        parent = current;
                        if(targetElement.compareTo(current.getElement()) < 0){
                            current = current.getLeft();
                        } else{
                            current = current.getRight();
                        }
                    }
                }
            }
        }
        return result;
    }

    @Override
    public T removeMin() {
        T result = null;
        if(!isEmpty()){
           
            if(root.getLeft() == null){
                result = root.getElement();
                root = root.getRight();
                count--;
            } else{
                BinaryTreeNode<T> parent = root;
                BinaryTreeNode<T> current = root;
                while(current.getLeft() != null){
                    parent = current;
                    current = current.getLeft();
                }
                result = current.getElement();
                parent.setLeft(null);
                count--;
            }
        }
        return result;
    }

    @Override
    public T removeMax() {
        T result = null;
        if(!isEmpty()){
           
            if(root.getRight() == null){
                result = root.getElement();
                root = root.getLeft();
                count--;
            } else{
                BinaryTreeNode<T> parent = root;
                BinaryTreeNode<T> current = root;
                while(current.getRight() != null){
                    parent = current;
                    current = current.getRight();
                }
                result = current.getElement();
                parent.setRight(null);
                count--;
            }
        }
        return result;
    }

    @Override
    public T findMin() {
        T result = null;
        if(!isEmpty()){
           
            if(root.getLeft() == null){
                result = root.getElement();
            } else{
                BinaryTreeNode<T> current = root;
                while(current.getLeft() != null){
                    current = current.getLeft();
                }
                result = current.getElement();
            }
        }
        return result;
    }

    @Override
    public T findMax() {
        T result = null;
        if(!isEmpty()){
           
            if(root.getRight() == null){
                result = root.getElement();
            } else{
                BinaryTreeNode<T> current = root;
                while(current.getRight() != null){
                    current = current.getRight();
                }
                result = current.getElement();
            }
        }
        return result;
    }

}
