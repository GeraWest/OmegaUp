import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabra = sc.nextLine();
        sc.close();

        Map<Character, Integer> mapa = new HashMap<>();
        for (char c : palabra.toCharArray()) {
            mapa.put(c, mapa.getOrDefault(c, 0) + 1);
        }

        List<Character> lista = new ArrayList<>(mapa.keySet());
        Collections.sort(lista);

        StringBuilder resultado = new StringBuilder();
        for (char c : lista) {
            resultado.append(mapa.get(c)).append(c);
        }

        System.out.println(resultado.toString());
    }
}
