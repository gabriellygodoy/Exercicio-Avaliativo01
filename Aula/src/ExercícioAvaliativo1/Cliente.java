package ExercícioAvaliativo1;

public class Cliente {
    // 1. Atributos da classe
    private String nome;              // Nome do cliente
    private String cpf;               // CPF do cliente
    private Computador[] compras;     // Array para armazenar computadores comprados
    private int qtdCompras;           // Quantidade de compras feitas

    // 2. Construtor
    public Cliente(String nome, String cpf) {
        this.nome = nome;             // Inicializa o nome do cliente
        this.cpf = cpf;               // Inicializa o CPF do cliente
        this.compras = new Computador[10]; // Cria array com capacidade para até 10 computadores
        this.qtdCompras = 0;          // Inicializa a quantidade de compras com 0
    }

    // 3. Método para comprar um computador
    public void comprarPC(Computador pc) {
        // Verifica se ainda há espaço no array de compras
        if (qtdCompras < compras.length) {
            compras[qtdCompras++] = pc; // Adiciona o computador e incrementa qtdCompras
        } else {
            System.out.println("Limite de compras atingido. Não é possível adicionar mais PCs.");
        }
    }

    // 4. Método para calcular o total gasto em todas as compras
    public float calculaTotalCompra() {
        float total = 0; // Inicializa variável total

        // Percorre todos os computadores comprados
        for (int i = 0; i < qtdCompras; i++) {
            total += compras[i].getPreco(); // Soma o preço de cada computador
        }

        return total; // Retorna o total gasto
    }

    // 5. Método para mostrar todas as compras do cliente
    public void mostrarCompras() {
        System.out.println("Cliente: " + nome + " | CPF: " + cpf); // Exibe informações do cliente
        System.out.println("=== Computadores adquiridos ===");

        // Percorre e exibe cada computador comprado
        for (int i = 0; i < qtdCompras; i++) {
            compras[i].mostrarPCConfigs(); // Chama método da classe Computador para exibir detalhes
        }

        // Exibe o total gasto em todas as compras
        System.out.println("Total gasto: R$ " + calculaTotalCompra());
    }
}