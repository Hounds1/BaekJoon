import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int[] arr = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        int n = arr[0], k = arr[1];

        //!n, !k!(k-n)
        System.out.println(fac(n) / (fac(k) * fac(n-k)));
    }

    static int fac(int num) {
        int a = 1;
        for (int i = num; i >= 1; i--) {
            a *= i;
        }

        return a;
    }
}