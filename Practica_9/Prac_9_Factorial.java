
    public static void main(String[] args) {
        System.out.println("Factorial de 5 (ciclo): " + factorialCiclo(5));
        System.out.println("--------------------------------");
        System.out.println("Factorial de 5 (recursivo): " + factorialRecursivo(5));
    }
    public static int factorialCiclo(int valor){
        int factorial = 1;
        for(int i = 1; i <= valor; i++){
            factorial *= i;
        }
        return factorial;
    }
    public static int factorialRecursivo(int valor){
       if(valor == 0){
        return 1;
       }else{
        return valor * factorialRecursivo(valor - 1);
       }
    }
    