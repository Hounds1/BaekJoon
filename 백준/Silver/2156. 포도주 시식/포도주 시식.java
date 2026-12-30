import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[] wine = new int[N + 1];
        int[] dp = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            wine[i] = Integer.parseInt(br.readLine());
        }

        dp[1] = wine[1];
        if (N >= 2) dp[2] = wine[1] + wine[2];

        for (int i = 3; i <= N; i++) {
            int c1 = dp[i - 1];
            int c2 = dp[i - 2] + wine[i];
            int c3 = dp[i - 3] + wine[i - 1] + wine[i];

            dp[i] = Math.max(c1, Math.max(c2, c3));
        }

        System.out.println(dp[N]);
    }
}