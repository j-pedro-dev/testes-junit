import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para Estudante
 * Verifica a validação de aprovação do estudante
 */
class EstudanteTest {

    /**
     * Verifica estudante aprovado com nota acima da média
     */
    @Test
    void testEstudanteAprovado() {
        // Cria estudante com nota 7.0
        Estudante estudante = new Estudante("João", 7.0);
        // Verifica se está aprovado
        assertTrue(estudante.estaAprovado(), "Estudante com nota 7.0 deveria estar aprovado");
    }

    /**
     * Verifica estudante reprovado com nota abaixo da média
     */
    @Test
    void testEstudanteReprovado() {
        // Cria estudante com nota 5.9
        Estudante estudante = new Estudante("Maria", 5.9);
        // Verifica se está reprovado
        assertFalse(estudante.estaAprovado(), "Estudante com nota 5.9 deveria estar reprovado");
    }

    /**
     * Verifica estudante aprovado exatamente na média (6.0)
     */
    @Test
    void testEstudanteAprovadoNaMedia() {
        // Cria estudante com nota 6.0 (média mínima)
        Estudante estudante = new Estudante("Carlos", 6.0);
        // Verifica se está aprovado
        assertTrue(estudante.estaAprovado(), "Estudante com nota 6.0 (média) deveria estar aprovado");
    }
}

