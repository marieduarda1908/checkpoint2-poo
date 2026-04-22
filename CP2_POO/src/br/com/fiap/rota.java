package br.com.fiap;

public class rota {
    private pacote pacote;
    private veiculo veiculo;

    public rota(pacote pacote, veiculo veiculo) {
        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public void iniciarEntrega() {
        System.out.println("Levando pacote " + pacote.getCodigo() +
                " no veiculo " + veiculo.getTipo() +
                " - Placa: " + veiculo.getPlaca());

        pacote.atualizarStatus("Em transporte");
    }
}