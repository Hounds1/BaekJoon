import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        final int len = 2;
        int[] arr1 = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int[] arr2 = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        int a = arr1[0], b = arr1[1], c = arr2[0], d = arr2[1];

        int denominator = b * d;
        int numerator = a * d + c * b;

        int gcd = gcd(denominator, numerator);
        denominator /= gcd;
        numerator /= gcd;

        System.out.print(numerator + " " + denominator);
    }

    private static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}