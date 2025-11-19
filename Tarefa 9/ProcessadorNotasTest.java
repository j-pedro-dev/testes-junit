import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para ProcessadorNotas
 * Verifica o processamento de média com diferentes listas de notas
 */
class ProcessadorNotasTest {

    // Instância do processador que será testado
    private final ProcessadorNotas processador = new ProcessadorNotas();

    /**
     * Verifica processamento de média com notas positivas
     */
    @Test
    void testNotasPositivas() {
        // Média de 5.0, 10.0 e 7.5 deve ser 7.5
        assertEquals(7.5, processador.processar(Arrays.asList(5.0, 10.0, 7.5)), 
            "Média de [5.0, 10.0, 7.5] deveria ser 7.5");
    }

    /**
     * Verifica processamento de média com notas negativas e positivas
     */
    @Test
    void testNotasComNegativos() {
        // Média de -5.0, 10.0 e 2.5 deve ser 2.5
        assertEquals(2.5, processador.processar(Arrays.asList(-5.0, 10.0, 2.5)), 
            "Média de [-5.0, 10.0, 2.5] deveria ser 2.5");
    }

    /**
     * Verifica se lança exceção com lista vazia
     */
    @Test
    void testListaVazia() {
        // Deve lançar exceção ao tentar processar média de lista vazia
        assertThrows(IllegalArgumentException.class, () -> {
            processador.processar(Collections.emptyList());
        }, "Lista vazia deveria lançar exceção");
    }

    /**
     * Verifica se lança exceção com lista nula
     */
    @Test
    void testListaNula() {
        // Deve lançar exceção ao tentar processar média de lista nula
        assertThrows(IllegalArgumentException.class, () -> {
            processador.processar(null);
        }, "Lista nula deveria lançar exceção");
    }
}

