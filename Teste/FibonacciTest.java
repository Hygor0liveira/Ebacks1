import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FibonacciTest {

    private final Fibonacci fibonacci = new Fibonacci();

    // Requisito: Testar o caso base 1 (F(0) = 0)
    @Test
    void testeCasoBaseZero() {
        assertEquals(0, fibonacci.calcular(0), "F(0) deve ser 0");
    }

    // Requisito: Testar o caso base 2 (F(1) = 1)
    @Test
    void testeCasoBaseUm() {
        assertEquals(1, fibonacci.calcular(1), "F(1) deve ser 1");
    }

    // Requisito: Testar o décimo elemento (F(10) = 55)
    @Test
    void testeDecimoElemento() {
        // A sequência é: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55 (F(10) é o 11º termo)
        assertEquals(55, fibonacci.calcular(10), "F(10) deve ser 55");
    }

    // Teste extra para um índice intermediário
    @Test
    void testeElementoSeis() {
        // F(6) = 8
        assertEquals(8, fibonacci.calcular(6), "F(6) deve ser 8");
    }
}