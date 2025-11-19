/**
 * Classe que realiza operações aritméticas fundamentais
 */
public class OperadorMatematico {

    /**
     * Adiciona dois valores numéricos inteiros
     * @param primeiro - valor inicial
     * @param segundo - valor a ser adicionado
     * @return resultado da adição entre primeiro e segundo
     */
    public int adicionar(int primeiro, int segundo) {
        return primeiro + segundo;
    }

    /**
     * Remove um valor de outro (subtração)
     * @param primeiro - valor inicial
     * @param segundo - valor a ser removido
     * @return resultado da subtração entre primeiro e segundo
     */
    public int remover(int primeiro, int segundo) {
        return primeiro - segundo;
    }

    /**
     * Multiplica dois valores numéricos inteiros
     * @param primeiro - primeiro fator
     * @param segundo - segundo fator
     * @return resultado da multiplicação entre primeiro e segundo
     */
    public int multiplicar(int primeiro, int segundo) {
        return primeiro * segundo;
    }

    /**
     * Divide um valor por outro
     * @param numerador - valor a ser dividido
     * @param denominador - valor divisor
     * @return resultado da divisão entre numerador e denominador
     * @throws IllegalArgumentException se o denominador for zero
     */
    public double dividir(int numerador, int denominador) {
        // Verifica se o denominador é zero para evitar erro de divisão
        if (denominador == 0) {
            throw new IllegalArgumentException("Não é possível dividir por zero");
        }
        return (double) numerador / denominador;
    }
}

