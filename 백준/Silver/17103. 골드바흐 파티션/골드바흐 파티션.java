import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int len = Integer.parseInt(bufferedReader.readLine());
        int range = 1000000;

        boolean[] isPrime = new boolean[range + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;

        for (int i = 2; i * i <= range; i++) {
            if (!isPrime[i]) continue;

            for (int j = i * i; j <= range; j += i) {
                isPrime[j] = false;
            }
        }

        for (int i = 0; i < len; i++) {
            int cnt = 0;
            int t = Integer.parseInt(bufferedReader.readLine());

            for (int j = 2; j <= t / 2; j++) {
                if (isPrime[j] && isPrime[t - j]) {
                    cnt++;
                }
            }

            System.out.println(cnt);
        }
    }
}