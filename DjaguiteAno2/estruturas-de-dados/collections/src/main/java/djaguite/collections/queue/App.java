package djaguite.collections.queue;

public class App {
    public static void main(String[] args) throws Exception {
       QueueADT<Integer> codigos = new CircularArrayQueue<>(10);
       QueueADT<Integer> notas = new LinkedQueue<>();

       Integer[] alunos = {123, 234, 145, 356, 267, 678};
       
       for(int i = 0; i < 6; i++){
                codigos.enqueue(alunos[i]);
        }
        codigos.enqueue(567);
        for(int i = 0; i < 7; i++){
            System.out.println("saida: " + codigos.dequeue());
        }
        System.out.println("A adicionar elementos na fila do linkedQueue... ");
        for(int i = 0; i < 6; i++){
            notas.enqueue(alunos[i]);
        }

        try{
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Saidas da fila do linkedQueue: ");
        for(int i = 0; i < 6; i++){
            System.out.println("saida " + i + ": " + notas.dequeue());
        }
        System.out.println("mais um dequeue na fila do linkedQueue (dev dar erro, que no entanto não recebeu ainda um tratamento especial)... ");
        System.out.println("saida 6: " + notas.dequeue());
    }
}
