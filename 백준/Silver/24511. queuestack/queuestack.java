import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        StringJoiner sj = new StringJoiner(" ");
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        String discardedLine = bufferedReader.readLine();

        int[] arr = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int[] vals = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) deque.addFirst(vals[i]);
        }

        int len = Integer.parseInt(bufferedReader.readLine());
        int[] targets = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        for (int i = 0; i < len; i++) {
            deque.addLast(targets[i]);
            sj.add(String.valueOf(deque.removeFirst()));
        }

        System.out.println(sj);
    }
}