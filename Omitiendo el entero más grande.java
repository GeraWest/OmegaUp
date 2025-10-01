import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int N = scanner.nextInt();
        
        List<Integer> sequence = new ArrayList<>();
        int maxNumber = 0;
        
        for (int i = 0; i < N; i++) {
            if (!scanner.hasNextInt()) return;
            int current = scanner.nextInt();
            sequence.add(current);
            if (i == 0 || current > maxNumber) {
                maxNumber = current;
            }
        }
        
        List<Integer> resultSequence = new ArrayList<>();
        for (int num : sequence) {
            if (num != maxNumber) {
                resultSequence.add(num);
            }
        }
        
        int M = resultSequence.size();
        System.out.print(M);
        for (int num : resultSequence) {
            System.out.print(" " + num);
        }
        System.out.println();
    }
}
