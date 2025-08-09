package Models;

import Contas.ContaCorrente;
import Contas.ContaPoupanca;

import java.util.List;

public class Banco {
    private String nome;
    private String cnpj;
    private List<Cliente> clientes;


    private void cadastrarCliente(Cliente cliente){
        clientes.add(cliente);
    }

    private void removerCliente(Cliente cliente){
        clientes.remove(cliente);
    }

    private void abrirContaPoupanca(Cliente cliente){
        ContaPoupanca conta = new ContaPoupanca();
        cliente.adicionarConta(conta);
    }

    public void abrirContaCorrente(Cliente cliente){
        ContaCorrente conta = new ContaCorrente();
        cliente.adicionarConta(conta);
    }


}
