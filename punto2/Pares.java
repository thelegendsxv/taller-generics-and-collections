package punto2;

public class Pares<K, V> {
    private K clave;
    private V valor;

    public Pares(K clave, V valor) {
        this.clave = clave;
        this.valor = valor;
    }

    public K getClave() { return clave; }
    public V getValor() { return valor; }

    public void setClave(K clave) { this.clave = clave; }
    public void setValor(V valor) { this.valor = valor; }

    @Override
    public String toString() {
        return "(" + clave + " → " + valor + ")";
    }
}