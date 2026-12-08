import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int len = Integer.parseInt(bufferedReader.readLine());

        int a = 0;

        final String enter = "ENTER";
        Set<String> set = new HashSet<>();
        for (int i = 0; i < len; i++) {
            String line = bufferedReader.readLine();
            if (line.equals(enter)) {
                set.clear();
                continue;
            }

            if (!set.contains(line)) {
                set.add(line);
                a++;
            }
        }

        System.out.println(a);
    }
}