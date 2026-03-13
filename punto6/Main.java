package punto6;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        
        List<Integer> numeros = List.of(3, 7, 1, 9, 4);
        System.out.println("Máximo enteros: " + Maximo.maximo(numeros));

      
        List<String> palabras = List.of("banana", "manzana", "uva", "pera");
        System.out.println("Máximo strings: " + Maximo.maximo(palabras));

   
        List<Double> decimales = List.of(1.5, 3.2, 2.8, 4.1);
        System.out.println("Máximo doubles: " + Maximo.maximo(decimales));
    }
}
