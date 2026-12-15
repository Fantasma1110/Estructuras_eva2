package prac_12;
public class Nodo {
    //Dos Atributos
    private int valor;
    private Nodo derecha;
    private Nodo izquierda;
    //Constructores

    public Nodo() {
        this.derecha = null; //Esto es muy importante
        this.izquierda = null;
    }

    
    public Nodo(int valor) {//Poner el valor a guardar, al momento de crear el nodo
        this.valor = valor;
        this.derecha = null;
        this.izquierda = null;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public Nodo getDerecha() {
        return derecha;
    }

    public void setDerecha(Nodo derecha) {
        this.derecha = derecha;
    }

    public Nodo getIzquierda() {
        return izquierda;
    }

    public void setIzquierda(Nodo izquierda) {
        this.izquierda = izquierda;
    }
    
    
    
}
