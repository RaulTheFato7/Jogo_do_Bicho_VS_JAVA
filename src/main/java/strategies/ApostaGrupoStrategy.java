package strategies;

import dominio.Animal;

public class ApostaGrupoStrategy implements  EstrategiaAposta {

    private static final double FATOR_PAGAMENTO = 18.0;

    @Override
    public boolean verificarVitoria(int numeroApostado, int numeroSorteado) {
        Animal bichoSorteado = Animal.doNumero(numeroSorteado);

        return bichoSorteado.getGrupo() == numeroApostado;
    }

    @Override
    public double calcularPagamento(double valorApostado) {
        return valorApostado * FATOR_PAGAMENTO;
    }

    @Override
    public String getNome() {
        return "Aposta no Grupo (Bicho)";
    }
}
