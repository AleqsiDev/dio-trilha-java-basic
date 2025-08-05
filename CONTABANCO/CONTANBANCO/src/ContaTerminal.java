import java.util.Scanner;
public class ContaTerminal {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.printf("Bem Vindo ao Banco Santander \n ");
        System.out.println("Por favor informe seu nome: ");
        var nome = scanner.next();
        System.out.println("Informe o numero da conta: ");
        var conta= scanner.nextInt();
        System.out.println("Informe o numero da Agencia: ");
        var agencia= scanner.next();
        var saldo= 100000.0;

        System.out.printf(" Olá %s. \n Obrigado Por Criar Uma Conta Em Nosso banco.\n Sua Agência é %s, Conta %s. \n Seus Saldo %s Já Está Disponivél Para saque \n", nome,agencia,conta,saldo);



    }

}