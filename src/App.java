import java.util.Arrays;

public class App {

    private static final int[] ARREGLO_ORIGINAL = {19, 24, -19, -28, 5, 30, -12, 34, -9, 52, 0, 45};

    public static void main(String[] args) {
        View view = new View();

        System.out.println("=================================================");
        System.out.println("   ALGORITMOS DE ORDENAMIENTO - UPS");
        System.out.println("=================================================");

        while (true) {
            view.printArray("Arreglo Original", ARREGLO_ORIGINAL);
            
            view.showMenu();
            int opcion = view.inputOption(4, "Seleccione el método de ordenamiento: ");

            if (opcion == 4) {
                System.out.println("Saliendo... Gracias!");
                break;
            }

            view.showOrder();
            boolean asc = view.inputOption(2, "Ascendente(1) / Descendente(2): ") == 1;

            view.showPasosMenu();
            boolean steps = view.inputOption(2, "Mostrar pasos? (1=Sí, 2=No): ") == 1;

            int[] copia = Arrays.copyOf(ARREGLO_ORIGINAL, ARREGLO_ORIGINAL.length);
            int[] metricas = new int[2];

            switch (opcion) {
                case 1:
                    System.out.println("\n--- MÉTODO SELECCIÓN ---");
                    SortSelection sel = new SortSelection();
                    metricas = sel.sort(copia, asc, steps);
                    break;
                case 2:
                    System.out.println("\n--- MÉTODO INSERCIÓN ---");
                    metodoInsercion ins = new metodoInsercion();
                    metricas = ins.sort(copia, asc, steps);
                    break;
                case 3:
                    System.out.println("\n--- MÉTODO BURBUJA MEJORADO ---");
                    BurbujaMejorado bur = new BurbujaMejorado();
                    metricas = bur.sort(copia, asc, steps);
                    break;
            }

            System.out.println("\n-- FIN DEL MÉTODO --");
            view.printArray("Arreglo Ordenado", copia);
            System.out.println("Comparaciones Totales -> " + metricas[0]);
            System.out.println("Cambios Totales -> " + metricas[1]);
            System.out.println("=================================================\n");
        }
    }
}
