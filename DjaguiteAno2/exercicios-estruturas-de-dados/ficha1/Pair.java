public class Pair<T extends Comparable> {
    private T first;
    private T second;

    public Pair() {
        first = null;
        first = null;
    }
    public Pair(T firstItem, T secondItem) {
        first = firstItem;
        second = secondItem;
    }

    public T max() {
        if (first.compareTo(second) >= 0)
            return first;
        else
            return second;
    }

    public T getFirst() {
        return first;
    }

    public void setFirst(T first) {
        this.first = first;
    }

    public T getSecond() {
        return second;
    }

    public void setSecond(T second) {
        this.second = second;
    }

}