package arrays;

public class ColeccionAleatoria {
    public static int[] getArrayRandom100Values() {
        final int TAMANNO = 100;
        int[] array = new int[TAMANNO];
        for (int i = 0; i < TAMANNO; i++) {
            int random = (int) (Math.random() * 100 + 1);
            array[i] =  random;
        }
        return array;

    }
}
