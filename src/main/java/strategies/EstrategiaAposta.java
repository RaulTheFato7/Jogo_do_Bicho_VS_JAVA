package strategies;

public interface EstrategiaAposta {

    boolean verificarVitoria(int numeroApostado, int numeroSorteado);
    double calcularPagamento(double valorApostado);
    String getNome();
}
