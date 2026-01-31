package dominio;

public enum Animal {

    AVESTRUZ(1), AGUIA(2), BURRO(3), BORBOLETA(4), CACHORRO(5),
    CABRA(6), CARNEIRO(7), CAMELO(8), COBRA(9), COELHO(10),
    CAVALO(11), ELEFANTE(12), GALO(13), GATO(14), JACARE(15),
    LEAO(16), MACACO(17), PORCO(18), PAVAO(19), PERU(20),
    TOURO(21), TIGRE(22), URSO(23), VEADO(24), VACA(25);

    private final int grupo;

    Animal(int grupo) {
        this.grupo = grupo;
    }

    public int getGrupo() {
        return grupo;
    }

    public static Animal doNumero(int numero) {
        int dezena = numero % 100;

        if (dezena == 0) return VACA;

        int grupoCalculado = (int) Math.ceil(dezena / 4.0);

        for (Animal a : values()) {
            if (a.grupo == grupoCalculado) return a;
        }
        throw  new IllegalArgumentException("Padrin deu erro em calcular o bicho: " + numero);
    }


}
