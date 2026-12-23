package djaguite.collections.list;

import djaguite.collections.common.Iterator;

interface Iterable<T> {
     /**
    * Retornar um iterador para os elementos da lista
    * @return um iterador para os elementos da lista
    */
    public Iterator<T> iterator();
}
