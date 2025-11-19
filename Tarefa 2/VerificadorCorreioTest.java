import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para VerificadorCorreio
 * Verifica a validação de correios válidos e inválidos
 */
class VerificadorCorreioTest {

    // Instância do verificador que será testado
    private final VerificadorCorreio verificador = new VerificadorCorreio();

    /**
     * Verifica correios com formato válido
     */
    @Test
    void testCorreiosValidos() {
        // Verifica correio simples
        assertTrue(verificador.verificar("teste@example.com"), "teste@example.com deveria ser válido");
        // Verifica correio com ponto no nome e domínio composto
        assertTrue(verificador.verificar("teste.nome@example.co.uk"), "teste.nome@example.co.uk deveria ser válido");
        // Verifica correio com underscore e números
        assertTrue(verificador.verificar("teste_123@example.com"), "teste_123@example.com deveria ser válido");
    }

    /**
     * Verifica correios com formato inválido
     */
    @Test
    void testCorreiosInvalidos() {
        // Verifica correio sem nome de domínio
        assertFalse(verificador.verificar("teste@.com"), "teste@.com deveria ser inválido");
        // Verifica correio sem extensão
        assertFalse(verificador.verificar("teste@example"), "teste@example deveria ser inválido");
        // Verifica correio com pontos consecutivos
        assertFalse(verificador.verificar("teste@example..com"), "teste@example..com deveria ser inválido");
        // Verifica correio sem @
        assertFalse(verificador.verificar("teste"), "teste deveria ser inválido");
        // Verifica correio nulo
        assertFalse(verificador.verificar(null), "Correio nulo deveria ser inválido");
    }
}

