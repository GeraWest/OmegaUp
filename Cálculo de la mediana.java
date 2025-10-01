import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());

        int[] a = new int[N];
        st = new StringTokenizer("");
        for (int i = 0; i < N; i++) {
            while (!st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            a[i] = Integer.parseInt(st.nextToken());
        }

        int[] copia = Arrays.copyOf(a, N);
        Arrays.sort(copia);
        int mediana = copia[N / 2];

        int indice = -1;
        for (int i = 0; i < N; i++) {
            if (a[i] == mediana) {
                indice = i;
                break;
            }
        }

        System.out.println(mediana + " " + indice);
    }
}
