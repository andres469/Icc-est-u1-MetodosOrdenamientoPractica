public class BurbujaMejorado {

    public int[] sort(int[] array, boolean asc, boolean steps) {
        int comp = 0, swaps = 0;

        for (int i = 0; i < array.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < array.length - 1 - i; j++) {
                comp++;
                if ((asc && array[j] > array[j + 1]) || (!asc && array[j] < array[j + 1])) {
                    int t = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = t;
                    swaps++;
                    swapped = true;
                }
            }
            if (steps) System.out.println("Paso " + (i+1) + ": " + java.util.Arrays.toString(array));
            if (!swapped) break;
        }
        return new int[]{comp, swaps};
    }
}
