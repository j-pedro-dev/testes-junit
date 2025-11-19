/**
 * Classe que inverte textos (strings)
 */
public class InversorTexto {

    /**
     * Inverte um texto, transformando a primeira letra na última e vice-versa
     * Exemplo: "ola" vira "alo"
     * @param texto - texto a ser invertido
     * @return texto invertido, ou null se o texto for null
     */
    public String inverter(String texto) {
        // Retorna null se o texto for nulo
        if (texto == null) {
            return null;
        }
        // Usa StringBuilder para inverter o texto de forma eficiente
        return new StringBuilder(texto).reverse().toString();
    }
}

