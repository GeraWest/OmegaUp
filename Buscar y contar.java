import java.util.Scanner;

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

        if (!scanner.hasNextInt()) return;
        int B = scanner.nextInt();
        
        int count = 0;

        for (int number : array) {
            if (number == B) {
                count++;
            }
        }
        
        System.out.println(count);
        scanner.close();
    }
}
