package strategies;

public class ApostaMilharStrategy implements EstrategiaAposta{

    private static final double FATOR_PAGAMENTO = 4000.0;

    @Override
    public boolean verificarVitoria(int numeroApostado, int numeroSorteado) {
        return numeroApostado == numeroSorteado;
    }

    @Override
    public double calcularPagamento(double valorApostado) {
        return valorApostado * FATOR_PAGAMENTO;
    }

    @Override
    public String getNome() {
        return "Aposta na Milhar Seca";
    }
}
