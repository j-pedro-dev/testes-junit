/**
 * Classe que simula um serviço de autenticação de acesso
 */
public class ServicoAutenticacao {

    /**
     * Autentica um usuário verificando se as credenciais são válidas
     * Credenciais válidas: usuário = "admin" e senha = "1234"
     * 
     * @param usuario - nome de usuário
     * @param senha - senha do usuário
     * @return true se as credenciais são válidas, false caso contrário
     */
    public boolean autenticar(String usuario, String senha) {
        // Verifica se usuário ou senha são nulos
        if (usuario == null || senha == null) {
            return false;
        }
        // Verifica se as credenciais correspondem ao usuário e senha esperados
        return "admin".equals(usuario) && "1234".equals(senha);
    }
}

