package ExercícioAvaliativo1;

public class HardwareBasico {
    // Atributos
    private String nome;    // Nome do hardware (ex: "Pentium Core i3")
    private float preco;    // Preço do hardware

    // Construtor
    public HardwareBasico(String nome, float preco) {
        this.nome = nome;   // Inicializa o nome do hardware
        this.preco = preco; // Inicializa o preço do hardware
    }

    // Métodos getters
    public String getNome() {
        return nome;        // Retorna o nome do hardware
    }

    public float getPreco() {
        return preco;       // Retorna o preço do hardware
    }

    // Caso queira mostrar "capacidade" (como no seu código original)
    public float getCapacidade() {
        return preco;       // Aqui usamos o preço como "capacidade" para exibição
    }
}