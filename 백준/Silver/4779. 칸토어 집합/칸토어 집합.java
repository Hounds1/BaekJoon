import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static char[] arr;

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        String line;

        while ((line = bufferedReader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }

            int n = Integer.parseInt(line);
            int len = 1;
            for (int i = 0; i < n; i++) {
                len *= 3;
            }

            arr = new char[len];
            Arrays.fill(arr, '-');

            cantor(0, len);

            sb.append(arr).append('\n');
        }

        System.out.print(sb);
    }

    static void cantor(int start, int len) {
        if (len == 1) {
            return;
        }

        int third = len / 3;
        
        for (int i = start + third; i < start + third * 2; i++) {
            arr[i] = ' ';
        }
        
        cantor(start, third);
        cantor(start + third * 2, third);
    }
}