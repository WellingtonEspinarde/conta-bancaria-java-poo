package model;

public class ContaBancaria {

    private int numeroDaConta;
    private String nomeTitular;
    private double saldo;

    public static final double TAXA_SAQUE = 5.0;

    public ContaBancaria(){}

    public ContaBancaria(int numeroDaConta, String nomeTitular, double saldo) {
        this.numeroDaConta = numeroDaConta;
        this.nomeTitular = nomeTitular;
        this.saldo = saldo;
    }

    public int getNumeroDaConta() {
        return numeroDaConta;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void deposito(double deposito){
         this.saldo += deposito;
    }

     public void saque(double saque){
         this.saldo -= (saque + TAXA_SAQUE);

    }

    @Override
    public String toString() {
        return "Numero da Conta: " + this.numeroDaConta + ", Nome do Titular: " + this.nomeTitular + ", Saldo: " + this.saldo;
    }

   

    



}
