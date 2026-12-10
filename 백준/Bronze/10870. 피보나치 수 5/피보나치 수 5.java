import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bufferedReader.readLine());

        System.out.println(calc(n, 0, 1, 0));
    }

    static long calc(int n, long a, long b, int cnt) {
        if (cnt == n) return a;

        return calc(n, b, a+b, cnt + 1);
    }
}