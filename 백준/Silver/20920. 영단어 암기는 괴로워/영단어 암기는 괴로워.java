import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int[] arr = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        int n = arr[0];
        int m = arr[1];

        Map<String, Integer> wordCount = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String word = bufferedReader.readLine();
            if (word.length() >= m) {
                wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
            }
        }

        List<String> words = new ArrayList<>(wordCount.keySet());

        words.sort((w1, w2) -> {
            int c1 = wordCount.get(w1);
            int c2 = wordCount.get(w2);

            if (c1 != c2) {
                return Integer.compare(c2, c1);
            }

            if (w1.length() != w2.length()) {
                return Integer.compare(w2.length(), w1.length());
            }

            return w1.compareTo(w2);
        });

        StringBuilder stringBuilder = new StringBuilder();
        for (String word : words) {
            stringBuilder.append(word).append('\n');
        }

        System.out.print(stringBuilder);
    }
}