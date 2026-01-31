package dominio;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AnimalTest {

    @Test
    void deveIdentificarAvestruzCorretamente() {
        // Grupo 1 vai de 01 a 04
        assertEquals(Animal.AVESTRUZ, Animal.doNumero(101)); // Final 01
        assertEquals(Animal.AVESTRUZ, Animal.doNumero(4));   // Final 04
    }

    @Test
    void deveIdentificarVacaNoZeroZero() {
        // Caso especial do jogo do bicho
        assertEquals(Animal.VACA, Animal.doNumero(1200));
    }

    @Test
    void deveIdentificarCobra() {
        // Grupo 9 (Cobra) -> 33, 34, 35, 36
        assertEquals(Animal.COBRA, Animal.doNumero(33));
        assertEquals(Animal.COBRA, Animal.doNumero(36));
    }
}
