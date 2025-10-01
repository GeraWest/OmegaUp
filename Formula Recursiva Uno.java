import java.util.Scanner;

public class Main {
    private static long[] memo = new long[61];

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        
        if (n < 1 || n > 60) return;
        
        for (int i = 1; i <= 5; i++) {
            memo[i] = 1;
        }
        
        for (int i = 6; i <= n; i++) {
            memo[i] = memo[i - 2] * 5;
        }
        
        System.out.println(memo[n]);
    }
}
