import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int[] size = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int w = size[0], h = size[1];

        char[][] board = new char[w][h];
        for (int i = 0; i < w; i++) {
            String line = bufferedReader.readLine();
            for (int j = 0; j < h; j++) {
                board[i][j] = line.charAt(j);
            }
        }

        int min = 64;

        for (int i = 0; i <= w - 8; i++) {
            for (int j = 0; j <= h - 8; j++) {
                int r = i + 8, c = j + 8;
                char exp = 'W';

                int cnt = 0;
                for (int k = i; k < r; k++) {
                    for (int l = j; l < c; l++) {
                        if (board[k][l] != exp) cnt++;
                        exp = exp == 'W' ? 'B' : 'W';
                    }
                    exp = exp == 'W' ? 'B' : 'W';
                }

                cnt = Math.min(cnt, 64 - cnt);
                min = Math.min(min, cnt);
            }
        }

        System.out.print(min);
    }
}