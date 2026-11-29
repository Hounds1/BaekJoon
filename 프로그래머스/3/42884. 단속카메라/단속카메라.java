import java.util.*;

class Solution {
    public int solution(int[][] routes) {
        int answer = 0;
        
        Arrays.sort(routes, (a, b) -> Integer.compare(a[1], b[1]));
        
        int last = Integer.MIN_VALUE;
        for (int[] route : routes) {
            int in = route[0], out = route[1];
            
            // 들어갈 때 안 찍힘 -> 나갈 때 카메라 세워야됨. -> 나가는 지점으로 갱신
            if (in > last) {
                last = out;
                answer++;
            }
        }
        
        return answer;
    }
}