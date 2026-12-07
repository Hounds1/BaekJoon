import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        StringBuilder sb = new StringBuilder();

        int len = Integer.parseInt(bufferedReader.readLine());

        int[] table = new int[len * 2];
        int front = len;
        int rear = len;

        for (int i = 0; i < len; i++) {
            String line = bufferedReader.readLine();

            if (line.startsWith("1")) {
                table[--front] = Integer.parseInt(line.substring(2));
                continue;
            }

            if (line.startsWith("2")) {
                table[rear++] = Integer.parseInt(line.substring(2));
                continue;
            }

            int command = Integer.parseInt(line);

            if (command == 3) {
                sb.append(front != rear ? table[front++] : -1).append('\n');
            }

            if (command == 4) {
                sb.append(front != rear ? table[--rear] : -1).append('\n');
            }

            if (command == 5) {
                sb.append(rear - front).append('\n');
            }

            if (command == 6) {
                sb.append(front != rear ? 0 : 1).append('\n');
            }

            if (command == 7) {
                sb.append(front != rear ? table[front] : -1).append('\n');
            }

            if (command == 8) {
                sb.append(front != rear ? table[rear - 1] : -1).append('\n');
            }
        }

        System.out.print(sb);
    }
}