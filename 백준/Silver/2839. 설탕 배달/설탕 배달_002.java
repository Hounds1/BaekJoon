import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(bufferedReader.readLine());

        int cnt = 0;
        while (true) {
            if (t % 5 == 0) {
                cnt += t / 5;
                System.out.print(cnt);
                return;
            }

            t -= 3;
            cnt++;

            if (t < 0) {
                System.out.print(-1);
                return;
            }
        }
    }
}