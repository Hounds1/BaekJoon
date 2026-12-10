import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        long n = Long.parseLong(bufferedReader.readLine());

        long a = 1;
        for (long i = n; i >= 1; i--) {
            a *= i;
        }

        System.out.println(a);
    }
}