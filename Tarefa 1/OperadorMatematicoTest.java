import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para a classe OperadorMatematico
 * Verifica as operações de adição, subtração, multiplicação e divisão
 */
class OperadorMatematicoTest {

    // Instância do operador que será testada
    private final OperadorMatematico operador = new OperadorMatematico();

    /**
     * Verifica o método adicionar com diversos valores
     */
    @Test
    void testAdicionar() {
        // Verifica adição de números positivos
        assertEquals(5, operador.adicionar(2, 3), "2 + 3 deveria resultar em 5");
        // Verifica adição com número negativo
        assertEquals(-1, operador.adicionar(2, -3), "2 + (-3) deveria resultar em -1");
        // Verifica adição de zeros
        assertEquals(0, operador.adicionar(0, 0), "0 + 0 deveria resultar em 0");
    }

    /**
     * Verifica o método remover com diversos valores
     */
    @Test
    void testRemover() {
        // Verifica subtração onde o resultado é negativo
        assertEquals(-1, operador.remover(2, 3), "2 - 3 deveria resultar em -1");
        // Verifica subtração com número negativo
        assertEquals(5, operador.remover(2, -3), "2 - (-3) deveria resultar em 5");
        // Verifica subtração de zeros
        assertEquals(0, operador.remover(0, 0), "0 - 0 deveria resultar em 0");
    }

    /**
     * Verifica o método multiplicar com diversos valores
     */
    @Test
    void testMultiplicar() {
        // Verifica multiplicação de números positivos
        assertEquals(6, operador.multiplicar(2, 3), "2 * 3 deveria resultar em 6");
        // Verifica multiplicação com número negativo
        assertEquals(-6, operador.multiplicar(2, -3), "2 * (-3) deveria resultar em -6");
        // Verifica multiplicação por zero
        assertEquals(0, operador.multiplicar(0, 5), "0 * 5 deveria resultar em 0");
    }

    /**
     * Verifica o método dividir com diversos valores e exceções
     */
    @Test
    void testDividir() {
        // Verifica divisão normal
        assertEquals(2.0, operador.dividir(6, 3), "6 / 3 deveria resultar em 2.0");
        // Verifica divisão com número negativo
        assertEquals(-2.0, operador.dividir(6, -3), "6 / (-3) deveria resultar em -2.0");
        // Verifica se lança exceção ao dividir por zero
        assertThrows(IllegalArgumentException.class, () -> {
            operador.dividir(1, 0);
        }, "Dividir por zero deveria lançar IllegalArgumentException");
    }
}

