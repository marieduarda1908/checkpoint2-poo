package br.com.fiap;

public class Principal {
    public static void main(String[] args) {

        veiculo v = new caminhao("ABC1234", 500.0, 6);

        pacote p = new pacote("BR999", 10.5);

        rota r = new rota(p, v);
        r.iniciarEntrega();
    }
}