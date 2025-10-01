import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;

public class Main {

    static class Elemento {
        int valor;
        int indiceOriginal;

        Elemento(int valor, int indiceOriginal) {
            this.valor = valor;
            this.indiceOriginal = indiceOriginal;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            return;
        }
        int N = scanner.nextInt();

        Elemento[] A = new Elemento[N];
        for (int i = 0; i < N; i++) {
            if (scanner.hasNextInt()) {
                A[i] = new Elemento(scanner.nextInt(), i);
            } else {
                return;
            }
        }

        Arrays.sort(A, new Comparator<Elemento>() {
            @Override
            public int compare(Elemento e1, Elemento e2) {
                return Integer.compare(e1.valor, e2.valor);
            }
        });

        int indiceMediana = (N - 1) / 2;
        Elemento mediana = A[indiceMediana];

        System.out.print(mediana.valor);
        System.out.print(" ");
        System.out.println(mediana.indiceOriginal);
    }
}
