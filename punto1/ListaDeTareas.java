package punto1;

import java.util.*;

public class ListaDeTareas<T> {
    private List<Tarea<T>> tareas = new ArrayList<>();

    public void agregar(Tarea<T> tarea) {
        tareas.add(tarea);
    }


    public List<Tarea<T>> obtenerPorPrioridad(T prioridad) {
        List<Tarea<T>> resultado = new ArrayList<>();
        for (Tarea<T> t : tareas) {
            if (t.getPrioridad().equals(prioridad)) {
                resultado.add(t);
            }
        }
        return resultado;
    }

   
    public void mostrarOrdenadas() {
        List<Tarea<T>> copia = new ArrayList<>(tareas);
        copia.sort(Comparator.comparing(Tarea::getFechaVencimiento));
        for (Tarea<T> t : copia) {
            System.out.println(t);
        }
    }
}