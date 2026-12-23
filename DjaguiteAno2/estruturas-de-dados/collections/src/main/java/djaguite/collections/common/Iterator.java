package djaguite.collections.common;
import djaguite.collections.exceptions.NoSuchElementException;

public interface Iterator<T> {
    public boolean hasNext();
    public T next() throws NoSuchElementException;
    default public void remove(){
        throw new UnsupportedOperationException("remove() não suportado");
    }
}
