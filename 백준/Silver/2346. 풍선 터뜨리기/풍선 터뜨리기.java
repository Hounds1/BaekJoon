import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        StringJoiner sj = new StringJoiner(" ");
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        int len = Integer.parseInt(bufferedReader.readLine());
        for (int i = 1; i <= len; i++) {
            deque.addLast(i);
        }

        int[] arr = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        while (!deque.isEmpty()) {
            int num = deque.removeFirst();
            sj.add(String.valueOf(num));

            int rotation = arr[num - 1];

            if (deque.isEmpty()) break;

            if (rotation > 0) {
                for (int i = 0; i < rotation - 1; i++) {
                    deque.addLast(deque.removeFirst());
                }
            } else {
                for (int i = 0; i < Math.abs(rotation); i++) {
                    deque.addFirst(deque.removeLast());
                }
            }
        }

        System.out.println(sj);
    }
}