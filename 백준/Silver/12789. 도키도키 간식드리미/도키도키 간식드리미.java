import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int len = Integer.parseInt(bufferedReader.readLine());
        int[] arr = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        int[] table = new int[len];
        int expected = 1;
        int top = -1;

        for (int i = 0; i < len; i++) {
            int n = arr[i];

            if (n == expected) expected++;
            else table[++top] = n;

            while (top >= 0 && table[top] == expected) {
                top--;
                expected++;
            }
        }

        if (top == -1) System.out.println("Nice");
        else System.out.println("Sad");
    }
}