package punto4;
import java.util.Iterator;

public class Main {

    public static void main(String[] args) {
        Repositorio<Integer> repo = new Repositorio<>();
        repo.agregar(10);
        repo.agregar(20);
        repo.agregar(30);
        repo.agregar(40);

        // For-each normal
        System.out.println("Recorrido normal:");
        for (Integer elem : repo) {
            System.out.print(elem + " ");
        }

        // Recorrido inverso
        System.out.println("\nRecorrido inverso:");
        Iterator<Integer> inv = repo.iteratorInverso();
        while (inv.hasNext()) {
            System.out.print(inv.next() + " ");
        }
    }
}   