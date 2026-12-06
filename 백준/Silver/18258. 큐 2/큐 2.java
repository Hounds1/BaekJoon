import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        StringBuilder sb = new StringBuilder();

        int len = Integer.parseInt(bufferedReader.readLine());

        int[] table = new int[len];
        int front = 0;
        int rear = 0;

        for (int i = 0; i < len; i++) {
            String line = bufferedReader.readLine();

            if (line.startsWith("push")) {
                table[rear++] = Integer.parseInt(line.substring(5));
                continue;
            }

            if (line.equals("size")) {
                sb.append(rear - front).append('\n');

            } else if (line.equals("front")) {
                sb.append(front == rear ? -1 : table[front]).append('\n');

            } else if (line.equals("back")) {
                sb.append(front == rear ? -1 : table[rear - 1]).append('\n');

            } else if (line.equals("empty")) {
                sb.append(front == rear ? 1 : 0).append('\n');

            } else if (line.equals("pop")) {
                sb.append(front == rear ? -1 : table[front++]).append('\n');
            }
        }

        System.out.print(sb);
    }
}