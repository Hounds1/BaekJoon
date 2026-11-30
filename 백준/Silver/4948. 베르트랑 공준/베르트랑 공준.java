import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        boolean[] primes = new boolean[123456 * 2 + 1];
        Arrays.fill(primes, true);

        primes[0] = false;
        primes[1] = false;

        for (int i = 2; i * i <= primes.length; i++) {
            if (!primes[i]) continue;

            for (int j = i * i; j < primes.length; j += i) {
                primes[j] = false;
            }
        }

        while (true) {
            int n = Integer.parseInt(bufferedReader.readLine());
            if (n == 0) break;

            int multiple = 2 * n;

            int cnt = 0;
            for (int i = n + 1; i <= multiple; i++) {
                if (primes[i]) cnt++;
            }

            System.out.println(cnt);
        }
    }
}