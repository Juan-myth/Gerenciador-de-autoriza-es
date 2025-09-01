package br.com.main;

public abstract class Colaborador {
    protected String nome;
    protected String funcao;

    public Colaborador(String nome, String funcao) {
        this.nome = nome;
        this.funcao = funcao;
    }

    public String getNome() {
        return nome;
    }

    public String getFuncao() {
        return funcao;
    }
}
