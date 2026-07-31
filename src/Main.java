import ordenamiento.MinHeap;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MinHeap heap = new MinHeap();
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\nMenu Min-Heap");
            System.out.println("1. Insertar dato");
            System.out.println("2. Eliminar mínimo");
            System.out.println("3. Ver mínimo");
            System.out.println("4. Construir Heap");
            System.out.println("5. Mostrar arreglo");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese el numero: ");
                        int valor = Integer.parseInt(scanner.nextLine());
                        heap.insertar(valor);
                        System.out.println("Dato insertado.");
                        break;
                    case 2:
                        int min = heap.eliminarMin();
                        System.out.println("El mínimo eliminado es: " + min);
                        break;
                    case 3:
                        System.out.println("El mínimo actual es: " + heap.peek());
                        break;
                    case 4:
                        System.out.print("¿Cuántos números desea ingresar?: ");
                        int cantidad = Integer.parseInt(scanner.nextLine());

                        ArrayList<Integer> datos = new ArrayList<>();
                        System.out.print("Ingrese los " + cantidad + " números separados por espacio: ");

                        for (int i = 0; i < cantidad; i++) {
                            datos.add(scanner.nextInt());
                        }
                        scanner.nextLine();

                        heap.heapify(datos);
                        System.out.println("Estructura convertida a Heap.");
                        break;
                    case 5:
                        System.out.println(heap.toString());
                        break;
                    case 6:
                        System.out.println("Saliendo.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println("Error: Ingrese un dato válido o verifique el estado del heap.");
            }
        } while (opcion != 6);

        scanner.close();
    }
}