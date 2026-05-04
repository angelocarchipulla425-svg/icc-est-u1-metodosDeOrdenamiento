import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arreglo = {12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};

        while (true) {
            System.out.println("\n==== PROGRAMA DE ORDENAMIENTO ====");
            System.out.println("1. Ejecutar ordenamientos");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opcion: ");

            if (!sc.hasNextInt()) {
                System.out.println("Entrada invalida.");
                sc.next();
                continue;
            }

            int opcion = sc.nextInt();

            if (opcion == 2) {
                System.out.println("Programa finalizado.");
                break;
            }

            if (opcion != 1) {
                System.out.println("Opción invalida.");
                continue;
            }

            System.out.print("¿Insercion ascendente? (true/false): ");
            boolean ascInsertion = sc.nextBoolean();

            System.out.print("¿Shell ascendente? (true/false): ");
            boolean ascShell = sc.nextBoolean();

            new Insertion().sort(arreglo.clone(), ascInsertion);
            new Shell().sort(arreglo.clone(), ascShell);
        }

        sc.close();
    }
}