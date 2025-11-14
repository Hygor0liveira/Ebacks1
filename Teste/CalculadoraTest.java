import org.junit.Test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    private final Calculadora calculadora = new Calculadora();

    @Test
    void testeAdicao() {
        // Testa uma operação básica de adição
        double resultado = calculadora.adicionar(10, 5);
        assertEquals(15.0, resultado, "10 + 5 deve ser 15");
    }

    @Test
    void testeSubtracao() {
        // Testa uma operação básica de subtração
        double resultado = calculadora.subtrair(10, 5);
        assertEquals(5.0, resultado, "10 - 5 deve ser 5");
    }

    @Test
    void testeMultiplicacao() {
        // Testa uma operação básica de multiplicação
        double resultado = calculadora.multiplicar(10, 5);
        assertEquals(50.0, resultado, "10 * 5 deve ser 50");
    }

    @Test
    void testeDivisaoNormal() {
        // Testa uma divisão normal
        double resultado = calculadora.dividir(10, 5);
        assertEquals(2.0, resultado, "10 / 5 deve ser 2");
    }

    @Test
    void testeDivisaoPorZero() {
        // REQUISITO: Testa o caso de erro de divisão por zero
        Exception excecao = assertThrows(IllegalArgumentException.class, () -> {
            calculadora.dividir(10, 0);
        });

        // Verifica a mensagem da exceção
        assertEquals("Erro: Divisão por zero não é permitida.", excecao.getMessage());
    }
}