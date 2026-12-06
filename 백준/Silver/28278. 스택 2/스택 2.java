import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int len = Integer.parseInt(bufferedReader.readLine());

        int capacity = 1000000;
        int[] table = new int[capacity];
        int top = -1;

        for (int i = 0; i < len; i++) {
            String line = bufferedReader.readLine();
            if (line.startsWith("1")) {
                int n = Integer.parseInt(line.substring(2));
                table[++top] = n;

                continue;
            }

            int command = Integer.parseInt(line);

            if (command == 2) {
                if (top == -1) {
                    System.out.println(-1);
                } else {
                    System.out.println(table[top--]);
                }
            }

            if (command == 3) {
                System.out.println(top + 1);
            }

            if (command == 4) {
                if (top == -1) System.out.println(1);
                else System.out.println(0);
            }

            if (command == 5) {
                if (top == -1) System.out.println(-1);
                else System.out.println(table[top]);
            }
        }
    }
}