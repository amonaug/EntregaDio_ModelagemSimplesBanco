package Models;

import Contas.Conta;

public class Cliente {
    private String nome;
    private String cpf;
    private String endereco;
    private String telefone;
    private Conta conta;
    private String email;

    public Cliente(String nome, String cpf, String endereco, String telefone, String email){
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
    }

    public void adicionarConta(Conta conta){
        this.conta = conta;
    }
}
