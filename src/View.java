
import java.util.Scanner;

public class View {
    private final Scanner scanner;
    public View(){
        System.out.println("Metodos de ordenamineto");
         scanner = new Scanner(System.in);;
    }

    public void showMenu(){
        System.out.println("\n Menu metodos");
        System.out.println("1. Burbuja");
        System.out.println("2. Seleccion");
        System.out.println("3. Insercion");
        System.out.println("4. Salir");
        System.out.println("Elija una opcion: ");
    }

    public int inputOption(int max){
        int option =-1;
        while (true) { 
            if (scanner.hasNextInt()) {
                option=scanner.nextInt();
                if (option>=1&& option<=max) {
                    break;
                }
            }
            else{
                scanner.next();
            }
            System.out.println("Opcion Invalida ingrese otra ves");
            
        }
        return option;
    }

    public void shorOrder(){
        System.out.println("Seleccione el Orden");
        System.out.println("1. Ascendente");
        System.out.println("2. Descendente");
        System.out.println("Elija una opcion: " );

    }

    public  void showPasosMenu(){
        System.out.println("ver los pasos");
        System.out.println("1. Si");
        System.out.println("2. No");
        System.out.println("Elija una opcion: " );
    }
    
}
