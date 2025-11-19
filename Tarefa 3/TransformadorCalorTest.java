import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para TransformadorCalor
 * Verifica as transformações entre Celsius e Fahrenheit
 */
class TransformadorCalorTest {

    // Instância do transformador que será testado
    private final TransformadorCalor transformador = new TransformadorCalor();

    /**
     * Verifica a transformação de Celsius para Fahrenheit
     */
    @Test
    void testCelsiusParaFahrenheit() {
        // Verifica ponto de congelamento da água (0°C = 32°F)
        assertEquals(32, transformador.celsiusParaFahrenheit(0), "0°C deveria ser 32°F");
        // Verifica ponto de ebulição da água (100°C = 212°F)
        assertEquals(212, transformador.celsiusParaFahrenheit(100), "100°C deveria ser 212°F");
        // Verifica temperatura negativa (-20°C = -4°F)
        assertEquals(-4, transformador.celsiusParaFahrenheit(-20), "-20°C deveria ser -4°F");
    }

    /**
     * Verifica a transformação de Fahrenheit para Celsius
     */
    @Test
    void testFahrenheitParaCelsius() {
        // Verifica ponto de congelamento da água (32°F = 0°C)
        assertEquals(0, transformador.fahrenheitParaCelsius(32), "32°F deveria ser 0°C");
        // Verifica ponto de ebulição da água (212°F = 100°C)
        assertEquals(100, transformador.fahrenheitParaCelsius(212), "212°F deveria ser 100°C");
        // Verifica temperatura negativa (-4°F = -20°C)
        assertEquals(-20, transformador.fahrenheitParaCelsius(-4), 0.001, "-4°F deveria ser -20°C");
    }
}

