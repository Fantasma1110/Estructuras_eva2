
    public static void main(String[] args) {
        System.out.println(Fibonacci(7));
        System.out.println("ho");
    }
    public static int Fibonacci(int posi) {
    // Casos base: si la posición es 0 devuelve 0, si es 1 devuelve 1
    if (posi == 0) {
        return 0;
    }
    if (posi == 1) {
        return 1;
    }
    
    // Caso recursivo: suma las dos posiciones anteriores
    return Fibonacci(posi - 1) + Fibonacci(posi - 2);
}
