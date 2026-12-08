import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class Main {

    private static final Map<String, Boolean> isDancing = new HashMap<>();

    public static void main(String[] args) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int len = Integer.parseInt(bufferedReader.readLine());

        final String cc = "ChongChong";
        int a = 0;

        String[][] table = new String[len][2];

        for (int i = 0; i < len; i++) {
            String[] vals = bufferedReader.readLine().split(" ");

            table[i][0] = vals[0];
            table[i][1] = vals[1];

            for (String s : vals) {
                if (s.equals(cc)) isDancing.put(s, Boolean.TRUE);
                else isDancing.put(s, Boolean.FALSE);
            }
        }

        for (String[] arr : table) {
            if (anyDancing(arr[0], arr[1])) {
                isDancing.put(arr[0], Boolean.TRUE);
                isDancing.put(arr[1], Boolean.TRUE);
            }
        }

        for (Boolean val : isDancing.values()) {
            if (val) a++;
        }

        System.out.println(a);
    }

    static boolean anyDancing(String a, String b) {
        return (isDancing.containsKey(a) && isDancing.get(a))
                || (isDancing.containsKey(b) && isDancing.get(b));
    }
}