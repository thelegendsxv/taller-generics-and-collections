package punto10;

public class Camion extends Vehiculo {

    @Override
    public void alquilar() {
        System.out.println("Alquilando camion ");
    }

    public void cargar() {
        System.out.println("Cargando camion...");
    }
}