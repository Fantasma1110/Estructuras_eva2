/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva2_8_recursividad;

/**
 *
 * @author orteg
 */
public class Eva2_8_Recursividad {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        imprimirCiclo(5);
        System.out.println("---------------------");
        imprimirRecu(5);

    }
    public static void imprimirCiclo(int numero){
       for (int i = numero; i < -1; i--) {
           System.out.println(i + " - ");
       }
        System.out.println("");
   }
    public static void imprimirRecu(int numero){
        //RESUELVA UNA PARTE DEL PROMBLEMA
        
        System.out.println(numero + " - ");
        
        //SE LLAME A SI MISMO
        if (numero > 1) {//DETENER LA RECURSIVIDAD
             imprimirRecu(numero - 1);
        }
        
        
        
    }
    
}
