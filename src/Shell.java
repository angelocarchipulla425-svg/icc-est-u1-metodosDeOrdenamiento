public class Shell {

    public int[] sort(int[] array, boolean asc) {
        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.println("\n==== METODO SHELL ====\n");
        System.out.println("Arreglo original:");
        imprimirSimple(array);
        System.out.println();

        for (int gap = array.length / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < array.length; i++) {
                int j = i;
                boolean primeraLinea = true;

                while (j >= gap) {
                    iteraciones++;
                    comparaciones++;

                    int a = array[j - gap];
                    int b = array[j];

                    boolean cambiar = asc ? a > b : a < b;

                    if (primeraLinea) {
                        System.out.printf("I%-3d", iteraciones);
                        imprimirInline(array);
                        imprimirDetalle(gap, j - gap, j, a, b, cambiar);
                        primeraLinea = false;
                    } else {
                        System.out.print("     ");
                        imprimirInline(array);
                        imprimirDetalle(gap, j - gap, j, a, b, cambiar);
                    }

                    if (cambiar) {
                        int temp = array[j];
                        array[j] = array[j - gap];
                        array[j - gap] = temp;
                        cambios++;
                        j -= gap;
                    } else {
                        break;
                    }
                }

                if (primeraLinea) {
                    System.out.printf("I%-3d", iteraciones + 1);
                    imprimirInline(array);
                    System.out.println();
                    iteraciones++;
                }

                System.out.println();
            }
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

    private void imprimirDetalle(int gap, int a, int b, int va, int vb, boolean cambio) {
        System.out.printf("      gap=%d   a=%d   b=%d   [a]=%d   [b]=%d   cambio=%s%n",
                gap, a, b, va, vb, cambio ? "si" : "no");
    }
}