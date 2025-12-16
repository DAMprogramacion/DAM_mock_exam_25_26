package arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ColeccionAleatoriaTest {

    @Test
    void getArrayRandom100Values() {
        int[] array = ColeccionAleatoria.getArrayRandom100Values();
        //el tamaño que sea 100
        assertEquals(100, array.length, "tamaño incorrecto");

        //que todos los valores estén comprendidos entre 1 y 100 inclusive amboss
        for (int i = 0; i < array.length; i++) {
            assertTrue(array[i] >= 1 && array[1] <= 100);
        }
        
    }

    @Test
    void getAvarageArray() {
        assertEquals(1, ColeccionAleatoria.getAvarageArray(new int[]{1}));
        assertEquals(1, ColeccionAleatoria.getAvarageArray(new int[]{1,1}));
        assertEquals(1.5, ColeccionAleatoria.getAvarageArray(new int[]{1,2}));
        assertEquals(0, ColeccionAleatoria.getAvarageArray(new int[]{}));
        assertNull(ColeccionAleatoria.getAvarageArray(null));
    }
}