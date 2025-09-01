package br.com.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Operador> operadores = new ArrayList<>();
        List<Gestor> gestores = new ArrayList<>();
        List<Solicitacao> solicitacoes = new ArrayList<>();
        List<Paciente> pacientes = new ArrayList<>();

        while (true) {
            System.out.println("\n===== SISTEMA DE GERENCIAMENTO DE SOLICITAÇÕES =====");
            System.out.println("1 - Cadastrar Operador");
            System.out.println("2 - Cadastrar Gestor");
            System.out.println("3 - Cadastrar Paciente");
            System.out.println("4 - Criar Solicitação (Operador)");
            System.out.println("5 - Listar Solicitações do Operador");
            System.out.println("6 - Gerenciar Solicitações (Gestor)");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1 -> {
                    System.out.print("Nome do Operador: ");
                    String nomeOp = sc.nextLine();
                    operadores.add(new Operador(nomeOp));
                }
                case 2 -> {
                    System.out.print("Nome do Gestor: ");
                    String nomeGestor = sc.nextLine();
                    gestores.add(new Gestor(nomeGestor));
                }
                case 3 -> {
                    System.out.print("Nome do Paciente: ");
                    String nomeP = sc.nextLine();
                    System.out.print("Telefone: ");
                    String tel = sc.nextLine();
                    System.out.print("Convênio: ");
                    String conv = sc.nextLine();
                    System.out.print("Número da Carteirinha: ");
                    String cart = sc.nextLine();
                    pacientes.add(new Paciente(nomeP, tel, conv, cart));
                }
                case 4 -> {
                    if (operadores.isEmpty() || pacientes.isEmpty()) {
                        System.out.println("Necessário ter operador e paciente cadastrados!");
                        break;
                    }
                    System.out.println("Escolha um Operador:");
                    for (int i = 0; i < operadores.size(); i++) {
                        System.out.println(i + " - " + operadores.get(i).getNome());
                    }
                    int idxOp = sc.nextInt(); sc.nextLine();

                    System.out.println("Escolha um Paciente:");
                    for (int i = 0; i < pacientes.size(); i++) {
                        System.out.println(i + " - " + pacientes.get(i));
                    }
                    int idxP = sc.nextInt(); sc.nextLine();

                    Solicitacao s = operadores.get(idxOp).criarSolicitacao(pacientes.get(idxP));
                    solicitacoes.add(s);
                    System.out.println("Solicitação criada!");
                }
                case 5 -> {
                    if (operadores.isEmpty()) {
                        System.out.println("Nenhum operador cadastrado!");
                        break;
                    }
                    System.out.println("Escolha um Operador:");
                    for (int i = 0; i < operadores.size(); i++) {
                        System.out.println(i + " - " + operadores.get(i).getNome());
                    }
                    int idx = sc.nextInt(); sc.nextLine();
                    operadores.get(idx).listarSolicitacoes();
                }
                case 6 -> {
                    if (gestores.isEmpty() || solicitacoes.isEmpty()) {
                        System.out.println("Necessário ter gestor e solicitações!");
                        break;
                    }
                    System.out.println("Escolha um Gestor:");
                    for (int i = 0; i < gestores.size(); i++) {
                        System.out.println(i + " - " + gestores.get(i).getNome());
                    }
                    int idxG = sc.nextInt(); sc.nextLine();
                    Gestor g = gestores.get(idxG);

                    g.gerenciarSolicitacoes(solicitacoes);
                    System.out.print("Digite o índice da solicitação para gerenciar: ");
                    int idxS = sc.nextInt(); sc.nextLine();
                    System.out.print("1 - Autorizar | 2 - Negar: ");
                    int acao = sc.nextInt(); sc.nextLine();

                    if (acao == 1) g.autorizarSolicitacao(solicitacoes.get(idxS));
                    else g.negarSolicitacao(solicitacoes.get(idxS));
                }
                case 0 -> {
                    System.out.println("Saindo...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Opção inválida!");
            }
        }
    }
}
