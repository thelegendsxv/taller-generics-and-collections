package punto5;
import java.util.Stack;

//Escriba un método llamado spliceStack que tome como parámetros una pila de números enteros s, la
//posición inicial i y posición final j, y eso elimina una secuencia de elementos de s que comienza en
//el elemento i desde la parte inferior de la pila hasta (pero sin incluir) el elemento j desde la parte inferior
//de la pila (donde la posición 0 es la parte inferior de la pila), devolviendo estos valores en una nueva pila. El
//Se debe conservar el orden de los elementos en ambas pilas.

public class SpliceStack {

   public static Stack<Integer> spliceStack(Stack<Integer> s, int i, int j) {
        
        Stack<Integer> original = new Stack<>();
        Stack<Integer> nueva = new Stack<>();
        

            for (int x = 0; x < s.size(); x++) {
                int valor = s.get(x);
                
                if (x >= i && x < j) {
                    nueva.push(valor);   
                } else {
                    original.push(valor); 
                }
        }
            s.clear();
            for (int x =0;x < original.size();x++){
                s.push(original.get(x));
            }      
        return nueva;
    }

    

    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        pila.push(1); 
        pila.push(2);
        pila.push(3);
        pila.push(4);
        pila.push(5);
        pila.push(6);
        pila.push(7);
        pila.push(8);

        System.out.println("Original: " + pila);

        Stack<Integer> extraida = spliceStack(pila, 2, 6);

        System.out.println("Pila después: " + extraida);
        System.out.println("Nueva pila:   " + pila);
    
}
}
