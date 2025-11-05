import java.util.Scanner;

public class View {
    private final Scanner scanner;

    public View() {
        scanner = new Scanner(System.in);
    }

    public void showMenu() {
        System.out.println("\n1. Selección");
        System.out.println("2. Inserción");
        System.out.println("3. Burbuja Mejorado");
        System.out.println("4. Salir");
    }

    public int inputOption(int max, String msg) {
        System.out.print(msg);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Entrada inválida. Intente nuevamente: ");
        }
        int op = scanner.nextInt();
        if (op < 1 || op > max) return inputOption(max, msg);
        return op;
    }

    public void showOrder() {
        System.out.println("\nSeleccione el orden:");
        System.out.println("1. Ascendente");
        System.out.println("2. Descendente");
    }

    public void showPasosMenu() {
        System.out.println("\n¿Desea ver los pasos?");
        System.out.println("1. Sí");
        System.out.println("2. No");
    }

    public void printArray(String titulo, int[] array) {
        System.out.print(titulo + " -> ");
        for (int num : array) System.out.print(num + " ");
        System.out.println();
    }
}
