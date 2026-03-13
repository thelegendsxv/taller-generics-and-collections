package punto7;

public class Main {

    public static void main(String[] args) {

        // Con Integer
        ComparadorImpl<Integer> compNum = new ComparadorImpl<>();
        System.out.println("Comparar 5 y 10: " + compNum.comparar(5, 10));
        System.out.println("Comparar 10 y 5: " + compNum.comparar(10, 5));
        System.out.println("Comparar 5 y 5:  " + compNum.comparar(5, 5));

        System.out.println();

        // Con String
        ComparadorImpl<String> compStr = new ComparadorImpl<>();
        System.out.println("Comparar 'banana' y 'manzana': " + compStr.comparar("banana", "manzana"));
        System.out.println("Comparar 'uva' y 'pera':       " + compStr.comparar("uva", "pera"));
        System.out.println("Comparar 'pera' y 'pera':      " + compStr.comparar("pera", "pera"));
    }
}