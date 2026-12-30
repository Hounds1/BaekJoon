import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[][] dp = new int[N][N];

        for (int i = 0; i < N; i++) {
            String[] input = br.readLine().split(" ");

            for (int j = 0; j <= i; j++) {
                dp[i][j] = Integer.parseInt(input[j]);
            }
        }

        for (int i = N - 2; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {

                dp[i][j] += Math.max(
                        dp[i + 1][j],
                        dp[i + 1][j + 1]
                );
            }
        }

        System.out.println(dp[0][0]);
    }
}