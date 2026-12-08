import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int len = Integer.parseInt(bufferedReader.readLine());

        int[][] arr = new int[len][2];

        for (int i = 0; i < len; i++) {
            int[] nums = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

            arr[i][0] = nums[0];
            arr[i][1] = nums[1];
        }

        StringBuilder sb = new StringBuilder();

        for (int[] ints : arr) {
            int n = ints[0], m = ints[1];

            BigInteger k = fac(m);
            BigInteger b = fac(n).multiply(fac(m - n));

            sb.append(k.divide(b)).append('\n');
        }

        System.out.println(sb);
    }

    static BigInteger fac(int num) {
        BigInteger a = BigInteger.ONE;
        for (int i = num; i >= 1; i--) {
            a = a.multiply(BigInteger.valueOf(i));
        }

        return a;
    }
}