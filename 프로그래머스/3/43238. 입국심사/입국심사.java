import java.util.*;

class Solution {
    public long solution(int n, int[] times) {
        long answer = 0;
        
        Arrays.sort(times);
        long start = 1;
        long end = (long) n * times[times.length - 1];
        answer = end;
        
        while(start <= end) {
            long middle = start + (end - start) / 2;
            
            long round = 0;
            for (int t : times) {
                round += middle / t;
                if (round >= n) break;
            }
            
            if (round >= n) {
                answer = middle;
                end = middle - 1;
            } else {
                start = middle + 1;
            }
        }
        
        return answer;
    }
}