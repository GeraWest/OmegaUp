import java.util.Scanner;

public class Main {

    private static final int MOD = 2017;

    private static int[][] multiply(int[][] A, int[][] B) {
        int[][] C = new int[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                long sum = 0; 
                for (int k = 0; k < 2; k++) {
                    sum = (sum + (long)A[i][k] * B[k][j]) % MOD;
                }
                C[i][j] = (int) sum;
            }
        }
        return C;
    }

    private static int[][] power(int[][] M, long n) {
        int[][] result = {
            {1, 0},
            {0, 1}
        };

        int[][] F = new int[2][2];
        F[0][0] = M[0][0];
        F[0][1] = M[0][1];
        F[1][0] = M[1][0];
        F[1][1] = M[1][1];

        while (n > 0) {
            if ((n & 1) == 1) {
                result = multiply(result, F);
            }
            F = multiply(F, F);
            n >>= 1; 
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        if (!scanner.hasNextLong()) {
            return;
        }
        long n = scanner.nextLong();
        
        if (n == 0) {
            System.out.println(0);
            return;
        }
        if (n == 1 || n == 2) {
            System.out.println(1); 
            return;
        }

        int[][] M = {
            {1, 1},
            {1, 0}
        };

        int[][] M_n_minus_1 = power(M, n - 1);
        System.out.println(M_n_minus_1[0][0]);
    }
}
