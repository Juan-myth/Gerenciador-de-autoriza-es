package br.com.main;

public class Paciente {
    private String nome;
    private String telefone;
    private String convenio;
    private String numeroCarteirinha;

    public Paciente(String nome, String telefone, String convenio, String numeroCarteirinha) {
        this.nome = nome;
        this.telefone = telefone;
        this.convenio = convenio;
        this.numeroCarteirinha = numeroCarteirinha;
    }

    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public String getConvenio() { return convenio; }
    public String getNumeroCarteirinha() { return numeroCarteirinha; }

    @Override
    public String toString() {
        return "Paciente: " + nome + " | Convênio: " + convenio + " | Carteirinha: " + numeroCarteirinha;
    }
}
