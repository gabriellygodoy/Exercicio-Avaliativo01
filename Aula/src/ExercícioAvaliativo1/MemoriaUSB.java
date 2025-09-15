package ExercícioAvaliativo1;

public class MemoriaUSB {
    // Atributos
    private String nome;       // Nome da memória USB (ex: "Pen-drive")
    private float capacidade;  // Capacidade em GB ou preço

    // Construtor
    public MemoriaUSB(String nome, float capacidade) {
        this.nome = nome;           // Inicializa o nome da memória
        this.capacidade = capacidade; // Inicializa a capacidade (ou preço)
    }

    // Métodos getters
    public String getNome() {
        return nome;               // Retorna o nome da memória
    }

    public float getCapacidade() {
        return capacidade;         // Retorna a capacidade (para exibição)
    }

    public float getPreco() {
        return capacidade;         // Retorna preço da memória (igual à capacidade)
    }
}