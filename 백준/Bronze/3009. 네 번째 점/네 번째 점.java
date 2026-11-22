import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int[][] dots = new int[3][2];

        for (int i = 0; i < 3; i++) {
            int[] line = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

            dots[i][0] = line[0];
            dots[i][1] = line[1];
        }

        int p1 = dots[0][0];
        int p2 = dots[0][1];
        for (int i = 1; i < dots.length; i++) {
            p1 ^= dots[i][0];
            p2 ^= dots[i][1];
        }

        System.out.println(p1 + " " + p2);
    }
}