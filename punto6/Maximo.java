package punto6;
import java.util.List;

public class Maximo {

    public static <T extends Comparable<T>> T maximo(List<T> lista) {
        
        T max = lista.get(0);
        
        for (int x = 1; x < lista.size(); x++) {
            if (lista.get(x).compareTo(max) > 0) {
                max = lista.get(x);
            }
        }
        
        return max;
    }
}