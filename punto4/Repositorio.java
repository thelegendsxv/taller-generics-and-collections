package punto4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Repositorio<T> implements Iterable<T> {

    private List<T> lista = new ArrayList<>();

    public void agregar(T elemento) {
        lista.add(elemento);
    }

    public T obtener(int indice) {
        return lista.get(indice);
    }

    // Iterator normal → permite el for-each
    @Override
    public Iterator<T> iterator() {
        return lista.iterator();
    }

    // Iterator personalizado de atrás hacia adelante
    public Iterator<T> iteratorInverso() {
        return new IteradorInverso<>(lista);
    }
}