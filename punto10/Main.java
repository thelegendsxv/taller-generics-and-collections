package punto10;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Auto> autos = List.of(new Auto(), new Auto());
        List<Moto> motos = List.of(new Moto(), new Moto());
        List<Camion> camiones = List.of(new Camion(), new Camion());

        System.out.println("--- Autos ---");
        AlquilerVehiculos.alquilarVehiculos(autos);

        System.out.println("--- Motos ---");
        AlquilerVehiculos.alquilarVehiculos(motos);

        System.out.println("--- Camiones ---");
        AlquilerVehiculos.alquilarVehiculos(camiones);

     
        System.out.println("--- Mixta ---");
        List<Vehiculo> mixta = List.of(new Auto(), new Moto(), new Camion());
        AlquilerVehiculos.alquilarVehiculos(mixta);
    }
}

