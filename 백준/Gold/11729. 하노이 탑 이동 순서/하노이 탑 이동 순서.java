import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        int len = Integer.parseInt(bufferedReader.readLine().trim());

        sb.append((1 << len) - 1).append('\n');

        hanoi(len, 1, 2, 3);

        System.out.print(sb);
    }

    static void hanoi(int n, int from, int mid, int to) {
        if (n == 1) {
            sb.append(from).append(' ').append(to).append('\n');
            return;
        }

        hanoi(n - 1, from, to, mid);

        sb.append(from).append(' ').append(to).append('\n');

        hanoi(n - 1, mid, from, to);
    }
}