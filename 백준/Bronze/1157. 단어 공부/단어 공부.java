import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = Character.toUpperCase(str.charAt(i));
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int max = -1;
        char ans = '?';

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            int cnt =  entry.getValue();
            if (cnt > max) {
                max = cnt;
                ans = entry.getKey();
            } else if (cnt == max) {
                ans = '?';
            }
        }
        System.out.println(ans);
    }
}