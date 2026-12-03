import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(bufferedReader.readLine()), cnt = 0;

        int s = 666;
        while (cnt != t) {
            if (String.valueOf(s).contains("666")) cnt++;
            s++;
        }

        System.out.print(s - 1);
    }
}