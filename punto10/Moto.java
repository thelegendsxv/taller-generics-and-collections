package punto10;

public class Moto extends Vehiculo {

    @Override
    public void alquilar() {
        System.out.println("Alquilando moto ");
    }

    public void conducir() {
        System.out.println("Conduciendo moto...");
    }
}