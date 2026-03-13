package punto2;

import java.util.ArrayList;
import java.util.List;

public class PairList<K, V> {
    private List<Pares<K, V>> lista = new ArrayList<>();

    public void agregar(K clave, V valor) {
        lista.add(new Pares<>(clave, valor));
    }

    public void eliminar(K clave) {
        lista.removeIf(par -> par.getClave().equals(clave));
    }

    public V obtener(K clave) {
        for (Pares<K, V> par : lista) {
            if (par.getClave().equals(clave)) {
                return par.getValor();
            }
        }
        return null;
    }

    public void mostrar() {
        for (Pares<K, V> par : lista) {
            System.out.println(par);
        }
    }
}