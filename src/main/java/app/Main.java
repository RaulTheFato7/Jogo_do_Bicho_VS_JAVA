package app;

import dominio.Animal;
import dominio.ApostaFactory;
import servico.BancaService;

public class Main {
    public static void main(String[] args){
        BancaService banca = new BancaService();

        banca.adicionarObservador((numero, lucro) -> {
            Animal bicho = Animal.doNumero(numero);
            System.out.printf("SORTEIO: %04d (%-10s) | Lucro Banca: R$ %8.2f%n",
                    numero, bicho, lucro);
        });

        System.out.println("--- SIMULANDO 1000 RODADAS ---");

        for (int i = 0; i < 1000; i++) {

            banca.registrarAposta(ApostaFactory.criarApostaGrupo(1, 10.0));
            banca.registrarAposta(ApostaFactory.criarApostaMilhar(7777, 1.0));
            banca.realizarSorteio();
        }

        System.out.println("\n--------------------------------");
        System.out.println("SALDO FINAL DA BANCA: R$ " + String.format("%.2f", banca.getSaldoBanca()));
        System.out.println("Conclusão: Mesmo com vitórias eventuais dos jogadores,");
        System.out.println("a estatística garante que a banca termine positiva.");
    }
}
