import java.util.Iterator;
import java.util.LinkedList;
public class Iterador {
    
  public static void main(String[] args) {
        LinkedList<Integer> list = new java.util.LinkedList<>();
        list.add(100);
        list.add(200);
        list.add(300);
        list.add(400);
        list.add(500);
        System.out.println(list.get(3));

    for (int i = 0; i < 10000000; i++) {
        list.add((int) (Math.random() * 1000));
    }
    System.out.println("Tamaño de la lista: " + list.size());
    //int promedio = 0;
    //for (int i = 0; i < 10000000; i++) {
    //    promedio += list.get(i);
    //}
    //System.out.println("Promedio: " + promedio / 10000000);
    Iterator<Integer> iterator = list.iterator();
    int promedio = 0;
    while (iterator.hasNext()) {
        promedio += iterator.next();
    }
    System.out.println("Suma: " + promedio);
    System.out.println("Promedio: " + promedio / 10000000);
}
}

