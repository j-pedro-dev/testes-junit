import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para AvaliadorCorporal
 * Verifica o cálculo e classificação do IMC em diferentes faixas
 */
class AvaliadorCorporalTest {

    // Instância do avaliador que será testado
    private final AvaliadorCorporal avaliador = new AvaliadorCorporal();

    /**
     * Verifica classificação "Abaixo do peso" (IMC < 18.5)
     */
    @Test
    void testAbaixoDoPeso() {
        // Pessoa com 50kg e 1.75m tem IMC ≈ 16.3 (abaixo do peso)
        assertEquals("Abaixo do peso", avaliador.avaliar(50, 1.75), 
            "IMC de 50kg/1.75m deveria ser 'Abaixo do peso'");
    }

    /**
     * Verifica classificação "Normal" (18.5 <= IMC < 24.9)
     */
    @Test
    void testNormal() {
        // Pessoa com 70kg e 1.75m tem IMC ≈ 22.9 (normal)
        assertEquals("Normal", avaliador.avaliar(70, 1.75), 
            "IMC de 70kg/1.75m deveria ser 'Normal'");
    }

    /**
     * Verifica classificação "Sobrepeso" (24.9 <= IMC < 29.9)
     */
    @Test
    void testSobrepeso() {
        // Pessoa com 85kg e 1.75m tem IMC ≈ 27.8 (sobrepeso)
        assertEquals("Sobrepeso", avaliador.avaliar(85, 1.75), 
            "IMC de 85kg/1.75m deveria ser 'Sobrepeso'");
    }

    /**
     * Verifica classificação "Obesidade" (IMC >= 29.9)
     */
    @Test
    void testObesidade() {
        // Pessoa com 100kg e 1.75m tem IMC ≈ 32.7 (obesidade)
        assertEquals("Obesidade", avaliador.avaliar(100, 1.75), 
            "IMC de 100kg/1.75m deveria ser 'Obesidade'");
    }
}

