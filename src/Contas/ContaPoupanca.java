package Contas;

public class ContaPoupanca extends Conta {
    private double taxaDeRendimento = 0.5;

    public void rendimentoMensal(){
        depositar(saldo * taxaDeRendimento);
    }

    public void mudarTaxaDeRendimento(double taxa){
        this.taxaDeRendimento = taxa;
    }
}
