import java.util.*;

class Solution {
    public int solution(int[][] maps) {
        final int[] deltaX = {-1, 1, 0, 0};
        final int[] deltaY = {0, 0, -1, 1};
        final int deltaLen = 4;
        
        int n = maps.length;
        int m = maps[0].length;
        int[][] pos = new int[n][m];
        
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, 0});
        pos[0][0] = 1;
        
        while(!queue.isEmpty()) {
            int[] now = queue.poll();
            int x = now[0], y = now[1];
            
            if (x == n - 1 && y == m - 1) return pos[x][y];
            
            for (int i = 0; i < deltaLen; i++) {
                int dx = x + deltaX[i];
                int dy = y + deltaY[i];
                
                // 갈 수 없거나 잘못된 좌표
                if (dx < 0 || dy < 0 || dx > n - 1 || dy > m - 1) continue;
                // 벽으로 막힘
                if (maps[dx][dy] == 0 || pos[dx][dy] != 0) continue;
                
                // 계산 좌표에 직전 좌표 누산
                pos[dx][dy] = pos[x][y] + 1;
                queue.offer(new int[]{dx, dy});
            }
        }
        
        return -1;
    }
}