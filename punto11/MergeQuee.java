package punto11;

import java.util.LinkedList;
import java.util.Queue;

public class MergeQuee{
    public static <T>Queue<T>MergeQueue(Queue<T> cola1, Queue<T> cola2){
        Queue<T> nueva = new LinkedList<>();

        while(!cola1.isEmpty() || !cola2.isEmpty()){
        if(!cola1.isEmpty()){
            nueva.add(cola1.poll());
        }
        if(!cola2.isEmpty()){
            nueva.add(cola2.poll());
        }
           }
        return nueva;
        
    }

    public static void main(String[] args) {
        Queue<Integer> cola1 = new LinkedList<>();
        cola1.add(1);
        cola1.add(3);
        cola1.add(5);
        cola1.add(7);
         cola1.add(8);

        Queue<Integer> cola2 = new LinkedList<>();
        cola2.add(2);
        cola2.add(4);
        cola2.add(6);

        System.out.println("Cola 1: " + cola1);
        System.out.println("Cola 2: " + cola2);

        Queue<Integer> resultado = MergeQueue(cola1, cola2);
        System.out.println("Resultado: " + resultado);
    }

}