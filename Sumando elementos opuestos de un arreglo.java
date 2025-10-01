import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int N = scanner.nextInt();

        int[] array = new int[N];
        for (int i = 0; i < N; i++) {
            if (!scanner.hasNextInt()) return;
            array[i] = scanner.nextInt();
        }

        StringBuilder output = new StringBuilder();
        int halfN = N / 2;

        for (int i = 0; i < halfN; i++) {
            int lastIndex = N - 1 - i;
            int sum = array[i] + array[lastIndex];
            output.append(sum).append(" ");
        }

        System.out.println(output.toString().trim());
        scanner.close();
    }
}
