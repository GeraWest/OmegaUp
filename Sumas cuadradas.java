import java.util.*;

public class Main {
    static int N, K;
    static int[][][] dp;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        K = sc.nextInt();
        sc.close();

        dp = new int[N + 1][K + 1][101]; // porque sqrt(10000) = 100
        for (int[][] a : dp) {
            for (int[] b : a) {
                Arrays.fill(b, -1);
            }
        }

        System.out.println(contar(N, K, 1));
    }

    static int contar(int n, int k, int start) {
        if (k == 0) return (n == 0) ? 1 : 0;
        if (n < 0) return 0;
        if (start > 100) return 0; // no hay cuadrados mayores a 100^2 = 10000

        if (dp[n][k][start] != -1) return dp[n][k][start];

        int total = 0;
        for (int i = start; i * i <= n; i++) {
            total += contar(n - i * i, k - 1, i);
        }

        dp[n][k][start] = total;
        return total;
    }
}