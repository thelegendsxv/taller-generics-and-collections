package punto10;
import java.util.List;

public class AlquilerVehiculos {

    public static void alquilarVehiculos(List<? extends Vehiculo> vehiculos) {
        for (Vehiculo v : vehiculos) {
            v.alquilar();
        }
    }
}