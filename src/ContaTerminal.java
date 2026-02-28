import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numero ;
        String agencia;
        String nomeCliente;
        double saldo = 0;

        System.out.println("por favor, digite o número da Agéncia !");
        agencia = input.next();

        System.out.println("por favor, digite o numero da sua Conta !");
        numero = input.nextInt();

        System.out.println("por favor, digite o seu Nome !");
        nomeCliente = input.next();

        System.out.println("por favor, digite o seu saldo !");
        saldo = input.nextDouble();

        System.out.printf("Olá %s, obrigado por criar uma conta em nosso banco.%n" +
                        "Sua agência é %s, conta %s e seu saldo %.2f já está disponível para saque.%n",
                nomeCliente, agencia, numero, saldo);






    }
}
