import java.util.Scanner;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int N = scanner.nextInt();
        
        int[][] matrix = new int[N][N];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (!scanner.hasNextInt()) return;
                matrix[i][j] = scanner.nextInt();
            }
        }

        if (N == 0) {
            System.out.println(1);
            return;
        }

        int targetSum = 0;
        for (int j = 0; j < N; j++) {
            targetSum += matrix[0][j];
        }

        for (int i = 1; i < N; i++) {
            int rowSum = 0;
            for (int j = 0; j < N; j++) {
                rowSum += matrix[i][j];
            }
            if (rowSum != targetSum) {
                System.out.println(0);
                return;
            }
        }

        for (int j = 0; j < N; j++) {
            int colSum = 0;
            for (int i = 0; i < N; i++) {
                colSum += matrix[i][j];
            }
            if (colSum != targetSum) {
                System.out.println(0);
                return;
            }
        }

        int principalDiagonalSum = 0;
        int secondaryDiagonalSum = 0;

        for (int i = 0; i < N; i++) {
            principalDiagonalSum += matrix[i][i];
            secondaryDiagonalSum += matrix[i][N - 1 - i];
        }

        if (principalDiagonalSum != targetSum || secondaryDiagonalSum != targetSum) {
            System.out.println(0);
            return;
        }
        
        System.out.println(1);
    }
}
