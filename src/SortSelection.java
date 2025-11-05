public class SortSelection {

    public int[] sort(int[] array, boolean asc, boolean steps) {
        int comp = 0, swaps = 0;
        int n = array.length;

        for (int i = 0; i < n - 1; i++) {
            int idx = i;
            for (int j = i + 1; j < n; j++) {
                comp++;
                if ((asc && array[j] < array[idx]) || (!asc && array[j] > array[idx])) {
                    idx = j;
                }
            }

            int temp = array[idx];
            array[idx] = array[i];
            array[i] = temp;
            swaps++;

            if (steps) System.out.println("Paso " + (i+1) + ": " + java.util.Arrays.toString(array));
        }
        return new int[]{comp, swaps};
    }
}
