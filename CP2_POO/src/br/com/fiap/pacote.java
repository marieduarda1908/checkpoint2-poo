package br.com.fiap;

public class pacote {
    private String codigo;
    private double peso;
    private String status;

    public pacote(String codigo, double peso) {
        this.codigo = codigo;
        this.peso = peso;
        this.status = "Pendente";
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPeso() {
        return peso;
    }

    public String getStatus() {
        return status;
    }

    public void atualizarStatus(String status) {
        this.status = status;
    }
}