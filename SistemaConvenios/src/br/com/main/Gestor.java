package br.com.main;

import java.util.List;

public class Gestor extends Colaborador {
    public Gestor(String nome) {
        super(nome, "Gestor");
    }

    public void gerenciarSolicitacoes(List<Solicitacao> todasSolicitacoes) {
        System.out.println("\n--- GERENCIAMENTO DE SOLICITAÇÕES ---");
        for (int i = 0; i < todasSolicitacoes.size(); i++) {
            System.out.println(i + " - " + todasSolicitacoes.get(i));
        }
    }

    public void autorizarSolicitacao(Solicitacao s) {
        s.setStatus(Status.AUTORIZADO);
        System.out.println("Solicitação autorizada com sucesso!");
    }

    public void negarSolicitacao(Solicitacao s) {
        s.setStatus(Status.NEGADO);
        System.out.println("Solicitação negada com sucesso!");
    }
}
