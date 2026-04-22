package br.com.fiap;

public class moto extends veiculo {
    private boolean bau;

    public moto(String placa, double capacidade, boolean bau) {
        super(placa, capacidade);
        this.bau = bau;
    }

    public boolean hasBau() {
        return bau;
    }

    public void setBau(boolean bau) {
        this.bau = bau;
    }

    @Override
    public String getTipo() {
        return "Moto";
    }
}