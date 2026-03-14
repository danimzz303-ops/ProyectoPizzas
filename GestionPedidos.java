import java.util.Scanner;

public class GestionPedidos {
    public static void main(String[] args) {
        PilaManual pilaUndo = new PilaManual();
        PilaManual pilaRedo = new PilaManual();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- PIZZERIA: SISTEMA UNDO/REDO ---");
            System.out.println("1. Registrar Pizza");
            System.out.println("2. Deshacer (Undo)");
            System.out.println("3. Rehacer (Redo)");
            System.out.println("4. Ver pedido en tope");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();
                    String[] ing = new String[3];
                    for(int i=0; i<3; i++){
                        System.out.print("Ingrediente " + (i+1) + ": ");
                        ing[i] = sc.nextLine();
                    }
                    pilaUndo.push(new Pizza(n, ing));
                    while(!pilaRedo.isEmpty()) pilaRedo.pop();
                    break;
                case 2:
                    if(!pilaUndo.isEmpty()){
                        Pizza p = pilaUndo.pop();
                        pilaRedo.push(p);
                        System.out.println("Deshecho: " + p);
                    }
                    break;
                case 3:
                    if(!pilaRedo.isEmpty()){
                        Pizza p = pilaRedo.pop();
                        pilaUndo.push(p);
                        System.out.println("Rehecho: " + p);
                    }
                    break;
                case 4:
                    System.out.println("Actual: " + pilaUndo.peek());
                    break;
            }
        } while (opcion != 0);
    }
}