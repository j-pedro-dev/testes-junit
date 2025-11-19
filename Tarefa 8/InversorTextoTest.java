import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para InversorTexto
 * Verifica a inversão de textos em diferentes cenários
 */
class InversorTextoTest {

    // Instância do inversor que será testado
    private final InversorTexto inversor = new InversorTexto();

    /**
     * Verifica inversão de palavra simples
     */
    @Test
    void testPalavraSimples() {
        // "ola" invertido deve ser "alo"
        assertEquals("alo", inversor.inverter("ola"), 
            "'ola' invertido deveria ser 'alo'");
    }

    /**
     * Verifica inversão de frase com espaços
     */
    @Test
    void testFrase() {
        // "ab cde" invertido deve ser "edc ba"
        assertEquals("edc ba", inversor.inverter("ab cde"), 
            "'ab cde' invertido deveria ser 'edc ba'");
    }

    /**
     * Verifica inversão de texto vazio
     */
    @Test
    void testTextoVazio() {
        // Texto vazio invertido deve continuar vazio
        assertEquals("", inversor.inverter(""), 
            "Texto vazio invertido deveria continuar vazio");
    }

    /**
     * Verifica comportamento com texto nulo
     */
    @Test
    void testTextoNulo() {
        // Texto nulo deve retornar null
        assertNull(inversor.inverter(null), 
            "Texto nulo deveria retornar null");
    }
}

