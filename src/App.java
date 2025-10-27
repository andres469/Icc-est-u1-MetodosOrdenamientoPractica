public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        View view = new View();
        view.shorOrder();
        view.showMenu();
        view.inputOption(4);
        int[] numeros =new int[]{5,3,8,6,2};
        while (true) { 
            view.showMenu();
            int option=view.inputOption(4);
            int orden=view.inputOption(2);
                    boolean orderOpt=orden==1;
                    view.showPasosMenu();
                    int pasos=view.inputOption(2);
                    SortSelecction sortSelecction=new SortSelecction();
            switch (option) {
                case 1:
                    System.out.println("Burbuja");
                    sortSelecction.sort(numeros, orderOpt, pasos==1);
                    break;
                case 2:
                    System.out.println("Seleccion");
                    sortSelecction.sort(numeros, orderOpt, pasos==1);
                    break;
                case 3:
                    System.out.println("insercion");
                    break;  
                case 4:
                    System.out.println("Salir");
                    System.exit(0);
                    break;
            
                default:

                    break;
            }
        }

    }
}
