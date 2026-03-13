package punto2;

public class Main {
    public static void main(String[] args) {
        PairList<String, Integer> pl = new PairList<>();

        pl.agregar("edad", 20);
        pl.agregar("nota", 4);
        pl.agregar("semestre", 3);

        pl.mostrar();

        System.out.println("\nObtener 'nota': " + pl.obtener("nota"));

        pl.eliminar("nota");
        System.out.println("\nDespués de eliminar 'nota':");
        pl.mostrar();
    }
}