import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int N = scanner.nextInt();

        int[] seqA = new int[N];
        for (int i = 0; i < N; i++) {
            if (!scanner.hasNextInt()) return;
            seqA[i] = scanner.nextInt();
        }

        int[] seqB = new int[N];
        for (int i = 0; i < N; i++) {
            if (!scanner.hasNextInt()) return;
            seqB[i] = scanner.nextInt();
        }

        boolean allGreater = true;

        for (int i = 0; i < N; i++) {
            if (seqA[i] <= seqB[i]) {
                allGreater = false;
                break;
            }
        }

        if (allGreater) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }

        scanner.close();
    }
}
