import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        final int N = 3;
        final int TARGET_SUM = 15;
        
        int[][] matrix = new int[N][N];
        
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (!scanner.hasNextInt()) {
                    System.out.println("NO");
                    return;
                }
                matrix[i][j] = scanner.nextInt();
            }
        }
        
        for (int i = 0; i < N; i++) {
            int rowSum = 0;
            for (int j = 0; j < N; j++) {
                rowSum += matrix[i][j];
            }
            if (rowSum != TARGET_SUM) {
                System.out.println("NO");
                return;
            }
        }

        for (int j = 0; j < N; j++) {
            int colSum = 0;
            for (int i = 0; i < N; i++) {
                colSum += matrix[i][j];
            }
            if (colSum != TARGET_SUM) {
                System.out.println("NO");
                return;
            }
        }

        int mainDiagSum = 0;
        for (int i = 0; i < N; i++) {
            mainDiagSum += matrix[i][i];
        }
        if (mainDiagSum != TARGET_SUM) {
            System.out.println("NO");
            return;
        }

        int antiDiagSum = 0;
        for (int i = 0; i < N; i++) {
            antiDiagSum += matrix[i][N - 1 - i];
        }
        if (antiDiagSum != TARGET_SUM) {
            System.out.println("NO");
            return;
        }

        System.out.println("SI");
    }
}
