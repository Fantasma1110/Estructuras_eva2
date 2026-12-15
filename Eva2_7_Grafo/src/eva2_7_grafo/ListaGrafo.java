/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eva2_7_grafo;

/**
 *
 * @author orteg
 */
public class ListaGrafo <TIPO> {
     private Nodo<TIPO> inicio;
    private Nodo<TIPO> fin;
    private int tam;
    
    public void ListaGrafo(){
        inicio = null;
        fin = null;
        tam = 0;
    }
     public void agregar(TIPO valor){
       Nodo <TIPO> nuevo = new Nodo<TIPO>(valor);//creo el nodo para el valor a insertar
       
       if(inicio == null){//lista vacia
           inicio = nuevo;//nuevo es el primer nodo de la lista 
           fin = inicio;
       }else{//la lista no esta vacia
           fin.setSiguiente(nuevo);
           //conectar previo
           nuevo.setPrevio(fin);
           fin = nuevo;
       }
           tam++;
    
    }
    /*public int longitud(){
        int cont = 0;
        Nodo temp = inicio;
        while(temp != null){
            cont ++;
            temp = temp.getSiguiente();
        }
        return cont;
        }
*/
     public int longitud(){
         System.out.println("Llista tiene "+ tam +" Nodos");
        return tam;
        }
      public boolean listaVacia(){
        if(inicio == null){
            System.out.println("La lista esta vacia");
            return true;
        }else {
            return false;
        }
    }
    public void vaciarLista(){
        inicio = null;
        fin = null;
        tam = 0;
    }
    
      public void insertarEn(int posicion, TIPO valor) throws RuntimeException {
    int tama = longitud();
    //para insertar, la posicion puede ser de 0 a N (N = al final)
    if (posicion < 0 || posicion > tama) {
        throw new RuntimeException("la posicion es invalida: " + posicion);
    }

    Nodo<TIPO> nuevo = new Nodo<TIPO>(valor);

           //al inicio
           /* nuevo.sig = inicio
           //inicio.prev = nuevo
           inicio = nuevo
           */
           
    if (posicion == 0) {//insertar al inicio
        nuevo.setSiguiente(inicio);
        inicio.setPrevio(nuevo);
        inicio = nuevo;
        if (fin == null) {//la lista estaba vacia
            fin = nuevo;
        }
    } else if (posicion == tama) {//insertar al final
        fin.setSiguiente(nuevo);
        fin = nuevo;
    } else {//insertar en medio
        Nodo<TIPO> temp = inicio;
           //mitad de la lista
           /*
           nuevo.sig = temp
           nuevo.prev = temp.prev
           temp.prev.sig = nuevo
           temp.prev = nuevo
           */
        //nos paramos en el nodo ANTERIOR a la posicion
        for (int i = 0; i < posicion - 1; i++) {
            temp = temp.getSiguiente();
        }
        nuevo.setSiguiente(temp);//primero conectamos nuevo con el resto
        nuevo.setPrevio(temp.getPrevio());
        temp.getPrevio().setSiguiente(nuevo);
        temp.setPrevio(nuevo);//luego el anterior apunta a nuevo
        
        
        tam++;


    }
    }
      //O(N) --> hay que recorrer hasta la posicion
   public Object borrarEn(int posicion) throws RuntimeException {
    if (posicion < 0 || posicion >= longitud()) {
        throw new RuntimeException("la posicion es invalida: " + posicion);
    }

    Nodo<TIPO> borrar;
    if (posicion == 0) {
        borrar = inicio;
        inicio = inicio.getSiguiente();
        if (inicio != null) inicio.setPrevio(null);
    } else {
        Nodo<TIPO> temp = inicio;
        for (int i = 0; i < posicion - 1; i++) {
            temp = temp.getSiguiente();
        }
        borrar = temp.getSiguiente();
        temp.setSiguiente(borrar.getSiguiente());
        if (borrar.getSiguiente() != null) borrar.getSiguiente().setPrevio(temp);
        if (borrar == fin) fin = temp;
    }

    tam--;
    if (inicio == null)
        fin = null;
    return borrar.getValor();
}

      public void invImprimir(){
          Nodo<TIPO> temp = fin;
          while (temp != null) {
              System.out.println("[ "+ temp.getValor()+ " ]");
              temp = temp.getPrevio();
          }
      }
      
     
      
       
      

}
