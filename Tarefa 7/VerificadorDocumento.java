import java.util.regex.Pattern;

/**
 * Classe que verifica o formato de CPF utilizando expressões regulares
 * Formato esperado: XXX.XXX.XXX-XX
 */
public class VerificadorDocumento {

    // Expressão regular que define o formato válido de CPF
    // Formato: 3 dígitos . 3 dígitos . 3 dígitos - 2 dígitos
    private static final String DOCUMENTO_REGEX = "^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$";
    
    // Pattern compilado a partir da regex para melhor performance
    private static final Pattern pattern = Pattern.compile(DOCUMENTO_REGEX);

    /**
     * Verifica se uma string está no formato de CPF
     * @param documento - string a ser verificada
     * @return true se o formato é válido (XXX.XXX.XXX-XX), false caso contrário
     */
    public boolean verificar(String documento) {
        // Retorna falso se o documento for nulo
        if (documento == null) {
            return false;
        }
        // Verifica se o documento corresponde ao padrão da regex
        return pattern.matcher(documento).matches();
    }
}

