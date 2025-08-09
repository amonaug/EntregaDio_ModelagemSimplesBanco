package Contas;

public class ContaCorrente extends Conta {
    private double taxaDeJuros = 0.19;

    public void taxarJuros(){
        sacar(saldo * taxaDeJuros);
    }

    public void mudarTaxaDeJuros(double taxa){
        this.taxaDeJuros = taxa;
    }
}
