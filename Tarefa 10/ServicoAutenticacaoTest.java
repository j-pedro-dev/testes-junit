import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para ServicoAutenticacao
 * Verifica a autenticação com credenciais válidas, inválidas e nulas
 */
class ServicoAutenticacaoTest {

    // Instância do serviço de autenticação que será testado
    private final ServicoAutenticacao servico = new ServicoAutenticacao();

    /**
     * Verifica autenticação com credenciais válidas
     */
    @Test
    void testAutenticacaoValida() {
        // Credenciais corretas: admin / 1234
        assertTrue(servico.autenticar("admin", "1234"), 
            "Login com credenciais corretas (admin/1234) deveria ser bem-sucedido");
    }

    /**
     * Verifica autenticação com credenciais inválidas
     */
    @Test
    void testAutenticacaoInvalida() {
        // Verifica com senha incorreta
        assertFalse(servico.autenticar("admin", "wrongpassword"), 
            "Login com senha incorreta deveria falhar");
        // Verifica com usuário incorreto
        assertFalse(servico.autenticar("wronguser", "1234"), 
            "Login com usuário incorreto deveria falhar");
    }

    /**
     * Verifica comportamento com campos nulos
     */
    @Test
    void testCamposNulos() {
        // Verifica com usuário nulo
        assertFalse(servico.autenticar(null, "1234"), 
            "Login com usuário nulo deveria falhar");
        // Verifica com senha nula
        assertFalse(servico.autenticar("admin", null), 
            "Login com senha nula deveria falhar");
        // Verifica com ambos nulos
        assertFalse(servico.autenticar(null, null), 
            "Login com ambos campos nulos deveria falhar");
    }
}

