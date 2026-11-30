import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int len = Integer.parseInt(bufferedReader.readLine());

        for (int i = 0; i < len; i++) {
            long current = Long.parseLong(bufferedReader.readLine());

            while (!isPrime(current)) {
                current++;
            }

            System.out.println(current);
        }
    }

    private static boolean isPrime(long n) {
        if (n <= 1) return false;

        for (long i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }

        return true;
    }
}