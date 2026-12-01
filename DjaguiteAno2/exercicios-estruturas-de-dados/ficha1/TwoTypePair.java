public class TwoTypePair<T1, T2>{

    private T1 first;
    private T2 second;

    public TwoTypePair() {
        this.first = null;
        this.second = null;
    }

    public TwoTypePair(T1 firstItem, T2 secondItem) {
        this.first = firstItem;
        this.second = secondItem;
    }

    public T1 getFirst() {
        return first;
    }

    public void setFirst(T1 first) {
        this.first = first;
    }

    public T2 getSecond() {
        return second;
    }

    public void setSecond(T2 second) {
        this.second = second;
    }

    public String toString() {
        return "First: " + first.toString() + "\n" + "Second: " + second.toString();
    }

    public boolean equals(Object otherObject) {
        if (otherObject == null) {
            return false;
        }
        if (this.getClass() != otherObject.getClass()) {
            return false;
        }
        TwoTypePair outherPair = (TwoTypePair) otherObject;
        return first.equals(outherPair.first) && second.equals(outherPair.second);
    }

    
    
}