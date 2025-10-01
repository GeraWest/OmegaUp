import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        final int SIZE = 3;
        int[][] matrix = new int[SIZE][SIZE];

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (!scanner.hasNextInt()) return;
                matrix[i][j] = scanner.nextInt();
            }
        }
        
        int principalSum = 0;
        int secondarySum = 0;

        for (int i = 0; i < SIZE; i++) {
            principalSum += matrix[i][i];
            secondarySum += matrix[i][SIZE - 1 - i];
        }
        
        if (principalSum == secondarySum) {
            System.out.println("Tesoro encontrado");
        } else {
            System.out.println("Sigue buscando");
        }

        scanner.close();
    }
}
