public class Insertion {

    public int[] sort(int[] array, boolean asc) {
        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.println("\n==== METODO INSERCION ====\n");
        System.out.println("Arreglo original:");
        imprimirSimple(array);
        System.out.println();

        for (int i = 1; i < array.length; i++) {
            iteraciones++;
            int j = i;

            boolean primeraLinea = true;

            while (j > 0) {
                comparaciones++;

                int a = array[j - 1];
                int b = array[j];

                boolean cambiar = asc ? a > b : a < b;

                if (primeraLinea) {
                    System.out.printf("I%-3d", iteraciones);
                    imprimirInline(array);
                    imprimirDetalle(j - 1, j, a, b, cambiar);
                    primeraLinea = false;
                } else {
                    System.out.print("     ");
                    imprimirInline(array);
                    imprimirDetalle(j - 1, j, a, b, cambiar);
                }

                if (cambiar) {
                    int temp = array[j];
                    array[j] = array[j - 1];
                    array[j - 1] = temp;
                    cambios++;
                    j--;
                } else {
                    break;
                }
            }

            if (primeraLinea) {
                System.out.printf("I%-3d", iteraciones);
                imprimirInline(array);
                System.out.println();
            }

            System.out.println();
        }

        System.out.printf("end  ");
        imprimirSimple(array);
        System.out.println();

        System.out.println("COMPARACIONES = " + comparaciones);
        System.out.println("ITERACIONES   = " + iteraciones);
        System.out.println("CAMBIOS       = " + cambios);

        return new int[]{comparaciones, cambios, iteraciones};
    }

    private void imprimirInline(int[] arr) {
        for (int n : arr) {
            System.out.printf("%6d", n);
        }
    }

    private void imprimirSimple(int[] arr) {
        for (int n : arr) {
            System.out.printf("%6d", n);
        }
        System.out.println();
    }

    private void imprimirDetalle(int a, int b, int va, int vb, boolean cambio) {
        System.out.printf("      a=%d   b=%d   [a]=%d   [b]=%d   cambio=%s%n",
                a, b, va, vb, cambio ? "si" : "no");
    }
}