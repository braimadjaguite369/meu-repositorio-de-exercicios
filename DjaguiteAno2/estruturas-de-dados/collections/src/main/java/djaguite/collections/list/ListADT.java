package djaguite.collections.list;

import djaguite.collections.exceptions.ElementNotFound;
import djaguite.collections.exceptions.EmptyCollectionException;

public interface ListADT <T> extends Iterable<T> {

    /**
    * Verificar se o elemento (target) está na lista
    * @param target o elemento a ser verificado
    * @return true se o elemento estiver na lista, false caso contrário
    */
    public boolean contains(T target);

    /**
    * Retornar o primeiro elemento da lista
    * @return a referência ao primeiro elemento da lista
    */
    public T first();

     /**
    * Retornar o último elemento da lista
    * @return a referência ao último elemento da lista
    */
    public T last();

    /**
    * Verificar se a lista está vazia
    * @return true se a lista estiver vazia, false caso contrário
    */
    public boolean isEmpty();

    /**
    * Remover um elemento da lista
    * @param element o elemento a ser removido
    * @return a referência ao elemento removido
     * @throws ElementNotFound 
     * @throws EmptyCollectionException 
    */
    public T remove(T element) throws EmptyCollectionException, ElementNotFound;

    /**
    * Remover o primeiro elemento da lista
    * @return a referência ao primeiro elemento removido
    */
    public T removeFirst();

    /**
    * Remover o último elemento da lista
    * @return a referência ao último elemento removido
    */
    public T removeLast();

    /**
    * Retornar o número de elementos na lista
    * @return o número de elementos na lista
    */
    public int size();

    /**
     * Retornar uma representação em string da lista
     * @return a representação em string da lista
     */
    @Override
    public String toString();

}
