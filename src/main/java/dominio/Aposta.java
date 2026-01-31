package dominio;

import strategies.EstrategiaAposta;

public class Aposta {

    private final int numeroEscolhido;
    private final double valor;
    private final EstrategiaAposta estrategia;

    protected Aposta(int numeroEscolhido, double valor, EstrategiaAposta estrategia) {
        this.numeroEscolhido = numeroEscolhido;
        this.valor = valor;
        this.estrategia = estrategia;
    }

    public double processarSorteio(int numeroSorteado) {
        if (estrategia.verificarVitoria(numeroEscolhido, numeroSorteado)) {
            return estrategia.calcularPagamento(valor);
        }
        return 0.0;
    }
    public double getValor() { return valor; }
}
