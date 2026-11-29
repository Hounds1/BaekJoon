import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int len = Integer.parseInt(bufferedReader.readLine());
        int[] arr = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        int[] tmp = Arrays.copyOf(arr, len);
        Arrays.sort(tmp);

        Map<Integer, Integer> map = new HashMap<>();
        for (int n : tmp) {
            map.computeIfAbsent(n, k -> map.size());
        }

        StringJoiner joiner = new StringJoiner(" ");
        for (int n : arr) {
            joiner.add(String.valueOf(map.get(n)));
        }

        System.out.print(joiner);
    }
}