package Contas;

import Interfaces.ContaInterface;

public abstract class Conta implements ContaInterface {
    private static int SEQUENCIA = 1;
    private static final int AGENCIA_PADRAO = 1234;
    protected int numero;
    protected int agencia;
    protected double saldo;

    public Conta(){}
    public Conta(int agencia, int numero){
        this.agencia = AGENCIA_PADRAO;
        this.numero = SEQUENCIA++;
    }


    public void sacar(double valor){
        if(valor > saldo) return;
        saldo -= valor;
    }
    public void depositar(double valor){
        saldo += valor;
    }
    public void transferir(double valor, Conta contaDestino){
        this.sacar(valor);
        contaDestino.depositar(valor);
    }


    public double getSaldo(){return this.saldo;}
    public int getNumero(){return this.numero;}
    public int getAgencia(){return this.agencia;}

}
