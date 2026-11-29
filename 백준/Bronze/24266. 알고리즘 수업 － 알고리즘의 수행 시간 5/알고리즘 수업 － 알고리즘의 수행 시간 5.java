import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        
        BigInteger bigInteger = new BigInteger(bufferedReader.readLine());

        System.out.println(bigInteger.pow(3));
        System.out.println(3);
    }
}