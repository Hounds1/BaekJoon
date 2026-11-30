import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int len = Integer.parseInt(bufferedReader.readLine());
        int first = Integer.parseInt(bufferedReader.readLine());
        int prev = first;
        int gcd = 0;

        for (int i = 1; i < len; i++) {
            int current =  Integer.parseInt(bufferedReader.readLine());

            int gap = current - first;
            gcd = gcd(gcd, gap);

            prev = current;
        }

        int total = (prev - first) / gcd + 1;
        System.out.print(total - len);
    }

    private static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}