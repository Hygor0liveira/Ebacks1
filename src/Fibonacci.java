public class Fibonacci {


    public long calcular(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("O índice deve ser um número não negativo.");
        }
        // Casos base
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        // Chamada recursiva
        return calcular(n - 1) + calcular(n - 2);
    }
}