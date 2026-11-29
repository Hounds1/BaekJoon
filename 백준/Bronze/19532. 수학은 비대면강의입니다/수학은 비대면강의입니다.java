import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int[] arr = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        for (int i = -999; i < 1000; i++) {
            for (int j = -999; j < 1000; j++) {
                boolean c1 = (arr[0] * i) + (arr[1] * j) == arr[2];
                boolean c2 = (arr[3] * i) + (arr[4] * j) == arr[5];

                if (c1 && c2) {
                    System.out.printf("%d %d", i, j);
                    return;
                }
            }
        }
    }
}