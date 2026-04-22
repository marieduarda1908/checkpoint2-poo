package br.com.fiap;

public class caminhao extends veiculo {
    private int eixos;

    public caminhao(String placa, double capacidade, int eixos) {
        super(placa, capacidade);
        this.eixos = eixos;
    }

    public int getEixos() {
        return eixos;
    }

    public void setEixos(int eixos) {
        this.eixos = eixos;
    }

    @Override
    public String getTipo() {
        return "Caminhao";
    }
}