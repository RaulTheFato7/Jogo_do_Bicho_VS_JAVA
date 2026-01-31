package servico;

import dominio.Aposta;
import observer.ObservadorSorteio;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BancaService {
    private List<Aposta> apostas = new ArrayList<>();
    private List<ObservadorSorteio> observadores = new ArrayList<>();

    private double saldoBanca = 0;
    private Random random = new Random();

    public void registrarAposta(Aposta aposta) {
        apostas.add(aposta);
        saldoBanca += aposta.getValor();
    }

    public void adicionarObservador(ObservadorSorteio obs) {
        observadores.add(obs);
    }

    public void realizarSorteio() {
        int numeroSorteado = random.nextInt(10000);
        double pagamentoDaRodada = 0;

        for ( Aposta aposta : apostas) {
            pagamentoDaRodada += aposta.processarSorteio(numeroSorteado);
        }
        saldoBanca -= pagamentoDaRodada;
        double lucroRodada = apostas.stream().mapToDouble(Aposta::getValor).sum() -
                pagamentoDaRodada;

        notificarObservadores(numeroSorteado, lucroRodada);
        apostas.clear();
    }
    private void notificarObservadores(int numero, double lucro) {
        for (ObservadorSorteio obs : observadores) {
            obs.aoSortear(numero, lucro);
        }
    }
    public double getSaldoBanca(){return saldoBanca;}
}