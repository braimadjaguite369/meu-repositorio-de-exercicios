import  djaguite.collections.list;

public class App {
    public static void main(String[] args) throws Exception {
       UnorderListADT<Integer> codigos = new ArrayUnorderList<>(10);
       OrderListADT<Integer> notas = new DoubleLinkedOrderList<>();
       
       Integer[] alunos = {123, 234, 145, 356, 267, 678};
       codigos.addToFront(alunos[0]);
       for(int i = 1; i <= 4; i++){
            codigos.addToRear(i);
       }
       codigos.addAfter(678, alunos[4]);
       System.out.println("saida: " + codigos.toString());

    }
}
