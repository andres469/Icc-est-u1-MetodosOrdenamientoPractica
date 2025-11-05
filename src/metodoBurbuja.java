public class metodoBurbuja {
    public void sort(int[] array, boolean ascending, boolean showSteps) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if ((ascending && array[j] > array[j + 1]) || (!ascending && array[j] < array[j + 1])) {
                    // swap array[j] and array[j+1]
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
            if (showSteps) {
                System.out.print("Step " + (i + 1) + ": ");
                printArray(array);
            }
        }
        System.out.println("Sorted array: ");
        printArray(array);
    }

    private void printArray(int[] array) {
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    
}
