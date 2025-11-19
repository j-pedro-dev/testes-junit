import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para CarteiraDigital
 * Verifica as operações de adicionar fundos, retirar fundos e validação de saldo
 */
class CarteiraDigitalTest {

    /**
     * Verifica a operação de adicionar fundos
     */
    @Test
    void testAdicionarFundos() {
        // Cria carteira com saldo inicial de 100
        CarteiraDigital carteira = new CarteiraDigital(100);
        // Adiciona 50
        carteira.adicionarFundos(50);
        // Verifica se o saldo ficou 150
        assertEquals(150, carteira.obterSaldo(), "Saldo após adicionar 50 deveria ser 150");
    }

    /**
     * Verifica a operação de retirar fundos com saldo suficiente
     */
    @Test
    void testRetirarFundos() {
        // Cria carteira com saldo inicial de 100
        CarteiraDigital carteira = new CarteiraDigital(100);
        // Retira 50
        carteira.retirarFundos(50);
        // Verifica se o saldo ficou 50
        assertEquals(50, carteira.obterSaldo(), "Saldo após retirar 50 deveria ser 50");
    }

    /**
     * Verifica se lança exceção ao tentar retirar com saldo insuficiente
     */
    @Test
    void testRetirarFundosSaldoInsuficiente() {
        // Cria carteira com saldo inicial de 100
        CarteiraDigital carteira = new CarteiraDigital(100);
        // Verifica se lança exceção ao tentar retirar 150
        assertThrows(IllegalArgumentException.class, () -> {
            carteira.retirarFundos(150);
        }, "Retirar mais que o saldo deveria lançar exceção");
    }
}

