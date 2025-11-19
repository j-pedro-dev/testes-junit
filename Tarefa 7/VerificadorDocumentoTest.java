import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para VerificadorDocumento
 * Verifica a validação do formato de CPF
 */
class VerificadorDocumentoTest {

    // Instância do verificador que será testado
    private final VerificadorDocumento verificador = new VerificadorDocumento();

    /**
     * Verifica CPF com formato válido (XXX.XXX.XXX-XX)
     */
    @Test
    void testDocumentoValido() {
        // Verifica CPF no formato correto
        assertTrue(verificador.verificar("123.456.789-00"), 
            "CPF 123.456.789-00 deveria ser válido");
    }

    /**
     * Verifica CPFs com formatos inválidos
     */
    @Test
    void testDocumentoInvalido() {
        // Verifica CPF sem pontuação
        assertFalse(verificador.verificar("12345678900"), 
            "CPF sem pontuação deveria ser inválido");
        // Verifica CPF com dígito verificador incompleto
        assertFalse(verificador.verificar("123.456.789-0"), 
            "CPF com dígito incompleto deveria ser inválido");
        // Verifica CPF com letras
        assertFalse(verificador.verificar("abc.def.ghi-jk"), 
            "CPF com letras deveria ser inválido");
        // Verifica CPF nulo
        assertFalse(verificador.verificar(null), 
            "CPF nulo deveria ser inválido");
    }
}

