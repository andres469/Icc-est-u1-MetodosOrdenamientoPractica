public class SortSelecction {

    public void sort(int[] array, boolean ascending, boolean showSteps){
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (ascending) {
                    if (array[j] < array[minIndex]) {
                        minIndex = j;
                    }
                } else {
                    if (array[j] > array[minIndex]) {
                        minIndex = j;
                    }
                }
            }
            // Swap the found minimum element with the first element
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;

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
