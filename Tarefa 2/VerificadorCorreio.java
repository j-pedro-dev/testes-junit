import java.util.regex.Pattern;

/**
 * Classe que verifica endereços de correio eletrônico utilizando expressões regulares (Regex)
 */
public class VerificadorCorreio {

    // Expressão regular que define o formato válido de um e-mail
    // Formato: nome@dominio.extensao
    private static final String CORREIO_REGEX =
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
            "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";

    // Pattern compilado a partir da regex para melhor performance
    private static final Pattern pattern = Pattern.compile(CORREIO_REGEX);

    /**
     * Verifica se um endereço de correio eletrônico é válido
     * @param correio - endereço de correio eletrônico a ser verificado
     * @return true se o correio é válido, false caso contrário
     */
    public boolean verificar(String correio) {
        // Retorna falso se o correio for nulo
        if (correio == null) {
            return false;
        }
        // Verifica se o correio corresponde ao padrão da regex
        return pattern.matcher(correio).matches();
    }
}

