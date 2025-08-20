import java.util.Scanner;

public class ConversorMoeda {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Moeda[] moedas = Moeda.values();

        System.out.println("=== Conversor de Moedas para Reais (BRL) ===");
        System.out.println("Escolha a moeda de origem:");

        for (int i = 0; i < moedas.length; i++) {
            System.out.printf("%d - %s%n", i + 1, moedas[i]);
        }

        System.out.print("Digite a opção (1 a " + moedas.length + "): ");
        int opcao = scanner.nextInt();
        scanner.nextLine(); // consumir linha

        if (opcao < 1 || opcao > moedas.length) {
            System.out.println("Opção inválida.");
            return;
        }

        Moeda moedaEscolhida = moedas[opcao - 1];

        System.out.printf("Digite o valor em %s: ", moedaEscolhida);
        double valorOriginal = scanner.nextDouble();

        double taxa = conversorTaxa.obterTaxaConversao(moedaEscolhida.name());

        if (taxa == -1) {
            System.out.println("Erro ao obter taxa de conversão.");
            return;
        }

        double convertido = valorOriginal * taxa;

        System.out.printf("Valor em BRL: R$ %.2f%n", convertido);
    }
}
