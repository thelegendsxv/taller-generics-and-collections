package punto8;
import java.util.Stack;

public class SplitStack {

    public static Pair<Stack<Integer>, Stack<Integer>> splitStack(Stack<Integer> s, int i) {

        Stack<Integer> primera = new Stack<>();
        Stack<Integer> segunda = new Stack<>(); 

        for (int x = 0; x < s.size(); x++) {
            int valor = s.get(x);

            if (x < i) {
                primera.push(valor); 
            } else {
                segunda.push(valor);
            }
        }

        return new Pair<>(primera, segunda);
    }
}