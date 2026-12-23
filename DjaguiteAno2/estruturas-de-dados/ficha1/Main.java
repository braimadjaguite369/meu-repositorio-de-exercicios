public class Main {
    
    public static void main(String[] arg){
        TwoTypePair<String, Integer> tipo1 = new TwoTypePair<>("Djaguite", 22);
        TwoTypePair<String, Integer> tipo2 = new TwoTypePair<>("Djaguite", 22);
        tipo1.setFirst("Djaguité");
        System.out.println(tipo1.getFirst().toString());
        System.out.println(tipo2.toString());
        System.out.println(tipo1.equals(tipo2));

        Pair<Integer> pair = new Pair<Integer>(27, 22);
        System.out.println(pair.max());

        UnorderedPair<String> p1 = new UnorderedPair<String>("Djaguite", "Sorri");
        UnorderedPair<String> p2 = new UnorderedPair<String>("Sorri", "Djaguite");
        
        if (p1.equals(p2)) {
            System.out.println(p1.getFirst().toString() + " and " + p1.getSecond().toString() + " is same as " + p2.getFirst().toString() + " and " + p2.getSecond().toString());
        }

    }
}