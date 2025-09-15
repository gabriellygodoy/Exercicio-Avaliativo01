
package ExercícioAvaliativo1;

public class Computador {
    // Atributos da classe
    private String marca;                // Marca do computador (Apple, Samsung, Dell)
    private float precoBase;             // Preço base do computador
    private HardwareBasico[] hardware;   // Array de hardwares
    private SistemaOperacional so;       // Sistema operacional instalado
    private MemoriaUSB memoriaUSB;       // Memória USB inclusa

    // Construtor
    public Computador(String marca, float precoBase, SistemaOperacional so) {
        this.marca = marca;               // Define a marca
        this.precoBase = precoBase;       // Define o preço base
        this.so = so;                     // Define o sistema operacional
        this.hardware = new HardwareBasico[3]; // Cria array de 3 hardwares
    }

    // Adiciona hardware em uma posição específica
    public void addHardware(HardwareBasico hw, int pos) {
        if (pos >= 0 && pos < hardware.length) { // Verifica se posição é válida
            hardware[pos] = hw;                  // Adiciona hardware
        } else {
            System.out.println("Posição de hardware inválida.");
        }
    }

    // Adiciona memória USB
    public void addMemoriaUSB(MemoriaUSB usb) {
        this.memoriaUSB = usb; // Armazena memória USB
    }

    // Calcula o preço total do computador
        public float calcularPreco() {
        float total = precoBase; // Começa com preço base

        // Soma todos os hardwares
        for (HardwareBasico hw : hardware) {
            if (hw != null) {
                total += hw.getPreco(); // Adiciona preço do hardware
            }
        }

        // Soma a memória USB, se houver
        if (memoriaUSB != null) {
            total += memoriaUSB.getPreco();
        }

        // Soma o sistema operacional, se houver
        if (so != null) {
            total += so.getPreco();
        }

        return total; // Retorna preço total
    }

    // Exibe todas as configurações do computador
    public void mostrarPCConfigs() {
        System.out.println("\nMarca: " + marca);
        System.out.println("Preço total: R$ " + calcularPreco());

        // Mostra cada hardware
        for (HardwareBasico hw : hardware) {
            if (hw != null) {
                System.out.println("Hardware: " + hw.getNome() + " - " + hw.getCapacidade());
            }
        }

        // Mostra o sistema operacional
        System.out.println("Sistema Operacional: " + so.getNome() + " (" + so.getTipo() + " bits)");

        // Mostra a memória USB, se houver
        if (memoriaUSB != null) {
            System.out.println("Acompanha: " + memoriaUSB.getNome() + " - " + memoriaUSB.getCapacidade());
        }

        System.out.println("------------------------------");
    }


    // Getter do preço total
    public float getPreco() {
        return calcularPreco(); // Retorna sempre o preço total correto
    }
}
