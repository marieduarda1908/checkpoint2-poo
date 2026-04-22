package br.com.fiap;

public abstract class veiculo {
    private String placa;
    private double capacidade;

    public veiculo(String placa, double capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("Capacidade deve ser maior que zero");
        }
        this.placa = placa;
        this.capacidade = capacidade;
    }

    public String getPlaca() {
        return placa;
    }

    public double getCapacidade() {
        return capacidade;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setCapacidade(double capacidade) {
        if (capacidade > 0) {
            this.capacidade = capacidade;
        }
    }

    public abstract String getTipo();
}