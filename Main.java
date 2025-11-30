import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Sistema de Conta Bancária ===");

        System.out.print("Informe o nome do titular: ");
        String titular = entrada.nextLine();

        System.out.print("Informe o número da conta: ");
        int numeroConta = entrada.nextInt();

        ContaBancaria conta = new ContaBancaria(titular, numeroConta);

        System.out.println("\nConta criada com sucesso!");
        System.out.println("Titular: " + titular);
        System.out.println("Número da Conta: " + numeroConta);

        System.out.print("\nDigite o valor para depósito: R$ ");
        double valorDeposito = entrada.nextDouble();
        conta.depositar(valorDeposito);

        System.out.print("\nDigite o valor para saque: R$ ");
        double valorSaque = entrada.nextDouble();
        conta.sacar(valorSaque);

        System.out.println("\nSaldo final da conta: R$ " + conta.getSaldo());

        entrada.close();
    }
}
