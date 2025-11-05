public class metodoInsercion {

    public int[] sort(int[] array, boolean asc, boolean steps) {
        int comp = 0, swaps = 0;

        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;

            while (j >= 0 && ((asc && array[j] > key) || (!asc && array[j] < key))) {
                comp++;
                array[j + 1] = array[j];
                j--;
                swaps++;
            }
            array[j + 1] = key;

            if (steps) System.out.println("Paso " + i + ": " + java.util.Arrays.toString(array));
        }
        return new int[]{comp, swaps};
    }
}
