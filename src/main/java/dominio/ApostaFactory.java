package dominio;

import strategies.ApostaGrupoStrategy;
import strategies.ApostaMilharStrategy;

public class ApostaFactory {

    public static Aposta criarApostaGrupo(int grupo, double valor) {
        if (grupo < 1 || grupo > 25) {
            throw new IllegalArgumentException("Grupo invalido, Escolhe entre 1 e 25 padrinho.");
        }
        return  new Aposta(grupo, valor, new ApostaGrupoStrategy());
    }

    public static Aposta criarApostaMilhar(int milhar, double valor) {
        if (milhar < 0 || milhar > 9999) {
            throw  new IllegalArgumentException("Milhar invalida! Escolhe entre 0000 e 9999 padrinho.");
        }
        return new Aposta(milhar, valor, new ApostaMilharStrategy());
    }
}
