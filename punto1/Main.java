package punto1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        ListaDeTareas<Integer> lista = new ListaDeTareas<>();

        lista.agregar(new Tarea<>("Parcial", 3, LocalDate.of(2025, 5, 1)));
        lista.agregar(new Tarea<>("Taller",  2, LocalDate.of(2025, 5, 20)));
        lista.agregar(new Tarea<>("Estudiar",1, LocalDate.of(2025, 6, 10)));
        lista.agregar(new Tarea<>("Estudiar parcial", 1, LocalDate.of(2025, 5, 15)));

        System.out.println("--- Ordenadas por fecha ---");
        lista.mostrarOrdenadas();

        System.out.println("\n--- Prioridad 1 ---");
        System.out.println(lista.obtenerPorPrioridad(1));
    }
}