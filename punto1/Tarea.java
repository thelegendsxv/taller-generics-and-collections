package punto1;
import java.time.LocalDate;

public class Tarea<T> {              
    private String descripcion;
    private T prioridad;              
    private LocalDate fechaVencimiento;

    // Constructor
    public Tarea(String descripcion, T prioridad, LocalDate fechaVencimiento) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.fechaVencimiento = fechaVencimiento;
    }

    // Getters
    public String getDescripcion() { return descripcion; }
    public T getPrioridad() { return prioridad; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }

    @Override
    public String toString() {
        return descripcion + " | Prioridad: " + prioridad + " | Vence: " + fechaVencimiento;
    }
}


