public static void main(String[] args) {
    LinkedList<Integer> list = new LinkedList<>();
    list.add(100);
    list.add(200);
    list.add(300);
    list.add(400);
    System.out.println("Elementos de la lista: " + list);
    System.out.println("Tamaño de la lista: " + list.size());

    list.clear();
    System.out.println("Elementos de la lista después de clear(): " + list);
System.out.println("--------------------------------");
    //ARRAYLIST
    //Trabaja con arreglos dinámicos, es decir, su tamaño puede cambiar durante la ejecución del programa.
    ArrayList<String> arrayList = new ArrayList<>();
    arrayList.add("Hola");
    arrayList.add("");
    arrayList.add("Mundo");
    arrayList.add("!!!");

    System.out.println("Elementos del ArrayList: " + arrayList);
    System.out.println("Tamaño del ArrayList: " + arrayList.size());
System.out.println("--------------------------------");
    //QUEUE
    //Se utiliza para almacenar elementos en un orden específico, siguiendo el principio FIFO (First In, First Out)

    Queue<Integer> queue = new PriorityQueue<>();
    queue.add(100);
    queue.add(200);
    queue.add(300);
    queue.add(400);
    queue.add(500);

    System.out.println(queue.peek());
    System.out.println(queue.poll());
    System.out.println(queue.peek());
    System.out.println(queue);
System.out.println("----------------------------------");
    //SET
    //Se utiliza para almacenar elementos únicos, es decir, no permite duplicados.
    Set<String> set = new HashSet<>();
    set.add("Hola");
    set.add("Mundo");
    set.add("!!!");

    System.out.println("Elementos del Set: " + set);
    System.out.println("Tamaño del Set: " + set.size());

}