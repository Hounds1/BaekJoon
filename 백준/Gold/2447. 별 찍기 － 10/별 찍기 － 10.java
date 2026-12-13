import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static char[][] arr;

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        int len = Integer.parseInt(bufferedReader.readLine());

        arr = new char[len][len];
        star(0, 0, len, false);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            sb.append(arr[i]).append('\n');
        }
        System.out.print(sb);
    }
    
    static void star(int x, int y, int size, boolean isBlank) {
        if (isBlank) {
            for (int i = x; i < x + size; i++) {
                for (int j = y; j < y + size; j++) {
                    arr[i][j] = ' ';
                }
            }
            return;
        }
        
        if (size == 1) {
            arr[x][y] = '*';
            return;
        }
        
        int nextSize = size / 3;
        int count = 0;

        for (int i = x; i < x + size; i += nextSize) {
            for (int j = y; j < y + size; j += nextSize) {
                count++;
                star(i, j, nextSize, count == 5);
            }
        }
    }
}