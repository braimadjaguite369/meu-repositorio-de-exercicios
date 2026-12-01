package djaguite.collections.list;

public class App {
    public static void main(String[] args) throws Exception {
       UnorderListADT<Integer> codigos = new ArrayUnorderList<>(10);
       OrderListADT<Integer> notas = new ArrayOrderList<>();
       
       Integer[] alunos = {123, 234, 145, 356, 267, 678};
       codigos.addToFront(alunos[0]);
       for(int i = 1; i <= 4; i++){
            codigos.addToRear(alunos[i]);
       }
       codigos.addAfter(678, alunos[4]);
       System.out.println("saida: " + codigos.toString());
       
       notas.add(20);
       notas.add(18);
       notas.add(19);
       System.out.println("saida de notas em ordem crescente: " + notas.toString());

    }
}
