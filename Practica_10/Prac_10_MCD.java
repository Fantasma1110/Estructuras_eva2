
public static void main(String[] args) {
        System.out.println("El MCD es: " + maxComunDivisorRecur(18, 24));
    }

    public static int maxComunDivisorRecur(int valor, int divisor) {
        if (divisor == 0) {
            return valor;
        }
        return maxComunDivisorRecur(divisor, valor % divisor);

    }
