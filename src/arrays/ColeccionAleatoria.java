package arrays;

import java.util.List;

/**
 * <p>Es una clase con método estáticos que nos ayudam a tratar array de enteros</p>
 * @author manuel
 * @version 1.0.0
 */
public class ColeccionAleatoria {
    private ColeccionAleatoria() {
    }

    /**
     * <p>Método que crea y devuelve un array de 100 enteros obtenidos de forma aleatoira</p>
     * @return el array con los 100 valores aleatorio
     */
    public static int[] getArrayRandom100Values() {
        final int TAMANNO = 100;
        int[] array = new int[TAMANNO];
        for (int i = 0; i < TAMANNO; i++) {
            int random = (int) (Math.random() * 100 + 1);
            array[i] =  random;
        }
        return array;

    }

    /**
     * <p>Método que pasado un array de enteros devuelve el valor medio</p>
     * <ol>
     *     <li>Ejemplo para el array [1,2] devuelve 1.5</li>
     *     <li>Ejemplo para el array [1] devuelve 1.0</li>
     *     <li>Ejemplo para un array vacío devuelve 0.0</li>
     *     <li>Ejemplo para un parámetro null devuelve null</li>
     * </ol>
     * @param array es un array de números enteros, puede estar vacío e incluso puede ser null
     * @return un valor Double que es la media del array, puede devolver 0.0 e incluso null
     */
    public static Double getAvarageArray(int[] array) {
        if (array == null) return null;
        double sum = 0;
        int sizeArray = array.length;
        if (sizeArray == 0) return 0.0;
        for (int i = 0; i < sizeArray; i++) {
            sum += array[i];
        }
        //return 1.0 * sum / sizeArray;
        return  sum / sizeArray;
    }
    public static List<Integer> getEvenNumberFromArrays(int[] array) {
        return null;
    }





}
