/**
 * Classe que transforma temperaturas entre Celsius e Fahrenheit
 */
public class TransformadorCalor {

    /**
     * Transforma temperatura de Celsius para Fahrenheit
     * Fórmula: F = (C × 9/5) + 32
     * @param celsius - temperatura em graus Celsius
     * @return temperatura em graus Fahrenheit
     */
    public double celsiusParaFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    /**
     * Transforma temperatura de Fahrenheit para Celsius
     * Fórmula: C = (F - 32) × 5/9
     * @param fahrenheit - temperatura em graus Fahrenheit
     * @return temperatura em graus Celsius
     */
    public double fahrenheitParaCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
}

