package br.dev.fernanda.leitura_escrita.model;

public class Contato {
    public String id;
    public String nome;
    public String email;
    public String telefone;

    public String separarDadosContato(){
        String separaDadosContato = id + " ; " + nome + " ; " + email + " ; " + telefone + "\n";
        return separaDadosContato;
    }
    }

