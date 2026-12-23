package djaguite.collections.list;

public interface UnorderListADT<T> extends ListADT<T> {
    /**
     * Adicionar o elemento (element) no início da lista
     * @param element o elemento a ser adicionado
     */
    public void addToFront(T element);

    /**
     * Adicionar o elemento (element) no final da lista
     * @param element o elemento a ser adicionado
     */
    public void addToRear(T element);

    /**
     * Adicionar o elemento (element) depois do elemento (target) na lista
     * @param element o elemento a ser adicionado
     * @param target o elemento depois do qual o novo elemento será adicionado
     */
    public void addAfter(T element, T target);

}
