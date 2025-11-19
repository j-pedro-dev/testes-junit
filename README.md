# Projeto de Testes Unitários - JUnit 5

Este projeto contém 10 tarefas de testes unitários em Java utilizando JUnit 5.

## Estrutura do Projeto

- **Tarefa 1**: OperadorMatematico (adicionar, remover, multiplicar, dividir)
- **Tarefa 2**: VerificadorCorreio (verificação de e-mail com Regex)
- **Tarefa 3**: TransformadorCalor (Celsius ↔ Fahrenheit)
- **Tarefa 4**: CarteiraDigital (adicionar fundos, retirar fundos, consultar saldo)
- **Tarefa 5**: Estudante (validação de aprovação por nota)
- **Tarefa 6**: AvaliadorCorporal (cálculo e classificação de IMC)
- **Tarefa 7**: VerificadorDocumento (verificação de formato CPF)
- **Tarefa 8**: InversorTexto (inversão de textos)
- **Tarefa 9**: ProcessadorNotas (média aritmética de lista de notas)
- **Tarefa 10**: ServicoAutenticacao (autenticação de usuário)

## Como Executar os Testes

### No VS Code

1. Certifique-se de ter a extensão **"Extension Pack for Java"** instalada no VS Code
2. Abra qualquer arquivo de teste (ex: `OperadorMatematicoTest.java`)
3. Você verá ícones de "play" ao lado de cada teste
4. Clique no ícone para executar um teste específico ou todos os testes da classe

### Via Linha de Comando (sem Maven)

Para compilar e executar um teste específico:

```powershell
# Compilar as classes
javac -cp "lib/*" "Tarefa 1/OperadorMatematico.java" "Tarefa 1/OperadorMatematicoTest.java"

# Executar o teste
java -jar lib/junit-platform-console-standalone-1.8.2.jar --class-path "Tarefa 1;lib/*" --scan-class-path
```

## Dependências

As seguintes bibliotecas JUnit 5 estão incluídas na pasta `lib/`:
- junit-jupiter-api-5.8.2.jar
- junit-jupiter-engine-5.8.2.jar
- junit-platform-engine-1.8.2.jar
- junit-platform-commons-1.8.2.jar
- opentest4j-1.2.0.jar
- apiguardian-api-1.1.2.jar

## Requisitos

- Java 11 ou superior
- VS Code com Extension Pack for Java (recomendado)
