package djaguite.collections.list;

public interface OrderListADT<T extends Comparable<T>> extends ListADT<T>{
    /**
     * Adicionar o elemento (element) na lista de forma ordenada
     * @param element o elemento a ser adicionado
     */
    public void add(T element);
}
