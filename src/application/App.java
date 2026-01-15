package application;
import java.util.Locale;
import java.util.Scanner;

import model.ContaBancaria;

public class App {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner scan = new Scanner(System.in);
        double saldoInicial = 0.0;

        System.out.println("Digite o numer da Conta:");
        int numeroDaConta = scan.nextInt();
        scan.nextLine(); //limpa o buffer
        System.out.println("Digite o nome do titula da Conta:");
        String nomeTitular = scan.nextLine();
        System.out.println("A algum deposito para iniciar a Conta (s/n)?:");
        String iniciar = scan.nextLine();

        ContaBancaria conta = new ContaBancaria(numeroDaConta, nomeTitular, saldoInicial);

        if(iniciar.equalsIgnoreCase("s")){
            System.out.println("Digite o valor do depósito inicial:");
            saldoInicial = scan.nextDouble();
            conta.deposito(saldoInicial);
        }else{
            saldoInicial = 0.0;
        }

        System.out.println("Dados da Conta:");
        System.out.println(conta.toString());

        System.out.println("Digite um valor de Deposito");
        double deposito = scan.nextDouble();
        scan.nextLine();//limpa o buffer
        conta.deposito(deposito);
        System.out.println("Dados da Conta atualizado: ");
        System.out.println(conta.toString());

        System.out.println("Digite um valor de Saque");
        double saque = scan.nextDouble();
        scan.nextLine();//limpa o buffer
        conta.saque(saque);
        System.out.println("Dados da Conta atualizado: ");
        System.out.println(conta.toString());

        scan.close();
    }
}
