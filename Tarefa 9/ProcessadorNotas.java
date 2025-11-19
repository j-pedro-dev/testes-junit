import java.util.List;

/**
 * Classe que processa a média aritmética de uma lista de notas
 */
public class ProcessadorNotas {

    /**
     * Processa a média aritmética de uma lista de notas
     * Fórmula: média = (soma de todas as notas) / (quantidade de notas)
     * 
     * @param notas - lista de notas (valores double)
     * @return média aritmética das notas
     * @throws IllegalArgumentException se a lista for nula ou vazia
     */
    public double processar(List<Double> notas) {
        // Valida se a lista não é nula e não está vazia
        if (notas == null || notas.isEmpty()) {
            throw new IllegalArgumentException("A lista de notas não pode ser vazia");
        }
        
        // Soma todas as notas
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        
        // Retorna a média (soma dividida pela quantidade)
        return soma / notas.size();
    }
}

