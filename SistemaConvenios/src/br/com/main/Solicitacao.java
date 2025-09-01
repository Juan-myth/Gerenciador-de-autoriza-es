package br.com.main;

public class Solicitacao {
    private Paciente paciente;
    private Operador operador;
    private Status status;

    public Solicitacao(Paciente paciente, Operador operador) {
        this.paciente = paciente;
        this.operador = operador;
        this.status = Status.PENDENTE;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return paciente + " | Operador: " + operador.getNome() + " | Status: " + status;
    }
}
