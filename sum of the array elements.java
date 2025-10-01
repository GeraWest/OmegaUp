import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            return;
        }
        int N = scanner.nextInt();

        long sum = 0;
        for (int i = 0; i < N; i++) {
            if (scanner.hasNextInt()) {
                sum += scanner.nextInt();
            } else {
                return;
            }
        }

        System.out.println(sum);
    }
}