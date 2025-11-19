/**
 * Classe que representa uma carteira digital simples
 * com operações de adicionar fundos, retirar fundos e consultar saldo
 */
public class CarteiraDigital {

    // Atributo que armazena o saldo atual da carteira
    private double saldo;

    /**
     * Construtor que inicializa a carteira com um saldo inicial
     * @param saldoInicial - valor inicial do saldo da carteira
     */
    public CarteiraDigital(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    /**
     * Retorna o saldo atual da carteira
     * @return saldo da carteira
     */
    public double obterSaldo() {
        return saldo;
    }

    /**
     * Adiciona um valor na carteira
     * @param valor - valor a ser adicionado (deve ser positivo)
     */
    public void adicionarFundos(double valor) {
        // Apenas adiciona se o valor for positivo
        if (valor > 0) {
            saldo += valor;
        }
    }

    /**
     * Retira um valor da carteira
     * @param valor - valor a ser retirado
     * @throws IllegalArgumentException se o valor for inválido ou saldo insuficiente
     */
    public void retirarFundos(double valor) {
        // Verifica se o valor é positivo e se há saldo suficiente
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
        } else {
            throw new IllegalArgumentException("Saldo insuficiente ou valor inválido");
        }
    }
}

