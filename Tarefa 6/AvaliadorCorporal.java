/**
 * Classe que avalia o Índice de Massa Corporal (IMC)
 * e classifica em categorias (Abaixo do peso, Normal, Sobrepeso, Obesidade)
 */
public class AvaliadorCorporal {

    /**
     * Avalia o IMC e retorna a classificação
     * Fórmula: IMC = peso / (altura²)
     * Classificação:
     * - Abaixo do peso: IMC < 18.5
     * - Normal: 18.5 <= IMC < 24.9
     * - Sobrepeso: 24.9 <= IMC < 29.9
     * - Obesidade: IMC >= 29.9
     * 
     * @param peso - peso em quilogramas
     * @param altura - altura em metros
     * @return classificação do IMC
     */
    public String avaliar(double peso, double altura) {
        // Calcula o IMC usando a fórmula peso / altura²
        double imc = peso / (altura * altura);
        
        // Classifica o IMC de acordo com as faixas
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 24.9) {
            return "Normal";
        } else if (imc < 29.9) {
            return "Sobrepeso";
        } else {
            return "Obesidade";
        }
    }
}

