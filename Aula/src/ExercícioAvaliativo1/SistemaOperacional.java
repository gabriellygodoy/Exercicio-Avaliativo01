package ExercícioAvaliativo1;

public class SistemaOperacional {
    // Atributos
    private String nome;   // Nome do SO (ex: "Windows 10")
    private int tipo;      // Tipo em bits (32 ou 64)
    private float preco;   // Preço do SO

    // Construtor
    public SistemaOperacional(String nome, int tipo) {
        this.nome = nome;     // Inicializa o nome do SO
        this.tipo = tipo;     // Inicializa o tipo em bits
        this.preco = 0;       // Preço inicial (0 por padrão, pode alterar com setPreco)
    }


    // Métodos getters
    public String getNome() {
        return nome;          // Retorna o nome do SO
    }

    public int getTipo() {
        return tipo;          // Retorna o tipo do SO em bits
    }

    public float getPreco() {
        return preco;         // Retorna o preço do SO
    }

    // Método setter para preço
    public void setPreco(float preco) {
        this.preco = preco;   // Define o preço do SO
    }
}