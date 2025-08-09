package Interfaces;

import Contas.Conta;

public interface ContaInterface {
    void depositar(double valor);
    void sacar(double valor);
    void transferir(double valor, Conta contaDestino);
    double getSaldo();
}
