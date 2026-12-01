import java.util.*;

class Solution {
    public int solution(int distance, int[] rocks, int n) {
        int answer = 0;
        
        Arrays.sort(rocks);
        int start = 1;
        int end = distance;
        
        while (start <= end) {
            int remove = 0;
            int middle = start + (end - start) / 2;
            
            int prev = 0;
            for (int r : rocks) {
                if (r - prev < middle) remove++;
                else prev = r;
            }
            
            if (distance - prev < middle) remove++;
            
            if (remove <= n) {
                answer = middle;
                start = middle + 1;
            } else {
                end = middle - 1;
            }
        }
        
        return answer;
    }
}