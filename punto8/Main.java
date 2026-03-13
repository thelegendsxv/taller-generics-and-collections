package punto8;
import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        Stack<Integer> pila = new Stack<>();
        pila.push(1);
        pila.push(2);
        pila.push(3);
        pila.push(4);
        pila.push(5);

        System.out.println("Original: " + pila);

        Pair<Stack<Integer>, Stack<Integer>> resultado = SplitStack.splitStack(pila, 3);

        System.out.println("Primera subpila (fondo hasta 3): " + resultado.getFirst());
        System.out.println("Segunda subpila (desde 3 tope):  " + resultado.getSecond());
    }
}
