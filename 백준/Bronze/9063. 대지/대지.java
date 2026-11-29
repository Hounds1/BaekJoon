import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int len = Integer.parseInt(bufferedReader.readLine());

        int minX = Integer.MAX_VALUE, maxX = Integer.MIN_VALUE, minY = Integer.MAX_VALUE, maxY = Integer.MIN_VALUE;
        for (int i = 0; i < len; i++) {
            int[] arr = Arrays.stream(bufferedReader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

            int a0 = arr[0], a1 = arr[1];
            minX = Math.min(minX, a0);
            maxX = Math.max(maxX, a0);
            minY = Math.min(minY, a1);
            maxY = Math.max(maxY, a1);
        }

        System.out.print((maxX - minX) * (maxY - minY));
    }
}