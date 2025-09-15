package ExercícioAvaliativo1;

/// Main.java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Cria um Scanner para ler entrada do usuário
        Scanner sc = new Scanner(System.in);

        // 1. ENTRADA DO CLIENTE
        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine(); // Lê o nome completo do cliente

        System.out.print("Digite seu CPF: ");
        String cpf = sc.nextLine(); // Lê o CPF do cliente

        System.out.print("Digite sua matrícula: ");
        int matricula = sc.nextInt(); // Lê a matrícula do cliente (inteiro)

        // Cria o objeto Cliente com os dados fornecidos
        Cliente cliente = new Cliente(nome, cpf);

        // 2. CONFIGURAÇÃO DAS PROMOÇÕES

        // Promoção 1 - Apple
        Computador promo1 = new Computador("Apple", matricula,
                new SistemaOperacional("macOS Sequoia", 64));
        promo1.addHardware(new HardwareBasico("Pentium Core i3", 2200), 0);
        promo1.addHardware(new HardwareBasico("Memória RAM", 8), 1);
        promo1.addHardware(new HardwareBasico("HD", 500), 2);
        promo1.addMemoriaUSB(new MemoriaUSB("Pen-drive", 16));

        // Promoção 2 - Samsung
        Computador promo2 = new Computador("Samsung", matricula + 1234,
                new SistemaOperacional("Windows 8", 64));
        promo2.addHardware(new HardwareBasico("Pentium Core i5", 3370), 0);
        promo2.addHardware(new HardwareBasico("Memória RAM", 16), 1);
        promo2.addHardware(new HardwareBasico("HD", 1000), 2);
        promo2.addMemoriaUSB(new MemoriaUSB("Pen-drive", 32));

        // Promoção 3 - Dell
        Computador promo3 = new Computador("Dell", matricula + 5678,
                new SistemaOperacional("Windows 10", 64));
        promo3.addHardware(new HardwareBasico("Pentium Core i7", 4500), 0);
        promo3.addHardware(new HardwareBasico("Memória RAM", 32), 1);
        promo3.addHardware(new HardwareBasico("HD", 2000), 2);
        promo3.addMemoriaUSB(new MemoriaUSB("HD Externo", 1000));

        // 3. LOOP DE COMPRA

        int opcao; // Variável para armazenar a escolha do usuário

        do {
            // Exibe o menu de promoções disponíveis
            System.out.println("\nDigite o código da promoção desejada (1,2,3) ou 0 para finalizar:");
            System.out.println("1 - Apple");
            System.out.println("2 - Samsung");
            System.out.println("3 - Dell");
            System.out.print("Opção: ");
            opcao = sc.nextInt();

            // Processa a escolha do usuário
            switch (opcao) {
                case 1:
                    System.out.println("\nVocê escolheu a promoção Apple!");
                    cliente.comprarPC(promo1); // Adiciona a compra ao cliente
                    break;
                case 2:
                    System.out.println("\nVocê escolheu a promoção Samsung!");
                    cliente.comprarPC(promo2);
                    break;
                case 3:
                    System.out.println("\nVocê escolheu a promoção Dell!");
                    cliente.comprarPC(promo3);
                    break;
                case 0:
                    System.out.println("\nFinalizando compras...");
                    break;
                default:
                    System.out.println("Opção inválida. Digite 1, 2, 3 ou 0.");
            }
        } while (opcao != 0); // Repete o menu até o usuário escolher 0

        // 4. RESUMO DAS COMPRAS
        System.out.println("\n=== RESUMO DAS COMPRAS ===");
        cliente.mostrarCompras(); // Exibe todas as compras realizadas pelo cliente

        // Fecha o Scanner para liberar recursos
        sc.close();
    }
}