import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        if (!scanner.hasNextInt()) return;
        int a = scanner.nextInt();
        
        if (!scanner.hasNextInt()) return;
        int b = scanner.nextInt();
        
        long result = 1;
        
        for (int i = b + 1; i <= a; i++) {
            result *= i;
        }
        
        System.out.println(result);
    }
}
