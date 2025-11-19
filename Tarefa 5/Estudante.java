/**
 * Classe que representa um estudante com nome e nota
 */
public class Estudante {

    // Atributo que armazena o nome do estudante
    private String nome;
    
    // Atributo que armazena a nota do estudante
    private double nota;

    /**
     * Construtor que inicializa um estudante com nome e nota
     * @param nome - nome do estudante
     * @param nota - nota do estudante
     */
    public Estudante(String nome, double nota) {
        this.nome = nome;
        this.nota = nota;
    }

    /**
     * Retorna o nome do estudante
     * @return nome do estudante
     */
    public String obterNome() {
        return nome;
    }

    /**
     * Verifica se o estudante foi aprovado
     * @return true se a nota for maior ou igual a 6.0, false caso contrário
     */
    public boolean estaAprovado() {
        return nota >= 6.0;
    }
}

