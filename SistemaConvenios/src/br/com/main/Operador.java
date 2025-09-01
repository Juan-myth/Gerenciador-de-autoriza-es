package br.com.main;

import java.util.ArrayList;
import java.util.List;

public class Operador extends Colaborador {
    private List<Solicitacao> minhasSolicitacoes = new ArrayList<>();

    public Operador(String nome) {
        super(nome, "Operador");
    }

    public Solicitacao criarSolicitacao(Paciente paciente) {
        Solicitacao solicitacao = new Solicitacao(paciente, this);
        minhasSolicitacoes.add(solicitacao);
        return solicitacao;
    }

    public void listarSolicitacoes() {
        System.out.println("\nSolicitações do Operador " + nome + ":");
        for (Solicitacao s : minhasSolicitacoes) {
            System.out.println(s);
        }
    }
}
